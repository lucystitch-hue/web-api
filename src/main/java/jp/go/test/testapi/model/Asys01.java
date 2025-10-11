package jp.go.test.testapi.model;

import java.sql.Timestamp;
import java.time.Instant;

import javax.persistence.*;


@Entity
@Table(name = "ASYS01", schema="TEST3")
public class Asys01 {
    @Id
    @Column(name = "SYS01KEYCODE", columnDefinition = "CHAR(4)", nullable = false)
    private String id;

    @Column(name = "SYS01NAME", length = 30)
    private String sys01Name;

    @Column(name = "SYS01VALUE", length = 500)
    private String sys01Value;

    @Column(name = "SYS01MEMO", length = 200)
    private String sys01Memo;

    @Column(name = "UPDTIMESTAMP")
    private Timestamp updateTimestamp;
    

    public Asys01(String id, String sys01Name, String sys01Value, String sys01Memo) {
        this.id = id;
        this.sys01Name = sys01Name;
        this.sys01Value = sys01Value;
        this.sys01Memo = sys01Memo;
        this.updateTimestamp = Timestamp.from(Instant.now());
    }

    public Asys01() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSys01Name() {
        return sys01Name;
    }

    public void setSys01Name(String sys01Name) {
        this.sys01Name = sys01Name;
    }

    public String getSys01Value() {
        return sys01Value;
    }

    public void setSys01Value(String sys01Value) {
        this.sys01Value = sys01Value;
    }

    public String getSys01Memo() {
        return sys01Memo;
    }

    public void setSys01Memo(String sys01Memo) {
        this.sys01Memo = sys01Memo;
    }

    public Timestamp getUpdateTimestamp() {
        return updateTimestamp;
    }

    public void setUpdateTimestamp(Timestamp updateTimestamp) {
        this.updateTimestamp = updateTimestamp;
    }
}
