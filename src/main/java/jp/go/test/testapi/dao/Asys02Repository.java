package jp.go.test.testapi.dao;

import jp.go.test.testapi.model.Asys02;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Asys02Repository extends JpaRepository<Asys02, String> {
}
