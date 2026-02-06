package com.bytedance.sdk.openadsdk.core.eAq.eV;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.Is.Is.Is.Eq.Eq;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.vDE.Is.bTR;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.EM.eV.vDE.PLq;
import com.bytedance.sdk.openadsdk.EM.eV.vDE.VH;
import com.bytedance.sdk.openadsdk.EM.eV.vDE.eAq;
import com.bytedance.sdk.openadsdk.EM.eV.vDE.nO;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import oOOO0O0O.o0O0OOoo.C3799HISPj7KHQ7;
import oOOO0O0O.o0O0OOoo.C3800Wja3o2vx62;
import oOOO0O0O.oOO0OO0O.Wja3o2vx62;
import org.json.JSONObject;

public class Is {
    public static final C3800Wja3o2vx62 Is = new Wja3o2vx62(21);

    /* access modifiers changed from: private */
    public static void Eq(Eq eq, feP fep, AdSlot adSlot) {
        if (Is(eq)) {
            com.bytedance.sdk.openadsdk.EM.eV.Is.Is.vDE((com.bytedance.sdk.openadsdk.EM.eV.vDE.Is<VH>) new com.bytedance.sdk.openadsdk.EM.eV.vDE.Is(fep, sp.Eq(adSlot.getDurationSlotType()), com.bytedance.sdk.openadsdk.EM.eV.Is.Is.Is(fep, (String) null, -1, eq), new VH(eq.YWK(), (long) eq.rJU())));
        }
    }

    private static boolean Is(Eq eq) {
        return true;
    }

    private static void vDE(Eq eq, feP fep, AdSlot adSlot) {
        if (Is(eq)) {
            com.bytedance.sdk.openadsdk.sWS.Eq.Is("load_video_start", new com.bytedance.sdk.openadsdk.EM.eV.vDE.Is(fep, sp.Eq(adSlot.getDurationSlotType()), com.bytedance.sdk.openadsdk.EM.eV.Is.Is.Is(fep, (String) null, -1, eq), new PLq(eq.YWK(), eq.vZ() ? eq.eAq() : (long) eq.rJU())));
        }
    }

    public static void Is(final Eq eq, C3799HISPj7KHQ7 hISPj7KHQ7) {
        AdSlot adSlot;
        feP fep;
        if ((eq.rJU() > 0 || eq.vZ()) && eq.ID() != -2) {
            boolean z = true;
            if (eq.ID() != 1) {
                eq.eV(6000);
                eq.rJU(6000);
                eq.bTR(6000);
                boolean z2 = eq.eV("material_meta") != null && (eq.eV("material_meta") instanceof feP);
                if (eq.eV("ad_slot") == null || !(eq.eV("ad_slot") instanceof AdSlot)) {
                    z = false;
                }
                if (!z2 || !z) {
                    fep = null;
                    adSlot = null;
                } else {
                    fep = (feP) eq.eV("material_meta");
                    AdSlot adSlot2 = (AdSlot) eq.eV("ad_slot");
                    vDE(eq, fep, adSlot2);
                    adSlot = adSlot2;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                final C3799HISPj7KHQ7 hISPj7KHQ72 = hISPj7KHQ7;
                final feP fep2 = fep;
                final AdSlot adSlot3 = adSlot;
                final long j = elapsedRealtime;
                final Eq eq2 = eq;
                final AnonymousClass1 r1 = new C3799HISPj7KHQ7() {
                    public void Is(Eq eq, int i) {
                        C3799HISPj7KHQ7 hISPj7KHQ7 = hISPj7KHQ72;
                        if (hISPj7KHQ7 != null) {
                            hISPj7KHQ7.Is(eq, i);
                        }
                        if (fep2 != null && adSlot3 != null) {
                            Is.vDE(eq2, fep2, adSlot3, SystemClock.elapsedRealtime() - j);
                        }
                    }

                    public void vDE(Eq eq, int i) {
                        AdSlot adSlot;
                        C3799HISPj7KHQ7 hISPj7KHQ7 = hISPj7KHQ72;
                        if (hISPj7KHQ7 != null) {
                            hISPj7KHQ7.Is(eq, i);
                        }
                        feP fep = fep2;
                        if (!(fep == null || (adSlot = adSlot3) == null)) {
                            Is.Eq(eq2, fep, adSlot);
                        }
                        eq2.uQ();
                    }

                    public void Is(Eq eq, int i, String str) {
                        C3799HISPj7KHQ7 hISPj7KHQ7 = hISPj7KHQ72;
                        if (hISPj7KHQ7 != null) {
                            hISPj7KHQ7.Is(eq, i, str);
                        }
                        if (fep2 != null && adSlot3 != null) {
                            Is.vDE(eq2, fep2, adSlot3, SystemClock.elapsedRealtime() - j, i, str);
                        }
                    }
                };
                if (!Is(eq.YWK())) {
                    if (hISPj7KHQ7 != null) {
                        hISPj7KHQ7.Is(eq, 404, "unexpected url: " + eq.YWK());
                    }
                    vDE(eq, fep, adSlot, SystemClock.elapsedRealtime() - elapsedRealtime, -1, "video url is invalid");
                    return;
                }
                AnonymousClass2 r13 = new Da("VideoPreload") {
                    public void run() {
                        try {
                            ((Wja3o2vx62) Is.Is).OooO0OO(uQ.Is(), eq, r1);
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                    }
                };
                if (jT.rJU()) {
                    jT.vDE((Da) r13);
                    return;
                } else {
                    r13.run();
                    return;
                }
            }
        }
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.Is(eq, 100);
        }
    }

    /* access modifiers changed from: private */
    public static void vDE(Eq eq, feP fep, AdSlot adSlot, long j, int i, String str) {
        if (Is(eq)) {
            String Eq = sp.Eq(adSlot.getDurationSlotType());
            JSONObject Is2 = com.bytedance.sdk.openadsdk.EM.eV.Is.Is.Is(fep, (String) null, -1, eq);
            nO nOVar = new nO();
            nOVar.Is(eq.YWK());
            nOVar.Is((long) eq.rJU());
            nOVar.vDE(j);
            nOVar.Is(i);
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            nOVar.vDE(str);
            nOVar.Eq("");
            com.bytedance.sdk.openadsdk.EM.eV.Is.Is.Is((com.bytedance.sdk.openadsdk.EM.eV.vDE.Is<nO>) new com.bytedance.sdk.openadsdk.EM.eV.vDE.Is(fep, Eq, Is2, nOVar));
        }
    }

    /* access modifiers changed from: private */
    public static void vDE(Eq eq, feP fep, AdSlot adSlot, long j) {
        if (Is(eq)) {
            String Eq = sp.Eq(adSlot.getDurationSlotType());
            JSONObject Is2 = com.bytedance.sdk.openadsdk.EM.eV.Is.Is.Is(fep, (String) null, -1, eq);
            eAq eaq = new eAq();
            eaq.Is(eq.YWK());
            eaq.Is((long) eq.rJU());
            eaq.vDE(j);
            if (eq.HO() == 1) {
                eaq.Eq(1);
            } else {
                eaq.Eq(0);
            }
            com.bytedance.sdk.openadsdk.sWS.Eq.Is("load_video_success", new com.bytedance.sdk.openadsdk.EM.eV.vDE.Is(fep, Eq, Is2, eaq));
        }
    }

    public static boolean Is(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.regionMatches(true, 0, "ws:", 0, 3)) {
            str = "http:" + str.substring(3);
        } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
            str = "https:" + str.substring(4);
        }
        if (bTR.Eq(str) != null) {
            return true;
        }
        return false;
    }
}
