package jp.go.test.testapi.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import jp.go.test.testapi.model.A09;

@Repository
public interface A09Repository extends JpaRepository<A09, String> {
}
