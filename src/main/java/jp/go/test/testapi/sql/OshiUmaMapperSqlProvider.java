package jp.go.test.testapi.sql;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.jdbc.SQL;

public class OshiUmaMapperSqlProvider {
    public String select(@Param("bna") String bna, @Param("ewtkbc") String[] ewtkbc, @Param("sex") String[] sex,
            @Param("del") String[] del, @Param("userid") String userid, String opt) {
        SQL baseSql = new SQL()
                .SELECT("j01.j01bna")
                .SELECT("j01.j01blr")
                .SELECT("j01.j01sexcod")
                .SELECT("j01.j01ewtkbc")
                .SELECT("SUBSTR(j01.j01bdy,1,4) birthyear")
                .SELECT("SUBSTR(j01.j01bnmymd,1,4) delyear")
                .SELECT("w05.w05tyn")
                .SELECT("w05.w05wkb")
                .SELECT("j01.j01rahmaskbn")
                .SELECT("h01.h01bnasort")
                .SELECT("a10.blr")
                .FROM("test.j01 j01")
                .LEFT_OUTER_JOIN("test.w05 w05 on SUBSTR(j01.j01tyc,2,4) = w05.w05keytyc")
                .LEFT_OUTER_JOIN("test.h01 h01 on j01.j01blr = h01.h01blr")
                .LEFT_OUTER_JOIN("test3.a10 a10 on j01.j01blr = a10.blr and a10.userid = #{userid}");

        if ("0".equals(opt)) {
            baseSql = baseSql.WHERE("j01.j01bna like #{bna} || '%'");
        } else if ("1".equals(opt)) {
            baseSql = baseSql.WHERE("RTRIM(j01.j01bna,'　 ') like '%' || #{bna}");
        } else {
            baseSql = baseSql.WHERE("j01.j01bna like '%' || #{bna} || '%'");
        }
        if (ewtkbc.length > 0) {
            String inParams = getInPhraseParamString(ewtkbc, "ewtkbc");
            baseSql = baseSql.WHERE(String.format("j01.j01ewtkbc in (%s)", inParams));
        }
        if (sex.length > 0) {
            String inParams = getInPhraseParamString(sex, "sex");
            baseSql = baseSql.WHERE(String.format("j01.j01sexcod in (%s)", inParams));
        }
        if (del.length > 0) {
            String inParams = getInPhraseParamString(del, "del");
            baseSql = baseSql.WHERE(String.format("j01.j01rahmaskbn in (%s)", inParams));
        }
        baseSql = baseSql.WHERE(
                "(j01.j01bnmymd is NULL or j01.j01bnmymd in ('        ','00000000') or j01.j01bnmymd > '19991231')");
        baseSql = baseSql.ORDER_BY(" NVL(h01.h01bnasort, j01.j01bna)", "j01.j01bdy DESC");

        System.out.println(baseSql.toString());
        return baseSql.toString();
    }

    public String selectA10(@Param("userid") String userid) {
        String subSql = new SQL()
                .SELECT("w02rahblr")
                .SELECT("COUNT(1) count")
                .FROM("test.w02 w02")
                .INNER_JOIN(
                        "test.w01 w01 on w02.w02keyjyocod = w01.w01keyjyocod and w02.w02keynen = w01.w01keynen and w02.w02keykai = w01.w01keykai and w02.w02keyday = w01.w01keyday and w02.w02keyrcenum = w01.w01keyrcenum and w01.w01ymd >= TO_CHAR(SYSDATE,'YYYYMMDD')")
                // .INNER_JOIN(
                // "test.w01f w01f on w01.w01keyjyocod = w01f.keyjyocod and w01.w01keynen =
                // w01f.keynen and w01.w01keykai = w01f.keykai and w01.w01keyday = w01f.keyday
                // and w01.w01ymd <= w01f.yukoymd_2")
                .GROUP_BY("w02rahblr")

                .toString();

        SQL baseSql = new SQL()
                .SELECT("j01.j01bna")
                .SELECT("j01.j01blr")
                .SELECT("j01.j01sexcod")
                .SELECT("j01.j01ewtkbc")
                .SELECT("SUBSTR(j01.j01bdy,1,4) birthyear")
                .SELECT("SUBSTR(j01.j01bnmymd,1,4) delyear")
                .SELECT("j01.j01rahmaskbn")
                .SELECT("j01zkyflg")
                .SELECT("w05.w05tyn")
                .SELECT("w05.w05wkb")
                .SELECT("h01.h01bnasort")
                .SELECT("NVL(w02.count,0) count")
                .FROM("test3.a10 a10")
                .INNER_JOIN("test.j01 j01 on a10.blr = j01.j01blr")
                .LEFT_OUTER_JOIN("test.w05 w05 on SUBSTR(j01.j01tyc,2,4) = w05.w05keytyc")
                .LEFT_OUTER_JOIN("test.h01 h01 on j01.j01blr = h01.h01blr")
                .LEFT_OUTER_JOIN("(" + subSql + ") w02 on SUBSTR(j01.j01blr,3,8) = w02.w02rahblr")
                .WHERE("a10.userid = #{userid}")
                .ORDER_BY(" NVL(h01.h01bnasort, j01.j01bna)", "j01.j01bdy DESC");
        return baseSql.toString();
    }

    public String selectA12() {
        return new SQL()
                .SELECT("a12.rnknum")
                .SELECT("a12.blr")
                .SELECT("a12.bna")
                .SELECT("a12.totalcount")
                .SELECT("a12.weekdif")
                .FROM("test3.a12 a12")
                .WHERE("a12.registdate = (select max(a12.registdate) from test3.a12)")
                .WHERE("TO_NUMBER(a12.rnknum,'FM0000000000') <= 10")
                .ORDER_BY("a12.rnknum", "a12.bna")
                .toString();
    }

    public String selectA12W() {
        return new SQL()
                .SELECT("a12.rnknum")
                .SELECT("a12.blr")
                .SELECT("a12.bna")
                .SELECT("a12.totalcount")
                .SELECT("a12.weekdif")
                .SELECT("rank() over (order by a12.weekdif desc) rank")
                .FROM("test3.a12 a12")
                .WHERE("a12.registdate = (select max(a12.registdate) from test3.a12)")
                .ORDER_BY("a12.weekdif DESC", "a12.bna")
                .toString() + " FETCH FIRST 20 ROWS ONLY";
    }

    public String insertA10(@Param("userid") String userid, @Param("blr") String blr) {
        SQL sql = new SQL()
                .INSERT_INTO("test3.a10")
                .VALUES("userid", "#{userid}")
                .VALUES("blr", "#{blr}")
                .VALUES("registdate", "TO_CHAR(SYSDATE,'YYYYMMDD')")
                .VALUES("updtimestamp", "SYSTIMESTAMP");
        return sql.toString();
    }

    public String deleteA10(@Param("userid") String userid, @Param("blr") String blr) {
        SQL sql = new SQL()
                .DELETE_FROM("test3.a10")
                .WHERE("userid = #{userid}")
                .WHERE("blr = #{blr}");
        return sql.toString();
    }

    private String getInPhraseParamString(String[] values, String paramName) {
        String paramString = "";
        for (int i = 0; i < values.length; i++) {
            if (i != 0) {
                paramString += ",";
            }
            paramString += String.format("#{%s[%s]}", paramName, i);
        }
        return paramString;
    }
}
