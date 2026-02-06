package com.bytedance.sdk.openadsdk.rJU;

import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.Eq;
import com.ironsource.d9;

public class Is {
    private static volatile Is Is;
    /* access modifiers changed from: private */
    public boolean Bm;
    /* access modifiers changed from: private */
    public int[] Da;
    /* access modifiers changed from: private */
    public boolean EM;
    /* access modifiers changed from: private */
    public boolean Eq;
    /* access modifiers changed from: private */
    public boolean PLq;
    /* access modifiers changed from: private */
    public int[] VH;
    /* access modifiers changed from: private */
    public boolean YWK;
    /* access modifiers changed from: private */
    public int[] bTR;
    /* access modifiers changed from: private */
    public int[] eAq;
    /* access modifiers changed from: private */
    public int[] eV;
    /* access modifiers changed from: private */
    public boolean nO;
    /* access modifiers changed from: private */
    public int[] rJU;
    /* access modifiers changed from: private */
    public int sWS;
    /* access modifiers changed from: private */
    public boolean uQ;
    /* access modifiers changed from: private */
    public boolean vDE;
    /* access modifiers changed from: private */
    public boolean vZ;

    private Is() {
        vDE();
    }

    public boolean Bm() {
        return this.nO;
    }

    public boolean ID() {
        return this.uQ;
    }

    public int[] PLq() {
        return this.bTR;
    }

    public int[] YWK() {
        return this.eAq;
    }

    public int[] eAq() {
        return this.Da;
    }

    public int[] nO() {
        return this.rJU;
    }

    public boolean sWS() {
        return this.PLq;
    }

    public boolean uQ() {
        return this.vZ;
    }

    public int[] vZ() {
        return this.VH;
    }

    public boolean Da() {
        return this.EM;
    }

    public int[] VH() {
        return this.eV;
    }

    public boolean bTR() {
        return this.Eq;
    }

    public int EM() {
        return this.sWS;
    }

    public boolean eV() {
        return this.YWK;
    }

    public boolean rJU() {
        return this.vDE;
    }

    /* access modifiers changed from: private */
    public int[] Eq(String[] strArr) {
        int length = strArr.length;
        int[] iArr = new int[length];
        int i = 0;
        for (String parseInt : strArr) {
            try {
                int parseInt2 = Integer.parseInt(parseInt);
                iArr[i] = parseInt2;
                if (parseInt2 > 0) {
                    i++;
                }
            } catch (NumberFormatException unused) {
            }
        }
        if (i == length) {
            return iArr;
        }
        int[] iArr2 = new int[i];
        System.arraycopy(iArr, 0, iArr2, 0, i);
        return iArr2;
    }

    public void vDE() {
        Bm.vDE().post(new Runnable() {
            public void run() {
                boolean unused = Is.this.Bm = com.bytedance.sdk.openadsdk.feP.Is.Is("feature_switch", false);
                if (Is.this.Bm) {
                    try {
                        boolean unused2 = Is.this.uQ = com.bytedance.sdk.openadsdk.feP.Is.Is("exclude_banner_native", false);
                        int unused3 = Is.this.sWS = com.bytedance.sdk.openadsdk.feP.Is.Is("feature_timer_interval", 10000);
                        boolean unused4 = Is.this.YWK = com.bytedance.sdk.openadsdk.feP.Is.Is("enable_feature_cids", true);
                        String[] split = com.bytedance.sdk.openadsdk.feP.Is.Is("pag_ad_show_cnt", "1,3,5&session").split(d9.i.c);
                        String[] split2 = com.bytedance.sdk.openadsdk.feP.Is.Is("pag_ad_click_cnt", "1,3,5&session").split(d9.i.c);
                        String[] split3 = com.bytedance.sdk.openadsdk.feP.Is.Is("pag_video_play_cnt", "1,3,5&session").split(d9.i.c);
                        String[] split4 = com.bytedance.sdk.openadsdk.feP.Is.Is("pag_dislike_cnt", "1,3,5session").split(",");
                        Is is = Is.this;
                        boolean unused5 = is.vDE = is.Is(split);
                        Is is2 = Is.this;
                        boolean unused6 = is2.Eq = is2.Is(split2);
                        Is is3 = Is.this;
                        boolean unused7 = is3.EM = is3.Is(split3);
                        Is is4 = Is.this;
                        int[] unused8 = is4.eV = is4.vDE(split);
                        Is is5 = Is.this;
                        int[] unused9 = is5.rJU = is5.vDE(split2);
                        Is is6 = Is.this;
                        int[] unused10 = is6.bTR = is6.vDE(split3);
                        Is is7 = Is.this;
                        int[] unused11 = is7.eAq = is7.Eq(split4);
                        String[] split5 = com.bytedance.sdk.openadsdk.feP.Is.Is("pag_landingPage_stay_time", "1,3,5&session").split(d9.i.c);
                        String[] split6 = com.bytedance.sdk.openadsdk.feP.Is.Is("pag_video_stay_time", "1,3,5&session").split(d9.i.c);
                        Is is8 = Is.this;
                        boolean unused12 = is8.nO = is8.Is(split5);
                        Is is9 = Is.this;
                        boolean unused13 = is9.PLq = is9.Is(split6);
                        Is is10 = Is.this;
                        int[] unused14 = is10.Da = is10.vDE(split5);
                        Is is11 = Is.this;
                        int[] unused15 = is11.VH = is11.vDE(split6);
                        boolean unused16 = Is.this.vZ = com.bytedance.sdk.openadsdk.feP.Is.Is("pag_video_30p_session", true);
                    } catch (Throwable unused17) {
                    }
                }
            }
        });
    }

    /* access modifiers changed from: private */
    public int[] vDE(String[] strArr) {
        if (strArr.length > 0) {
            return Eq(strArr[0].split(","));
        }
        return new int[0];
    }

    public static Is Is() {
        if (Is == null) {
            synchronized (Eq.class) {
                try {
                    if (Is == null) {
                        Is = new Is();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    public boolean Eq() {
        return this.Bm;
    }

    /* access modifiers changed from: private */
    public boolean Is(String[] strArr) {
        if (strArr.length == 2) {
            return "session".equals(strArr[1]);
        }
        if (strArr.length == 1) {
            return "session".equals(strArr[0]);
        }
        return false;
    }
}
