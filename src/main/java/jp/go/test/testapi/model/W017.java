package jp.go.test.testapi.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "W017", schema="TEST")
public class W017 {
	
	@Id
    @Column(name = "GPP", columnDefinition = "CHAR(8)", nullable = false)
    private String gpp;

    @Column(name = "SIMETIME", columnDefinition = "CHAR(4)")
    private String simetime;

    @Column(name = "POOLKBN", columnDefinition = "CHAR(1)")
    private String poolkbn;

    @Column(name = "JYOCOD1", columnDefinition = "CHAR(2)")
    private String jyocod1;

    @Column(name = "NEN1", columnDefinition = "CHAR(4)")
    private String nen1;

    @Column(name = "KAI1", columnDefinition = "CHAR(2)")
    private String kai1;

    @Column(name = "DAY1", columnDefinition = "CHAR(2)")
    private String day1;

    @Column(name = "RCENUM1", columnDefinition = "CHAR(2)")
    private String rcenum1;

    @Column(name = "HYOJI_JUN1", columnDefinition = "CHAR(1)")
    private String hyojiJun1;

    @Column(name = "YUKOHYS1_1", columnDefinition = "CHAR(11)")
    private String yukoHys1_1;

    @Column(name = "YUKOHYS2_1", columnDefinition = "CHAR(11)")
    private String yukoHys2_1;

    @Column(name = "JYOCOD2", columnDefinition = "CHAR(2)")
    private String jyocod2;

    @Column(name = "NEN2", columnDefinition = "CHAR(4)")
    private String nen2;

    @Column(name = "KAI2", columnDefinition = "CHAR(2)")
    private String kai2;

    @Column(name = "DAY2", columnDefinition = "CHAR(2)")
    private String day2;

    @Column(name = "RCENUM2", columnDefinition = "CHAR(2)")
    private String rcenum2;

    @Column(name = "HYOJI_JUN2", columnDefinition = "CHAR(1)")
    private String hyojiJun2;

    @Column(name = "YUKOHYS1_2", columnDefinition = "CHAR(11)")
    private String yukoHys1_2;

    @Column(name = "YUKOHYS2_2", columnDefinition = "CHAR(11)")
    private String yukoHys2_2;

    @Column(name = "JYOCOD3", columnDefinition = "CHAR(2)")
    private String jyocod3;

    @Column(name = "NEN3", columnDefinition = "CHAR(4)")
    private String nen3;

    @Column(name = "KAI3", columnDefinition = "CHAR(2)")
    private String kai3;

    @Column(name = "DAY3", columnDefinition = "CHAR(2)")
    private String day3;

    @Column(name = "RCENUM3", columnDefinition = "CHAR(2)")
    private String rcenum3;

    @Column(name = "HYOJI_JUN3", columnDefinition = "CHAR(1)")
    private String hyojiJun3;

    @Column(name = "YUKOHYS1_3", columnDefinition = "CHAR(11)")
    private String yukoHys1_3;

    @Column(name = "YUKOHYS2_3", columnDefinition = "CHAR(11)")
    private String yukoHys2_3;

    @Column(name = "JYOCOD4", columnDefinition = "CHAR(2)")
    private String jyocod4;

    @Column(name = "NEN4", columnDefinition = "CHAR(4)")
    private String nen4;

    @Column(name = "KAI4", columnDefinition = "CHAR(2)")
    private String kai4;

    @Column(name = "DAY4", columnDefinition = "CHAR(2)")
    private String day4;

    @Column(name = "RCENUM4", columnDefinition = "CHAR(2)")
    private String rcenum4;

    @Column(name = "HYOJI_JUN4", columnDefinition = "CHAR(1)")
    private String hyojiJun4;

    @Column(name = "YUKOHYS1_4", columnDefinition = "CHAR(11)")
    private String yukoHys1_4;

    @Column(name = "YUKOHYS2_4", columnDefinition = "CHAR(11)")
    private String yukoHys2_4;

    @Column(name = "JYOCOD5", columnDefinition = "CHAR(2)")
    private String jyocod5;

    @Column(name = "NEN5", columnDefinition = "CHAR(4)")
    private String nen5;

    @Column(name = "KAI5", columnDefinition = "CHAR(2)")
    private String kai5;

    @Column(name = "DAY5", columnDefinition = "CHAR(2)")
    private String day5;

    @Column(name = "RCENUM5", columnDefinition = "CHAR(2)")
    private String rcenum5;

    @Column(name = "HYOJI_JUN5", columnDefinition = "CHAR(1)")
    private String hyojiJun5;

    @Column(name = "YUKOHYS1_5", columnDefinition = "CHAR(11)")
    private String yukoHys1_5;

    @Column(name = "YUKOHYS2_5", columnDefinition = "CHAR(11)")
    private String yukoHys2_5;

    @Column(name = "HYS1", columnDefinition = "CHAR(11)")
    private String hys1;

    @Column(name = "HYS2", columnDefinition = "CHAR(11)")
    private String hys2;

    @Column(name = "HENKIN1", columnDefinition = "CHAR(13)")
    private String henkin1;

    @Column(name = "HENKIN2", columnDefinition = "CHAR(13)")
    private String henkin2;

    @Column(name = "BAKUBN1R", columnDefinition = "CHAR(18)")
    private String bakubn1r;

    @Column(name = "BAKUBN2R", columnDefinition = "CHAR(18)")
    private String bakubn2r;

    @Column(name = "BAKUBN3R", columnDefinition = "CHAR(18)")
    private String bakubn3r;

    @Column(name = "BAKUBN4R", columnDefinition = "CHAR(18)")
    private String bakubn4r;

    @Column(name = "BAKUBN5R", columnDefinition = "CHAR(18)")
    private String bakubn5r;

    @Column(name = "CAOKIN1", columnDefinition = "CHAR(15)")
    private String caokin1;

    @Column(name = "CAOKIN2", columnDefinition = "CHAR(15)")
    private String caokin2;

    @Column(name = "YUKOYMD", columnDefinition = "CHAR(8)")
    private String yukoymd;

    @Column(name = "YOKOFLG", columnDefinition = "CHAR(1)")
    private String yokoflg;

    @Column(name = "KAKUTEIFLG", columnDefinition = "CHAR(1)")
    private String kakuteiflg;

    @Column(name = "HIDDENFLG", columnDefinition = "CHAR(1)")
    private String hiddenflg;

    @Column(name = "ZHKFLG", columnDefinition = "CHAR(1)")
    private String zhkflg;

    @Column(name = "WP5UEX", columnDefinition = "CHAR(1)")
    private String wp5uex;

    @Column(name = "WP5UHT", columnDefinition = "CHAR(1)")
    private String wp5uht;

    
	public String getGpp() {
		return gpp;
	}

	public void setGpp(String gpp) {
		this.gpp = gpp;
	}

	public String getSimetime() {
		return simetime;
	}

	public void setSimetime(String simetime) {
		this.simetime = simetime;
	}

	public String getPoolkbn() {
		return poolkbn;
	}

	public void setPoolkbn(String poolkbn) {
		this.poolkbn = poolkbn;
	}

	public String getJyocod1() {
		return jyocod1;
	}

	public void setJyocod1(String jyocod1) {
		this.jyocod1 = jyocod1;
	}

	public String getNen1() {
		return nen1;
	}

	public void setNen1(String nen1) {
		this.nen1 = nen1;
	}

	public String getKai1() {
		return kai1;
	}

	public void setKai1(String kai1) {
		this.kai1 = kai1;
	}

	public String getDay1() {
		return day1;
	}

	public void setDay1(String day1) {
		this.day1 = day1;
	}

	public String getRcenum1() {
		return rcenum1;
	}

	public void setRcenum1(String rcenum1) {
		this.rcenum1 = rcenum1;
	}

	public String getHyojiJun1() {
		return hyojiJun1;
	}

	public void setHyojiJun1(String hyojiJun1) {
		this.hyojiJun1 = hyojiJun1;
	}

	public String getYukoHys1_1() {
		return yukoHys1_1;
	}

	public void setYukoHys1_1(String yukoHys1_1) {
		this.yukoHys1_1 = yukoHys1_1;
	}

	public String getYukoHys2_1() {
		return yukoHys2_1;
	}

	public void setYukoHys2_1(String yukoHys2_1) {
		this.yukoHys2_1 = yukoHys2_1;
	}

	public String getJyocod2() {
		return jyocod2;
	}

	public void setJyocod2(String jyocod2) {
		this.jyocod2 = jyocod2;
	}

	public String getNen2() {
		return nen2;
	}

	public void setNen2(String nen2) {
		this.nen2 = nen2;
	}

	public String getKai2() {
		return kai2;
	}

	public void setKai2(String kai2) {
		this.kai2 = kai2;
	}

	public String getDay2() {
		return day2;
	}

	public void setDay2(String day2) {
		this.day2 = day2;
	}

	public String getRcenum2() {
		return rcenum2;
	}

	public void setRcenum2(String rcenum2) {
		this.rcenum2 = rcenum2;
	}

	public String getHyojiJun2() {
		return hyojiJun2;
	}

	public void setHyojiJun2(String hyojiJun2) {
		this.hyojiJun2 = hyojiJun2;
	}

	public String getYukoHys1_2() {
		return yukoHys1_2;
	}

	public void setYukoHys1_2(String yukoHys1_2) {
		this.yukoHys1_2 = yukoHys1_2;
	}

	public String getYukoHys2_2() {
		return yukoHys2_2;
	}

	public void setYukoHys2_2(String yukoHys2_2) {
		this.yukoHys2_2 = yukoHys2_2;
	}

	public String getJyocod3() {
		return jyocod3;
	}

	public void setJyocod3(String jyocod3) {
		this.jyocod3 = jyocod3;
	}

	public String getNen3() {
		return nen3;
	}

	public void setNen3(String nen3) {
		this.nen3 = nen3;
	}

	public String getKai3() {
		return kai3;
	}

	public void setKai3(String kai3) {
		this.kai3 = kai3;
	}

	public String getDay3() {
		return day3;
	}

	public void setDay3(String day3) {
		this.day3 = day3;
	}

	public String getRcenum3() {
		return rcenum3;
	}

	public void setRcenum3(String rcenum3) {
		this.rcenum3 = rcenum3;
	}

	public String getHyojiJun3() {
		return hyojiJun3;
	}

	public void setHyojiJun3(String hyojiJun3) {
		this.hyojiJun3 = hyojiJun3;
	}

	public String getYukoHys1_3() {
		return yukoHys1_3;
	}

	public void setYukoHys1_3(String yukoHys1_3) {
		this.yukoHys1_3 = yukoHys1_3;
	}

	public String getYukoHys2_3() {
		return yukoHys2_3;
	}

	public void setYukoHys2_3(String yukoHys2_3) {
		this.yukoHys2_3 = yukoHys2_3;
	}

	public String getJyocod4() {
		return jyocod4;
	}

	public void setJyocod4(String jyocod4) {
		this.jyocod4 = jyocod4;
	}

	public String getNen4() {
		return nen4;
	}

	public void setNen4(String nen4) {
		this.nen4 = nen4;
	}

	public String getKai4() {
		return kai4;
	}

	public void setKai4(String kai4) {
		this.kai4 = kai4;
	}

	public String getDay4() {
		return day4;
	}

	public void setDay4(String day4) {
		this.day4 = day4;
	}

	public String getRcenum4() {
		return rcenum4;
	}

	public void setRcenum4(String rcenum4) {
		this.rcenum4 = rcenum4;
	}

	public String getHyojiJun4() {
		return hyojiJun4;
	}

	public void setHyojiJun4(String hyojiJun4) {
		this.hyojiJun4 = hyojiJun4;
	}

	public String getYukoHys1_4() {
		return yukoHys1_4;
	}

	public void setYukoHys1_4(String yukoHys1_4) {
		this.yukoHys1_4 = yukoHys1_4;
	}

	public String getYukoHys2_4() {
		return yukoHys2_4;
	}

	public void setYukoHys2_4(String yukoHys2_4) {
		this.yukoHys2_4 = yukoHys2_4;
	}

	public String getJyocod5() {
		return jyocod5;
	}

	public void setJyocod5(String jyocod5) {
		this.jyocod5 = jyocod5;
	}

	public String getNen5() {
		return nen5;
	}

	public void setNen5(String nen5) {
		this.nen5 = nen5;
	}

	public String getKai5() {
		return kai5;
	}

	public void setKai5(String kai5) {
		this.kai5 = kai5;
	}

	public String getDay5() {
		return day5;
	}

	public void setDay5(String day5) {
		this.day5 = day5;
	}

	public String getRcenum5() {
		return rcenum5;
	}

	public void setRcenum5(String rcenum5) {
		this.rcenum5 = rcenum5;
	}

	public String getHyojiJun5() {
		return hyojiJun5;
	}

	public void setHyojiJun5(String hyojiJun5) {
		this.hyojiJun5 = hyojiJun5;
	}

	public String getYukoHys1_5() {
		return yukoHys1_5;
	}

	public void setYukoHys1_5(String yukoHys1_5) {
		this.yukoHys1_5 = yukoHys1_5;
	}

	public String getYukoHys2_5() {
		return yukoHys2_5;
	}

	public void setYukoHys2_5(String yukoHys2_5) {
		this.yukoHys2_5 = yukoHys2_5;
	}

	public String getHys1() {
		return hys1;
	}

	public void setHys1(String hys1) {
		this.hys1 = hys1;
	}

	public String getHys2() {
		return hys2;
	}

	public void setHys2(String hys2) {
		this.hys2 = hys2;
	}

	public String getHenkin1() {
		return henkin1;
	}

	public void setHenkin1(String henkin1) {
		this.henkin1 = henkin1;
	}

	public String getHenkin2() {
		return henkin2;
	}

	public void setHenkin2(String henkin2) {
		this.henkin2 = henkin2;
	}

	public String getBakubn1r() {
		return bakubn1r;
	}

	public void setBakubn1r(String bakubn1r) {
		this.bakubn1r = bakubn1r;
	}

	public String getBakubn2r() {
		return bakubn2r;
	}

	public void setBakubn2r(String bakubn2r) {
		this.bakubn2r = bakubn2r;
	}

	public String getBakubn3r() {
		return bakubn3r;
	}

	public void setBakubn3r(String bakubn3r) {
		this.bakubn3r = bakubn3r;
	}

	public String getBakubn4r() {
		return bakubn4r;
	}

	public void setBakubn4r(String bakubn4r) {
		this.bakubn4r = bakubn4r;
	}

	public String getBakubn5r() {
		return bakubn5r;
	}

	public void setBakubn5r(String bakubn5r) {
		this.bakubn5r = bakubn5r;
	}

	public String getCaokin1() {
		return caokin1;
	}

	public void setCaokin1(String caokin1) {
		this.caokin1 = caokin1;
	}

	public String getCaokin2() {
		return caokin2;
	}

	public void setCaokin2(String caokin2) {
		this.caokin2 = caokin2;
	}

	public String getYukoymd() {
		return yukoymd;
	}

	public void setYukoymd(String yukoymd) {
		this.yukoymd = yukoymd;
	}

	public String getYokoflg() {
		return yokoflg;
	}

	public void setYokoflg(String yokoflg) {
		this.yokoflg = yokoflg;
	}

	public String getKakuteiflg() {
		return kakuteiflg;
	}

	public void setKakuteiflg(String kakuteiflg) {
		this.kakuteiflg = kakuteiflg;
	}

	public String getHiddenflg() {
		return hiddenflg;
	}

	public void setHiddenflg(String hiddenflg) {
		this.hiddenflg = hiddenflg;
	}

	public String getZhkflg() {
		return zhkflg;
	}

	public void setZhkflg(String zhkflg) {
		this.zhkflg = zhkflg;
	}

	public String getWp5uex() {
		return wp5uex;
	}

	public void setWp5uex(String wp5uex) {
		this.wp5uex = wp5uex;
	}

	public String getWp5uht() {
		return wp5uht;
	}

	public void setWp5uht(String wp5uht) {
		this.wp5uht = wp5uht;
	}
    
    
}
