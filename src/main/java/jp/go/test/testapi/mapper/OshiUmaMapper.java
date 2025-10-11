package jp.go.test.testapi.mapper;

import java.util.List;

import org.apache.ibatis.annotations.DeleteProvider;
import org.apache.ibatis.annotations.InsertProvider;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.SelectProvider;

import jp.go.test.testapi.dto.A10Dto;
import jp.go.test.testapi.dto.A12Dto;
import jp.go.test.testapi.dto.J01Dto;
import jp.go.test.testapi.sql.OshiUmaMapperSqlProvider;

@Mapper
public interface OshiUmaMapper {

	@SelectProvider(method = "select", type = OshiUmaMapperSqlProvider.class)
	List<J01Dto> select(@Param("bna") String bna, @Param("ewtkbc") String[] ewtkbc, @Param("sex") String[] sex,
			@Param("del") String[] del, @Param("userid") String userid, String opt);

	@SelectProvider(method = "selectA10", type = OshiUmaMapperSqlProvider.class)
	List<A10Dto> selectA10(@Param("userid") String userid);

	@SelectProvider(method = "selectA12", type = OshiUmaMapperSqlProvider.class)
	List<A12Dto> selectA12();

	@SelectProvider(method = "selectA12W", type = OshiUmaMapperSqlProvider.class)
	List<A12Dto> selectA12W();

	@InsertProvider(method = "insertA10", type = OshiUmaMapperSqlProvider.class)
	void insertA10(@Param("userid") String userid, @Param("blr") String blr);

	@DeleteProvider(method = "deleteA10", type = OshiUmaMapperSqlProvider.class)
	void deleteA10(@Param("userid") String userid, @Param("blr") String blr);

}
