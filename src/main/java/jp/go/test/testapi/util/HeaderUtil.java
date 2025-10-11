package jp.go.test.testapi.util;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.util.Collections;
import java.util.Locale;

public class HeaderUtil {
    public static HttpHeaders headers(){
        HttpHeaders headers = new HttpHeaders();
        headers.set("Accept-Language", "ja");
        return headers;
    }
}
