package com.bytedance.sdk.openadsdk.EM;

import com.bytedance.sdk.openadsdk.EM.Eq.Is;
import com.ironsource.m5;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class vDE {
    public static final String EM = Is.C0063Is.EM;
    public static final String Eq = Is.C0063Is.Eq;
    public static final String Is = Is.C0063Is.Is;
    public static final Set<String> bTR = new HashSet(Arrays.asList(new String[]{"click", m5.v, "insight_log"}));
    public static final String eV = Is.C0063Is.eV;
    public static final String rJU = Is.C0063Is.rJU;
    public static final String vDE = Is.C0063Is.vDE;

    public static class Is {
        public static String EM = "saLandingPageLinks";
        public static String Eq = "direct";
        public static String Is = "openDetailPage";
        public static String vDE = "openAdLandPageLinks";
    }

    /* renamed from: com.bytedance.sdk.openadsdk.EM.vDE$vDE  reason: collision with other inner class name */
    public static class C0065vDE {
        public static int Eq = 100;
        public static int Is = 1;
        public static int vDE = 2;
    }

    public static boolean Is(String str) {
        return "embeded_ad".equals(str) || "banner_ad".equals(str) || "interaction".equals(str) || "slide_banner_ad".equals(str);
    }
}
