package jp.go.test.testapi.util;

import java.util.Arrays;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;

public class ConvertUtil {
    static final String hiragana = "あいうえおかきくけこさしすせそたちつてとN-soundsH-soundsまみむめもやゆよR-soundsわをんがぎぐげござじずぜぞだぢづでどばびぶべぼぱぴぷぺぽぁぃぅぇぉっゃゅょ";
    static final String katakana = "アイウエオカキクケコサシスセソタチツテトナニヌネノハヒフヘホマミムメモヤユヨラリルレロワヲンガギグゲゴザジズゼゾダヂヅデドバビブベボパピプペポァィゥェォッャュョ";
    static final String kana = "ｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜｦﾝ";

    public static String toKana(String str) {
        if (str.length() == 0) {
            return str;
        }
        String[] input = str.split("");
        return Arrays.stream(input).map(c -> {
            int i = hiragana.indexOf(c);
            if (i < 0) {
                return c;
            }
            return katakana.substring(i, i + 1);
        }).collect(Collectors.joining());
    }

    public static String getInitial(String name) {
        if (StringUtils.isEmpty(name)) {
            return "　";
        }
        return toHiragana(name.substring(0, 1));
    }

    public static String toHiragana(String str) {
        int i = kana.indexOf(str);
        if (i < 0) {
            return "　";
        }
        return hiragana.substring(i, i + 1);
    }

}
