package com.bytedance.sdk.component.rJU.Is.vDE.vDE;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.rJU.Is.Da;
import com.bytedance.sdk.component.rJU.Is.Is.Is.bTR;
import com.bytedance.sdk.component.rJU.Is.Is.Is.rJU;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class Is {
    private static String EM() {
        return C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), bTR.vDE, "/ad_log_event/");
    }

    private static ContentResolver Eq() {
        try {
            if (Da.bTR().rJU() != null) {
                return Da.bTR().rJU().getContentResolver();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void Is() {
        if (Da.bTR().rJU() != null) {
            try {
                ContentResolver Eq = Eq();
                if (Eq != null) {
                    Eq.getType(Uri.parse(EM() + "adLogStart"));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void vDE() {
        if (Da.bTR().rJU() != null) {
            try {
                ContentResolver Eq = Eq();
                if (Eq != null) {
                    Eq.getType(Uri.parse(EM() + "adLogStop"));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void Is(com.bytedance.sdk.component.rJU.Is.EM.Is is) {
        if (is != null) {
            try {
                ContentResolver Eq = Eq();
                if (Eq != null) {
                    String Is = rJU.Is(is.rJU());
                    Eq.getType(Uri.parse(EM() + "adLogDispatch?event=" + Is));
                }
            } catch (Throwable th) {
                th.toString();
            }
        }
    }

    public static void Is(String str, List<String> list, boolean z) {
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty()) {
            try {
                StringBuilder sb = new StringBuilder();
                for (String Is : list) {
                    sb.append(rJU.Is(Is));
                    sb.append(",");
                }
                String Is2 = rJU.Is(sb.toString());
                String str2 = "?did=" + String.valueOf(str) + "&track=" + String.valueOf(Is2) + "&replace=" + String.valueOf(z);
                ContentResolver Eq = Eq();
                if (Eq != null) {
                    Eq.getType(Uri.parse(EM() + "trackAdUrl" + str2));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void Is(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                ContentResolver Eq = Eq();
                if (Eq != null) {
                    Eq.getType(Uri.parse(EM() + "trackAdFailed?did=" + String.valueOf(str)));
                }
            } catch (Throwable unused) {
            }
        }
    }
}
