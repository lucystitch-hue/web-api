package jp.go.test.testapi.dao;

import jp.go.test.testapi.model.Asys01;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Asys01Repository extends JpaRepository<Asys01, String> {
}
