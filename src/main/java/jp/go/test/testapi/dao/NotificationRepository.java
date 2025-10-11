package jp.go.test.testapi.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import jp.go.test.testapi.model.AppNotification;

@Repository
public interface NotificationRepository extends JpaRepository<AppNotification,String> {
}
