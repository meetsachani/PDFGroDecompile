package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.Da;
import com.bytedance.sdk.openadsdk.activity.vDE;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.DaZ;
import com.bytedance.sdk.openadsdk.core.Tf;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;

public class Is {
    public static void Is(com.bytedance.sdk.openadsdk.core.model.Is is, int i, boolean z) {
        if (is != null && is.eV() != null && is.eV().size() > 0) {
            if (i >= is.eV().size()) {
                i = 0;
            }
            feP fep = is.eV().get(i);
            Context Is = uQ.Is();
            Is(fep, !TextUtils.isEmpty(z ? eAq.Is(Is).Is(fep) : EM.Is(Is).Is(fep)), z);
        }
    }

    public static void Is(final feP fep, final boolean z, final boolean z2) {
        Bm.vDE().post(new Runnable() {
            public void run() {
                feP fep = fep;
                if (fep != null && !fep.ij()) {
                    try {
                        Context Is2 = uQ.Is();
                        AdSlot yy = fep.yy();
                        if (yy != null) {
                            int vDE2 = eV.vDE();
                            if (vDE2 == 0 || vDE2 == 2) {
                                if (z2) {
                                    vZ.Is(Is2).Is(yy.getCodeId(), fep);
                                } else {
                                    eV.Is(Is2).Is(yy.getCodeId(), fep);
                                }
                            }
                            if (!z) {
                                return;
                            }
                            if (z2) {
                                vZ.Is(Is2).Is(yy);
                            } else {
                                eV.Is(Is2).Is(yy);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        });
    }

    public static boolean Is(final com.bytedance.sdk.openadsdk.component.reward.Is.Is is) {
        vDE vde;
        int i = 0;
        if (is == null) {
            return false;
        }
        Da da = is.Pal;
        if (da == null || da.Vf() == null) {
            vde = null;
        } else {
            vde = is.Pal.Vf();
            if (vde != null) {
                i = vde.SSI();
            }
        }
        boolean Is = Tf.Is(is.Vf, is.vDE, is.eV, is.EM ? 7 : 5, i);
        if (Is) {
            if (is.vDE != null) {
                DaZ.Is().Is(is.vDE, new DaZ.Is() {
                    public void Is() {
                        com.bytedance.sdk.openadsdk.core.eAq.EM.vDE vde;
                        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = is;
                        if (is != null && (vde = is.Ki) != null) {
                            vde.rJU();
                        }
                    }
                });
            }
            if (vde != null && vde.HO()) {
                vde.DaZ();
            }
        }
        return Is;
    }
}
