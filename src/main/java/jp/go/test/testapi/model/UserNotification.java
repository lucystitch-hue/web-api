package jp.go.test.testapi.model;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.ColumnResult;
import javax.persistence.ConstructorResult;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Table;

import jp.go.test.testapi.dto.UserNotificationDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "A04", schema="TEST3")
@SqlResultSetMapping(name = "a04", classes = {
        @ConstructorResult(targetClass = UserNotificationDTO.class, columns = {
                @ColumnResult(name = "userId", type = String.class),
                @ColumnResult(name = "pushId", type = String.class),
                @ColumnResult(name = "status", type = String.class),
                @ColumnResult(name = "sendDate", type = String.class),}) })
@NamedNativeQuery(name = "UserNotification.getAvailableNotifications",
        query ="SELECT A04.USERID as userId, A04.PUSHID as pushId, A04.STATUS as status, A04.SENDDATE as sendDate "
        		+ "FROM TEST3.A04 A04 "
        		+ "INNER JOIN TEST3.A05 A05 on A04.PUSHID = A05.MESSAGECODE "
        		+ "WHERE A04.USERID = :userId AND A05.SNDKBN = 0 AND A05.EXPIREDAY >= TO_CHAR(SYSDATE, 'YYYYMMDDHH24MI') "
        		+ "ORDER BY A04.PUSHID DESC, A04.SENDDATE DESC",
        resultSetMapping = "a04")
public class UserNotification {
	@EmbeddedId
	UserNotificationPK primaryKeys;
	
//    @Id
//    @Column(name = "USERID", columnDefinition = "CHAR(40)", nullable = false)
//    private String userId;
	
//    @Column(name = "PUSHID", columnDefinition = "CHAR(22)", nullable = false)
//    private String pushId;
	  
	@Column(name = "STATUS", columnDefinition = "CHAR(1)")
	private String status;

	@Column(name = "SENDDATE", columnDefinition = "CHAR(12)")
	private String sendDate;

	@Column(name = "UPDTIMESTAMP")
	private LocalDateTime updateTimestamp;

	public UserNotificationPK getPrimaryKeys() {
        return primaryKeys;
    }

    public void setPrimaryKeys(UserNotificationPK primaryKeys) {
        this.primaryKeys = primaryKeys;
    }
    
//	public String getUserId() {
//		return userId;
//	}
//
//	public void setUserId(String userId) {
//		this.userId = userId;
//	}

//	public String getPushId() {
//		return pushId;
//	}
//
//	public void setPushId(String pushId) {
//		this.pushId = pushId;
//	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getSendDate() {
		return sendDate;
	}

	public void setSendDate(String sendDate) {
		this.sendDate = sendDate;
	}

	public LocalDateTime getUpdateTimestamp() {
		return updateTimestamp;
	}

	public void setUpdateTimestamp(LocalDateTime updateTimestamp) {
		this.updateTimestamp = updateTimestamp;
	}
}
