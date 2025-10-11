package jp.go.test.testapi.sql;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.jdbc.SQL;

public class RaceMapperSqlProvider {
	
	public String getAll() {
		return getData(null, null);
	}
	
	public String getData(@Param("placeCd") String placeCd, @Param("date") String date) {
		final String w01_join_condition = "w01.w01keyjyocod = w01f.keyjyocod AND " +
											"w01.w01keynen = w01f.keynen AND " +
											"w01.w01keykai = w01f.keykai AND " +
											"w01.w01keyday = w01f.keyday AND " +
											"w01.w01ymd = w01f.kaisai_ymd ";
		SQL sql1 = new SQL()
			.SELECT("w01.w01keyjyocod w01keyjyocod" )
			.SELECT("w01.w01keynen w01keynen" )
			.SELECT("w01.w01keykai w01keykai" )
			.SELECT("w01.w01keyday w01keyday" )
			.SELECT("w01.w01gpp w01gpp" )
			.SELECT("w01.w01ymd w01ymd" )
			.SELECT("w01f.hyoji_jun showorder" )
			.SELECT("c05.c05jyonm2 c05jyonm2" )
			.FROM("test.w01 w01")
			.INNER_JOIN("test.w01f w01f on " + w01_join_condition)
			.INNER_JOIN("test.c05 c05 ON w01.w01keyjyocod = c05.c05jyocod")
			.WHERE("w01f.yukoymd_2 >= TO_CHAR(SYSDATE, 'yyyymmdd')");
		if (placeCd != null) {
			sql1 = sql1.WHERE("w01.w01keyjyocod = #{placeCd}");
		}
		if (date != null) {
			sql1 = sql1.WHERE("w01.w01ymd = #{date}");
		}
		sql1 = sql1.GROUP_BY("w01.w01keyjyocod","w01.w01keynen","w01.w01keykai","w01.w01keyday","w01.w01gpp","w01.w01ymd","w01f.hyoji_jun","c05.c05jyonm2");
				

		final String w01a_join_condition = "w01.w61keyjyo = w01f.keyjyocod AND " +
										   "w01.w61keynen = w01f.keynen AND " +
										   "w01.w61keykai = w01f.keykai AND " +
										   "w01.w61keyday = w01f.keyday AND " +
										   "w01.w61gpp = w01f.kaisai_ymd " ;

		SQL sql2 = new SQL()
				.SELECT("w01.w61keyjyo w01keyjyocod")
				.SELECT("w01.w61keynen w01keynen")
				.SELECT("w01.w61keykai w01keykai")
				.SELECT("w01.w61keyday w01keyday")
				.SELECT("SUBSTR(w01.w61gpp,5,4) w01gpp") 
				.SELECT("w01.w61gpp w01ymd")
				.SELECT("w01f.hyoji_jun showorder")
				.SELECT("c05.c05jyonm2 c05jyonm2")
				.FROM("test.w01a w01")
				.INNER_JOIN("test.w01f w01f on " + w01a_join_condition)
				.INNER_JOIN("test.c05 c05 ON w01.w61keyjyo = c05.c05jyocod")
				.WHERE("w01f.yukoymd_2 >= TO_CHAR(SYSDATE, 'yyyymmdd')");
				if (placeCd != null) {
					sql2 = sql2.WHERE("w01.w61keyjyo = #{placeCd}");
				}
				if (date != null) {
					sql2 = sql2.WHERE("w01.w61gpp = #{date}");
				}
				sql2 = sql2.GROUP_BY("w01.w61keyjyo","w01.w61keynen","w01.w61keykai","w01.w61keyday","w01.w61gpp","w01f.hyoji_jun","c05.c05jyonm2");
				sql2 = sql2.ORDER_BY("2","6","7");
		
		return sql1.toString() + " UNION " + sql2.toString();
	}
	
	public String getRace(@Param("place") String place, @Param("nen")String nen, @Param("kai") String kai, 
								@Param("day") String day, @Param("ymd") String ymd) {
		final String t06_join_condition_1  = "w01.w01keynen = t06.nen AND w01.w01tornum = t06.tornum";
		final String t06_join_condition_2  = "w01a.w61keynen = t06.nen AND w01a.w61tornum = t06.tornum";

		SQL sql1 = new SQL()
				.SELECT("w01.w01keyjyocod w01keyjyo")
				.SELECT("w01.w01keynen w01keynen")
				.SELECT("w01.w01keykai w01keykai")
				.SELECT("w01.w01keyday w01keyday")
				.SELECT("w01.w01ymd w01ymd")
				.SELECT("w01.w01keyrcenum w01keyrcenum")
				.SELECT("w01.w01hsj w01hsj")
				.SELECT("w01.w01torrykp0c w01torrykp0c")
				.SELECT("NVL(w01.w01grd,'0') w01grd")
				.SELECT("NVL(w01.w01racclc,'00') w01racclc")
				.SELECT("NVL(w01.w01rajcd1,'000') w01rajcd1")
				.SELECT("NVL(w01.w01rajcd2ssi,'000') w01rajcd2ssi")
				.SELECT("NVL(w01.w01rajcd2foi,'000') w01rajcd2foi")
				.SELECT("NVL(w01.w01rajcd2fvy,'000') w01rajcd2fvy")
				.SELECT("NVL(w01.w01rajcd2sxy,'000') w01rajcd2sxy")
				.SELECT("NVL(w01.w01rajcd2svy,'000') w01rajcd2svy")
				.SELECT("NVL(w01.w01kyr,'0000') w01kyr")
				.SELECT("NVL(w01.w01runtsu,'00') w01runtsu")
				.SELECT("w01.w01tornum w01tornum")
				.SELECT("c01.c01tunshort tunshort")
				.SELECT("t06.tornum t06tornum")
				.SELECT("w01.w01hyoji w01hyoji")
				.SELECT("w01.w01zenba w01zenba")
				.SELECT("'W01' tablename")
				.FROM("test.w01 w01")
				.LEFT_OUTER_JOIN("test.c01 c01 on w01.w01trkcod = c01.c01keytrk") 
				.LEFT_OUTER_JOIN("test.t06 t06 on " + t06_join_condition_1)
				.WHERE("w01.w01keyjyocod = #{place}")
				.WHERE("w01.w01keynen = #{nen}")
				.WHERE("w01.w01keykai = #{kai}")
				.WHERE("w01.w01keyday = #{day}")
				.WHERE("w01.w01ymd = #{ymd}");
				
		SQL sql2 = new SQL()
				.SELECT("w01a.w61keyjyo w01keyjyo")
				.SELECT("w01a.w61keynen w01keynen")
				.SELECT("w01a.w61keykai w01keykai")
				.SELECT("w01a.w61keyday w01keyday")
				.SELECT("w01a.w61gpp w01ymd")
				.SELECT("w01a.w61keyrce w01keyrcenum")
				.SELECT("w01a.w61sdhhsj w01hsj")
				.SELECT("w01a.w61torrykp0c w01torrykp0c")
				.SELECT("NVL(w01a.w61grd,'0') w01grd")
				.SELECT("NVL(w01a.w61racclc,'00') w01racclc")
				.SELECT("NVL(w01a.w61rajcd1,'000') w01rajcd1")
				.SELECT("NVL(w01a.w61rajssi,'000') w01rajcd2ssi")
				.SELECT("NVL(w01a.w61rajfoi,'000') w01rajcd2foi")
				.SELECT("NVL(w01a.w61rajfvy,'000') w01rajcd2fvy")
				.SELECT("NVL(w01a.w61rajsxy,'000') w01rajcd2sxy")
				.SELECT("'000' w01rajcd2svy")
				.SELECT("NVL(w01a.w61kyr,'0000') w01kyr")
				.SELECT("NVL(w01a.w61runtsu,'00') w01runtsu")
				.SELECT("w01a.w61tornum w01tornum")
				.SELECT("c01.c01tunshort tunshort")
				.SELECT("t06.tornum t06tornum")
				.SELECT("'0' w01hyoji")
				.SELECT("'0' w01zenba")
				.SELECT("'W01A' tablename")
				.FROM("test.w01a w01a") 
				.LEFT_OUTER_JOIN("test.c01 c01 on w01a.w61trkcod = c01.c01keytrk") 
				.LEFT_OUTER_JOIN("test.t06 t06 on " + t06_join_condition_2)
				.WHERE("w01a.w61keyjyo = #{place}")
				.WHERE("w01a.w61keynen = #{nen}")
				.WHERE("w01a.w61keykai = #{kai}")
				.WHERE("w01a.w61keyday = #{day}")
				.WHERE("w01a.w61gpp = #{ymd}")
				.ORDER_BY("6");

		return sql1.toString() + " UNION ALL " + sql2.toString();
	}
	
	public String getVideoButton(@Param("place") String place, @Param("nen") String nen, @Param("kai") String kai,
									@Param("day") String day, @Param("num") String num) {
		return new SQL()
				.SELECT("race_video")
				.FROM("test.w02f")
				.WHERE("keyjyocod = #{place}")
				.WHERE("keynen = #{nen}")
				.WHERE("keykai = #{kai}")
				.WHERE("keyday = #{day}")
				.WHERE("keyrcenum = #{num}")
				.toString();
	}
	

}
