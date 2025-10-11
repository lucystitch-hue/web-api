package jp.go.test.testapi.service.interfaces;

import jp.go.test.testapi.exception.MessageData;
import jp.go.test.testapi.exception.MessageListData;
import jp.go.test.testapi.exception.MessageListUser;

import java.util.Map;

public interface AppUserService {

    MessageData notificationSetting(String userId, Map<String, Object> data);

    MessageData getAllIpat(String userId);
    MessageData updateIpat(Map<String, Object> data, String userId);
    MessageListUser getAllUser();

    MessageListData listAllNotification(String userId);

	MessageData countNotification(String userId);

    MessageListData getDetailNotification(String userId, String messageCode);

    MessageListData readAll(String userId);

    MessageData getAllNotificationSetting(String userId);
    
    MessageData findLatestEventDate();
}
