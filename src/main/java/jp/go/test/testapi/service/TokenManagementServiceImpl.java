/*     Summary of file  to comment on:
 *     Modified date:  7/3/2024
 *     Corresponding : revert encrypt
 *     Description of change:
 *      - block code encrypt
 */
package jp.go.test.testapi.service;

import java.net.URLDecoder;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.*;
import java.util.Map;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import jp.go.test.testapi.constans.Constans;
import jp.go.test.testapi.constans.ConstansUser;
import jp.go.test.testapi.dao.AppUserRepository;
import jp.go.test.testapi.dao.TokenManagementRepository;
import jp.go.test.testapi.exception.MessageData;
import jp.go.test.testapi.exception.MessageHandle;
import jp.go.test.testapi.exception.TokenManagementException;
import jp.go.test.testapi.model.AppUser;
import jp.go.test.testapi.model.TokenManagement;
import jp.go.test.testapi.model.TokenManagementPK;
import jp.go.test.testapi.service.interfaces.TokenManagementService;

@Service
public class TokenManagementServiceImpl implements TokenManagementService {
	@Autowired
	TokenManagementRepository tokenManagementRepository;
	
	@Autowired
	private AppUserRepository appUserDAO;

	private Logger logger = LoggerFactory.getLogger(TokenManagementServiceImpl.class);


	@Override
	public List<TokenManagement> listAll() {
		return tokenManagementRepository.findAll();
	}

	@Override
	public ResponseEntity<MessageHandle> create(String userId, String tknNum, String uToken) {
		try {
			String userIdDb = userId.replace("%20", " ");
			if (uToken == null || userIdDb == null) {
				return ResponseEntity.ok().body(new MessageHandle(Constans.FALSE, "Please enter userId and Utoken", null));
			}

			if (uToken.isEmpty() || uToken.length() == 0 || userIdDb.isEmpty() || userIdDb.length() == 0) {
				return ResponseEntity.ok().body(new MessageHandle(Constans.FALSE, "Please enter userId and Utoken", uToken));
			}
			AppUser findAppUser = appUserDAO.findByIdAndMsyFlag(ConstansUser.ACTIVE, userIdDb);
			if(findAppUser == null) {
				return ResponseEntity.ok().body(new MessageHandle(Constans.FALSE, "User does not exist",null));
			}
			if(findAppUser.getUserId().trim().length() != 32) {
				return ResponseEntity.ok().body(new MessageHandle(Constans.FALSE, "Invalid user ID",null));
			}
			
//			System.out.println("email: "+findAppUser.getEmail());
			List<TokenManagement> a07s = tokenManagementRepository.getLatestTknNum(findAppUser.getUserId());
			Integer n = 1;
			TokenManagementPK primaryKeys = new TokenManagementPK();
			for (TokenManagement a07 : a07s) {
				
//				System.out.println("-----token from db----------");
//				System.out.println(a07.getuToken());
				
				if (a07.getuToken().equals(uToken)) {
					return ResponseEntity.ok().body(new MessageHandle(Constans.TRUE, "", uToken));
				}

				int tkNum = Integer.valueOf(a07.getPrimaryKeys().getTknNum());

				if (tkNum == n) {
					n += 1;
				} else if (tkNum > n) {
					break;
				}
			}

			if (n >= 9) {
				n = 9;
			}
			
			primaryKeys.setUserId(findAppUser.getUserId()); // Set the user ID
			primaryKeys.setTknNum(n.toString());
//			System.out.println("data need create:");
//			System.out.println("------userId: " + findAppUser.getUserId());
//			System.out.println("------tknnum: " + n.toString());
			TokenManagement findToken = tokenManagementRepository.findById(primaryKeys).orElse(null);
			if(findToken!= null) {
//				System.out.println("update:");
//				System.out.println("------userId: " + findToken.getPrimaryKeys().getUserId());
//				System.out.println("------tknnum: " + findToken.getPrimaryKeys().getTknNum());
				findToken.setUpdTimestamp(LocalDateTime.now());
				String userIdToken = findToken.getPrimaryKeys().getUserId();
				String tknNumToken = findToken.getPrimaryKeys().getTknNum();				
				Timestamp time = Timestamp.valueOf(LocalDateTime.now()); 
				tokenManagementRepository.updateToken(time,uToken, userIdToken, tknNumToken);
//				System.out.println("--------updated-------");
			}else {
//				System.out.println("create");
//				System.out.println("------userId: " + findAppUser.getUserId());
//				System.out.println("------tknnum: " + n.toString());
				TokenManagement tokenManagement = new TokenManagement();
				tokenManagement.setPrimaryKeys(primaryKeys);
				tokenManagement.setuToken(uToken);
				tokenManagement.setUpdTimestamp(LocalDateTime.now());
				tokenManagementRepository.save(tokenManagement);
//				System.out.println("--------created-------");
			}
			
			return ResponseEntity.ok().body(new MessageHandle(Constans.TRUE, "", uToken));
		} catch (Exception e) {
			logger.error(e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	@Override
	public ResponseEntity<MessageHandle> delete(Map<String, String> data) {
		try {
			String uToken = data.get("uToken");
			String userId = data.get("userId");
			TokenManagement optionalTokenManagement = tokenManagementRepository.findToken(uToken, userId);

			if (optionalTokenManagement!=null) {
				tokenManagementRepository.delete(optionalTokenManagement);
				return ResponseEntity.ok().body(new MessageHandle(Constans.TRUE, "UserId: "+userId+"'s uToken has been deleted", data.get("uToken")));
			} else {
				return ResponseEntity.ok()
						.body(new MessageHandle(Constans.FALSE, "userId :"+userId+" uToken not found for this userId:", data.get("uToken")));
			}

		} catch (Exception e) {
			logger.error(e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
}
