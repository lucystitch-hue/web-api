package jp.go.test.testapi.dto;

;
public class A12Dto {

	String rnknum; // Ranking position
	String blr; // "Bloodline registration number"
	String bna; // "Horse name"
	String totalcount; // Registration count
	Long weekdif; // Previous week difference
	Integer rank; // Rank

	public Long getWeekdif() {
		return weekdif;
	}

	public void setWeekdif(Long weekdif) {
		this.weekdif = weekdif;
	}

	public Integer getRank() {
		return rank;
	}

	public void setRank(Integer rank) {
		this.rank = rank;
	}

	public String getRnknum() {
		return rnknum;
	}

	public void setRnknum(String rnknum) {
		this.rnknum = rnknum;
	}

	public String getBlr() {
		return blr;
	}

	public void setBlr(String blr) {
		this.blr = blr;
	}

	public String getBna() {
		return bna;
	}

	public void setBna(String bna) {
		this.bna = bna;
	}

	public String getTotalcount() {
		return totalcount;
	}

	public void setTotalcount(String totalcount) {
		this.totalcount = totalcount;
	}

}