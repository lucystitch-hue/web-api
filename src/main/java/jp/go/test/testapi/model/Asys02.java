package jp.go.test.testapi.model;

import javax.persistence.*;

import java.sql.Timestamp;
import java.time.Instant;

@Entity
@Table(name = "ASYS02", schema="TEST3")
public class Asys02 {
    @Id
    @Column(name = "ID", columnDefinition = "CHAR(1)", nullable = false)
    private String id;

    @Column(name = "CAPTION", length = 100)
    private String caption;

    @Column(name = "TITLE", length = 100)
    private String title;

    @Column(name = "INFO", length = 4000)
    private String info;

    @Column(name = "HYOJI_START", columnDefinition = "CHAR(12)")
    private String hyojiStart;

    @Column(name = "HYOJI_END", columnDefinition = "CHAR(12)")
    private String hyojiEnd;

    @Column(name = "YUKO_FLG", columnDefinition = "CHAR(1)")
    private String yukoFlg;

    @Column(name = "UPDTIMESTAMP")
    private Timestamp updateTimestamp;

    public Asys02(String id, String caption, String title, String info, String hyojiStart, String hyojiEnd, String yukoFlg) {
        this.id = id;
        this.caption = caption;
        this.title = title;
        this.info = info;
        this.hyojiStart = hyojiStart;
        this.hyojiEnd = hyojiEnd;
        this.yukoFlg = yukoFlg;
        this.updateTimestamp = Timestamp.from(Instant.now());
    }

    public Asys02() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCaption() {
        return caption;
    }

    public void setCaption(String caption) {
        this.caption = caption;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public String getHyojiStart() {
        return hyojiStart;
    }

    public void setHyojiStart(String hyojiStart) {
        this.hyojiStart = hyojiStart;
    }

    public String getHyojiEnd() {
        return hyojiEnd;
    }

    public void setHyojiEnd(String hyojiEnd) {
        this.hyojiEnd = hyojiEnd;
    }

    public String getYukoFlg() {
        return yukoFlg;
    }

    public void setYukoFlg(String yukoFlg) {
        this.yukoFlg = yukoFlg;
    }

    public Timestamp getUpdateTimestamp() {
        return updateTimestamp;
    }

    public void setUpdateTimestamp(Timestamp updateTimestamp) {
        this.updateTimestamp = updateTimestamp;
    }
}
