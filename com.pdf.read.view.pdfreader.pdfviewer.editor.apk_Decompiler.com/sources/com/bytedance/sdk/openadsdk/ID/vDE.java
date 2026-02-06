package com.bytedance.sdk.openadsdk.ID;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.component.bTR.Is;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.utils.vDE;
import com.bytedance.sdk.component.vDE.Is.Bm;
import com.bytedance.sdk.component.vDE.Is.Da;
import com.bytedance.sdk.component.vDE.Is.Is.Is.eV;
import com.bytedance.sdk.component.vDE.Is.Is.Is.nO;
import com.bytedance.sdk.component.vDE.Is.eAq;
import com.bytedance.sdk.openadsdk.ID.Is.Eq;
import com.bytedance.sdk.openadsdk.core.HO;
import com.bytedance.sdk.openadsdk.core.model.YWK;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.multipro.EM.EM;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.pgl.ssdk.ces.out.PglSSConfig;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import org.json.JSONException;
import org.json.JSONObject;

public class vDE {
    private static volatile vDE Is;
    private final Map<String, JSONObject> EM = new HashMap();
    private Eq Eq;
    private final com.bytedance.sdk.component.bTR.Is vDE;

    public class Is implements Da {
        public Is() {
        }

        public Bm Is(Da.Is is) throws IOException {
            JSONObject Is2;
            eAq Is3 = is.Is();
            if (Is3.vDE() != null && !Is3.vDE().EM().isEmpty()) {
                List<String> EM = Is3.vDE().EM();
                StringBuilder sb = new StringBuilder();
                for (String append : EM) {
                    sb.append(RemoteSettings.FORWARD_SLASH_STRING);
                    sb.append(append);
                }
                String sb2 = sb.toString();
                if (!TextUtils.isEmpty(sb2) && sb2.equals("/monitor/collect/c/session")) {
                    return is.Is(Is3);
                }
            }
            eAq.Is VH = Is3.VH();
            String vDE = EM.vDE("ttopenadsdk", PglSSConfig.CUSTOMINFO_KEY_IPV6, "");
            if (!TextUtils.isEmpty(vDE) && (Is2 = vDE.this.Is(vDE)) != null) {
                VH.vDE("transfer-param", Is2.optString("message"));
                if (Is2.optInt("cypher") == 4) {
                    VH.vDE("cypher", "4");
                } else {
                    VH.vDE("cypher", C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER);
                }
            }
            try {
                VH.vDE("x-pangle-target-idc", vZ.eC().Zs());
            } catch (Throwable unused) {
            }
            return is.Is(VH.vDE());
        }
    }

    private vDE(Context context) {
        Is.C0052Is is = new Is.C0052Is();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        com.bytedance.sdk.component.bTR.Is Is2 = is.Is(10000, timeUnit).vDE(10000, timeUnit).Eq(10000, timeUnit).Is((Da) new Is()).Is(true).Is();
        this.vDE = Is2;
        com.bytedance.sdk.component.vDE.Is.Is.Is.Is.Is((nO) new nO() {
            public ExecutorService Is() {
                if (vZ.eC().CM()) {
                    return jT.PLq();
                }
                return null;
            }

            public boolean vDE() {
                return vZ.eC().CM();
            }
        });
        com.bytedance.sdk.component.bTR.Is.Is(new eV() {
            public boolean Is() {
                return com.bytedance.sdk.openadsdk.feP.Is.Is("net_http_protocol", 0) == 1;
            }
        });
        com.bytedance.sdk.component.vDE.Is.EM Is3 = Is2.rJU().Is();
        if (Is3 != null) {
            Is3.Is(32);
        }
    }

    private void EM() {
        if (this.Eq == null) {
            this.Eq = new Eq();
        }
    }

    public Eq Eq() {
        EM();
        return this.Eq;
    }

    public com.bytedance.sdk.component.bTR.Is vDE() {
        return this.vDE;
    }

    public static vDE Is() {
        if (Is == null) {
            synchronized (vDE.class) {
                try {
                    if (Is == null) {
                        Is = new vDE(uQ.Is());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    /* access modifiers changed from: private */
    public JSONObject Is(String str) {
        JSONObject jSONObject = this.EM.get(str);
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("ipv6", str);
        } catch (JSONException unused) {
        }
        JSONObject encryptType4 = PangleEncryptManager.encryptType4(jSONObject2, new HO(PangleEncryptConstant.CryptDataScene.UNKNOWN));
        this.EM.put(str, encryptType4);
        return encryptType4;
    }

    public void Is(String str, int i, int i2, ImageView imageView, feP fep) {
        com.bytedance.sdk.openadsdk.VH.EM.Is(str).Is(i).vDE(i2).eV(Ayh.eV(uQ.Is())).EM(Ayh.Eq(uQ.Is())).Eq(1).Is(com.bytedance.sdk.openadsdk.VH.Eq.Is(fep, str, imageView));
    }

    public void Is(int i, final ImageView imageView, final feP fep) {
        if (fep == null || !TextUtils.isEmpty(fep.sWS())) {
            com.bytedance.sdk.openadsdk.VH.EM.Is(fep.sWS()).Is(i).vDE(i).eV(Ayh.eV(uQ.Is())).EM(Ayh.Eq(uQ.Is())).Eq(1).Is(com.bytedance.sdk.openadsdk.VH.Eq.Is(fep, fep.sWS(), imageView));
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View view) {
                        if (imageView.getDrawable() != null) {
                            Intent intent = new Intent();
                            String YWK = fep.YWK();
                            intent.setAction("android.intent.action.VIEW");
                            intent.setData(Uri.parse(YWK));
                            try {
                                com.bytedance.sdk.component.utils.vDE.Is(uQ.Is(), intent, (vDE.C0060vDE) null);
                            } catch (Exception unused) {
                            }
                        }
                    }
                });
            }
        }
    }

    public void Is(YWK ywk, ImageView imageView, feP fep) {
        if (ywk != null && !TextUtils.isEmpty(ywk.Is()) && imageView != null) {
            com.bytedance.sdk.openadsdk.VH.EM.Is(ywk).Eq(1).Is(com.bytedance.sdk.openadsdk.VH.Eq.Is(fep, ywk.Is(), imageView));
        }
    }

    public void Is(YWK ywk, ImageView imageView, feP fep, com.bytedance.sdk.component.eV.YWK ywk2) {
        if (ywk != null && !TextUtils.isEmpty(ywk.Is()) && imageView != null) {
            com.bytedance.sdk.openadsdk.VH.EM.Is(ywk).Eq(1).Is(com.bytedance.sdk.openadsdk.VH.Eq.Is(fep, ywk.Is(), imageView, ywk2));
        }
    }

    public void Is(String str, View view) {
        if (view != null && !TextUtils.isEmpty(str)) {
            final WeakReference weakReference = new WeakReference(view);
            com.bytedance.sdk.openadsdk.VH.EM.Is(str).Eq(2).Is((com.bytedance.sdk.component.eV.Da) new com.bytedance.sdk.component.eV.Da() {
                public Bitmap Is(Bitmap bitmap) {
                    View view = (View) weakReference.get();
                    if (view == null) {
                        return null;
                    }
                    return com.bytedance.sdk.component.adexpress.EM.Is.Is(view.getContext(), bitmap, 10);
                }
            }).Is((com.bytedance.sdk.component.eV.YWK) new com.bytedance.sdk.component.eV.YWK() {
                public void Is(int i, String str, Throwable th) {
                }

                /* JADX WARNING: Code restructure failed: missing block: B:4:0x000b, code lost:
                    r0 = (android.view.View) r0.get();
                 */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public void Is(com.bytedance.sdk.component.eV.PLq r4) {
                    /*
                        r3 = this;
                        if (r4 != 0) goto L_0x0003
                        return
                    L_0x0003:
                        java.lang.Object r4 = r4.vDE()
                        boolean r0 = r4 instanceof android.graphics.Bitmap
                        if (r0 == 0) goto L_0x0049
                        java.lang.ref.WeakReference r0 = r0
                        java.lang.Object r0 = r0.get()
                        android.view.View r0 = (android.view.View) r0
                        if (r0 != 0) goto L_0x0016
                        return
                    L_0x0016:
                        boolean r1 = com.bytedance.sdk.openadsdk.utils.jT.rJU()
                        if (r1 == 0) goto L_0x0041
                        boolean r1 = r0 instanceof android.widget.ImageView
                        if (r1 == 0) goto L_0x0032
                        r1 = r0
                        android.widget.ImageView r1 = (android.widget.ImageView) r1
                        android.graphics.drawable.BitmapDrawable r2 = new android.graphics.drawable.BitmapDrawable
                        android.content.res.Resources r0 = r0.getResources()
                        android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4
                        r2.<init>(r0, r4)
                        r1.setImageDrawable(r2)
                        return
                    L_0x0032:
                        android.graphics.drawable.BitmapDrawable r1 = new android.graphics.drawable.BitmapDrawable
                        android.content.res.Resources r2 = r0.getResources()
                        android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4
                        r1.<init>(r2, r4)
                        r0.setBackground(r1)
                        return
                    L_0x0041:
                        com.bytedance.sdk.openadsdk.ID.vDE$4$1 r1 = new com.bytedance.sdk.openadsdk.ID.vDE$4$1
                        r1.<init>(r0, r4)
                        r0.post(r1)
                    L_0x0049:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.ID.vDE.AnonymousClass4.Is(com.bytedance.sdk.component.eV.PLq):void");
                }
            });
        }
    }
}
