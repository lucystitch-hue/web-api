package jp.go.test.testapi.dto;

import java.util.Date;

public class MemorialDto {
	String userid;
	String num;
	String syubetsu;
	String jocode;
	String kaisaikbn;
	String nen;
	String kai;
	String hi;
	String racenum;
	String kensyucode;
	String hakkennum;
	String sc;
	String cpunum;
	String checkcode;
	String kendetail;
	String kaisaiymd;
	String racename;
	String kaisu;
	String grd;
	String grdname;
	String sikibetsu1 = "0";
	String umanum1 = "00";
	String umaname1 = " ";
	String sikibetsu2 = "0";
	String umanum2 = "00";
	String umaname2 = " ";
	String sikibetsu3 = "0";
	String umanum3 = "00";
	String umaname3 = " ";
	String sikibetsu4 = "0";
	String umanum4 = "00";
	String umaname4 = " ";
	String sikibetsu5 = "0";
	String umanum5 = "00";
	String umaname5 = " ";
	String sikibetsu6 = "0";
	String umanum6 = "00";
	String umaname6 = " ";
	String sikibetsu7 = "0";
	String umanum7 = "00";
	String umaname7 = " ";
	String sikibetsu8 = "0";
	String umanum8 = "00";
	String umaname8 = " ";
	String sikibetsu9 = "0";
	String umanum9 = "00";
	String umaname9 = " ";
	String sikibetsu10 = "0";
	String umanum10 = "00";
	String umaname10 = " ";
	String frameno = " ";
	String frametext = " ";
	String hitflg = " ";
	String delflg = "0";
	String mkymdhhmm;
	String delymd = " ";
	Date updtimestamp;
	String c05jyonm2;
	
	public String getSikibetsu(int no) {
		switch(no) {
		case 0:
			return sikibetsu1;
		case 1:
			return sikibetsu2;
		case 2:
			return sikibetsu3;
		case 3:
			return sikibetsu4;
		case 4:
			return sikibetsu5;
		case 5:
			return sikibetsu6;
		case 6:
			return sikibetsu7;
		case 7:
			return sikibetsu8;
		case 8:
			return sikibetsu9;
		case 9:
			return sikibetsu10;
		default:
			return null;
		}
	}
	public void setSikibetsu(String sikibetsu, int no) {
		switch(no) {
		case 0:
			this.sikibetsu1 = sikibetsu;
			break;
		case 1:
			this.sikibetsu2 = sikibetsu;
			break;
		case 2:
			this.sikibetsu3 = sikibetsu;
			break;
		case 3:
			this.sikibetsu4 = sikibetsu;
			break;
		case 4:
			this.sikibetsu5 = sikibetsu;
			break;
		case 5:
			this.sikibetsu6 = sikibetsu;
			break;
		case 6:
			this.sikibetsu7 = sikibetsu;
			break;
		case 7:
			this.sikibetsu8 = sikibetsu;
			break;
		case 8:
			this.sikibetsu9 = sikibetsu;
			break;
		case 9:
			this.sikibetsu10 = sikibetsu;
			break;
		}
	}
	public String getUmanum(int no) {
		switch(no) {
		case 0:
			return umanum1;
		case 1:
			return umanum2;
		case 2:
			return umanum3;
		case 3:
			return umanum4;
		case 4:
			return umanum5;
		case 5:
			return umanum6;
		case 6:
			return umanum7;
		case 7:
			return umanum8;
		case 8:
			return umanum9;
		case 9:
			return umanum10;
		default:
			return null;
		}
	}
	public void setUmanum(String umanum, int no) {
		switch(no) {
		case 0:
			this.umanum1 = umanum;
			break;
		case 1:
			this.umanum2 = umanum;
			break;
		case 2:
			this.umanum3 = umanum;
			break;
		case 3:
			this.umanum4 = umanum;
			break;
		case 4:
			this.umanum5 = umanum;
			break;
		case 5:
			this.umanum6 = umanum;
			break;
		case 6:
			this.umanum7 = umanum;
			break;
		case 7:
			this.umanum8 = umanum;
			break;
		case 8:
			this.umanum9 = umanum;
			break;
		case 9:
			this.umanum10 = umanum;
			break;
		}
	}
	public String getUmaname(int no) {
		switch(no) {
		case 0:
			return umaname1;
		case 1:
			return umaname2;
		case 2:
			return umaname3;
		case 3:
			return umaname4;
		case 4:
			return umaname5;
		case 5:
			return umaname6;
		case 6:
			return umaname7;
		case 7:
			return umaname8;
		case 8:
			return umaname9;
		case 9:
			return umaname10;
		default:
			return null;
		}
	}
	public void setUmaname(String umaname, int no) {
		switch(no) {
		case 0:
			this.umaname1 = umaname;
			break;
		case 1:
			this.umaname2 = umaname;
			break;
		case 2:
			this.umaname3 = umaname;
			break;
		case 3:
			this.umaname4 = umaname;
			break;
		case 4:
			this.umaname5 = umaname;
			break;
		case 5:
			this.umaname6 = umaname;
			break;
		case 6:
			this.umaname7 = umaname;
			break;
		case 7:
			this.umaname8 = umaname;
			break;
		case 8:
			this.umaname9 = umaname;
			break;
		case 9:
			this.umaname10 = umaname;
			break;
		}
	}

	
	public String getUserid() {
		return userid;
	}
	public void setUserid(String userid) {
		this.userid = userid;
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
	public String getJocode() {
		return jocode;
	}
	public void setJocode(String jocode) {
		this.jocode = jocode;
	}
	public String getKaisaikbn() {
		return kaisaikbn;
	}
	public void setKaisaikbn(String kaisaikbn) {
		this.kaisaikbn = kaisaikbn;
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
	public String getRacenum() {
		return racenum;
	}
	public void setRacenum(String racenum) {
		this.racenum = racenum;
	}
	public String getKensyucode() {
		return kensyucode;
	}
	public void setKensyucode(String kensyucode) {
		this.kensyucode = kensyucode;
	}
	public String getHakkennum() {
		return hakkennum;
	}
	public void setHakkennum(String hakkennum) {
		this.hakkennum = hakkennum;
	}
	public String getSc() {
		return sc;
	}
	public void setSc(String sc) {
		this.sc = sc;
	}
	public String getCpunum() {
		return cpunum;
	}
	public void setCpunum(String cpunum) {
		this.cpunum = cpunum;
	}
	public String getCheckcode() {
		return checkcode;
	}
	public void setCheckcode(String checkcode) {
		this.checkcode = checkcode;
	}
	public String getKendetail() {
		return kendetail;
	}
	public void setKendetail(String kendetail) {
		this.kendetail = kendetail;
	}
	public String getKaisaiymd() {
		return kaisaiymd;
	}
	public void setKaisaiymd(String kaisaiymd) {
		this.kaisaiymd = kaisaiymd;
	}
	public String getRacename() {
		return racename;
	}
	public void setRacename(String racename) {
		this.racename = racename;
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
	public String getGrdname() {
		return grdname;
	}
	public void setGrdname(String grdname) {
		this.grdname = grdname;
	}
	public String getSikibetsu1() {
		return sikibetsu1;
	}
	public void setSikibetsu1(String sikibetsu1) {
		this.sikibetsu1 = sikibetsu1;
	}
	public String getUmanum1() {
		return umanum1;
	}
	public void setUmanum1(String umanum1) {
		this.umanum1 = umanum1;
	}
	public String getUmaname1() {
		return umaname1;
	}
	public void setUmaname1(String umaname1) {
		this.umaname1 = umaname1;
	}
	public String getSikibetsu2() {
		return sikibetsu2;
	}
	public void setSikibetsu2(String sikibetsu2) {
		this.sikibetsu2 = sikibetsu2;
	}
	public String getUmanum2() {
		return umanum2;
	}
	public void setUmanum2(String umanum2) {
		this.umanum2 = umanum2;
	}
	public String getUmaname2() {
		return umaname2;
	}
	public void setUmaname2(String umaname2) {
		this.umaname2 = umaname2;
	}
	public String getSikibetsu3() {
		return sikibetsu3;
	}
	public void setSikibetsu3(String sikibetsu3) {
		this.sikibetsu3 = sikibetsu3;
	}
	public String getUmanum3() {
		return umanum3;
	}
	public void setUmanum3(String umanum3) {
		this.umanum3 = umanum3;
	}
	public String getUmaname3() {
		return umaname3;
	}
	public void setUmaname3(String umaname3) {
		this.umaname3 = umaname3;
	}
	public String getSikibetsu4() {
		return sikibetsu4;
	}
	public void setSikibetsu4(String sikibetsu4) {
		this.sikibetsu4 = sikibetsu4;
	}
	public String getUmanum4() {
		return umanum4;
	}
	public void setUmanum4(String umanum4) {
		this.umanum4 = umanum4;
	}
	public String getUmaname4() {
		return umaname4;
	}
	public void setUmaname4(String umaname4) {
		this.umaname4 = umaname4;
	}
	public String getSikibetsu5() {
		return sikibetsu5;
	}
	public void setSikibetsu5(String sikibetsu5) {
		this.sikibetsu5 = sikibetsu5;
	}
	public String getUmanum5() {
		return umanum5;
	}
	public void setUmanum5(String umanum5) {
		this.umanum5 = umanum5;
	}
	public String getUmaname5() {
		return umaname5;
	}
	public void setUmaname5(String umaname5) {
		this.umaname5 = umaname5;
	}
	public String getSikibetsu6() {
		return sikibetsu6;
	}
	public void setSikibetsu6(String sikibetsu6) {
		this.sikibetsu6 = sikibetsu6;
	}
	public String getUmanum6() {
		return umanum6;
	}
	public void setUmanum6(String umanum6) {
		this.umanum6 = umanum6;
	}
	public String getUmaname6() {
		return umaname6;
	}
	public void setUmaname6(String umaname6) {
		this.umaname6 = umaname6;
	}
	public String getHitflg() {
		return hitflg;
	}
	public void setHitflg(String hitflg) {
		this.hitflg = hitflg;
	}
	public String getDelflg() {
		return delflg;
	}
	public void setDelflg(String delflg) {
		this.delflg = delflg;
	}
	public String getMkymdhhmm() {
		return mkymdhhmm;
	}
	public void setMkymdhhmm(String mkymdhhmm) {
		this.mkymdhhmm = mkymdhhmm;
	}
	public String getDelymd() {
		return delymd;
	}
	public void setDelymd(String delymd) {
		this.delymd = delymd;
	}
	public Date getUpdtimestamp() {
		return updtimestamp;
	}
	public void setUpdtimestamp(Date updtimestamp) {
		this.updtimestamp = updtimestamp;
	}
	public String getC05jyonm2() {
		return c05jyonm2;
	}
	public void setC05jyonm2(String c05jyonm2) {
		this.c05jyonm2 = c05jyonm2;
	}
	public String getFrameno() {
		return frameno;
	}
	public void setFrameno(String frameno) {
		this.frameno = frameno;
	}
	public String getFrametext() {
		return frametext;
	}
	public void setFrametext(String frametext) {
		this.frametext = frametext;
	}

}
