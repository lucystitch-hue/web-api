package jp.go.test.testapi.mapper;

import java.util.List;

import org.apache.ibatis.annotations.DeleteProvider;
import org.apache.ibatis.annotations.InsertProvider;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.SelectProvider;

import jp.go.test.testapi.dto.A11Dto;
import jp.go.test.testapi.sql.OshiKishuMapperSqlProvider;

@Mapper
public interface OshiKishuMapper {

	@SelectProvider(method = "select", type = OshiKishuMapperSqlProvider.class)
	List<A11Dto> select(@Param("userid") String userid);

	@SelectProvider(method = "selectA11", type = OshiKishuMapperSqlProvider.class)
	List<A11Dto> selectA11(@Param("userid") String userid);

	@InsertProvider(method = "insertA11", type = OshiKishuMapperSqlProvider.class)
	void insertA11(@Param("userid") String userid, @Param("joccode") String joccode);

	@DeleteProvider(method = "deleteA11", type = OshiKishuMapperSqlProvider.class)
	void deleteA11(@Param("userid") String userid, @Param("joccode") String joccode);

}
