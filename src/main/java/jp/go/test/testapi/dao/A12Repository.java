package jp.go.test.testapi.dao;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import jp.go.test.testapi.model.A12;

@Repository
public interface A12Repository extends JpaRepository<A12, String> {

    @Query(value = "SELECT a.REGISTDATE FROM TEST3.A12 a WHERE a.UPDTIMESTAMP = (SELECT MAX(b.UPDTIMESTAMP) FROM TEST3.A12 b)", nativeQuery = true)
    String getRegistDate();

}
