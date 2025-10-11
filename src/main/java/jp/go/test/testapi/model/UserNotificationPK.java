package jp.go.test.testapi.model;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import java.io.Serializable;

@Embeddable
public class UserNotificationPK implements Serializable {

    @Column(name = "USERID", columnDefinition = "CHAR(40)", nullable = false)
    private String userId;
    @Column(name = "PUSHID", columnDefinition = "CHAR(22)", nullable = false)
    private String pushId;

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPushId() {
        return pushId;
    }

    public void setPushId(String pushId) {
        this.pushId = pushId;
    }
}
