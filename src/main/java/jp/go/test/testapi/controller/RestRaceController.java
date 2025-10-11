package jp.go.test.testapi.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import jp.go.test.testapi.bean.RaceInfoJsonBean;
import jp.go.test.testapi.service.RaceService;

@RestController
public class RestRaceController {

	Logger logger = LoggerFactory.getLogger(RestRaceController.class);

	@Autowired
	RaceService raceService;

	@PostMapping("/current/{systemdate}")
	public List<RaceInfoJsonBean> all() {
		return raceService.getRaces();
	}

	@GetMapping("/current/{systemdate}")
	public List<RaceInfoJsonBean> getAll() {
		return raceService.getRaces();
	}

	@PostMapping("/race/{place}/{date}")
	public List<RaceInfoJsonBean> races(@PathVariable String placeCd, @PathVariable String date) {
		return raceService.getRaces(placeCd, date);
	}

	@GetMapping("/race/{place}/{date}")
	public List<RaceInfoJsonBean> getRaces(@PathVariable String placeCd, @PathVariable String date) {
		return raceService.getRaces(placeCd, date);
	}

}
