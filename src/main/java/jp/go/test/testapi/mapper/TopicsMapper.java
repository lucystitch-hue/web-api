package jp.go.test.testapi.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.SelectProvider;

import jp.go.test.testapi.dto.TopicsDto;
import jp.go.test.testapi.sql.TopicsMapperSqlPovider;

@Mapper
public interface TopicsMapper {

	@SelectProvider(method = "getData", type = TopicsMapperSqlPovider.class)
	List<TopicsDto> getData(@Param("today") String today);

	@SelectProvider(method = "getDataOverseas", type = TopicsMapperSqlPovider.class)
	List<TopicsDto> getDataOverseas();

	@SelectProvider(method = "getOverSeas", type = TopicsMapperSqlPovider.class)
	List<TopicsDto> getOverSeas();

}
