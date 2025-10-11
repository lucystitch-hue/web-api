package jp.go.test.testapi.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.sql.Timestamp;

@Entity
@Table(name = "A02", schema = "TEST3")
public class A02 {
    @Id
    @Column(name = "USERID", columnDefinition = "CHAR(40)", nullable = false)
    private String userId;

    @Column(name = "NUM", columnDefinition = "CHAR(10)", nullable = false)
    private String num;

    @Column(name = "SYUBETSU", columnDefinition = "CHAR(1)")
    private String syubetsu;

    @Column(name = "JOCODE", columnDefinition = "CHAR(4)", nullable = false)
    private String joCode;

    @Column(name = "KAISAIKBN", columnDefinition = "CHAR(1)")
    private String kaisaiKbn;

    @Column(name = "NEN", columnDefinition = "CHAR(2)", nullable = false)
    private String nen;

    @Column(name = "KAI", columnDefinition = "CHAR(2)", nullable = false)
    private String kai;

    @Column(name = "HI", columnDefinition = "CHAR(2)", nullable = false)
    private String hi;

    @Column(name = "RACENUM", columnDefinition = "CHAR(2)")
    private String raceNum;

    @Column(name = "CHECKCODE", columnDefinition = "CHAR(1)")
    private String checkCode;

    @Column(name = "KENDETAIL", columnDefinition = "CHAR(148)")
    private String kenDetail;

    @Column(name = "CPUNUM", columnDefinition = "CHAR(13)", nullable = false)
    private String cpuNum;
    
    @Column(name = "KENSYUCODE", columnDefinition = "CHAR(1)")
    private String kensyuCode;

    @Column(name = "HAKKENNUM", columnDefinition = "CHAR(7)")
    private String hakkenNum;

    @Column(name = "SC", columnDefinition = "CHAR(6)")
    private String sc;

    @Column(name = "KAISAIYMD", columnDefinition = "CHAR(8)")
    private String kaisaiYmd;

    @Column(name = "RACENAME", length = 30)
    private String raceName;

    @Column(name = "KAISU", columnDefinition = "CHAR(3)")
    private String kaisu;

    @Column(name = "GRD", columnDefinition = "CHAR(1)")
    private String grd;

    @Column(name = "GRDNAME", length = 8)
    private String grdName;

    @Column(name = "SIKIBETSU1", columnDefinition = "CHAR(1)")
    private String sikibetsu1;

    @Column(name = "UMANUM1", columnDefinition = "CHAR(2)")
    private String umaNum1;

    @Column(name = "UMANAME1", columnDefinition = "CHAR(18)")
    private String umaName1;

    @Column(name = "SIKIBETSU2", columnDefinition = "CHAR(1)")
    private String sikibetsu2;

    @Column(name = "UMANUM2", columnDefinition = "CHAR(2)")
    private String umaNum2;

    @Column(name = "UMANAME2", columnDefinition = "CHAR(18)")
    private String umaName2;

    @Column(name = "SIKIBETSU3", columnDefinition = "CHAR(1)")
    private String sikibetsu3;

    @Column(name = "UMANUM3", columnDefinition = "CHAR(2)")
    private String umaNum3;

    @Column(name = "UMANAME3", columnDefinition = "CHAR(18)")
    private String umaName3;

    @Column(name = "SIKIBETSU4", columnDefinition = "CHAR(1)")
    private String sikibetsu4;

    @Column(name = "UMANUM4", columnDefinition = "CHAR(2)")
    private String umaNum4;

    @Column(name = "UMANAME4", columnDefinition = "CHAR(18)")
    private String umaName4;

    @Column(name = "SIKIBETSU5", columnDefinition = "CHAR(1)")
    private String sikibetsu5;

    @Column(name = "UMANUM5", columnDefinition = "CHAR(2)")
    private String umaNum5;

    @Column(name = "UMANAME5", columnDefinition = "CHAR(18)")
    private String umaName5;

    @Column(name = "SIKIBETSU6", columnDefinition = "CHAR(1)")
    private String sikibetsu6;

    @Column(name = "UMANUM6", columnDefinition = "CHAR(2)")
    private String umaNum6;

    @Column(name = "UMANAME6", columnDefinition = "CHAR(18)")
    private String umaName6;

    @Column(name = "SIKIBETSU7", columnDefinition = "CHAR(1)")
    private String sikibetsu7;

    @Column(name = "UMANUM7", columnDefinition = "CHAR(2)")
    private String umaNum7;

    @Column(name = "UMANAME7", columnDefinition = "CHAR(18)")
    private String umaName7;

    @Column(name = "SIKIBETSU8", columnDefinition = "CHAR(1)")
    private String sikibetsu8;

    @Column(name = "UMANUM8", columnDefinition = "CHAR(2)")
    private String umaNum8;

    @Column(name = "UMANAME8", columnDefinition = "CHAR(18)")
    private String umaName8;

    @Column(name = "SIKIBETSU9", columnDefinition = "CHAR(1)")
    private String sikibetsu9;

    @Column(name = "UMANUM9", columnDefinition = "CHAR(2)")
    private String umaNum9;

    @Column(name = "UMANAME9", columnDefinition = "CHAR(18)")
    private String umaName9;

    @Column(name = "SIKIBETSU10", columnDefinition = "CHAR(1)")
    private String sikibetsu10;

    @Column(name = "UMANUM10", columnDefinition = "CHAR(2)")
    private String umaNum10;

    @Column(name = "UMANAME10", columnDefinition = "CHAR(18)")
    private String umaName10;

    @Column(name = "FRAMENO", columnDefinition = "CHAR(2)")
    private String frameNo;
    
    @Column(name = "FRAMETEXT", columnDefinition = "CHAR(60)")
    private String frameText;
    
    @Column(name = "HITFLG", columnDefinition = "CHAR(1)")
    private String hitFlg;

    @Column(name = "DELFLG", columnDefinition = "CHAR(1)")
    private String delFlg;

    @Column(name = "MKYMDHHMM", columnDefinition = "CHAR(12)")
    private String mkYmdHhMm;

    @Column(name = "DELYMD", columnDefinition = "CHAR(8)")
    private String delYmd;

    @Column(name = "UPDTIMESTAMP")
    private Timestamp updTimestamp;

    public A02() {
    }

    public A02(String userId, String num, String syubetsu, String joCode, String kaisaiKbn, String nen, String kai, String hi, String raceNum, String kensyuCode, String hakkenNum, String sc, String cpuNum, String checkCode, String kenDetail, String kaisaiYmd, String raceName, String kaisu, String grd, String grdName, String sikibetsu1, String umaNum1, String umaName1, String sikibetsu2, String umaNum2, String umaName2, String sikibetsu3, String umaNum3, String umaName3, String sikibetsu4, String umaNum4, String umaName4, String sikibetsu5, String umaNum5, String umaName5, String sikibetsu6, String umaNum6, String umaName6, 
    		String sikibetsu7, String umaNum7, String umaName7, String sikibetsu8, String umaNum8, String umaName8, String sikibetsu9, String umaNum9, String umaName9, String sikibetsu10, String umaNum10, String umaName10, String frameNo, String FrameText, String hitFlg, String delFlg, String mkYmdHhMm, String delYmd, Timestamp updTimestamp) {
        this.userId = userId;
        this.num = num;
        this.syubetsu = syubetsu;
        this.joCode = joCode;
        this.kaisaiKbn = kaisaiKbn;
        this.nen = nen;
        this.kai = kai;
        this.hi = hi;
        this.raceNum = raceNum;
        this.kensyuCode = kensyuCode;
        this.hakkenNum = hakkenNum;
        this.sc = sc;
        this.cpuNum = cpuNum;
        this.checkCode = checkCode;
        this.kenDetail = kenDetail;
        this.kaisaiYmd = kaisaiYmd;
        this.raceName = raceName;
        this.kaisu = kaisu;
        this.grd = grd;
        this.grdName = grdName;
        this.sikibetsu1 = sikibetsu1;
        this.umaNum1 = umaNum1;
        this.umaName1 = umaName1;
        this.sikibetsu2 = sikibetsu2;
        this.umaNum2 = umaNum2;
        this.umaName2 = umaName2;
        this.sikibetsu3 = sikibetsu3;
        this.umaNum3 = umaNum3;
        this.umaName3 = umaName3;
        this.sikibetsu4 = sikibetsu4;
        this.umaNum4 = umaNum4;
        this.umaName4 = umaName4;
        this.sikibetsu5 = sikibetsu5;
        this.umaNum5 = umaNum5;
        this.umaName5 = umaName5;
        this.sikibetsu6 = sikibetsu6;
        this.umaNum6 = umaNum6;
        this.umaName6 = umaName6;
        this.sikibetsu7 = sikibetsu7;
        this.umaNum7 = umaNum7;
        this.umaName7 = umaName7;
        this.sikibetsu8 = sikibetsu8;
        this.umaNum8 = umaNum8;
        this.umaName8 = umaName8;
        this.sikibetsu9 = sikibetsu9;
        this.umaNum9 = umaNum9;
        this.umaName9 = umaName9;
        this.sikibetsu10 = sikibetsu10;
        this.umaNum10 = umaNum10;
        this.umaName10 = umaName10;
        this.hitFlg = hitFlg;
        this.delFlg = delFlg;
        this.mkYmdHhMm = mkYmdHhMm;
        this.delYmd = delYmd;
        this.updTimestamp = updTimestamp;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getNum() {
        return num;
    }

    public void setNum(String num) {
        this.num = num;
    }

    public String getSyubetsu() {
        return syubetsu;
    }

    public void setSyubetsu(String syubetsu) {
        this.syubetsu = syubetsu;
    }

    public String getJoCode() {
        return joCode;
    }

    public void setJoCode(String joCode) {
        this.joCode = joCode;
    }

    public String getKaisaiKbn() {
        return kaisaiKbn;
    }

    public void setKaisaiKbn(String kaisaiKbn) {
        this.kaisaiKbn = kaisaiKbn;
    }

    public String getNen() {
        return nen;
    }

    public void setNen(String nen) {
        this.nen = nen;
    }

    public String getKai() {
        return kai;
    }

    public void setKai(String kai) {
        this.kai = kai;
    }

    public String getHi() {
        return hi;
    }

    public void setHi(String hi) {
        this.hi = hi;
    }

    public String getRaceNum() {
        return raceNum;
    }

    public void setRaceNum(String raceNum) {
        this.raceNum = raceNum;
    }

    public String getKensyuCode() {
        return kensyuCode;
    }

    public void setKensyuCode(String kensyuCode) {
        this.kensyuCode = kensyuCode;
    }

    public String getHakkenNum() {
        return hakkenNum;
    }

    public void setHakkenNum(String hakkenNum) {
        this.hakkenNum = hakkenNum;
    }

    public String getSc() {
        return sc;
    }

    public void setSc(String sc) {
        this.sc = sc;
    }

    public String getCpuNum() {
        return cpuNum;
    }

    public void setCpuNum(String cpuNum) {
        this.cpuNum = cpuNum;
    }

    public String getCheckCode() {
        return checkCode;
    }

    public void setCheckCode(String checkCode) {
        this.checkCode = checkCode;
    }

    public String getKenDetail() {
        return kenDetail;
    }

    public void setKenDetail(String kenDetail) {
        this.kenDetail = kenDetail;
    }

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

    public String getKaisu() {
        return kaisu;
    }

    public void setKaisu(String kaisu) {
        this.kaisu = kaisu;
    }

    public String getGrd() {
        return grd;
    }

    public void setGrd(String grd) {
        this.grd = grd;
    }

    public String getGrdName() {
        return grdName;
    }

    public void setGrdName(String grdName) {
        this.grdName = grdName;
    }

    public String getSikibetsu1() {
        return sikibetsu1;
    }

    public void setSikibetsu1(String sikibetsu1) {
        this.sikibetsu1 = sikibetsu1;
    }

    public String getUmaNum1() {
        return umaNum1;
    }

    public void setUmaNum1(String umaNum1) {
        this.umaNum1 = umaNum1;
    }

    public String getUmaName1() {
        return umaName1;
    }

    public void setUmaName1(String umaName1) {
        this.umaName1 = umaName1;
    }

    public String getSikibetsu2() {
        return sikibetsu2;
    }

    public void setSikibetsu2(String sikibetsu2) {
        this.sikibetsu2 = sikibetsu2;
    }

    public String getUmaNum2() {
        return umaNum2;
    }

    public void setUmaNum2(String umaNum2) {
        this.umaNum2 = umaNum2;
    }

    public String getUmaName2() {
        return umaName2;
    }

    public void setUmaName2(String umaName2) {
        this.umaName2 = umaName2;
    }

    public String getSikibetsu3() {
        return sikibetsu3;
    }

    public void setSikibetsu3(String sikibetsu3) {
        this.sikibetsu3 = sikibetsu3;
    }

    public String getUmaNum3() {
        return umaNum3;
    }

    public void setUmaNum3(String umaNum3) {
        this.umaNum3 = umaNum3;
    }

    public String getUmaName3() {
        return umaName3;
    }

    public void setUmaName3(String umaName3) {
        this.umaName3 = umaName3;
    }

    public String getSikibetsu4() {
        return sikibetsu4;
    }

    public void setSikibetsu4(String sikibetsu4) {
        this.sikibetsu4 = sikibetsu4;
    }

    public String getUmaNum4() {
        return umaNum4;
    }

    public void setUmaNum4(String umaNum4) {
        this.umaNum4 = umaNum4;
    }

    public String getUmaName4() {
        return umaName4;
    }

    public void setUmaName4(String umaName4) {
        this.umaName4 = umaName4;
    }

    public String getSikibetsu5() {
        return sikibetsu5;
    }

    public void setSikibetsu5(String sikibetsu5) {
        this.sikibetsu5 = sikibetsu5;
    }

    public String getUmaNum5() {
        return umaNum5;
    }

    public void setUmaNum5(String umaNum5) {
        this.umaNum5 = umaNum5;
    }

    public String getUmaName5() {
        return umaName5;
    }

    public void setUmaName5(String umaName5) {
        this.umaName5 = umaName5;
    }

    public String getSikibetsu6() {
        return sikibetsu6;
    }

    public void setSikibetsu6(String sikibetsu6) {
        this.sikibetsu6 = sikibetsu6;
    }

    public String getUmaNum6() {
        return umaNum6;
    }

    public void setUmaNum6(String umaNum6) {
        this.umaNum6 = umaNum6;
    }

    public String getUmaName6() {
        return umaName6;
    }

    public void setUmaName6(String umaName6) {
        this.umaName6 = umaName6;
    }

    public String getSikibetsu7() {
        return sikibetsu7;
    }

    public void setSikibetsu7(String sikibetsu7) {
        this.sikibetsu7 = sikibetsu7;
    }

    public String getUmaNum7() {
        return umaNum7;
    }

    public void setUmaNum7(String umaNum7) {
        this.umaNum7 = umaNum7;
    }

    public String getUmaName7() {
        return umaName7;
    }

    public void setUmaName7(String umaName7) {
        this.umaName7 = umaName7;
    }

    public String getSikibetsu8() {
        return sikibetsu8;
    }

    public void setSikibetsu8(String sikibetsu8) {
        this.sikibetsu8 = sikibetsu8;
    }

    public String getUmaNum8() {
        return umaNum8;
    }

    public void setUmaNum8(String umaNum8) {
        this.umaNum8 = umaNum8;
    }

    public String getUmaName8() {
        return umaName8;
    }

    public void setUmaName8(String umaName8) {
        this.umaName8 = umaName8;
    }

    public String getSikibetsu9() {
        return sikibetsu9;
    }

    public void setSikibetsu9(String sikibetsu9) {
        this.sikibetsu9 = sikibetsu9;
    }

    public String getUmaNum9() {
        return umaNum9;
    }

    public void setUmaNum9(String umaNum9) {
        this.umaNum9 = umaNum9;
    }

    public String getUmaName9() {
        return umaName9;
    }

    public void setUmaName9(String umaName9) {
        this.umaName9 = umaName9;
    }

    public String getSikibetsu10() {
        return sikibetsu10;
    }

    public void setSikibetsu10(String sikibetsu10) {
        this.sikibetsu10 = sikibetsu10;
    }

    public String getUmaNum10() {
        return umaNum10;
    }

    public void setUmaNum10(String umaNum10) {
        this.umaNum10 = umaNum10;
    }

    public String getUmaName10() {
        return umaName10;
    }

    public void setUmaName10(String umaName10) {
        this.umaName10 = umaName10;
    }

    public String getFrameNo() {
        return frameNo;
    }

    public void setFrameNo(String frameNo) {
        this.frameNo = frameNo;
    }

    public String getFrameText() {
        return frameText;
    }

    public void setFrameText(String frameText) {
        this.frameText = frameText;
    }

    public String getHitFlg() {
        return hitFlg;
    }

    public void setHitFlg(String hitFlg) {
        this.hitFlg = hitFlg;
    }

    public String getDelFlg() {
        return delFlg;
    }

    public void setDelFlg(String delFlg) {
        this.delFlg = delFlg;
    }

    public String getMkYmdHhMm() {
        return mkYmdHhMm;
    }

    public void setMkYmdHhMm(String mkYmdHhMm) {
        this.mkYmdHhMm = mkYmdHhMm;
    }

    public String getDelYmd() {
        return delYmd;
    }

    public void setDelYmd(String delYmd) {
        this.delYmd = delYmd;
    }

    public Timestamp getUpdTimestamp() {
        return updTimestamp;
    }

    public void setUpdTimestamp(Timestamp updTimestamp) {
        this.updTimestamp = updTimestamp;
    }
}
