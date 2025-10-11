package jp.go.test.testapi.service.interfaces;

import java.util.List;

import jp.go.test.testapi.model.AppNotification;

public interface NotificationService {
    List<AppNotification> listAll();
    AppNotification createNotification(String title, String message, String linkURL);

    String sendNotification(String notificationId);
	AppNotification findById(String id);

}
