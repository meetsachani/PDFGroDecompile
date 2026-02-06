package com.bytedance.sdk.openadsdk.core.Da;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.Handler;
import android.os.MessageQueue;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.Is.Eq.Is;
import com.bytedance.sdk.component.adexpress.Is.Is.vDE;
import com.bytedance.sdk.component.adexpress.Is.vDE.Da;
import com.bytedance.sdk.component.adexpress.eV.eV;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.multipro.EM.EM;
import com.bytedance.sdk.openadsdk.multipro.aidl.Eq;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.jT;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

public class eAq {
    private static String Is;
    private static String vDE;

    public static String Eq() {
        Map<String, Is> Is2;
        Is is;
        String Eq;
        if (vDE == null) {
            vDE = EM.vDE("tt_sp", "js_render_v3_ver", "");
        }
        Is vDE2 = Da.vDE();
        if (!(vDE2 == null || (Is2 = vDE2.Is()) == null || (is = Is2.get("v3")) == null || (Eq = is.Eq()) == null || Eq.equals(vDE))) {
            vDE = Eq;
            EM.Is("tt_sp", "js_render_v3_ver", Eq);
        }
        return vDE;
    }

    public static void Is() {
        com.bytedance.sdk.component.adexpress.Is.Is.Is.Is().Is((vDE) new vDE() {
            public int Is(String str, ContentValues contentValues, String str2, String[] strArr) {
                return com.bytedance.sdk.openadsdk.multipro.Is.Is.Is(uQ.Is(), str, contentValues, str2, strArr);
            }

            public Cursor Is(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
                return new Eq(com.bytedance.sdk.openadsdk.multipro.Is.Is.Is(uQ.Is(), str, strArr, str2, strArr2, str3, str4, str5));
            }

            public int Is(String str, String str2, String[] strArr) {
                return com.bytedance.sdk.openadsdk.multipro.Is.Is.Is(uQ.Is(), str, str2, strArr);
            }

            public void Is(String str, ContentValues contentValues) {
                com.bytedance.sdk.openadsdk.multipro.Is.Is.Is(uQ.Is(), str, contentValues);
            }
        });
        com.bytedance.sdk.component.adexpress.Is.Is.Is.Is().Is((com.bytedance.sdk.component.adexpress.Is.Is.Eq) new com.bytedance.sdk.component.adexpress.Is.Is.Eq() {
            public ExecutorService Bm() {
                if (jT.eAq()) {
                    return jT.nO();
                }
                return null;
            }

            public String Da() {
                return VH.vDE().EM();
            }

            public void EM() {
                int Dr = uQ.EM().Dr();
                int SFV = uQ.EM().SFV();
                if (Dr != 0 || SFV != 0) {
                    eV.Is().Is(Dr);
                    eV.Is().vDE(SFV);
                    int rJU = com.bytedance.sdk.openadsdk.feP.Is.rJU();
                    int eV = com.bytedance.sdk.openadsdk.feP.Is.eV();
                    if (rJU != 0 || eV != 0) {
                        Is(Bm.Eq().getLooper().getQueue(), eV, rJU);
                    }
                }
            }

            public Handler Eq() {
                return Bm.Eq();
            }

            public int ID() {
                return com.bytedance.sdk.openadsdk.feP.Is.Is("gaussian_blur_type", 0);
            }

            public int PLq() {
                return uQ.EM().SFV();
            }

            public int VH() {
                return 1;
            }

            public int YWK() {
                return Ayh.eV(uQ.Is());
            }

            public com.bytedance.sdk.component.bTR.vDE.vDE bTR() {
                com.bytedance.sdk.component.bTR.vDE.vDE Eq = com.bytedance.sdk.openadsdk.ID.vDE.Is().vDE().Eq();
                Eq.Is(8);
                Eq.Is("express_get");
                return Eq;
            }

            public int eAq() {
                return 0;
            }

            public Is eV() {
                return uQ.Eq().Is();
            }

            public int nO() {
                return uQ.EM().Dr();
            }

            public com.bytedance.sdk.component.bTR.vDE.Is rJU() {
                com.bytedance.sdk.component.bTR.vDE.Is EM = com.bytedance.sdk.openadsdk.ID.vDE.Is().vDE().EM();
                EM.Is(8);
                EM.Is("express_down");
                return EM;
            }

            public int sWS() {
                return Ayh.Eq(uQ.Is());
            }

            public boolean uQ() {
                return com.bytedance.sdk.openadsdk.feP.Is.Is("destroy_render_script", true);
            }

            public ExecutorService vZ() {
                if (jT.eAq()) {
                    return jT.eV();
                }
                return null;
            }

            public Context vDE() {
                return uQ.Is();
            }

            /* access modifiers changed from: private */
            public void vDE(final MessageQueue messageQueue, final int i) {
                if (messageQueue != null && i > 0) {
                    messageQueue.addIdleHandler(new MessageQueue.IdleHandler() {
                        public boolean queueIdle() {
                            new com.bytedance.sdk.openadsdk.core.widget.Is.vDE(i, false, messageQueue).vDE();
                            return false;
                        }
                    });
                }
            }

            public int Is() {
                if (uQ.EM() == null) {
                    return 0;
                }
                return uQ.EM().EM();
            }

            /* access modifiers changed from: private */
            public void Is(MessageQueue messageQueue, int i, int i2) {
                if (messageQueue != null) {
                    int Is = com.bytedance.sdk.openadsdk.feP.Is.Is("ad_load_and_render_opt", "w_p_delay", 500);
                    final int i3 = Is;
                    final MessageQueue messageQueue2 = messageQueue;
                    final int i4 = i;
                    final int i5 = i2;
                    AnonymousClass2 r3 = new Runnable() {
                        public void run() {
                            AnonymousClass2.this.vDE(messageQueue2, i4);
                            AnonymousClass2.this.Is(messageQueue2, i5);
                        }
                    };
                    if (Is > 0) {
                        Bm.Eq().postDelayed(r3, (long) Is);
                    } else {
                        r3.run();
                    }
                }
            }

            /* access modifiers changed from: private */
            public void Is(final MessageQueue messageQueue, final int i) {
                if (messageQueue != null && i > 0) {
                    messageQueue.addIdleHandler(new MessageQueue.IdleHandler() {
                        public boolean queueIdle() {
                            new com.bytedance.sdk.openadsdk.core.widget.Is.vDE(i, true, messageQueue).vDE();
                            return false;
                        }
                    });
                }
            }
        });
        com.bytedance.sdk.component.adexpress.Is.Is.Is.Is().Is((com.bytedance.sdk.component.adexpress.Is.Is.EM) new com.bytedance.sdk.component.adexpress.Is.Is.EM() {
            public void Is(int i) {
                com.bytedance.sdk.openadsdk.sWS.Eq.Is().Is(com.bytedance.sdk.openadsdk.sWS.Is.EM.vDE().vDE(i).rJU(com.bytedance.sdk.openadsdk.core.Da.Is(i)));
            }
        });
        com.bytedance.sdk.component.VH.Is.Is.Is().Is(new com.bytedance.sdk.component.VH.Is.vDE() {
            public void Is(String str, String str2, JSONObject jSONObject) {
                com.bytedance.sdk.openadsdk.EM.Eq.Eq(com.bytedance.sdk.openadsdk.utils.vDE.Is(), str, str2, jSONObject);
            }

            public void Is(com.bytedance.sdk.component.VH.vDE.Is is, String str, String str2, JSONObject jSONObject, long j) {
                feP fep = new feP();
                fep.iEF(is.Is());
                fep.DaZ(is.vDE());
                fep.iEF(is.Eq());
                com.bytedance.sdk.openadsdk.EM.Eq.vDE(fep, str, str2, jSONObject, j);
            }

            public void Is(com.bytedance.sdk.component.VH.vDE.Is is, String str, final String str2, final JSONObject jSONObject) {
                if (is != null) {
                    feP fep = new feP();
                    fep.iEF(is.Is());
                    fep.DaZ(is.vDE());
                    fep.iEF(is.Eq());
                    com.bytedance.sdk.openadsdk.EM.Eq.Is(System.currentTimeMillis(), fep, str, str2, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                        public JSONObject Is() {
                            return jSONObject;
                        }
                    });
                }
            }
        });
    }

    @NonNull
    public static String vDE() {
        String Eq;
        if (Is == null) {
            Is = EM.vDE("tt_sp", "js_render_ver", "");
        }
        Is vDE2 = Da.vDE();
        if (!(vDE2 == null || (Eq = vDE2.Eq()) == null || Eq.equals(Is))) {
            Is = Eq;
            EM.Is("tt_sp", "js_render_ver", Eq);
        }
        return Is;
    }
}
