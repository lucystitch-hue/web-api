package jp.go.test.testapi.util;

public class ConvertLongUtil {
	public static long convertToLong(Object object) {
		if (object instanceof Number) {
			return ((Number) object).longValue();
		} else if (object instanceof String) {
			try {
				return Long.parseLong((String) object);
			} catch (NumberFormatException e) {
			}
		}
		return 0;
	}
}
