package com.bytedance.sdk.openadsdk.ySz.Is;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.eAq.rJU;
import com.bytedance.sdk.openadsdk.feP.Is;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.bytedance.sdk.openadsdk.ySz.Is.Is;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

public class EM {
    private static volatile EM vDE;
    /* access modifiers changed from: private */
    public int EM = 2;
    /* access modifiers changed from: private */
    public int Eq = 0;
    /* access modifiers changed from: private */
    public final Handler Is;
    /* access modifiers changed from: private */
    public int eV = 3600000;
    /* access modifiers changed from: private */
    public final ArrayList<vDE> rJU = new ArrayList<>();

    private EM() {
        jT.vDE((Da) new Da("pag_pre_render_init") {
            public void run() {
                int unused = EM.this.Eq = Is.Is("plb_pre_render_enable", 0);
                int unused2 = EM.this.EM = Is.Is("plb_pre_render_max_count", 2);
                if (EM.this.EM <= 0 || EM.this.EM > 4) {
                    int unused3 = EM.this.EM = 2;
                }
                int unused4 = EM.this.eV = Is.Is("plb_pre_render_alive_time", 3600000);
                if (EM.this.eV <= 0 || EM.this.eV > 3600000) {
                    int unused5 = EM.this.eV = 3600000;
                }
            }
        });
        this.Is = new Handler(Looper.getMainLooper(), new Handler.Callback() {
            public boolean handleMessage(@NonNull Message message) {
                if (!(message.obj instanceof vDE)) {
                    return false;
                }
                EM.this.rJU.remove(message.obj);
                ((vDE) message.obj).EM();
                return true;
            }
        });
    }

    public static EM Is() {
        if (vDE == null) {
            synchronized (EM.class) {
                try {
                    if (vDE == null) {
                        vDE = new EM();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return vDE;
    }

    public boolean vDE() {
        return this.Eq == 1;
    }

    public void Is(@Nullable final feP fep) {
        if (vDE() && fep != null && SSI.rJU(fep)) {
            final String EX = fep.EX();
            if (!TextUtils.isEmpty(EX)) {
                jT.Is((Runnable) new Runnable() {
                    public void run() {
                        try {
                            if (EM.this.rJU.size() >= EM.this.EM) {
                                EM.this.rJU.size();
                                vDE vde = (vDE) EM.this.rJU.remove(0);
                                if (vde != null) {
                                    EM.this.Is.removeMessages(vde.Da().hashCode());
                                    vde.EM();
                                }
                            }
                            fep.eAq(true);
                            Context Is2 = uQ.Is();
                            feP fep = fep;
                            final vDE vde2 = new vDE(Is2, fep, fep.rXH(), true, new FrameLayout(uQ.Is()), EX);
                            EM.this.rJU.add(vde2);
                            vde2.bTR();
                            Message obtain = Message.obtain();
                            obtain.what = EX.hashCode();
                            obtain.obj = vde2;
                            EM.this.Is.sendMessageDelayed(obtain, (long) EM.this.eV);
                            vde2.Is((Is.C0093Is) new Is.C0093Is() {
                                public void Is() {
                                    EM.this.Is.removeMessages(EX.hashCode());
                                    EM.this.rJU.remove(vde2);
                                    vde2.EM();
                                }
                            });
                            feP fep2 = fep;
                            Eq.Is(fep2, sp.Eq(fep2.yy().getDurationSlotType()), "PL_start_pre_render", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                                public JSONObject Is() {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("is_pre_render", 1);
                                    } catch (JSONException unused) {
                                    }
                                    return jSONObject;
                                }
                            });
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                    }
                });
            }
        }
    }

    public vDE Is(@NonNull feP fep, FrameLayout frameLayout, rJU rju) {
        vDE vde;
        if (vDE() && fep.yy() != null && !TextUtils.isEmpty(fep.yy().getBidAdm()) && SSI.rJU(fep) && frameLayout != null) {
            String EX = fep.EX();
            if (TextUtils.isEmpty(EX)) {
                return null;
            }
            int i = 0;
            while (true) {
                if (i >= this.rJU.size()) {
                    i = -1;
                    vde = null;
                    break;
                }
                vde = this.rJU.get(i);
                if (EX.equals(vde.Da())) {
                    break;
                }
                i++;
            }
            if (vde != null) {
                this.Is.removeMessages(EX.hashCode());
                this.rJU.remove(i);
                this.rJU.size();
                fep.eAq(true);
                vde.Is(frameLayout, rju);
                Eq.Is(fep, sp.Eq(fep.yy().getDurationSlotType()), "PL_use_pre_render", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                    public JSONObject Is() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("is_pre_render", 1);
                        } catch (JSONException unused) {
                        }
                        return jSONObject;
                    }
                });
                return vde;
            }
        }
        return null;
    }
}
