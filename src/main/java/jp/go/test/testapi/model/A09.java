package jp.go.test.testapi.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.sql.Timestamp;
import java.time.Instant;

@Entity
@Table(name = "A09", schema="TEST3")
public class A09 {
    @Id
    @Column(name = "KAISAIYMD", columnDefinition = "CHAR(8)")
    private String kaisaiYmd;

    @Column(name = "RACENAME", length = 20)
    private String raceName;

    @Column(name = "GRD", columnDefinition = "CHAR(1)")
    private String grd;

    @Column(name = "STARTDATE", columnDefinition = "CHAR(12)")
    private String startDate;

    @Column(name = "ENDDATE", columnDefinition = "CHAR(12)")
    private String endDate;

    @Column(name = "UPDTIMESTAMP")
    private Timestamp updateTimestamp;

    // Constructors, getters, and setters

    // Default constructor
    public A09() {
    }

    // Parameterized constructor
    public A09(String kaisaiYmd, String raceName, String grd, String startDate, String endDate) {
        this.kaisaiYmd = kaisaiYmd;
        this.raceName = raceName;
        this.grd = grd;
        this.startDate = startDate;
        this.endDate = endDate;
        this.updateTimestamp = Timestamp.from(Instant.now());
    }

    // Getters and setters
    public String getKaisaiYmd() {
        return kaisaiYmd;
    }

    public void setKaisaiYmd(String kaisaiYmd) {
        this.kaisaiYmd = kaisaiYmd;
    }

    public String getRaceName() {
        return raceName;
    }

    public void setRaceName(String raceName) {
        this.raceName = raceName;
    }

    public String getGrd() {
        return grd;
    }

    public void setGrd(String grd) {
        this.grd = grd;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public Timestamp getUpdateTimestamp() {
        return updateTimestamp;
    }

    public void setUpdateTimestamp(Timestamp updateTimestamp) {
        this.updateTimestamp = updateTimestamp;
    }
}