package com.pgl.ssdk;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

public class n {
    public static String a(List<String> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        List<String> b2 = b(new ArrayList(new TreeSet(list)));
        return String.join("|", b2.subList(0, Math.min(b2.size(), 100)));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0075, code lost:
        r1.remove();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.util.List<java.lang.String> b(java.util.List<java.lang.String> r33) {
        /*
            if (r33 == 0) goto L_0x007c
            boolean r0 = r33.isEmpty()
            if (r0 != 0) goto L_0x007c
            java.lang.String r31 = "audience_network.dex"
            java.lang.String r32 = "-journal"
            java.lang.String r1 = "abc_"
            java.lang.String r2 = "$avd_hide_"
            java.lang.String r3 = "avd_hide_"
            java.lang.String r4 = "$avd_show_"
            java.lang.String r5 = "avd_show_"
            java.lang.String r6 = "m3_avd_"
            java.lang.String r7 = "$m3_avd_"
            java.lang.String r8 = "ic_mtrl_"
            java.lang.String r9 = "$mtrl_"
            java.lang.String r10 = "mtrl_"
            java.lang.String r11 = "btn_checkbox_"
            java.lang.String r12 = "bd_progress_"
            java.lang.String r13 = "bd_bg_"
            java.lang.String r14 = "btn_radio_"
            java.lang.String r15 = "pangle_"
            java.lang.String r16 = "anythink_"
            java.lang.String r17 = "mbridge_"
            java.lang.String r18 = "sig_"
            java.lang.String r19 = "klevin"
            java.lang.String r20 = "$applovin_"
            java.lang.String r21 = "applovin_"
            java.lang.String r22 = "ad_mob_"
            java.lang.String r23 = "admob_"
            java.lang.String r24 = "common_google_"
            java.lang.String r25 = "bigo_"
            java.lang.String r26 = "mobads_"
            java.lang.String r27 = "tapad_"
            java.lang.String r28 = "vivo_module_"
            java.lang.String r29 = "com_facebook_"
            java.lang.String r30 = "tt_"
            java.lang.String[] r0 = new java.lang.String[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32}
            java.util.Iterator r1 = r33.iterator()
        L_0x0050:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x007c
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            r3 = 0
        L_0x005d:
            r4 = 32
            if (r3 >= r4) goto L_0x0050
            r4 = r0[r3]
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 != 0) goto L_0x0079
            boolean r5 = r2.startsWith(r4)
            if (r5 != 0) goto L_0x0075
            boolean r4 = r2.endsWith(r4)
            if (r4 == 0) goto L_0x0079
        L_0x0075:
            r1.remove()
            goto L_0x0050
        L_0x0079:
            int r3 = r3 + 1
            goto L_0x005d
        L_0x007c:
            return r33
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.n.b(java.util.List):java.util.List");
    }
}
