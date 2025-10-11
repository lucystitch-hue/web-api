package jp.go.test.testapi.sql;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.jdbc.SQL;

public class OddsMapperSqlProvider {
	public String select(@Param("place") String place, @Param("nen") String nen, @Param("kai") String kai,
			@Param("day") String day,  @Param("num") String num) {
        return new SQL()
            .SELECT("w015l.w015ozunvoskt")
            .FROM("test.w015l w015l")
            .WHERE("w015l.w015bgmjyocod = #{place}")
            .WHERE("w015l.w015bgmnen = #{nen}")
            .WHERE("w015l.w015bgmkai = #{kai}")
            .WHERE("w015l.w015bgmday = #{day}")
            .WHERE("w015l.w015bgmrcenum = #{num}")
            .WHERE("w015l.w015oddsflg =  '1'") 
            .WHERE("ROWNUM = 1")
            .toString();
    }
}
