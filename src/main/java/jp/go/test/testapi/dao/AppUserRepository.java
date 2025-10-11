package jp.go.test.testapi.dao;

import org.apache.ibatis.annotations.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import jp.go.test.testapi.model.AppUser;

import java.util.List;

@Repository
public interface AppUserRepository extends JpaRepository<AppUser,String> {
    @Query(value = "SELECT * FROM TEST3.A01 A01 WHERE A01.MSYFLG = :msyFlag", nativeQuery = true)
    List<AppUser> findAllByMsyFlag(@Param("msyFlag") String msyFlag);

    @Query(value = "SELECT * FROM TEST3.A01 A01 WHERE A01.MSYFLG = :msyFlag AND A01.USERID = :userId AND ROWNUM = 1", nativeQuery = true)
    AppUser findByIdAndMsyFlag(@Param("msyFlag") String msyFlag, @Param("userId") String userId);

    @Query(value = "SELECT * FROM TEST3.A01 A01 WHERE A01.MSYFLG = :msyFlag AND LOWER(A01.EMAIL) = LOWER(:email) AND ROWNUM = 1", nativeQuery = true)
    AppUser findByEmailAndMsyFlag(@Param("msyFlag") String msyFlag, @Param("email") String email);

    @Query(value = "SELECT * FROM TEST3.A01 A01 WHERE A01.MSYFLG != :msyFlag AND LOWER(A01.EMAIL) = LOWER(:email) AND ROWNUM = 1", nativeQuery = true)
    AppUser findByEmailNotDelete(@Param("msyFlag") String msyFlag, @Param("email") String email);
}
