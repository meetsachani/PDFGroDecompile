package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.setting.g;
import org.json.JSONArray;

public class b {
    private static String a = "DomainReport";

    public static boolean a(g gVar, String str) {
        if (gVar == null) {
            return true;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            int K = gVar.K();
            JSONArray I = gVar.I();
            JSONArray H = gVar.H();
            if (H != null) {
                for (int i = 0; i < H.length(); i++) {
                    if (str.contains(H.getString(i))) {
                        return false;
                    }
                }
            }
            if (K != 2) {
                return true;
            }
            if (I != null) {
                for (int i2 = 0; i2 < I.length(); i2++) {
                    if (str.contains(I.getString(i2))) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e) {
            o0.b(a, e.getMessage());
            return true;
        }
    }
}
