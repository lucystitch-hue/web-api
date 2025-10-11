package jp.go.test.testapi.model;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter

//@NoArgsConstructor
@Entity
@Table(name = "A05", schema="TEST3")
public class AppNotification {
	@Id
	@GeneratedValue
    @Column(name = "MESSAGECODE", columnDefinition = "CHAR(22)", nullable = false)
    private String messageCode;

	public AppNotification() {
		this.messageCode = generateId();
	}

	private String generateId() {
		String uuid = UUID.randomUUID().toString().replace("-", "");
		return uuid.substring(0, 22);
	}

    @Column(name = "TITLE", length = 40)
    private String title;

    @Column(name = "MESSAGE", length = 160)
    private String message;

    @Column(name = "LINKURL", length = 2000)
    private String linkUrl;

    @Column(name = "SNDKBN", columnDefinition = "CHAR(1)")
    private String sndKbn;

    @Column(name = "MKYMD", columnDefinition = "CHAR(8)")
    private String mkyMd;

    @Column(name = "EXPIREDAY", columnDefinition = "CHAR(12)")
    private String expireDay;

    @Column(name = "UPDTIMESTAMP")
    private LocalDateTime updTimestamp;

	public String getMessageCode() {
		return messageCode;
	}

	public void setMessageCode(String messageCode) {
		this.messageCode = messageCode;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getLinkUrl() {
		return linkUrl;
	}

	public void setLinkUrl(String linkUrl) {
		this.linkUrl = linkUrl;
	}

	public String getSndKbn() {
		return sndKbn;
	}

	public void setSndKbn(String sndKbn) {
		this.sndKbn = sndKbn;
	}

	public String getMkyMd() {
		return mkyMd;
	}

	public void setMkyMd(String mkyMd) {
		this.mkyMd = mkyMd;
	}

	public String getExpireDay() {
		return expireDay;
	}

	public void setExpireDay(String expireDay) {
		this.expireDay = expireDay;
	}

	public LocalDateTime getUpdTimestamp() {
		return updTimestamp;
	}

	public void setUpdTimestamp(LocalDateTime updTimestamp) {
		this.updTimestamp = updTimestamp;
	}
}
