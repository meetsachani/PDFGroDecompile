package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.zN;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.EM.Is;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.common.rJU;
import com.bytedance.sdk.openadsdk.component.eV.vDE;
import com.bytedance.sdk.openadsdk.component.rJU;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.Da;
import com.bytedance.sdk.openadsdk.core.model.Eq;
import com.bytedance.sdk.openadsdk.core.model.Xfp;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.ySz;
import com.bytedance.sdk.openadsdk.utils.Zgl;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.concurrent.atomic.AtomicBoolean;

public class bTR implements zN.Is {
    private int Da;
    private final AtomicBoolean EM = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    public final rJU Eq;
    private final Context Is;
    private boolean PLq;
    /* access modifiers changed from: private */
    public volatile int VH = 0;
    private PAGAppOpenAdLoadListener bTR;
    /* access modifiers changed from: private */
    public int eV = 0;
    /* access modifiers changed from: private */
    public final com.bytedance.sdk.openadsdk.core.model.zN nO = new com.bytedance.sdk.openadsdk.core.model.zN();
    /* access modifiers changed from: private */
    public AdSlot rJU;
    private final ySz<Is> vDE;

    public bTR(Context context) {
        if (context != null) {
            this.Is = context.getApplicationContext();
        } else {
            this.Is = uQ.Is();
        }
        this.vDE = uQ.Eq();
        this.Eq = rJU.Is(this.Is);
    }

    private void vDE(@NonNull final AdSlot adSlot) {
        final Zgl vDE2 = Zgl.vDE();
        this.VH = 1;
        Xfp xfp = new Xfp();
        xfp.PLq = this.nO;
        xfp.EM = 1;
        xfp.VH = 2;
        this.vDE.Is(adSlot, xfp, 3, new ySz.Is() {
            public void Is(int i, String str) {
                int unused = bTR.this.VH = 3;
                bTR.this.Is(new vDE(2, 100, i, str));
            }

            public void Is(final com.bytedance.sdk.openadsdk.core.model.Is is, Eq eq) {
                int unused = bTR.this.VH = 2;
                if (is == null || is.eV() == null || is.eV().size() == 0) {
                    int unused2 = bTR.this.VH = 3;
                    bTR.this.Is(new vDE(2, 100, (int) Sdk$SDKError.Reason.AD_SERVER_ERROR_VALUE, Da.Is(Sdk$SDKError.Reason.AD_SERVER_ERROR_VALUE)));
                    eq.Is(-3);
                    Eq.Is(eq);
                    return;
                }
                final feP fep = is.eV().get(0);
                long qeX = fep.qeX();
                bTR.this.nO.vDE = qeX;
                boolean bTR = feP.bTR(fep);
                if (fep.Xfp()) {
                    bTR.this.Is(new vDE(1, 100, fep, is));
                } else if (bTR || fep.ij()) {
                    bTR.this.Is(new vDE(1, 100, fep, is));
                    if (feP.eV(fep)) {
                        bTR.this.Is(fep, adSlot, false, is);
                    } else {
                        bTR.this.Is(fep, false, is);
                    }
                } else {
                    if (feP.eV(fep)) {
                        int PLq = uQ.EM().PLq();
                        if (PLq == 1 || PLq == 3) {
                            bTR.this.nO.vDE = -1;
                            bTR.this.nO.Is(3);
                            bTR.this.Is(new vDE(1, 100, fep, is));
                            bTR.this.Is(fep, adSlot, false, is);
                            return;
                        }
                        bTR btr = bTR.this;
                        btr.Is(fep, adSlot, !btr.nO.Is, is);
                    } else if (uQ.EM().nO() == 1) {
                        bTR.this.nO.vDE = -1;
                        bTR.this.nO.Is(3);
                        bTR.this.Is(new vDE(1, 100, fep, is));
                        bTR.this.Is(fep, false, is);
                        return;
                    } else {
                        bTR btr2 = bTR.this;
                        btr2.Is(fep, !btr2.nO.Is, is);
                    }
                    if (bTR.this.nO.Is) {
                        com.bytedance.sdk.openadsdk.sWS.Eq.Is(fep, vDE2.EM());
                        if (qeX == 0) {
                            bTR.this.nO.Is(2);
                            bTR.this.Is(new vDE(1, 100, fep, is));
                            return;
                        }
                        Bm.vDE().postDelayed(new Runnable() {
                            public void run() {
                                bTR.this.nO.Is(2);
                                bTR.this.Is(new vDE(1, 100, fep, is));
                            }
                        }, qeX);
                    }
                }
            }
        });
    }

    public static bTR Is(Context context) {
        return new bTR(context);
    }

    public void Is(@NonNull AdSlot adSlot, rJU rju, int i) {
        if (rju != null) {
            if (i <= 0) {
                i = 3500;
            }
            this.rJU = adSlot;
            this.nO.Is = !TextUtils.isEmpty(adSlot.getBidAdm());
            if (rju instanceof PAGAppOpenAdLoadListener) {
                this.bTR = (PAGAppOpenAdLoadListener) rju;
            }
            this.eV = Is(this.rJU);
            this.Da = i;
            this.nO.Is(Zgl.vDE());
            if (this.nO.Is || vZ.eC().Xfp(this.rJU.getCodeId()) == 0) {
                vDE(this.rJU);
            }
            if (!this.nO.Is) {
                new zN(Bm.vDE().getLooper(), this).sendEmptyMessageDelayed(1, (long) i);
                Is();
            }
        }
    }

    private void Is() {
        jT.vDE((com.bytedance.sdk.component.Da.Da) new com.bytedance.sdk.component.Da.Da("tryGetAppOpenAdFromCache") {
            public void run() {
                int PLq;
                feP eV = bTR.this.Eq.eV(bTR.this.eV);
                if (eV != null) {
                    if (eV.yy() == null) {
                        eV.Is(bTR.this.rJU);
                    }
                    boolean eV2 = feP.eV(eV);
                    if (eV.Xfp()) {
                        bTR.this.Is(new vDE(1, 101, eV, (com.bytedance.sdk.openadsdk.core.model.Is) null));
                    } else if (!eV2 && uQ.EM().nO() == 1) {
                        bTR.this.Is(new vDE(1, 101, eV, (com.bytedance.sdk.openadsdk.core.model.Is) null));
                    } else if (eV2 && ((PLq = uQ.EM().PLq()) == 2 || PLq == 3)) {
                        bTR.this.Is(new vDE(1, 101, eV, (com.bytedance.sdk.openadsdk.core.model.Is) null));
                    } else if (bTR.this.Eq.vDE(bTR.this.eV) || bTR.this.Eq.EM(bTR.this.eV)) {
                        if (vZ.eC().Xfp(bTR.this.rJU.getCodeId()) == 0) {
                            bTR.this.Eq.bTR(bTR.this.eV);
                        }
                        if (eV2) {
                            if (TextUtils.isEmpty(bTR.this.Eq.Is(eV))) {
                                bTR.this.Is(false);
                                com.bytedance.sdk.openadsdk.component.EM.Is.vDE(eV);
                                return;
                            }
                            bTR.this.Is(new vDE(1, 101, eV, (com.bytedance.sdk.openadsdk.core.model.Is) null));
                        } else if (bTR.this.Eq.vDE(eV)) {
                            bTR.this.Is(new vDE(1, 101, eV, (com.bytedance.sdk.openadsdk.core.model.Is) null));
                        } else {
                            bTR.this.Is(false);
                            com.bytedance.sdk.openadsdk.component.EM.Is.vDE(eV);
                        }
                    } else {
                        bTR.this.Is(true);
                    }
                } else {
                    bTR.this.Is(false);
                }
            }
        });
    }

    /* access modifiers changed from: private */
    public void Is(boolean z) {
        if (z) {
            this.Eq.bTR(this.eV);
        }
        if (vZ.eC().Xfp(this.rJU.getCodeId()) == 1) {
            vDE(this.rJU);
        }
    }

    /* access modifiers changed from: private */
    public void Is(@NonNull final feP fep, AdSlot adSlot, final boolean z, final com.bytedance.sdk.openadsdk.core.model.Is is) {
        this.Eq.Is(fep, adSlot, this.nO, (rJU.Eq) new rJU.Eq() {
            public void Is() {
                Log.d("TTAppOpenAdLoadManager", "preLoadSuccess: video load success");
                if (z) {
                    int unused = bTR.this.VH = 4;
                    vDE vde = new vDE(1, 100, fep, is);
                    vde.Is(true);
                    bTR.this.Is(vde);
                }
            }

            public void Is(int i, String str) {
                if (z) {
                    int unused = bTR.this.VH = 5;
                    bTR.this.Is(new vDE(2, 100, 10003, Da.Is(10003)));
                }
            }
        });
    }

    /* access modifiers changed from: private */
    public void Is(@NonNull final feP fep, final boolean z, final com.bytedance.sdk.openadsdk.core.model.Is is) {
        this.Eq.Is(fep, this.nO, (rJU.vDE) new rJU.vDE() {
            public void Is(com.bytedance.sdk.openadsdk.ID.Is.vDE vde) {
                Log.d("TTAppOpenAdLoadManager", "preLoadSuccess: image load success");
                if (z) {
                    int unused = bTR.this.VH = 4;
                    vDE vde2 = new vDE(1, 100, fep, is);
                    vde2.Is(true);
                    bTR.this.Is(vde2);
                }
            }

            public void Is() {
                Log.d("TTAppOpenAdLoadManager", "preLoadFail: image load fail");
                if (z) {
                    int unused = bTR.this.VH = 5;
                    bTR.this.Is(new vDE(2, 100, 10003, Da.Is(10003)));
                }
            }
        });
    }

    /* access modifiers changed from: private */
    public void Is(vDE vde) {
        int Eq2 = vde.Eq();
        int EM2 = vde.EM();
        if (this.EM.get()) {
            if (Eq2 == 1 && EM2 == 100 && vde.vDE()) {
                rJU.Is(uQ.Is()).Is(new com.bytedance.sdk.openadsdk.component.eV.Is(this.eV, vde.eV(), vde.Is()));
                if (!this.PLq) {
                    com.bytedance.sdk.openadsdk.component.EM.Is.Is(vde.eV(), 1, this.nO);
                }
            }
        } else if (Eq2 == 1) {
            if (this.bTR != null) {
                this.bTR.onAdLoaded(new EM(this.Is, vde.eV(), EM2 == 101, this.rJU));
            }
            this.EM.set(true);
            if (EM2 == 101) {
                com.bytedance.sdk.openadsdk.component.EM.Is.Is(vde.eV(), this.nO.Is().EM());
            } else if (EM2 == 100) {
                com.bytedance.sdk.openadsdk.component.EM.Is.Is(vde.eV(), 0, this.nO);
                this.PLq = true;
                if (!this.nO.Is && !feP.bTR(vde.eV())) {
                    feP eV2 = vde.eV();
                    if (vZ.eC().Xfp(this.rJU.getCodeId()) != 0 || eV2 == null || eV2.ij()) {
                        this.Eq.Is(new com.bytedance.sdk.openadsdk.component.eV.Is(this.eV, vde.eV(), vde.Is()));
                    } else {
                        this.Eq.Is(this.rJU);
                    }
                }
            }
        } else if (Eq2 == 2 || Eq2 == 3) {
            PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener = this.bTR;
            if (pAGAppOpenAdLoadListener != null) {
                pAGAppOpenAdLoadListener.onError(vde.rJU(), vde.bTR());
            }
            this.EM.set(true);
            if (Eq2 == 3) {
                com.bytedance.sdk.openadsdk.component.EM.Is.Is(this.VH, this.Da);
            }
        }
    }

    public int Is(@NonNull AdSlot adSlot) {
        try {
            return Integer.parseInt(adSlot.getCodeId());
        } catch (Throwable unused) {
            return 0;
        }
    }

    public void Is(Message message) {
        if (message.what == 1 && !this.EM.get()) {
            Is(new vDE(3, 102, (int) Sdk$SDKError.Reason.AD_LOAD_TOO_FREQUENTLY_VALUE, Da.Is(Sdk$SDKError.Reason.AD_LOAD_TOO_FREQUENTLY_VALUE)));
        }
    }
}
