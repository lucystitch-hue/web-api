package jp.go.test.testapi.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;

@Entity
@Table(name = "C05", schema="TEST")
public class C05 {
    @Id
    @Column(name = "C05JYOCOD", columnDefinition = "CHAR(2)", nullable = false)
    private String c05JyoCod;

    @Column(name = "C05JYONME", length = 100)
    private String c05JyoNme;

    @Column(name = "C05JYONM1", columnDefinition = "CHAR(2)")
    private String c05JyoNm1;

    @Column(name = "C05JYONM2", columnDefinition = "CHAR(3)")
    private String c05JyoNm2;

    @Column(name = "C05JYONM3", columnDefinition = "CHAR(6)")
    private String c05JyoNm3;

    @Column(name = "C05JYOENM", length = 100)
    private String c05JyoEnm;

    @Column(name = "C05JYOEN3", columnDefinition = "CHAR(3)")
    private String c05JyoEn3;

    @Column(name = "C05SHISETSUKBN", columnDefinition = "CHAR(1)")
    private String c05ShisetsuKbn;

    @Column(name = "C05JYOCOD_N", columnDefinition = "CHAR(2)")
    private String c05JyoCodN;

    @Column(name = "C05UPD_USER", columnDefinition = "CHAR(10)")
    private String c05UpdUser;

    @Column(name = "C05UPD_DATE")
    private Date c05UpdDate;

    public C05() {
    }

    public C05(String c05JyoCod, String c05JyoNme, String c05JyoNm1, String c05JyoNm2, String c05JyoNm3, String c05JyoEnm, String c05JyoEn3, String c05ShisetsuKbn, String c05JyoCodN, String c05UpdUser, Date c05UpdDate) {
        this.c05JyoCod = c05JyoCod;
        this.c05JyoNme = c05JyoNme;
        this.c05JyoNm1 = c05JyoNm1;
        this.c05JyoNm2 = c05JyoNm2;
        this.c05JyoNm3 = c05JyoNm3;
        this.c05JyoEnm = c05JyoEnm;
        this.c05JyoEn3 = c05JyoEn3;
        this.c05ShisetsuKbn = c05ShisetsuKbn;
        this.c05JyoCodN = c05JyoCodN;
        this.c05UpdUser = c05UpdUser;
        this.c05UpdDate = c05UpdDate;
    }

    public String getC05JyoCod() {
        return c05JyoCod;
    }

    public void setC05JyoCod(String c05JyoCod) {
        this.c05JyoCod = c05JyoCod;
    }

    public String getC05JyoNme() {
        return c05JyoNme;
    }

    public void setC05JyoNme(String c05JyoNme) {
        this.c05JyoNme = c05JyoNme;
    }

    public String getC05JyoNm1() {
        return c05JyoNm1;
    }

    public void setC05JyoNm1(String c05JyoNm1) {
        this.c05JyoNm1 = c05JyoNm1;
    }

    public String getC05JyoNm2() {
        return c05JyoNm2;
    }

    public void setC05JyoNm2(String c05JyoNm2) {
        this.c05JyoNm2 = c05JyoNm2;
    }

    public String getC05JyoNm3() {
        return c05JyoNm3;
    }

    public void setC05JyoNm3(String c05JyoNm3) {
        this.c05JyoNm3 = c05JyoNm3;
    }

    public String getC05JyoEnm() {
        return c05JyoEnm;
    }

    public void setC05JyoEnm(String c05JyoEnm) {
        this.c05JyoEnm = c05JyoEnm;
    }

    public String getC05JyoEn3() {
        return c05JyoEn3;
    }

    public void setC05JyoEn3(String c05JyoEn3) {
        this.c05JyoEn3 = c05JyoEn3;
    }

    public String getC05ShisetsuKbn() {
        return c05ShisetsuKbn;
    }

    public void setC05ShisetsuKbn(String c05ShisetsuKbn) {
        this.c05ShisetsuKbn = c05ShisetsuKbn;
    }

    public String getC05JyoCodN() {
        return c05JyoCodN;
    }

    public void setC05JyoCodN(String c05JyoCodN) {
        this.c05JyoCodN = c05JyoCodN;
    }

    public String getC05UpdUser() {
        return c05UpdUser;
    }

    public void setC05UpdUser(String c05UpdUser) {
        this.c05UpdUser = c05UpdUser;
    }

    public Date getC05UpdDate() {
        return c05UpdDate;
    }

    public void setC05UpdDate(Date c05UpdDate) {
        this.c05UpdDate = c05UpdDate;
    }
}