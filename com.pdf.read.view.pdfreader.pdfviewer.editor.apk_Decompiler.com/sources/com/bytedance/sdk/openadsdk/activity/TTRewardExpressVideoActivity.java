package com.bytedance.sdk.openadsdk.activity;

import android.os.Bundle;
import com.bytedance.sdk.openadsdk.EM.bTR;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.Is.Is;
import com.bytedance.sdk.openadsdk.component.reward.Is.YWK;
import com.bytedance.sdk.openadsdk.component.reward.view.nO;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.sWS;
import com.bytedance.sdk.openadsdk.utils.vW;
import com.google.logging.type.LogSeverity;
import java.util.HashMap;
import java.util.Iterator;
import oOOO0O0O.o0O0OOO.C3794eyd3OXAZgV;
import org.json.JSONException;
import org.json.JSONObject;

public class TTRewardExpressVideoActivity extends TTRewardVideoActivity {
    public void Eq() {
    }

    public boolean HO() {
        return true;
    }

    public boolean Is(long j, boolean z) {
        nO nOVar = this.vDE.SSI;
        bTR btr = (nOVar == null || nOVar.Is() == null) ? new bTR() : this.vDE.SSI.Is().getAdShowTime();
        Is is = this.vDE;
        is.iEF.Is(is.SSI.vDE(), btr);
        HashMap hashMap = new HashMap();
        nO nOVar2 = this.vDE.SSI;
        if (nOVar2 != null) {
            hashMap.put("dynamic_show_type", Integer.valueOf(nOVar2.nO()));
            JSONObject Is = this.vDE.SSI.Is((JSONObject) null);
            if (Is != null) {
                Iterator<String> keys = Is.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    try {
                        hashMap.put(next, Is.get(next));
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        this.vDE.iEF.Is((C3794eyd3OXAZgV) new C3794eyd3OXAZgV() {
            boolean Is;

            public void Is(long j, int i) {
                if (!this.Is) {
                    this.Is = true;
                    TTRewardExpressVideoActivity.this.EM.removeMessages(LogSeverity.NOTICE_VALUE);
                    TTRewardExpressVideoActivity.this.ID();
                    TTRewardExpressVideoActivity.this.vDE.iEF.Is(j, j);
                    TTRewardExpressVideoActivity.this.vDE.SSI.vDE(true);
                    TTRewardExpressVideoActivity.this.Bm = (int) (System.currentTimeMillis() / 1000);
                    TTRewardExpressVideoActivity.this.Xfp();
                    if (TTRewardExpressVideoActivity.this.vDE.vDE.SFV() == 36) {
                        Is is = TTRewardExpressVideoActivity.this.vDE;
                        if (is.Eq) {
                            is.Xfp.Eq().Eq(TTRewardExpressVideoActivity.this.vDE.vDE);
                            sWS.vDE();
                        }
                    }
                    if (TTRewardExpressVideoActivity.this.vDE.vDE.SFV() == 21 && !TTRewardExpressVideoActivity.this.vDE.vDE.vZ()) {
                        TTRewardExpressVideoActivity.this.vDE.vDE.EM(true);
                        TTRewardExpressVideoActivity.this.vDE.sp.uQ();
                    }
                    TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                    if (!tTRewardExpressVideoActivity.PLq || !tTRewardExpressVideoActivity.vDE.SSI.PLq()) {
                        Is is2 = TTRewardExpressVideoActivity.this.vDE;
                        if (is2.Eq) {
                            if (!is2.vDE.qE()) {
                                TTRewardExpressVideoActivity.this.Is(false, 5);
                                if (!feP.eV(TTRewardExpressVideoActivity.this.vDE.vDE)) {
                                    TTRewardExpressVideoActivity.this.vDE.iEF.Is("skip", true);
                                }
                            } else if (TTRewardExpressVideoActivity.this.vDE.SSI.nO() == 1) {
                                TTRewardExpressVideoActivity.this.vDE.jT.Eq();
                            }
                        } else if (!is2.vDE.qE()) {
                            if (!feP.eV(TTRewardExpressVideoActivity.this.vDE.vDE)) {
                                TTRewardExpressVideoActivity.this.vDE.iEF.Is("skip", true);
                            }
                            TTRewardExpressVideoActivity.this.finish();
                        } else if (TTRewardExpressVideoActivity.this.vDE.SSI.nO() == 1) {
                            TTRewardExpressVideoActivity.this.vDE.jT.Eq();
                        }
                    }
                }
            }

            public void vDE(long j, int i) {
                TTRewardExpressVideoActivity.this.EM.removeMessages(LogSeverity.NOTICE_VALUE);
                ID id = TTRewardExpressVideoActivity.this.vDE.sp.sWS;
                if (id != null) {
                    id.nO();
                }
                if (TTRewardExpressVideoActivity.this.vDE.iEF.rJU()) {
                    TTRewardExpressVideoActivity.this.vZ();
                    return;
                }
                TTRewardExpressVideoActivity.this.Xfp();
                TTRewardExpressVideoActivity.this.vDE.iEF.Dv();
                TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                if (tTRewardExpressVideoActivity.vDE.Eq) {
                    tTRewardExpressVideoActivity.Is(false, 3);
                } else {
                    tTRewardExpressVideoActivity.finish();
                }
                TTRewardExpressVideoActivity.this.vDE.SSI.Is(true);
                YWK ywk = TTRewardExpressVideoActivity.this.vDE.iEF;
                ywk.Is(true ^ ywk.jT() ? 1 : 0, 2);
            }

            public void Is() {
                TTRewardExpressVideoActivity.this.EM.removeMessages(LogSeverity.NOTICE_VALUE);
                TTRewardExpressVideoActivity.this.ID();
                TTRewardExpressVideoActivity.this.Xfp();
                TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                if (tTRewardExpressVideoActivity.vDE.Eq) {
                    tTRewardExpressVideoActivity.Is(false, 6);
                } else {
                    tTRewardExpressVideoActivity.finish();
                }
                YWK ywk = TTRewardExpressVideoActivity.this.vDE.iEF;
                ywk.Is(ywk.jT() ^ true ? 1 : 0, TTRewardExpressVideoActivity.this.vDE.iEF.jT() ^ true ? 1 : 0);
                TTRewardExpressVideoActivity.this.vDE.iEF.Dv();
            }

            public void Is(long j, long j2) {
                Is is = TTRewardExpressVideoActivity.this.vDE;
                if (!is.vNj && is.iEF.rJU()) {
                    TTRewardExpressVideoActivity.this.vDE.iEF.feP();
                }
                if (!TTRewardExpressVideoActivity.this.vDE.nO.get()) {
                    TTRewardExpressVideoActivity.this.EM.removeMessages(LogSeverity.NOTICE_VALUE);
                    if (j != TTRewardExpressVideoActivity.this.vDE.iEF.vZ()) {
                        TTRewardExpressVideoActivity.this.ID();
                    }
                    if (TTRewardExpressVideoActivity.this.vDE.iEF.rJU()) {
                        TTRewardExpressVideoActivity.this.vDE.iEF.Is(j, j2);
                        int IU = TTRewardExpressVideoActivity.this.vDE.vDE.IU();
                        boolean z = TTRewardExpressVideoActivity.this.vDE.SSI.VH() && IU >= 0;
                        TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                        long j3 = j / 1000;
                        tTRewardExpressVideoActivity.rJU = (int) (tTRewardExpressVideoActivity.vDE.iEF.Zgl() - ((double) j3));
                        int i = (int) j3;
                        if ((TTRewardExpressVideoActivity.this.vDE.ySz.get() || TTRewardExpressVideoActivity.this.vDE.PLq.get()) && TTRewardExpressVideoActivity.this.vDE.iEF.rJU()) {
                            TTRewardExpressVideoActivity.this.vDE.iEF.feP();
                        }
                        TTRewardExpressVideoActivity.this.vDE.sp.eV(i);
                        if (TTRewardExpressVideoActivity.this.vDE.iEF.EM()) {
                            vW vWVar = TTRewardExpressVideoActivity.this.VH;
                            if (vWVar != null) {
                                vWVar.Is(j);
                                return;
                            }
                            return;
                        }
                        vW vWVar2 = TTRewardExpressVideoActivity.this.VH;
                        if (vWVar2 == null || !vWVar2.Is()) {
                            TTRewardExpressVideoActivity.this.vDE(j, j2);
                            nO nOVar = TTRewardExpressVideoActivity.this.vDE.SSI;
                            if (!(nOVar == null || nOVar.Is() == null)) {
                                TTRewardExpressVideoActivity.this.vDE.SSI.Is().setTime(String.valueOf(TTRewardExpressVideoActivity.this.rJU), i, 0, false);
                                TTRewardExpressVideoActivity.this.vDE.SSI.Is().Is(j, j2);
                            }
                            TTRewardExpressVideoActivity tTRewardExpressVideoActivity2 = TTRewardExpressVideoActivity.this;
                            int i2 = tTRewardExpressVideoActivity2.rJU;
                            if (i2 <= 0) {
                                return;
                            }
                            if (!z) {
                                tTRewardExpressVideoActivity2.vDE.jT.Is(String.valueOf(i2), (CharSequence) null);
                            } else if (i < IU) {
                                tTRewardExpressVideoActivity2.vDE.jT.Is(String.valueOf(i2), (CharSequence) null);
                            } else if (tTRewardExpressVideoActivity2.vDE.vDE.SFV() == 5 || TTRewardExpressVideoActivity.this.vDE.vDE.SFV() == 33) {
                                TTRewardExpressVideoActivity tTRewardExpressVideoActivity3 = TTRewardExpressVideoActivity.this;
                                tTRewardExpressVideoActivity3.vDE.jT.Is(String.valueOf(tTRewardExpressVideoActivity3.rJU), (CharSequence) null);
                            } else {
                                TTRewardExpressVideoActivity.this.vDE.Is(true);
                                TTRewardExpressVideoActivity tTRewardExpressVideoActivity4 = TTRewardExpressVideoActivity.this;
                                tTRewardExpressVideoActivity4.vDE.jT.Is(String.valueOf(tTRewardExpressVideoActivity4.rJU), TTAdDislikeToast.getSkipText());
                                TTRewardExpressVideoActivity.this.vDE.jT.eV(true);
                            }
                        }
                    }
                }
            }
        });
        boolean Is2 = this.vDE.iEF.Is(j, z, hashMap, this.Eq);
        if (Is2 && !z) {
            this.vZ = (int) (System.currentTimeMillis() / 1000);
        }
        return Is2;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        iEF();
    }
}
