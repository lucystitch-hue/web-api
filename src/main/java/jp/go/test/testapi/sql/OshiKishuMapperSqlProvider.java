package jp.go.test.testapi.sql;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.jdbc.SQL;

public class OshiKishuMapperSqlProvider {
    public String select(@Param("userid") String userid) {
        SQL baseSql = new SQL()
                .SELECT("w04.w04keyjcc")
                .SELECT("w04.w04jon")
                .SELECT("w04.w04masflg")
                .SELECT("w04.w04joewkb")
                .SELECT("w04.w04phg")
                .SELECT("a11.joccode")
                .FROM("test.w04 w04")
                .LEFT_OUTER_JOIN("test.w042 w042 on w04.w04keyjcc = w042.w04keyjcc")
                .LEFT_OUTER_JOIN("test3.a11 a11 on w04.w04keyjcc = a11.joccode and a11.userid = #{userid}");

        baseSql = baseSql.WHERE("w04.w04masflg = '0'");
        baseSql = baseSql.WHERE("w04.w04joewkb in ('1','2')");
        baseSql = baseSql.WHERE("w042.w04mkhyjymd <= TO_CHAR(SYSDATE, 'YYYYMMDD')");
        baseSql = baseSql.ORDER_BY("w04.w04phg");
        return baseSql.toString();
    }

    public String selectA11(@Param("userid") String userid) {
        SQL baseSql = new SQL()
                .SELECT("w04.w04keyjcc")
                .SELECT("w04.w04jon")
                .SELECT("w04.w04masflg")
                .SELECT("w04.w04joewkb")
                .SELECT("w04.w04phg")
                .SELECT("a11.joccode")
                .FROM("test3.a11 a11")
                .INNER_JOIN("test.w04 w04 on a11.joccode = w04.w04keyjcc")
                .WHERE("a11.userid = #{userid}")
                .ORDER_BY("w04.w04phg");
        return baseSql.toString();
    }

    public String insertA11(@Param("userid") String userid, @Param("joccode") String joccode) {
        SQL sql = new SQL()
                .INSERT_INTO("test3.a11")
                .VALUES("userid", "#{userid}")
                .VALUES("joccode", "#{joccode}")
                .VALUES("registdate", "TO_CHAR(SYSDATE,'YYYYMMDD')")
                .VALUES("updtimestamp", "SYSTIMESTAMP");
        return sql.toString();
    }

    public String deleteA11(@Param("userid") String userid, @Param("joccode") String joccode) {
        SQL sql = new SQL()
                .DELETE_FROM("test3.a11")
                .WHERE("userid = #{userid}")
                .WHERE("joccode = #{joccode}");
        return sql.toString();
    }

}
