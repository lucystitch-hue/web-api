package jp.go.test.testapi.service;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.go.test.testapi.bean.TopicsJsonBean;
import jp.go.test.testapi.dto.SysTableDto;
import jp.go.test.testapi.dto.TopicsDto;
import jp.go.test.testapi.mapper.SysTableMapper;
import jp.go.test.testapi.mapper.TopicsMapper;

@Service
public class TopicsService {
	  Logger logger = LoggerFactory.getLogger(TopicsService.class);
	  LocalDateTime baseYmd;

	  @Autowired
	  TopicsMapper topicsMapper;

	  @Autowired
	  SysTableMapper sysTableMapper;

	public List<TopicsJsonBean> getTopics() {
		String hhmm = "1730";
		SysTableDto sysTable = sysTableMapper.getASYS01("0001").stream().findFirst().orElse(null);
		if (sysTable != null) {
			hhmm = sysTable.getSys01value();
		}
		Date date = new Date();
		String now = new SimpleDateFormat("HHmm").format(date);
		String today = new SimpleDateFormat("yyyyMMdd").format(date);
		if (now.compareTo(hhmm) >= 0) {
			Calendar cal = Calendar.getInstance();
			cal.setTime(date);
			cal.add(Calendar.DAY_OF_MONTH, 1);
			today = new SimpleDateFormat("yyyyMMdd").format(cal.getTime());
		}
		List<TopicsDto> topicsList = topicsMapper.getData(today);
		if (topicsList == null) {
			return new ArrayList<TopicsJsonBean>();
		}
		String ymd = topicsList.stream().map(TopicsDto::getJ12kym).findFirst().orElse(today);
		baseYmd = LocalDateTime.of(Integer.parseInt(ymd.substring(0, 4)), Integer.parseInt(ymd.substring(4, 6)),
				Integer.parseInt(ymd.substring(6, 8)), 0, 0);

		return topicsList.stream().filter(isTarget).map(convert).collect(Collectors.toList());

	}

	public List<TopicsJsonBean> getTopicsOverseas() {
		LocalDate now = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");

		return topicsMapper.getDataOverseas().stream().filter(topicsDto -> {
			LocalDate hyojiStart = LocalDate.parse(topicsDto.getStartdate(), formatter);
			LocalDate hyojiEnd = LocalDate.parse(topicsDto.getEnddate(), formatter);
			return now.isAfter(hyojiStart) && now.isBefore(hyojiEnd);
		}).map(convert).collect(Collectors.toList());

	}

	public List<TopicsJsonBean> getOverSeas() {
		return topicsMapper.getOverSeas().stream()
				.map(convert).map(convertGrade).collect(Collectors.toList());
	}
	
	private Predicate<TopicsDto> isTarget = e -> {
		String ymd = e.getJ12kym();
		LocalDateTime targetYmd = LocalDateTime.of(Integer.parseInt(ymd.substring(0, 4)),
				Integer.parseInt(ymd.substring(4, 6)), Integer.parseInt(ymd.substring(6, 8)), 0, 0);
		return Duration.between(baseYmd, targetYmd).toDays() < 6;
	};

	private Function<TopicsJsonBean,TopicsJsonBean> convertGrade = e -> {
		switch (e.getGrade()) {
			case "A": e.setGradeName("G1"); break;
			case "B": e.setGradeName("G2"); break;
			case "C": e.setGradeName("G3"); break;
		}
		return e;
	};
	
	private Function<TopicsDto, TopicsJsonBean> convert = e -> {
		TopicsJsonBean bean = new TopicsJsonBean();
		bean.setPlace(e.getC05jyonm2());
		bean.setDate(e.getJ12kym());
		bean.setGrade(e.getJ12oldgrdcod());
		switch (e.getJ12oldgrdcod()) {
			case "A":
			case "B":
			case "C":
				String grd = null;
				switch (e.getJ12oldgrdcod()) {
					case "A": grd = "GⅠ"; break;
					case "B": grd = "GⅡ"; break;
					case "C": grd = "GⅢ"; break;
				}
				if ("18".equals(e.getJ12racclc()) || "19".equals(e.getJ12racclc())) {
					grd = "Jump " + grd;
				} else if (e.getTornum() == null) {
					switch (e.getJ12oldgrdcod()) {
						case "A": grd = "JpnⅠ"; 	break;
						case "B": grd = "JpnⅡ"; 	break;
						case "C": grd = "JpnⅢ"; 	break;
					}
				}
				bean.setGradeName(grd);
				break;
			case "D":
				bean.setGradeName("Stakes Race");
				break;
			case "L":
				bean.setGradeName("L");
				break;
			default:
				bean.setGradeName("");
				break;
		}
		bean.setName(e.getJ12rnmry10mj());
		bean.setColler(e.getHyojiJun());
		return bean;
	};
}
