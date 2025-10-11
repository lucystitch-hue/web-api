package jp.go.test.testapi.dao;

import jp.go.test.testapi.dto.UserNotificationDTO;
import jp.go.test.testapi.model.AppUser;
import jp.go.test.testapi.model.UserNotification;
import org.apache.ibatis.annotations.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public interface UserNotificationRepository extends JpaRepository<UserNotification, String> {
	
	@Query(nativeQuery = true)
    List<UserNotificationDTO> getAvailableNotifications(@Param("userId") String userId);    
	
    @Modifying
    @Query(value = "UPDATE TEST3.A04 A04 SET A04.STATUS = 1 WHERE A04.USERID = :userId AND A04.STATUS = 0", nativeQuery = true)
    void readUnreadNotifications(@Param("userId") String userId);
    
    @Query(value = "SELECT * FROM TEST3.A04 WHERE A04.USERID = :userId AND A04.PUSHID = :pushId AND ROWNUM = 1", nativeQuery = true)
    UserNotification getNotification(@Param("userId") String userId, @Param("pushId") String pushId);    
  
    @Query(value = "SELECT COUNT(A04.USERID) FROM TEST3.A04, TEST3.A05 WHERE A04.PUSHID = A05.MESSAGECODE AND A04.USERID = :userId AND A04.STATUS = 0 AND A05.SNDKBN = 0 AND A05.EXPIREDAY >= TO_CHAR(SYSDATE, 'YYYYMMDDHH24MI') ", nativeQuery = true)
    long countUnreadNotifications(@Param("userId") String userId);

}
