package jp.go.test.testapi.dto;

import javax.persistence.Column;

public class IpatDTO {
	
    private String ipatId1;

    private String ipatPars1;

    private String ipatPass1;

    private String ysnFlag1;

    private String ipatId2;

    private String ipatPars2;

    private String ipatPass2;

    private String ysnFlag2;

    
	public IpatDTO() {
		
	}

	public IpatDTO(String ipatId1, String ipatPars1, String ipatPass1, String ysnFlag1, String ipatId2, String ipatPars2, String ipatPass2, String ysnFlag2) {
		this.ipatId1 = ipatId1;
		this.ipatPars1 = ipatPars1;
		this.ipatPass1 = ipatPass1;
		this.ysnFlag1 = ysnFlag1;
		this.ipatId2 = ipatId2;
		this.ipatPars2 = ipatPars2;
		this.ipatPass2 = ipatPass2;
		this.ysnFlag2 = ysnFlag2;
	}

	public String getIpatId1() {
		return ipatId1;
	}

	public void setIpatId1(String ipatId1) {
		this.ipatId1 = ipatId1;
	}

	public String getIpatPars1() {
		return ipatPars1;
	}

	public void setIpatPars1(String ipatPars1) {
		this.ipatPars1 = ipatPars1;
	}

	public String getIpatPass1() {
		return ipatPass1;
	}

	public void setIpatPass1(String ipatPass1) {
		this.ipatPass1 = ipatPass1;
	}

	public String getYsnFlag1() {
		return ysnFlag1;
	}

	public void setYsnFlag1(String ysnFlag1) {
		this.ysnFlag1 = ysnFlag1;
	}

	public String getIpatId2() {
		return ipatId2;
	}

	public void setIpatId2(String ipatId2) {
		this.ipatId2 = ipatId2;
	}

	public String getIpatPars2() {
		return ipatPars2;
	}

	public void setIpatPars2(String ipatPars2) {
		this.ipatPars2 = ipatPars2;
	}

	public String getIpatPass2() {
		return ipatPass2;
	}

	public void setIpatPass2(String ipatPass2) {
		this.ipatPass2 = ipatPass2;
	}

	public String getYsnFlag2() {
		return ysnFlag2;
	}

	public void setYsnFlag2(String ysnFlag2) {
		this.ysnFlag2 = ysnFlag2;
	}
    
    

}
