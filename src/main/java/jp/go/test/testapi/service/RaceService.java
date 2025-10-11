package jp.go.test.testapi.service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.go.test.testapi.bean.RaceInfoJsonBean;
import jp.go.test.testapi.bean.RaceJsonBean;
import jp.go.test.testapi.dto.RaceDetailDto;
import jp.go.test.testapi.dto.RaceDto;
import jp.go.test.testapi.mapper.OddsMapper;
import jp.go.test.testapi.mapper.RaceMapper;
import jp.go.test.testapi.util.CheckSum;

@Service
public class RaceService {

	Logger logger = LoggerFactory.getLogger(RaceService.class);

	@Autowired
	RaceMapper raceMapper;
	
	@Autowired
	OddsMapper oddsMapper;

	public List<RaceInfoJsonBean> getRaces() {
		return raceMapper.getAll().stream().map(convert).collect(Collectors.toList());
	}
	
	public List<RaceInfoJsonBean> getRaces(String placeCd, String date) {
		return raceMapper.getData(placeCd,date).stream().map(convert).collect(Collectors.toList());
	}
	
	private String getRaceName(RaceDetailDto e) {
		if (!isEmpty(e.getW01torrykp0c())) {
			if ("0".equals(e.getW01grd())) {
				return e.getW01torrykp0c().trim();
			}
			
			String grd = "";
			switch (e.getW01grd()) {
			case "A": 
			case "B": 
			case "C": 
				switch(e.getW01grd()) {
					case "A" : 	grd = "GⅠ"; break;
					case "B" : 	grd = "GⅡ"; break;
					case "C" : 	grd = "GⅢ"; break;
				}
				if ("18".equals(e.getW01racclc()) || "19".equals(e.getW01racclc())) {
					grd = "J-" + grd;
				} else if (e.getT06tornum() == null) {
					switch(e.getW01grd()) {
						case "A" : grd = "JpnⅠ"; break;
						case "B" : grd = "JpnⅡ"; break;
						case "C" : grd = "JpnⅢ"; break;
					}
				}
				break;
			case "D": 
				grd = "Stakes";
				break;
			case "L": 
				grd = "L";
				break;
			default:
				break;
			}
			
			return e.getW01torrykp0c().trim() + grd;
		}
		
		String joken1 = "";
		switch (e.getW01racclc()) {
		case "11":	joken1 = "2yo";
			break;
		case "12":	joken1 = "3yo";
			break;
		case "13":	joken1 = "3yo+";
			break;
		case "14":	joken1 = "4yo+";
			break;
		case "18":	joken1 = "Hurdle 3yo+"; 
			break;
		case "19":	joken1 = "Hurdle 4yo+";
			break;
		}

		String joken2 ="";
		switch (e.getW01rajcd1()) {
		case "701": joken2 = "Maiden";
			break; 
		case "702": joken2 = "Unraced";
			break;
		case "703": joken2 = "Maiden";
			break;
		case "999": joken2 = "Open";
			break;
		default:
			switch (e.getW01rajcd2ssi()) {
			case "005":
				joken2 = "1-Win Class";
				break;
			case "010":
				joken2 = "2-Win Class";
				break;
			case "016":
				joken2 = "3-Win Class";
				break;
			}

			switch (e.getW01rajcd2foi()) {
			case "005":
				joken2 = "1-Win Class";
				break;
			case "010":
				joken2 = "2-Win Class";
				break;
			case "016":
				joken2 = "3-Win Class";
				break;
			}
			
			switch (e.getW01rajcd2fvy()) {
			case "005":
				joken2 = "1-Win Class";
				break;
			case "010":
				joken2 = "2-Win Class";
				break;
			case "016":
				joken2 = "3-Win Class";
				break;
			}
			
			switch (e.getW01rajcd2sxy()) {
			case "005":
				joken2 = "1-Win Class";
				break;
			case "010":
				joken2 = "2-Win Class";
				break;
			case "016":
				joken2 = "3-Win Class";
				break;
			}
			
			switch (e.getW01rajcd2svy()) {
			case "005":
				joken2 = "1-Win Class";
				break;
			case "010":
				joken2 = "2-Win Class";
				break;
			case "016":
				joken2 = "3-Win Class";
				break;
			}
		}
		
		return joken1 + joken2;
	};
	
	private Function<RaceDetailDto,RaceJsonBean> convertDetail = e -> {
		RaceJsonBean bean = new RaceJsonBean();
		bean.setNo(e.getW01keyrcenum());
		bean.setName(getRaceName(e));
		bean.setMark(null);
		bean.setStarttime(e.getW01hsj());
		bean.setCource(e.getTunshort());
		bean.setDistance(e.getW01kyr());
		bean.setCount(e.getW01runtsu());
		bean.setResult("1".equals(e.getW01hyoji()) || "1".equals(e.getW01zenba()) ? true : false);   //temp break;
		bean.setOdds(false);
		bean.setVideo(false);     

		String result = oddsMapper.select(e.getW01keyjyo(), e.getW01keynen(), e.getW01keykai(), e.getW01keyday(),e.getW01keyrcenum());
		if (result != null) {
			switch(result) {
			case "0":
			case "1":
			case "2":
			case "3":
			case "4":
				bean.setOdds(true);
				break;
			}
		}
		
		String videoButton = raceMapper.getVideoButton(e.getW01keyjyo(), e.getW01keynen(), e.getW01keykai(), e.getW01keyday(),e.getW01keyrcenum());
		if (videoButton != null && "1".equals(videoButton)) {
			bean.setVideo(true);
		}

		bean.setOddsUrl(getUrl("odds", e.getW01keyjyo(),e.getW01keynen(),e.getW01keykai(),e.getW01keyday(),e.getW01keyrcenum(),e.getW01ymd()));
		bean.setResultUrl(getUrl("result", e.getW01keyjyo(),e.getW01keynen(),e.getW01keykai(),e.getW01keyday(),e.getW01keyrcenum(),e.getW01ymd()));
		bean.setLinkUrl(getUrl("link", e.getW01keyjyo(),e.getW01keynen(),e.getW01keykai(),e.getW01keyday(),e.getW01keyrcenum(),e.getW01ymd()));
		bean.setVideoUrl(genVideoUrl(e.getW01keynen(),e.getW01keykai(),e.getW01keyjyo(),e.getW01keyday(),e.getW01keyrcenum()));
		return bean;
		
	};

	
	private Function<RaceDto, RaceInfoJsonBean> convert = e -> {
		RaceInfoJsonBean bean = new RaceInfoJsonBean();
		bean.setDate(e.getW01ymd());
		bean.setPlaceCd(e.getW01keyjyocod());
		bean.setPlace(e.getC05jyonm2());
		bean.setColler(e.getShoworder());
		List<RaceJsonBean> raceDetail = raceMapper.getRace(e.getW01keyjyocod(), e.getW01keynen(), e.getW01keykai(), e.getW01keyday(), e.getW01ymd())
			.stream().map(convertDetail).collect(Collectors.toList());
		
		bean.setRaces(raceDetail);
		return bean;
	};
	
	  private String TODAY = new SimpleDateFormat("yyyyMMdd").format(new Date());
	  
	  public String getUrl(String page, String place, String nen, String kai, String day, String raceNo, String date) {
		  String procedure = "odds".equals(page) ? "sw151ou" : "result".equals(page) ? "sw01sde" : "sw01dde";
		  String access = "odds".equals(page) ? "accessO" : "result".equals(page) ? "accessS" : "accessD";
		  
		  String cache = TODAY.compareTo(date) >= 0 ? "10" : "sw151ou".equals(procedure) ? "S3" : "01";
		  String param = procedure + cache + place + nen + kai + day + raceNo + date + ( "sw151ou".equals(procedure) ? "Z" : "") + "/";
		  String checkSum = CheckSum.calculate(param);
		  return "http://localhost:8080/TESTDB/" + access + ".html?CNAME=" + param + checkSum;
	  }
	  
	private String genVideoUrl(String nen, String kai, String place, String day, String raceNo) {
		StringBuffer sb = new StringBuffer();
		sb.append("http://localhost:8080/web/test/player/eqSpPlayer2.html?target=");
		sb.append(nen);
		sb.append(kai);
		sb.append(place);
		sb.append(day);
		sb.append(raceNo);
		return sb.toString();
	}
	
	private boolean isEmpty(String x) {
		if (x == null) {
			return true;
		}
		return x.replaceAll("　", "").trim().length() == 0;
	}

}
