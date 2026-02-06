package com.bytedance.sdk.openadsdk.core.VH;

import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

public class vDE {
    private static Is Is;
    private String vDE;

    public static class Is {
        /* access modifiers changed from: private */
        public static final vDE Is = new vDE();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.EM();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String EM() {
        /*
            r1 = this;
            com.bytedance.sdk.openadsdk.core.VH.Is r0 = Is
            if (r0 == 0) goto L_0x000b
            java.lang.String r0 = r0.EM()
            if (r0 == 0) goto L_0x000b
            return r0
        L_0x000b:
            java.lang.String r0 = ""
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.VH.vDE.EM():java.lang.String");
    }

    public boolean Eq() {
        Is is = Is;
        if (is == null) {
            return false;
        }
        return is.vDE();
    }

    public void Is(String str) {
        Is is;
        if (!TextUtils.isEmpty(str) && (is = Is) != null) {
            is.Is(str);
        }
    }

    public int bTR() {
        Is is = Is;
        if (is != null) {
            return is.bTR();
        }
        return 1;
    }

    public String eV() {
        Is is = Is;
        return is != null ? is.eV() : "";
    }

    public long rJU() {
        Is is = Is;
        if (is != null) {
            return is.rJU();
        }
        return 0;
    }

    public void vDE(String str) {
        Is is;
        if (!TextUtils.isEmpty(str) && (is = Is) != null) {
            is.vDE(str);
        }
    }

    private vDE() {
        this.vDE = null;
        Is = new Is();
    }

    public static vDE vDE() {
        return Is.Is;
    }

    public void Is(Map<String, Object> map) {
        Is is = Is;
        if (is != null) {
            is.Is(map);
        }
    }

    public void Is() {
        Is is = Is;
        if (is != null) {
            is.Eq();
        }
    }

    public void Is(@NonNull String str, Map<String, Object> map) {
        Is is = Is;
        if (is != null) {
            is.Is(str, map);
        }
    }

    public Map<String, String> Is(String str, byte[] bArr) {
        Is is = Is;
        if (is != null) {
            return is.Is(str, bArr);
        }
        return new HashMap();
    }

    public void Is(MotionEvent motionEvent) {
        Is is = Is;
        if (is != null) {
            is.Is(motionEvent);
        }
    }
}
