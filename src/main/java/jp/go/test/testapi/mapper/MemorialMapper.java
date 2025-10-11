package jp.go.test.testapi.mapper;

import java.util.List;

import org.apache.ibatis.annotations.InsertProvider;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.SelectProvider;
import org.apache.ibatis.annotations.UpdateProvider;

import jp.go.test.testapi.dto.MemorialDto;
import jp.go.test.testapi.dto.W01Dto;
import jp.go.test.testapi.dto.W02ADto;
import jp.go.test.testapi.dto.W02Dto;
import jp.go.test.testapi.sql.MemorialMapperSqlProvider;

@Mapper
public interface MemorialMapper {
	@SelectProvider(method = "select", type = MemorialMapperSqlProvider.class)
	List<MemorialDto> select(@Param("user") String user, @Param("num") String num);
	
	@SelectProvider(method = "getCurrentMax", type = MemorialMapperSqlProvider.class )
	String getCurrentMax(@Param("user") String user);
	
	@InsertProvider(method = "save", type = MemorialMapperSqlProvider.class)
	void save(@Param("dto") MemorialDto dto);

	@UpdateProvider(method = "deleteLogical", type = MemorialMapperSqlProvider.class)
	void deleteLogical(@Param("user") String user, @Param("num") String num);

	@SelectProvider(method = "getW02a", type = MemorialMapperSqlProvider.class)
	W02ADto getW02a(@Param("w63keyjyo") String w63keyjyo, @Param("w63keynen") String w63keynen, 
					@Param("w63keykai") String w63keykai, @Param("w63keyday") String w63keyday,
					@Param("w63keyrce") String w63keyrce, @Param("w63keyubn") String w63keyubn);

	@SelectProvider(method = "getW02", type = MemorialMapperSqlProvider.class)
	W02Dto getW02(@Param("w02keyjyocod") String w02keyjyocod, @Param("w02keynen") String w02keynen, 
					@Param("w02keykai") String w02keykai, @Param("w02keyday") String w02keyday,
					@Param("w02keyrcenum") String w02keyrcenum, @Param("w02keyubn") String w02keyubn);

	@SelectProvider(method = "getW01", type = MemorialMapperSqlProvider.class)
	W01Dto getW01(@Param("w01keyjyocod") String w01keyjyocod, @Param("w01keynen") String w01keynen, 
				  @Param("w01keykai") String w01keykai, @Param("w01keyday") String w01keyday, 
				  @Param("w01keyrcenum") String w01keyrcenum);

	@SelectProvider(method = "getW1142", type = MemorialMapperSqlProvider.class)
	Long  getW1142(@Param("jyocod") String jyocod, @Param("nen") String nen, 	@Param("kai") String kai, 
			@Param("day") String day, 	@Param("rcenum") String rcenum, @Param("ymd") String ymd);

}
