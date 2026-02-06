package org.bouncycastle.est;

import java.util.HashMap;
import java.util.Map;

class HttpUtil$Headers extends HashMap<String, String[]> {
    private static final String EMPTY = "";

    private String actualKey(String str) {
        if (containsKey(str)) {
            return str;
        }
        for (String str2 : keySet()) {
            if (str.equalsIgnoreCase(str2)) {
                return str2;
            }
        }
        return null;
    }

    private String[] copy(String[] strArr) {
        int length = strArr.length;
        String[] strArr2 = new String[length];
        System.arraycopy(strArr, 0, strArr2, 0, length);
        return strArr2;
    }

    private boolean hasHeader(String str) {
        return actualKey(str) != null;
    }

    public void add(String str, String str2) {
        String[] strArr;
        String[] strArr2 = (String[]) get(str);
        if (strArr2 == null) {
            strArr = new String[]{str2};
        } else {
            int length = strArr2.length;
            String[] strArr3 = new String[(length + 1)];
            System.arraycopy(strArr2, 0, strArr3, 0, length);
            strArr3[length] = str2;
            strArr = strArr3;
        }
        put(str, strArr);
    }

    public Object clone() {
        HttpUtil$Headers httpUtil$Headers = new HttpUtil$Headers();
        for (Map.Entry entry : entrySet()) {
            httpUtil$Headers.put((String) entry.getKey(), copy((String[]) entry.getValue()));
        }
        return httpUtil$Headers;
    }

    public void ensureHeader(String str, String str2) {
        if (!containsKey(str)) {
            set(str, str2);
        }
    }

    public String getFirstValue(String str) {
        String[] values = getValues(str);
        if (values == null || values.length <= 0) {
            return null;
        }
        return values[0];
    }

    public String getFirstValueOrEmpty(String str) {
        String[] values = getValues(str);
        return (values == null || values.length <= 0) ? "" : values[0];
    }

    public String[] getValues(String str) {
        String actualKey = actualKey(str);
        if (actualKey == null) {
            return null;
        }
        return (String[]) get(actualKey);
    }

    public void set(String str, String str2) {
        put(str, new String[]{str2});
    }
}
