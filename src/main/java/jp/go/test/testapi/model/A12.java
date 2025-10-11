package jp.go.test.testapi.model;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "A12", schema="TEST3")
public class A12 {
    @Id
    @Column(name = "BLR", columnDefinition = "CHAR(10)", nullable = false)
	private String blr;
    @Column(name = "REGISTDATE", columnDefinition = "CHAR(12)", nullable = false)
	private String registDate;
    @Column(name = "UPDTIMESTAMP")
    private LocalDateTime updateTimestamp;
	public String getBlr() {
		return blr;
	}
	public void setBlr(String blr) {
		this.blr = blr;
	}
	public String getRegistDate() {
		return registDate;
	}
	public void setRegistDate(String registDate) {
		this.registDate = registDate;
	}
	public LocalDateTime getUpdateTimestamp() {
		return updateTimestamp;
	}
	public void setUpdateTimestamp(LocalDateTime updateTimestamp) {
		this.updateTimestamp = updateTimestamp;
	}
    
}
