package jp.go.test.testapi.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.SelectProvider;

import jp.go.test.testapi.dto.RaceDetailDto;
import jp.go.test.testapi.dto.RaceDto;
import jp.go.test.testapi.sql.RaceMapperSqlProvider;

@Mapper
public interface RaceMapper {
			
	@SelectProvider(method = "getAll", type = RaceMapperSqlProvider.class)
	List<RaceDto> getAll();

	@SelectProvider(method = "getData", type = RaceMapperSqlProvider.class)
	List<RaceDto> getData(@Param("placeCd") String placeCd,@Param("date") String date);
	  
	@SelectProvider(method = "getRace", type = RaceMapperSqlProvider.class)
	List<RaceDetailDto> getRace(@Param("place") String place,@Param("nen") String nen,@Param("kai") String kai,@Param("day") String day,@Param("ymd") String ymd);
	  
	@SelectProvider(method = "getVideoButton", type = RaceMapperSqlProvider.class)
	String getVideoButton(@Param("place") String place,@Param("nen") String nen,@Param("kai") String kai,@Param("day") String day, @Param("num") String num);
	  

}
