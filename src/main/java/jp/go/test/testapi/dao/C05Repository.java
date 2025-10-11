package jp.go.test.testapi.dao;

import jp.go.test.testapi.model.C05;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface C05Repository extends JpaRepository<C05,String> {
}
