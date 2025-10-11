package jp.go.test.testapi.dao;

import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import jp.go.test.testapi.model.TokenManagement;
import jp.go.test.testapi.model.TokenManagementPK;

@Repository
public interface TokenManagementRepository extends JpaRepository<TokenManagement, TokenManagementPK> {
	@Query(value = "SELECT * FROM TEST3.A07 A07 WHERE A07.USERID = :userId ORDER BY A07.TKNNUM ASC", nativeQuery = true)
	List<TokenManagement> getLatestTknNum(@Param("userId") String userId);
	@Query(value = "SELECT * FROM TEST3.A07 A07 WHERE A07.UTOKEN = :uToken AND A07.USERID = :userId", nativeQuery = true)
	TokenManagement findToken(@Param("uToken") String uToken,@Param("userId") String userId);    
	@Modifying
	@Transactional
	@Query(value = "UPDATE TEST3.A07 A07 SET A07.UTOKEN = :uToken, A07.UPDTIMESTAMP= :time WHERE USERID = :userId AND TKNNUM = :tknNum", nativeQuery = true)
	int updateToken(@Param("time") Timestamp time, @Param("uToken") String uToken,@Param("userId") String userId, @Param("tknNum") String tknNum); 
    @Query(value = "SELECT A07.UTOKEN FROM TEST3.A07 A07 WHERE A07.USERID = :userId ", nativeQuery = true)
    List<String> findAllByUserId(@Param("userId") String userId);
}
