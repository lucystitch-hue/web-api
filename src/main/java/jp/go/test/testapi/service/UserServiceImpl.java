/*     Summary of file  to comment on:
 *     Modified date:  7/3/2024
 *     Corresponding : revert encrypt
 *     Description of change:
 *      - block code encrypt
 */
package jp.go.test.testapi.service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import jp.go.test.testapi.constans.Constans;
import jp.go.test.testapi.constans.ConstansUser;
import jp.go.test.testapi.dao.NotificationRepository;
import jp.go.test.testapi.dao.TokenManagementRepository;
import jp.go.test.testapi.dao.UserNotificationRepository;
import jp.go.test.testapi.dao.W017Repository;
import jp.go.test.testapi.dto.AppUserDto;
import jp.go.test.testapi.dto.IpatDTO;
import jp.go.test.testapi.dto.UserNotificationDTO;
import jp.go.test.testapi.exception.MessageListData;
import jp.go.test.testapi.exception.MessageListUser;
import jp.go.test.testapi.model.AppNotification;
import jp.go.test.testapi.model.UserNotification;

import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.google.firebase.messaging.FirebaseMessaging;

import jp.go.test.testapi.dao.AppUserRepository;
import jp.go.test.testapi.exception.MessageData;
import jp.go.test.testapi.model.AppUser;
import jp.go.test.testapi.service.interfaces.AppUserService;

@Service
public class UserServiceImpl implements AppUserService {
	@Autowired
	AppUserRepository appUserRepository;

	@Autowired
	private ModelMapper mapper;

	@Autowired
	private UserNotificationRepository userNotificationRepository;

	@Autowired
	private NotificationRepository notificationRepository;

	@Autowired

	private W017Repository w017Repository;
	
	@Autowired
    TokenManagementRepository tokenManagementRepository;

	private Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

	@Override
	public MessageData notificationSetting(String userId, Map<String, Object> data) {
		try {
            String userIdDb = userId.replace("%20", " ");
			Optional<AppUser> userInfo = appUserRepository.findById(userIdDb);
			if (!userInfo.isPresent()) {
				return new MessageData(Constans.FALSE, "User not found.", null);
			}
			if (data.get("torikeshi") != null) {
				userInfo.get().setPushTorikeshi((String) data.get("torikeshi"));
			}
			if (data.get("jogai") != null) {
				userInfo.get().setPushJogai((String) data.get("jogai"));
			}
			if (data.get("kisyu") != null) {
				userInfo.get().setPushKisyu((String) data.get("kisyu"));
			}
			if (data.get("jikoku") != null) {
				userInfo.get().setPushJikoku((String) data.get("jikoku"));
			}
			if (data.get("baba") != null) {
				userInfo.get().setPushBaba((String) data.get("baba"));
			}
			if (data.get("weather") != null) {
				userInfo.get().setPushWeather((String) data.get("weather"));
			}
			if (data.get("umaWeight") != null) {
				userInfo.get().setPushUmaWeight((String) data.get("umaWeight"));
			}
			if (data.get("harai") != null) {
				userInfo.get().setPushHarai((String) data.get("harai"));
			}
			if (data.get("utokubetsu") != null) {
				userInfo.get().setPushUtokubetsu((String) data.get("utokubetsu"));
			}
			if (data.get("mokuden") != null) {
				userInfo.get().setPushMokuden((String) data.get("mokuden"));
			}
			if (data.get("yokuden") != null) {
				userInfo.get().setPushYokuden((String) data.get("yokuden"));
			}
			if (data.get("thisWeek") != null) {
				userInfo.get().setPushThisWeek((String) data.get("thisWeek"));
			}
			if (data.get("news") != null) {
				userInfo.get().setPushNews((String) data.get("news"));
			}
			
			if (data.get("favTokubetsu") != null) {
				userInfo.get().setPushFavTokubetsu((String) data.get("favTokubetsu"));
			}
			if (data.get("favYokuden") != null) {
				userInfo.get().setPushFavYokuden((String) data.get("favYokuden"));
			}
			if (data.get("favHarai") != null) {
				userInfo.get().setPushFavHarai((String) data.get("favHarai"));
			}
			if (data.get("favJoc") != null) {
				userInfo.get().setPushFavJoc((String) data.get("favJoc"));
			}
			appUserRepository.save(userInfo.get());
			return new MessageData(Constans.TRUE, "", Collections.emptyMap());
		} catch (Exception e) {
			e.printStackTrace();
			return new MessageData(Constans.FALSE, "Please check the input values again", null);
		}
	}

	@Override
	public MessageData getAllIpat(String userId) {
		try {
			String userIdDb = userId.replace("%20", " ");
			Optional<AppUser> appUser = appUserRepository.findById(userIdDb);
			if (!appUser.isPresent()) {
				return new MessageData(Constans.FALSE, "User not found", null);
			}
			IpatDTO ipatDTO = mapper.map(appUser.get(), IpatDTO.class);
			Map<String, Object> data = new HashMap<>();
			data.put("iPatId1", ipatDTO.getIpatId1());
			data.put("iPatPars1", ipatDTO.getIpatPars1());
			data.put("iPatPass1", ipatDTO.getIpatPass1());
			data.put("ysnFlg1", ipatDTO.getYsnFlag1());
			data.put("iPatId2", ipatDTO.getIpatId2());
			data.put("iPatPars2", ipatDTO.getIpatPars2());
			data.put("iPatPass2", ipatDTO.getIpatPass2());
			data.put("ysnFlg2", ipatDTO.getYsnFlag2());
			return new MessageData(Constans.TRUE, "", data);
		} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageData(Constans.FALSE, null, null);
		}
	}

	@Override
	public MessageData updateIpat(Map<String, Object> data, String userId) {
		try {
		String userIdDb = userId.replace("%20", " ");
		Optional<AppUser> appUser = appUserRepository.findById(userIdDb);
		
		if (!appUser.isPresent()) {
			return new MessageData(Constans.FALSE, "User not found", null);
		}

		Object iPatId1Param = data.get("iPatId1");
		Object iPatPars1Param = data.get("iPatPars1");
		Object iPatPass1Param = data.get("iPatPass1");
		Object ysnFlag1Param = data.get("ysnFlg1");
		Object iPatId2Param = data.get("iPatId2");
		Object iPatPars2Param = data.get("iPatPars2");
		Object iPatPass2Param = data.get("iPatPass2");
		Object ysnFlag2Param = data.get("ysnFlg2");
		
		AppUser a01 = appUser.get();
		String iPatId1 = a01.getIpatId1();
		String ysnFlag1 = a01.getYsnFlag1();
		String iPatId2 = a01.getIpatId2();
		String ysnFlag2 = a01.getYsnFlag2();
		
		if(!StringUtils.isBlank(iPatId1) && !StringUtils.isBlank(ysnFlag1) && ysnFlag1.equals(ConstansUser.ACTIVE) &&
				ysnFlag2Param != null && ysnFlag2Param.equals(ConstansUser.ACTIVE)) {
			return new MessageData(Constans.FALSE, "Only one active pattern allowed", null);
		}
		
		if(!StringUtils.isBlank(iPatId2) && !StringUtils.isBlank(ysnFlag2) && ysnFlag2.equals(ConstansUser.ACTIVE) &&
				ysnFlag1Param != null && ysnFlag1Param.equals(ConstansUser.ACTIVE)) {
			return new MessageData(Constans.FALSE, "Only one active pattern allowed", null);
		}
		
		if (iPatId1Param != null && iPatPars1Param != null && iPatPass1Param != null && ysnFlag1Param != null) {
			a01.setIpatId1((String) iPatId1Param);
			a01.setIpatPars1((String) iPatPars1Param);
			a01.setIpatPass1((String) iPatPass1Param);
			a01.setYsnFlag1((String) ysnFlag1Param);
		}
		
		if (iPatId2Param != null && iPatPars2Param != null && iPatPass2Param != null && ysnFlag2Param != null) {
			a01.setIpatId2((String) iPatId2Param);
			a01.setIpatPars2((String) iPatPars2Param);
			a01.setIpatPass2((String) iPatPass2Param);
			a01.setYsnFlag2((String) ysnFlag2Param);
		}
		a01.setUpdateTimestamp(LocalDateTime.now());
		
		IpatDTO ipatDTO = mapper.map(appUserRepository.save(a01), IpatDTO.class);
		Map<String, Object> dataOutput = new HashMap<>();
		dataOutput.put("iPatId1", ipatDTO.getIpatId1());
		dataOutput.put("iPatPars1", ipatDTO.getIpatPars1());
		dataOutput.put("iPatPass1", ipatDTO.getIpatPass1());
		dataOutput.put("ysnFlg1", ipatDTO.getYsnFlag1());
		dataOutput.put("iPatId2", ipatDTO.getIpatId2());
		dataOutput.put("iPatPars2", ipatDTO.getIpatPars2());
		dataOutput.put("iPatPass2", ipatDTO.getIpatPass2());
		dataOutput.put("ysnFlg2", ipatDTO.getYsnFlag2());
		
		return new MessageData(Constans.TRUE, "", dataOutput);
	} catch (Exception e) {
		logger.error(e.getMessage());
		return new MessageData(Constans.FALSE, e.getMessage(), null);
	}
	}

	@Override
	public MessageListUser getAllUser() {
		return new MessageListUser(Constans.TRUE, null, appUserRepository.findAll().stream()
				.map(user -> mapper.map(user, AppUserDto.class)).collect(Collectors.toCollection(ArrayList::new)));
	}

	@Override
	public MessageData countNotification(String userId) {
		try {
			String userIdDb = userId.replace("%20", " ");
			long countNoti = userNotificationRepository.countUnreadNotifications(userIdDb);
			Map<String, Object> count = new HashMap<>();
			count.put("count", countNoti);
			return new MessageData(Constans.TRUE, "This is the number of unread notifications", count);
		} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageData(Constans.FALSE, e.getMessage(), null);
		}
	}

	@Override
	public MessageListData getDetailNotification(String userId, String messageCode) {
		List<Map<String, Object>> data = new ArrayList<>();
		try {
			String userIdDb = userId.replace("%20", " ");
			UserNotification userNotification = userNotificationRepository.getNotification(userIdDb, messageCode);

			if (userNotification != null) {
				Map<String, Object> notification = new HashMap<>();
				AppNotification appNotification = notificationRepository.findById(messageCode).get();

				if (appNotification != null) {
					notification.put("message", appNotification.getMessage());
					notification.put("sendDate", userNotification.getSendDate());
					notification.put("title", appNotification.getTitle());
					notification.put("url", appNotification.getLinkUrl());

					if (userNotification.getStatus().equals(ConstansUser.UNREAD)) {
						userNotification.setStatus(ConstansUser.READ);
						userNotification.setUpdateTimestamp(LocalDateTime.now());
						userNotificationRepository.save(userNotification);
					}
					data.add(notification);
				}
			}
			return new MessageListData(Constans.TRUE, "These are detailed notifications for user:" + userId, data);
		}catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageListData(Constans.FALSE, "Error: " + e.getMessage(), data);
		}

	}

	@Override
	public MessageListData listAllNotification(String userId) {
		try {
			String userIdDb = userId.replace("%20", " ");
			List<UserNotificationDTO> userNotifications = userNotificationRepository
					.getAvailableNotifications(userIdDb);

			if (userNotifications.size() == 0) {
				return new MessageListData(Constans.TRUE, "No notifications found for this user", Collections.emptyList());
			}
			return new MessageListData(Constans.TRUE, "These are all notifications for this user: " + userId,
					mapResult(userNotifications));
		} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageListData(Constans.FALSE, e.getMessage(), null);
		}
	}

	public List<Map<String, Object>> mapResult(List<UserNotificationDTO> userNotification) {
		List<Map<String, Object>> data = new ArrayList<>();
		userNotification.forEach(n -> {
			Map<String, Object> notification = new HashMap<>();
			AppNotification appNotification = notificationRepository.findById(n.getPushId()).get();
			notification.put("status", n.getStatus());
			notification.put("title", appNotification.getTitle());
			notification.put("sendDate", n.getSendDate());
			notification.put("messageCode", n.getPushId());
			data.add(notification);
		});
		return data;
	}

	@Override
	public MessageListData readAll(String userId) {
		try {
			String userIdDb = userId.replace("%20", " ");
			userNotificationRepository.readUnreadNotifications(userIdDb);
			return listAllNotification(userId);
		} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageListData(Constans.FALSE, "Error occurred while processing notifications: " + e.getMessage(), null);
		}
	}

	@Override
	public MessageData getAllNotificationSetting(String userId) {
		try {
			String userIdDb = userId.replace("%20", " ");
			Optional<AppUser> userInfo = appUserRepository.findById(userIdDb);
			if (!userInfo.isPresent()) {
				                            return new MessageData(Constans.FALSE, "User not found", null);
			}

			Map<String, Object> settings = new HashMap<>();
			settings.put("torikeshi", userInfo.get().getPushTorikeshi());
			settings.put("jogai", userInfo.get().getPushJogai());
			settings.put("kisyu", userInfo.get().getPushKisyu());
			settings.put("jikoku", userInfo.get().getPushJikoku());
			settings.put("baba", userInfo.get().getPushBaba());
			settings.put("weather", userInfo.get().getPushWeather());
			settings.put("umaWeight", userInfo.get().getPushUmaWeight());
			settings.put("harai", userInfo.get().getPushHarai());
			settings.put("utokubetsu", userInfo.get().getPushUtokubetsu());
			settings.put("mokuden", userInfo.get().getPushMokuden());
			settings.put("yokuden", userInfo.get().getPushYokuden());
			settings.put("thisWeek", userInfo.get().getPushThisWeek());
			settings.put("news", userInfo.get().getPushNews());
			
			settings.put("favTokubetsu", userInfo.get().getPushFavTokubetsu());
			settings.put("favYokuden", userInfo.get().getPushFavYokuden());
			settings.put("favHarai", userInfo.get().getPushFavHarai());
			settings.put("favJoc", userInfo.get().getPushFavJoc());

			return new MessageData(Constans.TRUE, "", settings);
		} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageData(Constans.FALSE, "Error occurred while processing notifications: " + e.getMessage(), null);
		}
	}

	@Override
	public MessageData findLatestEventDate() {
		try {
			String latestEventDate = w017Repository.findLatestEventDateInFuture();
			if(StringUtils.isBlank(latestEventDate)) {
				latestEventDate = w017Repository.findLatestEventDateInPast();
			}
			
			if (StringUtils.isBlank(latestEventDate)) {
				return new MessageData(Constans.FALSE, "There is no latest event date", null);
			}
			Map<String, Object> result = new HashMap<>();
			result.put("latestEventDate", latestEventDate);
			return new MessageData(Constans.TRUE, "latestEventDate is GPP", result);
		} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageData(Constans.FALSE, "Error occurred while processing notifications: " + e.getMessage(), null);
		}
	}
}
