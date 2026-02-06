package com.bytedance.sdk.openadsdk.core.PLq;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.utils.VH;
import com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq;
import com.bytedance.sdk.openadsdk.core.PLq.vDE.Is;
import com.bytedance.sdk.openadsdk.core.PLq.vDE.vDE;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class EM {
    private final AtomicBoolean Bm = new AtomicBoolean(false);
    public List<Eq> Da = new ArrayList();
    private boolean Dv;
    public List<Eq> EM = new ArrayList();
    public List<Eq> Eq = new ArrayList();
    private boolean ID;
    public List<Eq> Is = new ArrayList();
    public List<vDE> PLq = new ArrayList();
    public List<Eq> VH = new ArrayList();
    private long YWK;
    public List<Eq> bTR = new ArrayList();
    public List<Is> eAq = new ArrayList();
    public List<Eq> eV = new ArrayList();
    private String feP;
    public List<Eq> nO = new ArrayList();
    public List<Eq> rJU = new ArrayList();
    private final AtomicBoolean sWS = new AtomicBoolean(false);
    private feP uQ;
    public List<Eq> vDE = new ArrayList();
    private final Is vZ;
    private boolean ySz;

    public EM(Is is) {
        this.vZ = is;
    }

    public void Da(long j) {
        Is(j, this.VH, (com.bytedance.sdk.openadsdk.core.PLq.Is.Is) null);
    }

    public void EM(long j) {
        Is(j, this.eV, (com.bytedance.sdk.openadsdk.core.PLq.Is.Is) null, new Eq.vDE("video_progress", this.uQ, 1.0f));
    }

    public void Eq(long j) {
        Is(j, this.EM, (com.bytedance.sdk.openadsdk.core.PLq.Is.Is) null);
    }

    public void Is(com.bytedance.sdk.openadsdk.core.PLq.Is.Is is) {
        Is(-1, this.Is, is);
    }

    public void PLq(List<Eq> list) {
        this.VH.addAll(list);
    }

    public void VH(long j) {
        Is(j, this.nO, (com.bytedance.sdk.openadsdk.core.PLq.Is.Is) null);
    }

    public void bTR(long j) {
        Is(j, this.Da, (com.bytedance.sdk.openadsdk.core.PLq.Is.Is) null, new Eq.vDE("click", this.uQ));
    }

    public void eAq(List<Eq> list) {
        this.nO.addAll(list);
    }

    public void eV(long j) {
        if (this.sWS.compareAndSet(false, true)) {
            Is(j, this.rJU, (com.bytedance.sdk.openadsdk.core.PLq.Is.Is) null);
        }
    }

    public void nO(List<Eq> list) {
        this.Is.addAll(list);
    }

    public void rJU(long j) {
        Is(j, this.bTR, (com.bytedance.sdk.openadsdk.core.PLq.Is.Is) null);
    }

    public void vDE(long j) {
        Is(j, this.Eq, (com.bytedance.sdk.openadsdk.core.PLq.Is.Is) null);
    }

    private void vDE(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(NotificationCompat.CATEGORY_EVENT, str);
            com.bytedance.sdk.openadsdk.EM.Eq.vDE(this.uQ, this.feP, "vast_play_track", jSONObject);
        } catch (Throwable unused) {
        }
    }

    public void Da(List<vDE> list) {
        this.PLq.addAll(list);
        Collections.sort(this.PLq);
    }

    public void EM(List<Eq> list) {
        this.eV.addAll(list);
    }

    public void Eq(List<Eq> list) {
        this.EM.addAll(list);
    }

    public void Is(long j) {
        if (this.Bm.compareAndSet(false, true)) {
            Is(j, this.vDE, (com.bytedance.sdk.openadsdk.core.PLq.Is.Is) null, new Eq.vDE("show_impression", this.uQ));
        }
    }

    public void VH(List<Is> list) {
        this.eAq.addAll(list);
        Collections.sort(this.eAq);
    }

    public void bTR(List<Eq> list) {
        this.Da.addAll(list);
    }

    public void rJU(List<Eq> list) {
        this.bTR.addAll(list);
    }

    private JSONArray Eq() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (Is Is2 : this.eAq) {
            jSONArray.put(Is2.Is());
        }
        return jSONArray;
    }

    public void eV(List<Eq> list) {
        this.rJU.addAll(list);
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0077  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(long r8, long r10, com.bytedance.sdk.openadsdk.core.PLq.rJU r12) {
        /*
            r7 = this;
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r7.YWK
            long r0 = r0 - r2
            r2 = 1000(0x3e8, double:4.94E-321)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L_0x000e
            return
        L_0x000e:
            r0 = 0
            int r2 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r2 < 0) goto L_0x0087
            int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x0087
            long r0 = java.lang.System.currentTimeMillis()
            r7.YWK = r0
            float r0 = (float) r8
            float r10 = (float) r10
            float r0 = r0 / r10
            java.util.List r4 = r7.Is((long) r8, (float) r0)
            r10 = 1048576000(0x3e800000, float:0.25)
            int r11 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            r1 = 1
            if (r11 < 0) goto L_0x003f
            boolean r11 = r7.ID
            if (r11 != 0) goto L_0x003f
            java.lang.String r11 = "firstQuartile"
            r7.vDE((java.lang.String) r11)
            r7.ID = r1
            if (r12 == 0) goto L_0x003d
            r11 = 6
            r7.Is((com.bytedance.sdk.openadsdk.core.PLq.rJU) r12, (int) r11)
        L_0x003d:
            r0 = r10
            goto L_0x0070
        L_0x003f:
            r10 = 1056964608(0x3f000000, float:0.5)
            int r11 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r11 < 0) goto L_0x0057
            boolean r11 = r7.Dv
            if (r11 != 0) goto L_0x0057
            java.lang.String r11 = "midpoint"
            r7.vDE((java.lang.String) r11)
            r7.Dv = r1
            if (r12 == 0) goto L_0x003d
            r11 = 7
            r7.Is((com.bytedance.sdk.openadsdk.core.PLq.rJU) r12, (int) r11)
            goto L_0x003d
        L_0x0057:
            r10 = 1061158912(0x3f400000, float:0.75)
            int r11 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r11 < 0) goto L_0x0070
            boolean r11 = r7.ySz
            if (r11 != 0) goto L_0x0070
            java.lang.String r11 = "thirdQuartile"
            r7.vDE((java.lang.String) r11)
            r7.ySz = r1
            if (r12 == 0) goto L_0x003d
            r11 = 8
            r7.Is((com.bytedance.sdk.openadsdk.core.PLq.rJU) r12, (int) r11)
            goto L_0x003d
        L_0x0070:
            r10 = 1022739087(0x3cf5c28f, float:0.03)
            int r10 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r10 >= 0) goto L_0x0078
            r0 = 0
        L_0x0078:
            com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq$vDE r6 = new com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq$vDE
            java.lang.String r10 = "video_progress"
            com.bytedance.sdk.openadsdk.core.model.feP r11 = r7.uQ
            r6.<init>(r10, r11, r0)
            r5 = 0
            r1 = r7
            r2 = r8
            r1.Is(r2, r4, r5, r6)
        L_0x0087:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.PLq.EM.Is(long, long, com.bytedance.sdk.openadsdk.core.PLq.rJU):void");
    }

    public void vDE(List<Eq> list) {
        this.Eq.addAll(list);
    }

    private JSONArray vDE() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (vDE vDE2 : this.PLq) {
            jSONArray.put(vDE2.vDE());
        }
        return jSONArray;
    }

    private void Is(final rJU rju, final int i) {
        VH.vDE().post(new Runnable() {
            public void run() {
                rJU rju = rju;
                if (rju != null) {
                    rju.Is(i);
                }
            }
        });
    }

    private void Is(long j, List<Eq> list, com.bytedance.sdk.openadsdk.core.PLq.Is.Is is, Eq.vDE vde) {
        Is is2 = this.vZ;
        Eq.Is(list, is, j, is2 != null ? is2.bTR() : null, vde);
    }

    private void Is(long j, List<Eq> list, com.bytedance.sdk.openadsdk.core.PLq.Is.Is is) {
        Is(j, list, is, (Eq.vDE) null);
    }

    public List<Eq> Is(long j, float f) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.PLq.size(); i++) {
            vDE vde = this.PLq.get(i);
            if (vde.Is(f)) {
                arrayList.add(vde);
            }
        }
        for (int i2 = 0; i2 < this.eAq.size(); i2++) {
            Is is = this.eAq.get(i2);
            if (is.Is(j)) {
                arrayList.add(is);
            }
        }
        return arrayList;
    }

    public void Is(List<Eq> list) {
        this.vDE.addAll(list);
    }

    public JSONObject Is() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorTrackers", Eq.Is(this.Is));
        jSONObject.put(InMobiNetworkValues.IMPRESSION_TRACKERS, Eq.Is(this.vDE));
        jSONObject.put("pauseTrackers", Eq.Is(this.Eq));
        jSONObject.put("resumeTrackers", Eq.Is(this.EM));
        jSONObject.put("completeTrackers", Eq.Is(this.eV));
        jSONObject.put("closeTrackers", Eq.Is(this.rJU));
        jSONObject.put("skipTrackers", Eq.Is(this.bTR));
        jSONObject.put("clickTrackers", Eq.Is(this.Da));
        jSONObject.put("muteTrackers", Eq.Is(this.VH));
        jSONObject.put("unMuteTrackers", Eq.Is(this.nO));
        jSONObject.put("fractionalTrackers", vDE());
        jSONObject.put("absoluteTrackers", Eq());
        return jSONObject;
    }

    public void Is(JSONObject jSONObject) {
        nO(Eq.Is(jSONObject.optJSONArray("errorTrackers")));
        Is(Eq.Is(jSONObject.optJSONArray(InMobiNetworkValues.IMPRESSION_TRACKERS)));
        vDE(Eq.Is(jSONObject.optJSONArray("pauseTrackers"), true));
        Eq(Eq.Is(jSONObject.optJSONArray("resumeTrackers"), true));
        EM(Eq.Is(jSONObject.optJSONArray("completeTrackers")));
        eV(Eq.Is(jSONObject.optJSONArray("closeTrackers")));
        rJU(Eq.Is(jSONObject.optJSONArray("skipTrackers")));
        bTR(Eq.Is(jSONObject.optJSONArray("clickTrackers")));
        PLq(Eq.Is(jSONObject.optJSONArray("muteTrackers"), true));
        eAq(Eq.Is(jSONObject.optJSONArray("unMuteTrackers"), true));
        Da(Eq.vDE(jSONObject.optJSONArray("fractionalTrackers")));
        VH(Eq.Eq(jSONObject.optJSONArray("absoluteTrackers")));
    }

    public void Is(feP fep) {
        this.uQ = fep;
    }

    public void Is(String str) {
        this.feP = str;
    }

    public void Is(String str, long j) {
        if (!TextUtils.isEmpty(str) && j >= 0) {
            VH((List<Is>) Collections.singletonList(new Is.C0077Is(str, j).Is()));
        }
    }

    public void Is(String str, float f) {
        if (!TextUtils.isEmpty(str) && f >= 0.0f) {
            Da((List<vDE>) Collections.singletonList(new vDE.Is(str, f).Is()));
        }
    }

    public void Is(EM em) {
        nO(em.Is);
        Is(em.vDE);
        vDE(em.Eq);
        Eq(em.EM);
        EM(em.eV);
        eV(em.rJU);
        rJU(em.bTR);
        bTR(em.Da);
        PLq(em.VH);
        eAq(em.nO);
        Da(em.PLq);
        VH(em.eAq);
    }
}
