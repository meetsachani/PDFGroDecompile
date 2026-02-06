package com.bytedance.sdk.openadsdk.Xfp;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.eAq;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.sp;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Is {
    private static int Is(int i) {
        int i2 = 2;
        if (i != 2) {
            i2 = 3;
            if (i != 3) {
                i2 = 4;
                if (i != 4) {
                    i2 = 5;
                    if (i == 5 || i == 15) {
                        return i2;
                    }
                    return -1;
                }
            }
        }
        return i2;
    }

    public static List<String> Is(List<String> list, boolean z) {
        String Is = eAq.Is(uQ.Is());
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it2 = list.iterator();
        while (it2.hasNext()) {
            String next = it2.next();
            if (next.contains("{TS}") || next.contains("__TS__")) {
                long currentTimeMillis = System.currentTimeMillis();
                next = next.replace("{TS}", String.valueOf(currentTimeMillis)).replace("__TS__", String.valueOf(currentTimeMillis));
            }
            if ((next.contains("{UID}") || next.contains("__UID__")) && !TextUtils.isEmpty(Is)) {
                next = next.replace("{UID}", Is).replace("__UID__", Is);
            }
            if (z) {
                next = Is(next);
            }
            arrayList.add(next);
        }
        return arrayList;
    }

    private static String Is(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return str.replace("[ss_random]", String.valueOf(new SecureRandom().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
        } catch (Exception e) {
            ySz.Eq("TrackAdUrlUtils", e.getMessage());
            return str;
        }
    }

    public static List<String> Is(List<String> list, boolean z, feP fep) {
        String Is = eAq.Is(uQ.Is());
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it2 = list.iterator();
        while (it2.hasNext()) {
            String next = it2.next();
            if (next.contains("{TS}") || next.contains("__TS__")) {
                long currentTimeMillis = System.currentTimeMillis();
                next = next.replace("{TS}", String.valueOf(currentTimeMillis)).replace("__TS__", String.valueOf(currentTimeMillis));
            }
            if ((next.contains("{UID}") || next.contains("__UID__")) && !TextUtils.isEmpty(Is)) {
                next = next.replace("{UID}", Is).replace("__UID__", Is);
            }
            if (next.contains("__CID__") && fep != null && !TextUtils.isEmpty(fep.GVh())) {
                next = next.replace("__CID__", fep.GVh());
            }
            if (next.contains("__CTYPE__") && fep != null) {
                next = next.replace("__CTYPE__", String.valueOf(Is(fep.sLi())));
            }
            if (next.contains("__GAID__")) {
                next = next.replace("__GAID__", com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().vDE());
            }
            if (next.contains("__OS__")) {
                next = next.replace("__OS__", "0");
            }
            if (next.contains("__UA1__")) {
                next = next.replace("__UA1__", URLEncoder.encode(sp.EM()));
            }
            if (z) {
                next = Is(next);
            }
            arrayList.add(next);
        }
        return arrayList;
    }
}
