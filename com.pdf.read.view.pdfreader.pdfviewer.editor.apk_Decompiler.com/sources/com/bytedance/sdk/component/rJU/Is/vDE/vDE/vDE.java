package com.bytedance.sdk.component.rJU.Is.vDE.vDE;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.rJU.Is.Da;
import com.bytedance.sdk.component.rJU.Is.EM.Is;
import com.bytedance.sdk.component.rJU.Is.Is.Is.bTR;
import com.bytedance.sdk.component.rJU.Is.rJU;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class vDE {
    public static rJU Is;

    private static String EM() {
        return C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), bTR.vDE, "/ad_log_event/");
    }

    public static void vDE() {
        if (Da.bTR().rJU() != null) {
            try {
                rJU Is2 = Is(Da.bTR().rJU());
                if (Is2 != null) {
                    Is2.Is(Uri.parse(EM() + "adLogStop"));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public String Eq() {
        return "ad_log_event";
    }

    public int Is(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    public int Is(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public Cursor Is(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public Uri Is(Uri uri, ContentValues contentValues) {
        return null;
    }

    public static rJU Is(Context context) {
        try {
            if (Is == null) {
                Is = Da.bTR().YWK().PLq();
            }
        } catch (Exception unused) {
        }
        return Is;
    }

    public static void Is() {
        if (Da.bTR().rJU() != null) {
            try {
                rJU Is2 = Is(Da.bTR().rJU());
                if (Is2 != null) {
                    Is2.Is(Uri.parse(EM() + "adLogStart"));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void Is(Is is) {
        if (is != null) {
            try {
                rJU Is2 = Is(Da.bTR().rJU());
                if (Is2 != null) {
                    String Is3 = com.bytedance.sdk.component.rJU.Is.Is.Is.rJU.Is(is.rJU());
                    Is2.Is(Uri.parse(EM() + "adLogDispatch?event=" + Is3));
                }
            } catch (Throwable th) {
                th.toString();
            }
        }
    }

    public static void Is(String str, List<String> list, boolean z, int i, String str2) {
        if (list != null && !list.isEmpty()) {
            try {
                StringBuilder sb = new StringBuilder();
                for (String Is2 : list) {
                    sb.append(com.bytedance.sdk.component.rJU.Is.Is.Is.rJU.Is(Is2));
                    sb.append(",");
                }
                String Is3 = com.bytedance.sdk.component.rJU.Is.Is.Is.rJU.Is(sb.toString());
                String str3 = "?did=" + String.valueOf(str) + "&track=" + String.valueOf(Is3) + "&replace=" + String.valueOf(z) + "&urlType=" + String.valueOf(i) + "&adId=" + str2;
                rJU Is4 = Is(Da.bTR().rJU());
                if (Is4 != null) {
                    Is4.Is(Uri.parse(EM() + "trackAdUrl" + str3));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void Is(String str, boolean z) {
        if (Da.bTR().YWK().rJU() != 0 || !TextUtils.isEmpty(str)) {
            try {
                rJU Is2 = Is(Da.bTR().rJU());
                if (Is2 != null) {
                    Is2.Is(Uri.parse(EM() + "trackAdFailed?did=" + String.valueOf(str) + "&triggerOnInit=" + z));
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x003a, code lost:
        if (r1.equals("adLogStop") == false) goto L_0x001c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String Is(android.net.Uri r13) {
        /*
            r12 = this;
            r0 = 1
            java.lang.String r1 = r13.getPath()
            java.lang.String r2 = "/"
            java.lang.String[] r1 = r1.split(r2)
            r2 = 2
            r1 = r1[r2]
            r1.getClass()
            java.lang.String r3 = "did"
            r4 = 0
            r5 = -1
            int r6 = r1.hashCode()
            switch(r6) {
                case -482705237: goto L_0x0048;
                case -171493183: goto L_0x003d;
                case 964299715: goto L_0x0034;
                case 1025736635: goto L_0x0029;
                case 1131732929: goto L_0x001e;
                default: goto L_0x001c;
            }
        L_0x001c:
            r2 = r5
            goto L_0x0052
        L_0x001e:
            java.lang.String r2 = "trackAdUrl"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0027
            goto L_0x001c
        L_0x0027:
            r2 = 4
            goto L_0x0052
        L_0x0029:
            java.lang.String r2 = "adLogDispatch"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0032
            goto L_0x001c
        L_0x0032:
            r2 = 3
            goto L_0x0052
        L_0x0034:
            java.lang.String r6 = "adLogStop"
            boolean r1 = r1.equals(r6)
            if (r1 != 0) goto L_0x0052
            goto L_0x001c
        L_0x003d:
            java.lang.String r2 = "adLogStart"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0046
            goto L_0x001c
        L_0x0046:
            r2 = r0
            goto L_0x0052
        L_0x0048:
            java.lang.String r2 = "trackAdFailed"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0051
            goto L_0x001c
        L_0x0051:
            r2 = r4
        L_0x0052:
            switch(r2) {
                case 0: goto L_0x00e2;
                case 1: goto L_0x00da;
                case 2: goto L_0x00d2;
                case 3: goto L_0x00b6;
                case 4: goto L_0x0057;
                default: goto L_0x0055;
            }
        L_0x0055:
            goto L_0x00f3
        L_0x0057:
            java.lang.String r6 = r13.getQueryParameter(r3)     // Catch:{ all -> 0x00f3 }
            java.lang.String r1 = "replace"
            java.lang.String r1 = r13.getQueryParameter(r1)     // Catch:{ all -> 0x00f3 }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch:{ all -> 0x00f3 }
            boolean r8 = r1.booleanValue()     // Catch:{ all -> 0x00f3 }
            java.lang.String r1 = "track"
            java.lang.String r1 = r13.getQueryParameter(r1)     // Catch:{ all -> 0x00f3 }
            java.lang.String r2 = "urlType"
            java.lang.String r2 = r13.getQueryParameter(r2)     // Catch:{ all -> 0x00f3 }
            java.lang.String r3 = "adId"
            java.lang.String r11 = r13.getQueryParameter(r3)     // Catch:{ all -> 0x00f3 }
            java.lang.String r13 = com.bytedance.sdk.component.rJU.Is.Is.Is.rJU.vDE(r1)     // Catch:{ all -> 0x00f3 }
            java.lang.String r1 = ","
            java.lang.String[] r13 = r13.split(r1)     // Catch:{ all -> 0x00f3 }
            int r1 = r13.length     // Catch:{ all -> 0x00f3 }
            if (r1 <= 0) goto L_0x00f3
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch:{ all -> 0x00f3 }
            r7.<init>()     // Catch:{ all -> 0x00f3 }
            int r1 = r13.length     // Catch:{ all -> 0x00f3 }
            r3 = r4
        L_0x008f:
            if (r3 >= r1) goto L_0x00a2
            r5 = r13[r3]     // Catch:{ all -> 0x00f3 }
            java.lang.String r5 = com.bytedance.sdk.component.rJU.Is.Is.Is.rJU.vDE(r5)     // Catch:{ all -> 0x00f3 }
            boolean r9 = android.text.TextUtils.isEmpty(r5)     // Catch:{ all -> 0x00f3 }
            if (r9 != 0) goto L_0x00a0
            r7.add(r5)     // Catch:{ all -> 0x00f3 }
        L_0x00a0:
            int r3 = r3 + r0
            goto L_0x008f
        L_0x00a2:
            boolean r13 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x00ac }
            if (r13 != 0) goto L_0x00ac
            int r4 = java.lang.Integer.parseInt(r2)     // Catch:{ Exception -> 0x00ac }
        L_0x00ac:
            r10 = r4
            com.bytedance.sdk.component.rJU.Is.rJU.vDE r5 = com.bytedance.sdk.component.rJU.Is.rJU.Is.Is()     // Catch:{ all -> 0x00f3 }
            r9 = 0
            r5.Is(r6, r7, r8, r9, r10, r11)     // Catch:{ all -> 0x00f3 }
            goto L_0x00f3
        L_0x00b6:
            java.lang.String r0 = "event"
            java.lang.String r13 = r13.getQueryParameter(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r13)
            if (r0 != 0) goto L_0x00f3
            java.lang.String r13 = com.bytedance.sdk.component.rJU.Is.Is.Is.rJU.vDE(r13)
            com.bytedance.sdk.component.rJU.Is.EM.Is r13 = com.bytedance.sdk.component.rJU.Is.EM.Is.Is.Eq((java.lang.String) r13)
            if (r13 == 0) goto L_0x00f3
            com.bytedance.sdk.component.rJU.Is.EM r0 = com.bytedance.sdk.component.rJU.Is.EM.Is
            r0.Is((com.bytedance.sdk.component.rJU.Is.EM.Is) r13)
            goto L_0x00f3
        L_0x00d2:
            com.bytedance.sdk.component.rJU.Is.Da r13 = com.bytedance.sdk.component.rJU.Is.Da.bTR()
            r13.PLq()
            goto L_0x00f3
        L_0x00da:
            com.bytedance.sdk.component.rJU.Is.Da r13 = com.bytedance.sdk.component.rJU.Is.Da.bTR()
            r13.VH()
            goto L_0x00f3
        L_0x00e2:
            java.lang.String r0 = r13.getQueryParameter(r3)
            java.lang.String r1 = "triggerOnInit"
            boolean r13 = r13.getBooleanQueryParameter(r1, r4)
            com.bytedance.sdk.component.rJU.Is.rJU.vDE r1 = com.bytedance.sdk.component.rJU.Is.rJU.Is.Is()
            r1.Is(r0, r13)
        L_0x00f3:
            r13 = 0
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.rJU.Is.vDE.vDE.vDE.Is(android.net.Uri):java.lang.String");
    }
}
