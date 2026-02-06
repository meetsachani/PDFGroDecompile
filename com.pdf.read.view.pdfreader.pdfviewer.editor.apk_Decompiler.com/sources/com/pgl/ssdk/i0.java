package com.pgl.ssdk;

import android.text.TextUtils;
import java.util.ArrayList;

public class i0 {
    public static String a(String str) {
        String[] b2 = b(str);
        ArrayList arrayList = new ArrayList();
        if (b2 != null && b2.length > 0) {
            for (String str2 : b2) {
                try {
                    Class.forName(str2);
                    arrayList.add(str2);
                } catch (ClassNotFoundException unused) {
                }
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList.toString();
        }
        return null;
    }

    public static String[] b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.split("//");
        }
        return null;
    }
}
