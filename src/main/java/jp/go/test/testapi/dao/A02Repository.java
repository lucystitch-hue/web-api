package jp.go.test.testapi.dao;

import jp.go.test.testapi.model.A02;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface A02Repository extends JpaRepository<A02, String> {
}
