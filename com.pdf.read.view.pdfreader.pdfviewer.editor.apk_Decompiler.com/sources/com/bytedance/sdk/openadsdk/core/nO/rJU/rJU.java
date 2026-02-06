package com.bytedance.sdk.openadsdk.core.nO.rJU;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.core.PLq;
import com.bytedance.adsdk.ugeno.core.YWK;
import com.bytedance.adsdk.ugeno.core.eAq;
import com.bytedance.adsdk.ugeno.core.sWS;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.model.aW;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.nO.vDE.vDE;
import com.bytedance.sdk.openadsdk.core.widget.eV;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.ironsource.m5;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public class rJU extends Eq {
    private Eq SSI;
    private boolean aW = false;
    private Eq hi;
    private eV zN;

    public rJU(Context context, feP fep, boolean z, Is is, ViewGroup viewGroup) {
        super(context, fep, z, is, viewGroup);
    }

    private void eAq() {
        Eq eq = this.SSI;
        if (eq != null) {
            eq.Eq(8);
        }
        Eq eq2 = this.hi;
        if (eq2 != null) {
            eq2.Eq(8);
        }
    }

    private void vZ() {
        PLq pLq = new PLq();
        HashMap hashMap = new HashMap();
        hashMap.put("image_info", this.rJU.PLq());
        hashMap.put("cache_dir", this.rJU.Bm());
        pLq.Is((Map<String, Object>) hashMap);
        pLq.Is(this.vDE);
        pLq.Is(this.EM);
        pLq.vDE(this.DaZ);
        this.Is.Is("ad", pLq);
    }

    public Eq Da() {
        Eq<View> eq = this.Eq;
        if (eq == null) {
            return null;
        }
        return eq.eV("VideoV3");
    }

    public int EM() {
        vZ();
        this.Is.Is((sWS) this);
        this.Is.Is((YWK) this);
        aW YOp = this.eV.YOp();
        if (YOp != null) {
            try {
                this.Eq = this.Is.Is(this.EM, this.DaZ, YOp.eV());
            } catch (UnsatisfiedLinkError unused) {
                return 139;
            } catch (NoClassDefFoundError unused2) {
                return 140;
            } catch (Throwable unused3) {
                return ModuleDescriptor.MODULE_VERSION;
            }
        } else {
            this.Eq = this.Is.Is(this.EM, this.DaZ, (JSONObject) null);
        }
        if (this.Eq != null) {
            if (TextUtils.equals(this.iEF, "rewarded_video")) {
                this.SSI = this.Eq.eV("RVCountdown");
                this.hi = this.Eq.eV("RVSkipView");
            } else {
                this.SSI = this.Eq.eV("FVCountdown");
                this.hi = this.Eq.eV("FVSkipView");
            }
            eAq();
        }
        this.rJU.Tf().vDE();
        this.rJU.Tf().Eq();
        return 0;
    }

    public JSONObject Is() {
        JSONObject Eq = this.rJU.Eq();
        if (Eq != null) {
            return Eq.optJSONObject("xTemplate");
        }
        return null;
    }

    public void PLq() {
        eAq eaq = this.Is;
        if (eaq != null) {
            eaq.Is((Eq) this.Eq, m5.v, new Object[0]);
        }
    }

    public Eq VH() {
        return null;
    }

    public Eq bTR() {
        Eq<View> eq = this.Eq;
        if (eq == null) {
            return null;
        }
        return eq.eV("Playable");
    }

    public void nO() {
        eAq eaq = this.Is;
        if (eaq != null) {
            eaq.Is((Eq) this.Eq, "videoFail", new Object[0]);
        }
    }

    public void setSoundMute(boolean z) {
    }

    public void setTime(CharSequence charSequence, int i, int i2, boolean z) {
        if (this.Eq != null) {
            boolean z2 = true;
            if (i != 1) {
                z2 = false;
            }
            Is(charSequence, z2, i2, z);
            vDE(charSequence, z2, i2, z);
        }
    }

    public JSONObject vDE() {
        return this.rJU.Eq();
    }

    private void vDE(CharSequence charSequence, boolean z, int i, boolean z2) {
        Eq eq = this.hi;
        if (eq != null && (eq instanceof com.bytedance.sdk.openadsdk.core.nO.vDE.rJU)) {
            int i2 = 0;
            if (!z && !z2) {
                i2 = 8;
            }
            eq.Eq(i2);
        }
    }

    public void Is(eV eVVar) {
        this.zN = eVVar;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(com.bytedance.adsdk.ugeno.vDE.Eq r15, java.lang.String r16, com.bytedance.adsdk.ugeno.EM.rJU.Is r17) {
        /*
            r14 = this;
            r1 = r14
            r0 = 7
            r2 = 6
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 1
            java.lang.String r7 = "sendAdExtra"
            java.lang.String r8 = "sendLogExtra"
            r9 = -1
            r10 = 0
            r11 = 2
            com.bytedance.sdk.component.adexpress.vDE.Da r12 = r1.Da
            if (r12 != 0) goto L_0x0013
            return
        L_0x0013:
            if (r17 != 0) goto L_0x0016
            return
        L_0x0016:
            java.lang.String r12 = r17.vDE()
            r12.getClass()
            int r13 = r12.hashCode()
            switch(r13) {
                case -1882810668: goto L_0x00a6;
                case -1439599355: goto L_0x009d;
                case -511324706: goto L_0x0092;
                case -55818203: goto L_0x0087;
                case 3532159: goto L_0x007c;
                case 72484600: goto L_0x0071;
                case 804386914: goto L_0x0066;
                case 951590323: goto L_0x005b;
                case 1151744482: goto L_0x004e;
                case 1528469391: goto L_0x0041;
                case 1603466254: goto L_0x0034;
                case 1671642405: goto L_0x0027;
                default: goto L_0x0024;
            }
        L_0x0024:
            r12 = r9
            goto L_0x00af
        L_0x0027:
            java.lang.String r13 = "dislike"
            boolean r12 = r12.equals(r13)
            if (r12 != 0) goto L_0x0030
            goto L_0x0024
        L_0x0030:
            r12 = 11
            goto L_0x00af
        L_0x0034:
            java.lang.String r13 = "speedVideoOrTimer"
            boolean r12 = r12.equals(r13)
            if (r12 != 0) goto L_0x003d
            goto L_0x0024
        L_0x003d:
            r12 = 10
            goto L_0x00af
        L_0x0041:
            java.lang.String r13 = "openLinks"
            boolean r12 = r12.equals(r13)
            if (r12 != 0) goto L_0x004a
            goto L_0x0024
        L_0x004a:
            r12 = 9
            goto L_0x00af
        L_0x004e:
            java.lang.String r13 = "muteVideo"
            boolean r12 = r12.equals(r13)
            if (r12 != 0) goto L_0x0057
            goto L_0x0024
        L_0x0057:
            r12 = 8
            goto L_0x00af
        L_0x005b:
            java.lang.String r13 = "convert"
            boolean r12 = r12.equals(r13)
            if (r12 != 0) goto L_0x0064
            goto L_0x0024
        L_0x0064:
            r12 = r0
            goto L_0x00af
        L_0x0066:
            java.lang.String r13 = "videoControl"
            boolean r12 = r12.equals(r13)
            if (r12 != 0) goto L_0x006f
            goto L_0x0024
        L_0x006f:
            r12 = r2
            goto L_0x00af
        L_0x0071:
            java.lang.String r13 = "openPlayable"
            boolean r12 = r12.equals(r13)
            if (r12 != 0) goto L_0x007a
            goto L_0x0024
        L_0x007a:
            r12 = r3
            goto L_0x00af
        L_0x007c:
            java.lang.String r13 = "skip"
            boolean r12 = r12.equals(r13)
            if (r12 != 0) goto L_0x0085
            goto L_0x0024
        L_0x0085:
            r12 = r4
            goto L_0x00af
        L_0x0087:
            java.lang.String r13 = "pauseVideo"
            boolean r12 = r12.equals(r13)
            if (r12 != 0) goto L_0x0090
            goto L_0x0024
        L_0x0090:
            r12 = r5
            goto L_0x00af
        L_0x0092:
            java.lang.String r13 = "openPrivacy"
            boolean r12 = r12.equals(r13)
            if (r12 != 0) goto L_0x009b
            goto L_0x0024
        L_0x009b:
            r12 = r11
            goto L_0x00af
        L_0x009d:
            boolean r12 = r12.equals(r7)
            if (r12 != 0) goto L_0x00a4
            goto L_0x0024
        L_0x00a4:
            r12 = r6
            goto L_0x00af
        L_0x00a6:
            boolean r12 = r12.equals(r8)
            if (r12 != 0) goto L_0x00ae
            goto L_0x0024
        L_0x00ae:
            r12 = r10
        L_0x00af:
            switch(r12) {
                case 0: goto L_0x01d7;
                case 1: goto L_0x01c6;
                case 2: goto L_0x0129;
                case 3: goto L_0x0128;
                case 4: goto L_0x0126;
                case 5: goto L_0x011d;
                case 6: goto L_0x0128;
                case 7: goto L_0x011b;
                case 8: goto L_0x00f1;
                case 9: goto L_0x00fc;
                case 10: goto L_0x00b8;
                case 11: goto L_0x00b5;
                default: goto L_0x00b2;
            }
        L_0x00b2:
            r0 = r10
            goto L_0x0129
        L_0x00b5:
            r0 = r5
            goto L_0x0129
        L_0x00b8:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "onUGenEvent: "
            r0.<init>(r2)
            java.util.Map r2 = r17.Eq()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "UGenRender"
            com.bytedance.sdk.component.utils.ySz.vDE((java.lang.String) r2, (java.lang.String) r0)
            java.util.Map r0 = r17.Eq()
            r3 = 13
            if (r0 == 0) goto L_0x00f1
            java.util.Map r0 = r17.Eq()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x00f1
            java.util.Map r0 = r17.Eq()     // Catch:{ all -> 0x00f3 }
            java.lang.String r4 = "switch"
            java.lang.Object r0 = r0.get(r4)     // Catch:{ all -> 0x00f3 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x00f3 }
            int r9 = java.lang.Integer.parseInt(r0)     // Catch:{ all -> 0x00f3 }
        L_0x00f1:
            r0 = r3
            goto L_0x0129
        L_0x00f3:
            r0 = move-exception
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            com.bytedance.sdk.component.utils.ySz.Eq((java.lang.String) r2, (java.lang.Object[]) r0)
            goto L_0x00f1
        L_0x00fc:
            android.view.View r0 = r15.PLq()
            android.content.Context r3 = r14.Is((android.view.View) r0)
            android.content.Context r0 = r1.vDE
            boolean r4 = r0 instanceof android.app.Activity
            com.bytedance.sdk.openadsdk.core.nO.rJU.eV r2 = new com.bytedance.sdk.openadsdk.core.nO.rJU.eV
            r2.<init>()
            com.bytedance.sdk.openadsdk.core.model.feP r5 = r1.eV
            java.lang.String r6 = r1.iEF
            java.util.Map r7 = r17.Eq()
            com.bytedance.sdk.openadsdk.core.widget.eV r8 = r1.zN
            r2.Is(r3, r4, r5, r6, r7, r8)
            return
        L_0x011b:
            r0 = r11
            goto L_0x0129
        L_0x011d:
            com.bytedance.sdk.openadsdk.core.Da.sWS r0 = r1.VH
            if (r0 == 0) goto L_0x0125
            r2 = 0
            r0.vDE((org.json.JSONObject) r2)
        L_0x0125:
            return
        L_0x0126:
            r0 = r2
            goto L_0x0129
        L_0x0128:
            r0 = r4
        L_0x0129:
            int[] r2 = new int[r11]
            int[] r3 = new int[r11]
            java.lang.ref.WeakReference<android.view.View> r4 = r1.HO
            if (r4 == 0) goto L_0x014d
            java.lang.Object r4 = r4.get()
            android.view.View r4 = (android.view.View) r4
            int[] r4 = com.bytedance.sdk.openadsdk.utils.Ayh.Is((android.view.View) r4)
            if (r4 == 0) goto L_0x013e
            r2 = r4
        L_0x013e:
            java.lang.ref.WeakReference<android.view.View> r4 = r1.HO
            java.lang.Object r4 = r4.get()
            android.view.View r4 = (android.view.View) r4
            int[] r4 = com.bytedance.sdk.openadsdk.utils.Ayh.Eq((android.view.View) r4)
            if (r4 == 0) goto L_0x014d
            r3 = r4
        L_0x014d:
            com.bytedance.sdk.openadsdk.core.model.Bm$Is r4 = new com.bytedance.sdk.openadsdk.core.model.Bm$Is
            r4.<init>()
            float r5 = r1.Bm
            com.bytedance.sdk.openadsdk.core.model.Bm$Is r4 = r4.EM((float) r5)
            float r5 = r1.sWS
            com.bytedance.sdk.openadsdk.core.model.Bm$Is r4 = r4.Eq((float) r5)
            float r5 = r1.YWK
            com.bytedance.sdk.openadsdk.core.model.Bm$Is r4 = r4.vDE((float) r5)
            float r5 = r1.uQ
            com.bytedance.sdk.openadsdk.core.model.Bm$Is r4 = r4.Is((float) r5)
            long r7 = r1.ID
            com.bytedance.sdk.openadsdk.core.model.Bm$Is r4 = r4.vDE((long) r7)
            long r7 = r1.Dv
            com.bytedance.sdk.openadsdk.core.model.Bm$Is r4 = r4.Is((long) r7)
            com.bytedance.sdk.openadsdk.core.model.Bm$Is r4 = r4.Eq((int) r9)
            r5 = r2[r10]
            com.bytedance.sdk.openadsdk.core.model.Bm$Is r4 = r4.EM((int) r5)
            r2 = r2[r6]
            com.bytedance.sdk.openadsdk.core.model.Bm$Is r2 = r4.eV((int) r2)
            r4 = r3[r10]
            com.bytedance.sdk.openadsdk.core.model.Bm$Is r2 = r2.rJU((int) r4)
            r3 = r3[r6]
            com.bytedance.sdk.openadsdk.core.model.Bm$Is r2 = r2.bTR((int) r3)
            android.util.SparseArray<com.bytedance.sdk.openadsdk.core.vDE.Eq$Is> r3 = r1.Xfp
            com.bytedance.sdk.openadsdk.core.model.Bm$Is r2 = r2.Is((android.util.SparseArray<com.bytedance.sdk.openadsdk.core.vDE.Eq.Is>) r3)
            java.lang.String r3 = "tap"
            r4 = r16
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L_0x01a8
            boolean r3 = r1.ySz
            if (r3 == 0) goto L_0x01a7
            goto L_0x01a8
        L_0x01a7:
            r6 = r10
        L_0x01a8:
            com.bytedance.sdk.openadsdk.core.model.Bm$Is r2 = r2.Is((boolean) r6)
            java.lang.String r3 = r15.JB()
            com.bytedance.sdk.openadsdk.core.model.Bm$Is r2 = r2.Is((java.lang.String) r3)
            com.bytedance.sdk.openadsdk.core.model.Bm$Is r2 = r2.vDE((boolean) r10)
            com.bytedance.sdk.openadsdk.core.model.Bm r2 = r2.Is()
            com.bytedance.sdk.component.adexpress.vDE.Da r3 = r1.Da
            android.view.View r4 = r15.PLq()
            r3.Is(r4, r0, r2)
            return
        L_0x01c6:
            com.bytedance.sdk.openadsdk.core.nO.rJU.bTR r0 = new com.bytedance.sdk.openadsdk.core.nO.rJU.bTR
            r0.<init>()
            com.bytedance.sdk.openadsdk.core.model.feP r2 = r1.eV
            java.lang.String r3 = r1.iEF
            java.util.Map r4 = r17.Eq()
            r0.Is(r7, r2, r3, r4)
            return
        L_0x01d7:
            com.bytedance.sdk.openadsdk.core.nO.rJU.bTR r0 = new com.bytedance.sdk.openadsdk.core.nO.rJU.bTR
            r0.<init>()
            com.bytedance.sdk.openadsdk.core.model.feP r2 = r1.eV
            java.lang.String r3 = r1.iEF
            java.util.Map r4 = r17.Eq()
            r0.Is(r8, r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.nO.rJU.rJU.Is(com.bytedance.adsdk.ugeno.vDE.Eq, java.lang.String, com.bytedance.adsdk.ugeno.EM.rJU$Is):void");
    }

    private void Is(CharSequence charSequence, boolean z, int i, boolean z2) {
        int i2;
        Eq eq = this.SSI;
        if (eq != null && (eq instanceof vDE)) {
            try {
                i2 = Integer.parseInt((String) charSequence);
            } catch (Exception unused) {
                ySz.Eq("UGenRender", "parse duration exception", charSequence);
                i2 = 0;
            }
            if (z2 || i2 <= 0 || this.aW) {
                this.SSI.Eq(8);
                return;
            }
            this.SSI.Eq(0);
            if (!z && this.rJU.Is() && com.bytedance.sdk.component.adexpress.EM.rJU.vDE(this.rJU.EM())) {
                ((vDE) this.SSI).PLq(String.valueOf(i));
            } else if ("open_ad".equals(this.rJU.EM()) || !this.rJU.Is()) {
                ((vDE) this.SSI).PLq(String.valueOf(charSequence));
            } else {
                this.aW = true;
                this.SSI.Eq(8);
            }
        }
    }

    private Context Is(View view) {
        Activity Is = view != null ? com.bytedance.sdk.component.utils.vDE.Is(view) : null;
        return Is == null ? this.vDE : Is;
    }

    public void Is(long j, long j2) {
        super.Is(j, j2);
        eAq eaq = this.Is;
        if (eaq != null) {
            eaq.Is((Eq) this.Eq, "videoProgress", Long.valueOf(j), Long.valueOf(j2));
        }
    }
}
