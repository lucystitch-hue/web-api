package jp.go.test.testapi.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import jp.go.test.testapi.model.W017;

@Repository
public interface W017Repository extends JpaRepository<W017,String>{
	@Query(value = "SELECT MAX(W017.GPP) FROM TEST.W017 W017 WHERE TO_CHAR(SYSTIMESTAMP, 'YYYYMMDD')>= W017.GPP AND W017.HIDDENFLG = 0", nativeQuery = true)
    String findLatestEventDateInPast();
	
	@Query(value = "SELECT MAX(W017.GPP) " + 
			" FROM TEST.W017 W017 " + 
			" WHERE W017.GPP >= TO_CHAR(SYSTIMESTAMP, 'YYYYMMDD') " + 
			" AND W017.HIDDENFLG = 0 " + 
			" AND W017.GPP = (SELECT MIN(GPP) FROM TEST.W017 WHERE GPP >= TO_CHAR(SYSTIMESTAMP, 'YYYYMMDD'))", nativeQuery = true)
    String findLatestEventDateInFuture();
}
