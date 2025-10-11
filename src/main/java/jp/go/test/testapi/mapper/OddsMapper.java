package jp.go.test.testapi.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.SelectProvider;

import jp.go.test.testapi.sql.OddsMapperSqlProvider;

@Mapper
public interface OddsMapper {
	@SelectProvider(method = "select", type = OddsMapperSqlProvider.class)
	String select(@Param("place") String place,@Param("nen") String nen,@Param("kai") String kai,@Param("day") String day, @Param("num") String num);
}
