package jp.go.test.testapi.model;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import java.io.Serializable;

@Embeddable
public class TokenManagementPK implements Serializable {

    @Column(name = "USERID", columnDefinition = "CHAR(40)", nullable = false)
    private String userId;
    @Column(name = "TKNNUM", columnDefinition = "CHAR(1)", nullable = false)
    private String tknNum;
    
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getTknNum() {
        return tknNum;
    }

    public void setTknNum(String tknNum) {
        this.tknNum = tknNum;
    }
}
