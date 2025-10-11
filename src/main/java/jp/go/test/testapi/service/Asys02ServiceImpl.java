package jp.go.test.testapi.service;

import jp.go.test.testapi.constans.Constans;
import jp.go.test.testapi.constans.ConstansAsys02;
import jp.go.test.testapi.dao.Asys01Repository;
import jp.go.test.testapi.dao.Asys02Repository;
import jp.go.test.testapi.exception.MessageListData;
import jp.go.test.testapi.model.Asys01;
import jp.go.test.testapi.model.Asys02;
import jp.go.test.testapi.service.interfaces.Asys02Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class Asys02ServiceImpl implements Asys02Service {

    @Autowired
    Asys02Repository asys02Repository;

    @Autowired
    Asys01Repository asys01Repository;
    
    private Logger logger = LoggerFactory.getLogger(Asys02ServiceImpl.class);

    @Override
    public MessageListData getTopPage() {
    	try {
        LocalDateTime now = LocalDateTime.now();
        // get all top pages have time now is between hyojiStart and hyojiEnd
        Optional<Asys02> nearestAsys02 = asys02Repository.findAll().stream()
                .filter(asys02 -> {
                    LocalDateTime hyojiStart = LocalDateTime.parse(asys02.getHyojiStart(), DateTimeFormatter.ofPattern(Constans.TYPE_DATE_TIME));
                    LocalDateTime hyojiEnd = LocalDateTime.parse(asys02.getHyojiEnd(), DateTimeFormatter.ofPattern(Constans.TYPE_DATE_TIME));
                    return now.isAfter(hyojiStart) && now.isBefore(hyojiEnd);
                })
                .min(Comparator.comparing(asys02 -> {
                    LocalDateTime hyojiStart = LocalDateTime.parse(asys02.getHyojiStart(), DateTimeFormatter.ofPattern(Constans.TYPE_DATE_TIME));
                    return Math.abs(Duration.between(now, hyojiStart).toMinutes());
                }));
        
        if(!nearestAsys02.isPresent()) {
        	return new MessageListData(Constans.TRUE, "", Collections.emptyList());
        }
        
        Asys02 asys02 = nearestAsys02.get();
        Map<String, Object> data = new HashMap<>();
        data.put("caption", asys02.getCaption());
        data.put("title", asys02.getTitle());
        data.put("info", asys02.getInfo());
        
        // get all settings from table asys01
        List<Asys01> asys01List = asys01Repository.findAll().stream()
                .filter(asys01 -> asys01.getId().equals(ConstansAsys02.TITLECOLOR) ||
                        asys01.getId().equals(ConstansAsys02.CAPTIONBGCOLOR) ||
                        asys01.getId().equals(ConstansAsys02.CAPTIONCOLOR))
                .collect(Collectors.toList());
        
        if (!asys01List.isEmpty()) {
        	asys01List.forEach(asys01 -> {
                if(asys01.getId().equals(ConstansAsys02.TITLECOLOR)){
                    data.put("titleColor", asys01.getSys01Value());
                }
                if(asys01.getId().equals(ConstansAsys02.CAPTIONBGCOLOR)){
                    data.put("captionBgColor", asys01.getSys01Value());
                }
                if(asys01.getId().equals(ConstansAsys02.CAPTIONCOLOR)){
                    data.put("captionColor", asys01.getSys01Value());
                }
            });
        }else {
        	 data.put("titleColor", "");
        	 data.put("captionBgColor", "");
        	 data.put("captionColor", "");
        }
        
        List<Map<String, Object>> dataList = new ArrayList();
        dataList.add(data);
        
        return new MessageListData(Constans.TRUE, "", dataList);
    	} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageListData(Constans.FALSE, "Error: " + e.getMessage(), null);
		}
    }
}
