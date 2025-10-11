package jp.go.test.testapi.sql;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.jdbc.SQL;

public class TopicsMapperSqlPovider {
	
	public static void main(String[] args) {
		TopicsMapperSqlPovider me = new TopicsMapperSqlPovider();
		System.out.print(me.getData("20230721"));
	}
	
	public String getData(@Param("today") String today) {
		final String w01f_join_condition = "j12.j12kjc = w01f.keyjyocod AND " + "j12.j12kym = w01f.kaisai_ymd AND "
				+ "j12.j12kaj = w01f.keykai AND " + "j12.j12ncj = w01f.keyday";
		final String c05_join_condition = "j12.j12kjc = c05.c05jyocod";
		final String c01_join_condition = "j12.j12trkcod = c01.c01keytrk";
		final String t06_join_condition = "SUBSTR(j12.j12kym,1,4) = t06.nen AND j12.j12trn = t06.tornum";
		SQL sql_min = new SQL().SELECT("min(j12.j12kym)").FROM("test.j12 j12").WHERE("j12.j12kym >= #{today}");
		SQL sql_yuko = new SQL().SELECT("w01f.yukoymd_3 yukoymd").FROM("test.w01f w01f").WHERE("w01f.kaisai_ymd = (" + sql_min.toString() + ")");
		SQL sql_sub = new SQL()
				.SELECT("w01f.keyjyocod keyjyocod")
				.SELECT("w01f.keykai keykai")
				.SELECT("w01f.keyday keyday")
				.SELECT("w01f.kaisai_ymd kaisai_ymd")
				.SELECT("w01f.keynen keynen")
				.SELECT("w01f.hyoji_jun hyoji_jun")
				.FROM("test.w01f w01f")
				.INNER_JOIN("(" + sql_yuko.toString() + ") yuko on w01f.yukoymd_3 = yuko.yukoymd" );

		return new SQL().SELECT_DISTINCT("j12.j12kym j12kym") // Event datej
				.SELECT("j12.j12kjc j12kjc") // Venue code
				.SELECT("c05.c05jyonm2 c05jyonm2") // Name
				.SELECT("j12.j12kaj j12kaj") // Round
				.SELECT("j12.j12ncj j12ncj") // Day
				.SELECT("j12.j12ora j12ora") // Race number
				.SELECT("j12.j12rnmry10mj j12rnmry10mj") // Race name abbreviation 10 chars
				.SELECT("nvl(c01.c01tunmin,' ') c01tunmin") // Track name
				.SELECT("j12.j12oldgrdcod j12oldgrdcod") // Grade code
				.SELECT("j12.j12kyr j12kyr") // Distance
				.SELECT("j12.j12racclc j12racclc") // Race category code
				.SELECT("j12.j12n2srajcod001 j12n2srajcod001") // "Race condition code 1"
				.SELECT("j12.j12n3srajcod002 j12n3srajcod002") // "Race condition code 2"
				.SELECT("j12.j12n4srajcod003 j12n4srajcod003") // "Race condition code 3"
				.SELECT("j12.j12n5urajcod004 j12n5urajcod004") // "Race condition code 4"
				.SELECT("j12.j12trn j12trn") // "Special race number"
				.SELECT("w01f.keynen keynen") // "Year"
				.SELECT("w01f.hyoji_jun hyoji_jun") // "Display order" (ascending)
				.SELECT("t06.tornum tornum") // "Special race number"
				.FROM("test.j12 j12") // [Special entry information provision]
				.INNER_JOIN("(" + sql_sub.toString() + ") w01f on " + w01f_join_condition) // [Event information]
				.INNER_JOIN("test.c05 c05 on " + c05_join_condition) // [Event information]
				.LEFT_OUTER_JOIN("test.c01 c01 on " + c01_join_condition)
				.LEFT_OUTER_JOIN("test.t06 t06 on " + t06_join_condition)
				.WHERE("(j12.j12oldgrdcod,j12.j12racclc) in ("
						+ "('A','11'),('A','12'),('A','13'),('A','14'),('A','18'),('A','19'),"
						+ "('B','11'),('B','12'),('B','13'),('B','14'),"
						+ "('C','11'),('C','12'),('C','13'),('C','14'),"
						+ "('D','11'),('D','12'),('D','13'),('D','14'))")
				.ORDER_BY("j12.j12kym", "w01f.hyoji_jun", "j12.j12ora").toString();
	}

	public String getDataOverseas() {
		final String w01f_join_condition = "j12.j12kjc = w01f.keyjyocod AND " + "j12.j12kym = w01f.kaisai_ymd AND "
				+ "j12.j12kaj = w01f.keykai AND " + "j12.j12ncj = w01f.keyday";
		final String c05_join_condition = "j12.j12kjc = c05.c05jyocod";
		final String c01_join_condition = "j12.j12trkcod = c01.c01keytrk";
		return new SQL().SELECT_DISTINCT("*").FROM("test.j12 j12") // [Special entry information provision]
				.INNER_JOIN("test.w01f w01f on " + w01f_join_condition) // [Event information]
				.INNER_JOIN("test.c05 c05 on " + c05_join_condition) // [Event information]
				.INNER_JOIN("test3.a09 a09 on j12.j12kym = a09.KAISAIYMD").LEFT_OUTER_JOIN("c01 c01 on " + c01_join_condition)
				.ORDER_BY("j12.j12kym", "w01f.hyoji_jun", "j12.j12ora").toString();
	}
	
	public String getOverSeas( ) {
		return new SQL()
				.SELECT("a09.kaisaiymd j12kym")
				.SELECT("a09.racename j12rnmry10mj")
				.SELECT("a09.grd j12oldgrdcod")
				.SELECT("a09.startdate")
				.SELECT("a09.enddate")
				.SELECT("'Overseas' c05jyonm2")
				.SELECT("'00' j12racclc")
				.SELECT("'0' tornum")
				.SELECT("'A' hyoji_jun")
				.FROM("test3.a09 a09")
				.WHERE("to_char(SYSDATE,'YYYYMMDDHH24MI') between a09.startdate and a09.enddate")
				.ORDER_BY("a09.kaisaiymd,a09.racename")
				.toString();
	}
}
