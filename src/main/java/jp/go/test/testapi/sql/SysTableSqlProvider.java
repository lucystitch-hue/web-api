package jp.go.test.testapi.sql;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.jdbc.SQL;

public class SysTableSqlProvider {
	public String getASYS01(@Param("keyCode") String keyCode) {
		SQL sql =  new SQL()
    		.SELECT("sys01keycode")
    		.SELECT("sys01name") 
    		.SELECT("sys01value") 
    		.SELECT("sys01memo") 
    		.FROM("test3.asys01");                                   // Application system constants
        if (keyCode != null) {
            sql = sql.WHERE("sys01keycode = #{keyCode}");
        }
		sql = sql.ORDER_BY("SYS01KEYCODE");

		return sql.toString();	
	}

	public String getASYS02() {
		return  new SQL()
    		.SELECT("id")
    		.SELECT("caption") 
    		.SELECT("title") 
    		.SELECT("info") 
    		.SELECT("hyoji_start") 
    		.SELECT("hyoji_end") 
    		.SELECT("yuko_flg") 
    		.FROM("test3.asys02")
    		.WHERE("yuko_flg = '1'")
    		.WHERE("hyoji_start <= to_char(sysdate, 'yyyymmddhh24mi')")
    		.WHERE("hyoji_end >= to_char(sysdate, 'yyyymmddhh24mi')")
    		.ORDER_BY("id").toString();
	}

	public String getA03() {
		return  new SQL()
    		.SELECT("tmwcode")
    		.SELECT("jyonam") 
    		.FROM("test3.a03")
    		.ORDER_BY("tmwcode").toString();
	}

	public String getC05() {
		return  new SQL()
				.SELECT("c05jyocod")
				.SELECT("c05jyonme")
				.SELECT("c05jyonm1")
				.SELECT("c05jyonm2")
				.SELECT("c05jyonm3")
				.SELECT("c05jyoenm")
				.SELECT("c05jyoen3")
				.SELECT("c05shisetsukbn")
				.SELECT("c05jyocod_n")
    		.FROM("test.c05")
    		.WHERE("c05shisetsukbn in ('0','1')")
    		.ORDER_BY("c05jyocod").toString();
	}


}
