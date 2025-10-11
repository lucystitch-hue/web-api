package jp.go.test.testapi.bean;

import com.fasterxml.jackson.annotation.JsonTypeName;

@JsonTypeName("oshiumaRanking")
public class OshiUmaRankingJsonBean {
	Integer rnknum; // Ranking position
	String blr; // "Bloodline registration number"
	String bna; // "Horse name"
	Long count; // Registration count

	public Long getCount() {
		return count;
	}

	public void setCount(Long count) {
		this.count = count;
	}

	public Integer getRnknum() {
		return rnknum;
	}

	public void setRnknum(Integer rnknum) {
		this.rnknum = rnknum;
	}

	public String getBna() {
		return bna;
	}

	public void setBna(String bna) {
		this.bna = bna;
	}

	public String getBlr() {
		return blr;
	}

	public void setBlr(String blr) {
		this.blr = blr;
	}

}
