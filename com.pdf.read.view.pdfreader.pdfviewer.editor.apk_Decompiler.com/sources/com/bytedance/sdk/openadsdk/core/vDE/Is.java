package com.bytedance.sdk.openadsdk.core.vDE;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.ID;
import com.bytedance.sdk.openadsdk.core.Da.Da;
import com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.YWK;
import com.bytedance.sdk.openadsdk.utils.sp;
import java.lang.ref.WeakReference;

public class Is extends vDE {
    private boolean Eq = false;
    private boolean Is = true;
    private boolean Zgl = false;
    private WeakReference<C0087Is> jT;
    private int sp;
    private boolean vDE = false;

    /* renamed from: com.bytedance.sdk.openadsdk.core.vDE.Is$Is  reason: collision with other inner class name */
    public interface C0087Is {
        long getVideoProgress();
    }

    public Is(@NonNull Context context, @NonNull feP fep, @NonNull String str, int i) {
        super(context, fep, str, i);
    }

    private boolean Da() {
        feP fep = this.rJU;
        return feP.eV(fep) && fep.zcA() == 1;
    }

    private boolean EM(View view) {
        if (view == null) {
            return false;
        }
        if ((view instanceof rJU) || view.getId() == YWK.nr || view.getId() == YWK.Ki || view.getId() == YWK.oGK || view.getId() == YWK.qE || view.getId() == YWK.OD || view.getId() == 520093726 || view.getId() == YWK.Kc) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        int i = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return false;
            }
            if (EM(viewGroup.getChildAt(i))) {
                return true;
            }
            i++;
        }
    }

    private boolean VH() {
        return this instanceof Da;
    }

    private boolean nO() {
        feP fep = this.rJU;
        if (fep == null || VH()) {
            return false;
        }
        if (fep.sLi() != 5 && fep.sLi() != 15) {
            return false;
        }
        if (this.sp == 0) {
            this.sp = fep.WE();
        }
        vDE();
        Is();
        Eq();
        if (this.sp == 5 && Da() && Is() && !vDE() && !Eq()) {
            return false;
        }
        int i = this.sp;
        return i == 1 || i == 2 || i == 5;
    }

    public boolean Eq() {
        return false;
    }

    public void Is(boolean z) {
        this.Is = z;
    }

    public boolean vDE() {
        return false;
    }

    public void Eq(boolean z) {
        this.Eq = z;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:185:0x036b, code lost:
        if ((r12 instanceof com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU) == false) goto L_0x036d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:0x037a, code lost:
        if (((java.lang.Boolean) r12.getTag(520093762)).booleanValue() != false) goto L_0x037c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:210:0x03c8  */
    /* JADX WARNING: Removed duplicated region for block: B:212:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00f1  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0108  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x011e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(android.view.View r32, float r33, float r34, float r35, float r36, android.util.SparseArray<com.bytedance.sdk.openadsdk.core.vDE.Eq.Is> r37, boolean r38) {
        /*
            r31 = this;
            r11 = r31
            r10 = r32
            r9 = r38
            r2 = 2
            r0 = r31
            r1 = r32
            r3 = r33
            r4 = r34
            r5 = r35
            r6 = r36
            r7 = r37
            r8 = r38
            boolean r0 = r0.Is(r1, r2, r3, r4, r5, r6, r7, r8)
            if (r0 == 0) goto L_0x001e
            return
        L_0x001e:
            com.bytedance.sdk.openadsdk.core.model.feP r8 = r11.rJU
            r6 = 1
            r8.PLq((boolean) r6)
            r8.od()
            boolean r0 = r8.Bm()
            if (r0 != 0) goto L_0x0030
            r8.Eq((boolean) r6)
        L_0x0030:
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.feP.eV((com.bytedance.sdk.openadsdk.core.model.feP) r8)
            if (r0 == 0) goto L_0x003f
            java.lang.String r0 = r11.bTR
            long r1 = r8.FlD()
            com.bytedance.sdk.openadsdk.EM.Eq.vDE((com.bytedance.sdk.openadsdk.core.model.feP) r8, (java.lang.String) r0, (long) r1)
        L_0x003f:
            oOOO0O0O.o0O0OOO.BsUTWEAMAI r0 = r11.Bm
            if (r0 == 0) goto L_0x005f
            java.util.Map<java.lang.String, java.lang.Object> r0 = r11.uQ
            if (r0 != 0) goto L_0x004e
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r11.uQ = r0
        L_0x004e:
            java.util.Map<java.lang.String, java.lang.Object> r0 = r11.uQ
            oOOO0O0O.o0O0OOO.BsUTWEAMAI r1 = r11.Bm
            long r1 = r1.rJU()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "duration"
            r0.put(r2, r1)
        L_0x005f:
            int r7 = r8.Rb()
            r5 = 0
            r8.Ki(r5)
            com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU r0 = r11.YWK
            if (r0 == 0) goto L_0x0073
            if (r7 <= 0) goto L_0x006f
            r1 = r7
            goto L_0x0070
        L_0x006f:
            r1 = r5
        L_0x0070:
            r0.Is((int) r1)
        L_0x0073:
            java.util.Map<java.lang.String, java.lang.Object> r0 = r11.uQ
            java.lang.String r4 = "auto_click"
            java.lang.String r1 = "click_probability_jump"
            java.lang.String r2 = "dsp_click_type"
            if (r0 == 0) goto L_0x008a
            r0.remove(r2)
            java.util.Map<java.lang.String, java.lang.Object> r0 = r11.uQ
            r0.remove(r1)
            java.util.Map<java.lang.String, java.lang.Object> r0 = r11.uQ
            r0.remove(r4)
        L_0x008a:
            if (r7 <= 0) goto L_0x00bf
            java.util.Map<java.lang.String, java.lang.Object> r0 = r11.uQ
            if (r0 != 0) goto L_0x0097
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r11.uQ = r0
        L_0x0097:
            boolean r0 = r8.sZy()
            r3 = 11
            if (r0 == 0) goto L_0x00aa
            if (r7 >= r3) goto L_0x00aa
            java.util.Map<java.lang.String, java.lang.Object> r0 = r11.uQ
            java.lang.Integer r12 = java.lang.Integer.valueOf(r7)
            r0.put(r2, r12)
        L_0x00aa:
            if (r7 < r3) goto L_0x00bf
            int r0 = r8.lv()
            if (r0 != 0) goto L_0x00bf
            int r0 = com.bytedance.sdk.openadsdk.core.model.bTR.Is(r7)
            java.util.Map<java.lang.String, java.lang.Object> r2 = r11.uQ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.put(r1, r0)
        L_0x00bf:
            boolean r0 = r8.sZy()
            if (r0 == 0) goto L_0x0147
            if (r10 == 0) goto L_0x00d5
            r0 = 570425345(0x22000001, float:1.7347237E-18)
            java.lang.Object r0 = r10.getTag(r0)
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L_0x00d5
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x00d7
        L_0x00d5:
            java.lang.String r0 = "VAST_ACTION_BUTTON"
        L_0x00d7:
            com.bytedance.sdk.openadsdk.core.PLq.Is r1 = r8.LCB()
            r1.eV(r0)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L_0x00e7
            r11.Is((java.lang.String) r0)
        L_0x00e7:
            java.lang.ref.WeakReference<com.bytedance.sdk.openadsdk.core.vDE.Is$Is> r1 = r11.jT
            if (r1 == 0) goto L_0x00fe
            java.lang.Object r1 = r1.get()
            if (r1 == 0) goto L_0x00fe
            java.lang.ref.WeakReference<com.bytedance.sdk.openadsdk.core.vDE.Is$Is> r1 = r11.jT
            java.lang.Object r1 = r1.get()
            com.bytedance.sdk.openadsdk.core.vDE.Is$Is r1 = (com.bytedance.sdk.openadsdk.core.vDE.Is.C0087Is) r1
            long r1 = r1.getVideoProgress()
            goto L_0x0100
        L_0x00fe:
            r1 = 0
        L_0x0100:
            java.lang.String r3 = "VAST_ICON"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L_0x011e
            com.bytedance.sdk.openadsdk.core.PLq.Is r0 = r8.LCB()
            com.bytedance.sdk.openadsdk.core.PLq.vDE r0 = r0.vDE()
            if (r0 == 0) goto L_0x0147
            com.bytedance.sdk.openadsdk.core.PLq.Is r0 = r8.LCB()
            com.bytedance.sdk.openadsdk.core.PLq.vDE r0 = r0.vDE()
            r0.Is((long) r1)
            goto L_0x0147
        L_0x011e:
            java.lang.String r3 = "VAST_END_CARD"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x013c
            com.bytedance.sdk.openadsdk.core.PLq.Is r0 = r8.LCB()
            com.bytedance.sdk.openadsdk.core.PLq.Eq r0 = r0.Eq()
            if (r0 == 0) goto L_0x0147
            com.bytedance.sdk.openadsdk.core.PLq.Is r0 = r8.LCB()
            com.bytedance.sdk.openadsdk.core.PLq.Eq r0 = r0.Eq()
            r0.Is((long) r1)
            goto L_0x0147
        L_0x013c:
            com.bytedance.sdk.openadsdk.core.PLq.Is r0 = r8.LCB()
            com.bytedance.sdk.openadsdk.core.PLq.EM r0 = r0.Is()
            r0.bTR((long) r1)
        L_0x0147:
            boolean r0 = r31.nO()
            if (r0 == 0) goto L_0x015b
            boolean r0 = r31.EM((android.view.View) r32)
            if (r0 == 0) goto L_0x015b
            boolean r0 = r11.Eq
            if (r0 != 0) goto L_0x015b
            super.Is(r32, r33, r34, r35, r36, r37, r38)
            return
        L_0x015b:
            android.content.Context r0 = r11.EM
            if (r0 != 0) goto L_0x0165
            android.content.Context r0 = com.bytedance.sdk.openadsdk.core.uQ.Is()
            r11.EM = r0
        L_0x0165:
            android.content.Context r0 = r11.EM
            if (r0 != 0) goto L_0x016a
            return
        L_0x016a:
            boolean r0 = r11.Is((android.view.View) r10, (boolean) r9)
            if (r0 != 0) goto L_0x0171
            return
        L_0x0171:
            org.json.JSONObject r0 = com.bytedance.sdk.openadsdk.core.Da.ySz.Is((android.view.View) r32)
            com.bytedance.sdk.openadsdk.core.model.Bm r1 = r11.eV
            r19 = -1
            r20 = 0
            if (r1 == 0) goto L_0x018e
            int r0 = r1.eAq
            org.json.JSONObject r2 = r1.vZ
            org.json.JSONObject r3 = r1.uQ
            boolean r1 = r1.ID
            r16 = r0
            r21 = r1
            r17 = r2
            r18 = r3
            goto L_0x0196
        L_0x018e:
            r17 = r0
            r21 = r5
            r16 = r19
            r18 = r20
        L_0x0196:
            long r2 = r11.DaZ
            long r0 = r11.SSI
            java.lang.ref.WeakReference<android.view.View> r12 = r11.VH
            if (r12 != 0) goto L_0x01a5
            android.view.View r12 = r31.EM()
        L_0x01a2:
            r22 = r12
            goto L_0x01ac
        L_0x01a5:
            java.lang.Object r12 = r12.get()
            android.view.View r12 = (android.view.View) r12
            goto L_0x01a2
        L_0x01ac:
            java.lang.ref.WeakReference<android.view.View> r12 = r11.nO
            if (r12 != 0) goto L_0x01b7
            android.view.View r12 = r31.eV()
        L_0x01b4:
            r23 = r12
            goto L_0x01be
        L_0x01b7:
            java.lang.Object r12 = r12.get()
            android.view.View r12 = (android.view.View) r12
            goto L_0x01b4
        L_0x01be:
            java.lang.String r12 = r31.rJU()
            android.content.Context r13 = r11.EM
            float r13 = com.bytedance.sdk.openadsdk.utils.Ayh.bTR((android.content.Context) r13)
            android.content.Context r14 = r11.EM
            int r14 = com.bytedance.sdk.openadsdk.utils.Ayh.VH(r14)
            android.content.Context r15 = r11.EM
            float r15 = com.bytedance.sdk.openadsdk.utils.Ayh.Da(r15)
            r24 = r0
            r0 = r31
            r1 = r33
            r26 = r2
            r2 = r34
            r3 = r35
            r28 = r4
            r4 = r36
            r5 = r37
            r29 = r6
            r30 = r7
            r6 = r26
            r33 = r8
            r8 = r24
            r10 = r22
            r11 = r23
            com.bytedance.sdk.openadsdk.core.model.nO r0 = r0.Is(r1, r2, r3, r4, r5, r6, r8, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r10 = r31
            r10.PLq = r0
            r11 = 2
            if (r21 == 0) goto L_0x021a
            java.lang.String r1 = r10.bTR
            java.util.Map<java.lang.String, java.lang.Object> r2 = r10.uQ
            if (r38 == 0) goto L_0x0207
            r11 = r29
        L_0x0207:
            java.lang.String r3 = "click"
            r4 = 1
            r32 = r3
            r34 = r0
            r35 = r1
            r36 = r4
            r37 = r2
            r38 = r11
            com.bytedance.sdk.openadsdk.EM.Eq.Is((java.lang.String) r32, (com.bytedance.sdk.openadsdk.core.model.feP) r33, (com.bytedance.sdk.openadsdk.core.model.nO) r34, (java.lang.String) r35, (boolean) r36, (java.util.Map<java.lang.String, java.lang.Object>) r37, (int) r38)
            return
        L_0x021a:
            int r0 = r33.tm()
            r1 = 4
            r2 = 3
            if (r0 == r11) goto L_0x0233
            if (r0 == r2) goto L_0x0233
            if (r0 == r1) goto L_0x027b
            r3 = 5
            if (r0 == r3) goto L_0x023a
            r3 = 8
            if (r0 == r3) goto L_0x0233
            r12 = r32
            r0 = r19
            goto L_0x03c4
        L_0x0233:
            r12 = r32
            r13 = r33
            r14 = 0
            goto L_0x0301
        L_0x023a:
            java.lang.String r1 = r10.bTR
            java.lang.String r4 = r10.vDE((java.lang.String) r1)
            boolean r1 = android.text.TextUtils.isEmpty(r4)
            if (r1 != 0) goto L_0x0258
            com.bytedance.sdk.openadsdk.core.model.nO r3 = r10.PLq
            java.util.Map<java.lang.String, java.lang.Object> r6 = r10.uQ
            if (r38 == 0) goto L_0x024f
            r7 = r29
            goto L_0x0250
        L_0x024f:
            r7 = r11
        L_0x0250:
            java.lang.String r1 = "click_call"
            r5 = 1
            r2 = r33
            com.bytedance.sdk.openadsdk.EM.Eq.Is((java.lang.String) r1, (com.bytedance.sdk.openadsdk.core.model.feP) r2, (com.bytedance.sdk.openadsdk.core.model.nO) r3, (java.lang.String) r4, (boolean) r5, (java.util.Map<java.lang.String, java.lang.Object>) r6, (int) r7)
        L_0x0258:
            android.content.Context r1 = r32.getContext()
            java.lang.String r2 = r33.Sau()
            boolean r5 = com.bytedance.sdk.openadsdk.utils.sp.vDE(r1, r2)
            com.bytedance.sdk.openadsdk.core.model.nO r3 = r10.PLq
            java.lang.String r4 = r10.bTR
            java.util.Map<java.lang.String, java.lang.Object> r6 = r10.uQ
            if (r38 == 0) goto L_0x026f
            r7 = r29
            goto L_0x0270
        L_0x026f:
            r7 = r11
        L_0x0270:
            java.lang.String r1 = "click"
            r2 = r33
            com.bytedance.sdk.openadsdk.EM.Eq.Is((java.lang.String) r1, (com.bytedance.sdk.openadsdk.core.model.feP) r2, (com.bytedance.sdk.openadsdk.core.model.nO) r3, (java.lang.String) r4, (boolean) r5, (java.util.Map<java.lang.String, java.lang.Object>) r6, (int) r7)
            r12 = r32
            goto L_0x03c4
        L_0x027b:
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.SSI.vDE((com.bytedance.sdk.openadsdk.core.model.feP) r33)
            if (r1 == 0) goto L_0x028c
            com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd r1 = r10.vZ
            if (r1 != 0) goto L_0x0289
            com.bytedance.sdk.openadsdk.core.Eq.Is r1 = r10.ID
            if (r1 == 0) goto L_0x028c
        L_0x0289:
            r12 = r32
            goto L_0x028f
        L_0x028c:
            r12 = r32
            goto L_0x02c8
        L_0x028f:
            if (r12 == 0) goto L_0x0295
            android.app.Activity r20 = com.bytedance.sdk.component.utils.vDE.Is((android.view.View) r32)
        L_0x0295:
            if (r20 != 0) goto L_0x029a
            android.content.Context r1 = r10.EM
            goto L_0x029c
        L_0x029a:
            r1 = r20
        L_0x029c:
            int r3 = r10.Da
            com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd r4 = r10.vZ
            com.bytedance.sdk.openadsdk.core.Eq.Is r5 = r10.ID
            java.lang.String r6 = r10.bTR
            com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU r7 = r10.YWK
            r8 = 1
            r2 = r33
            r9 = r30
            boolean r5 = com.bytedance.sdk.openadsdk.core.Tf.Is(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            boolean r1 = r10.Is
            if (r1 == 0) goto L_0x03c4
            com.bytedance.sdk.openadsdk.core.model.nO r3 = r10.PLq
            java.lang.String r4 = r10.bTR
            java.util.Map<java.lang.String, java.lang.Object> r6 = r10.uQ
            if (r38 == 0) goto L_0x02be
            r7 = r29
            goto L_0x02bf
        L_0x02be:
            r7 = r11
        L_0x02bf:
            java.lang.String r1 = "click"
            r2 = r33
            com.bytedance.sdk.openadsdk.EM.Eq.Is((java.lang.String) r1, (com.bytedance.sdk.openadsdk.core.model.feP) r2, (com.bytedance.sdk.openadsdk.core.model.nO) r3, (java.lang.String) r4, (boolean) r5, (java.util.Map<java.lang.String, java.lang.Object>) r6, (int) r7)
            goto L_0x03c4
        L_0x02c8:
            com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU r1 = r10.YWK
            if (r1 == 0) goto L_0x03c4
            r13 = r33
            r1.Eq(r13)
            java.util.Map<java.lang.String, java.lang.Object> r6 = r10.uQ
            boolean r1 = r13.Bm()
            if (r1 == 0) goto L_0x02ea
            boolean r1 = r13.vZ()
            if (r1 != 0) goto L_0x02ea
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r2 = r28
            r6.put(r2, r1)
            r14 = 0
            r13.EM((boolean) r14)
        L_0x02ea:
            boolean r1 = r10.Is
            if (r1 == 0) goto L_0x03c4
            com.bytedance.sdk.openadsdk.core.model.nO r3 = r10.PLq
            java.lang.String r4 = r10.bTR
            if (r38 == 0) goto L_0x02f7
            r7 = r29
            goto L_0x02f8
        L_0x02f7:
            r7 = r11
        L_0x02f8:
            java.lang.String r1 = "click"
            r5 = 1
            r2 = r13
            com.bytedance.sdk.openadsdk.EM.Eq.Is((java.lang.String) r1, (com.bytedance.sdk.openadsdk.core.model.feP) r2, (com.bytedance.sdk.openadsdk.core.model.nO) r3, (java.lang.String) r4, (boolean) r5, (java.util.Map<java.lang.String, java.lang.Object>) r6, (int) r7)
            goto L_0x03c4
        L_0x0301:
            if (r0 != r2) goto L_0x0343
            java.lang.String r2 = r13.iM()
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L_0x0343
            java.lang.String r3 = "play.google.com/store"
            boolean r3 = r2.contains(r3)
            if (r3 == 0) goto L_0x0343
            java.lang.String r3 = "?id="
            int r3 = r2.indexOf(r3)
            int r3 = r3 + r1
            java.lang.String r1 = r2.substring(r3)
            android.content.Context r3 = r10.EM
            java.lang.String r4 = r10.bTR
            boolean r1 = com.bytedance.sdk.openadsdk.Dv.Is.Is.EM.Is(r3, r2, r1, r4, r13)
            if (r1 == 0) goto L_0x0343
            boolean r1 = r10.Is
            if (r1 == 0) goto L_0x03c4
            com.bytedance.sdk.openadsdk.core.model.nO r3 = r10.PLq
            java.lang.String r4 = r10.bTR
            java.util.Map<java.lang.String, java.lang.Object> r6 = r10.uQ
            if (r38 == 0) goto L_0x0339
            r7 = r29
            goto L_0x033a
        L_0x0339:
            r7 = r11
        L_0x033a:
            java.lang.String r1 = "click"
            r5 = 1
            r2 = r13
            com.bytedance.sdk.openadsdk.EM.Eq.Is((java.lang.String) r1, (com.bytedance.sdk.openadsdk.core.model.feP) r2, (com.bytedance.sdk.openadsdk.core.model.nO) r3, (java.lang.String) r4, (boolean) r5, (java.util.Map<java.lang.String, java.lang.Object>) r6, (int) r7)
            goto L_0x03c4
        L_0x0343:
            com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd r1 = r10.vZ
            if (r1 != 0) goto L_0x034b
            boolean r1 = r10.vDE
            if (r1 == 0) goto L_0x035e
        L_0x034b:
            com.bytedance.sdk.openadsdk.core.model.nO r3 = r10.PLq
            java.lang.String r4 = r10.bTR
            java.util.Map<java.lang.String, java.lang.Object> r6 = r10.uQ
            if (r38 == 0) goto L_0x0356
            r7 = r29
            goto L_0x0357
        L_0x0356:
            r7 = r11
        L_0x0357:
            java.lang.String r1 = "click_button"
            r5 = 1
            r2 = r13
            com.bytedance.sdk.openadsdk.EM.Eq.Is((java.lang.String) r1, (com.bytedance.sdk.openadsdk.core.model.feP) r2, (com.bytedance.sdk.openadsdk.core.model.nO) r3, (java.lang.String) r4, (boolean) r5, (java.util.Map<java.lang.String, java.lang.Object>) r6, (int) r7)
        L_0x035e:
            if (r12 == 0) goto L_0x036d
            int r1 = r32.getId()     // Catch:{ Exception -> 0x037f }
            r2 = 520093726(0x1f00001e, float:2.710515E-20)
            if (r1 == r2) goto L_0x037c
            boolean r1 = r12 instanceof com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU     // Catch:{ Exception -> 0x037f }
            if (r1 != 0) goto L_0x037c
        L_0x036d:
            r1 = 520093762(0x1f000042, float:2.7105268E-20)
            java.lang.Object r1 = r12.getTag(r1)     // Catch:{ Exception -> 0x037f }
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ Exception -> 0x037f }
            boolean r1 = r1.booleanValue()     // Catch:{ Exception -> 0x037f }
            if (r1 == 0) goto L_0x037f
        L_0x037c:
            com.bytedance.sdk.openadsdk.core.Tf.Is((boolean) r29)     // Catch:{ Exception -> 0x037f }
        L_0x037f:
            if (r12 == 0) goto L_0x0385
            android.app.Activity r20 = com.bytedance.sdk.component.utils.vDE.Is((android.view.View) r32)
        L_0x0385:
            if (r20 != 0) goto L_0x038a
            android.content.Context r1 = r10.EM
            goto L_0x038c
        L_0x038a:
            r1 = r20
        L_0x038c:
            boolean r2 = com.bytedance.sdk.openadsdk.core.model.ID.Eq((com.bytedance.sdk.openadsdk.core.model.feP) r13)
            if (r2 == 0) goto L_0x0398
            boolean r2 = r10.Zgl
            if (r2 == 0) goto L_0x0398
            r5 = r14
            goto L_0x03ae
        L_0x0398:
            int r3 = r10.Da
            com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd r4 = r10.vZ
            com.bytedance.sdk.openadsdk.core.Eq.Is r5 = r10.ID
            java.lang.String r6 = r10.bTR
            com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU r7 = r10.YWK
            r8 = 1
            r2 = r13
            r9 = r30
            boolean r1 = com.bytedance.sdk.openadsdk.core.Tf.Is(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            com.bytedance.sdk.openadsdk.core.Tf.Is((boolean) r14)
            r5 = r1
        L_0x03ae:
            boolean r1 = r10.Is
            if (r1 == 0) goto L_0x03c4
            com.bytedance.sdk.openadsdk.core.model.nO r3 = r10.PLq
            java.lang.String r4 = r10.bTR
            java.util.Map<java.lang.String, java.lang.Object> r6 = r10.uQ
            if (r38 == 0) goto L_0x03bd
            r7 = r29
            goto L_0x03be
        L_0x03bd:
            r7 = r11
        L_0x03be:
            java.lang.String r1 = "click"
            r2 = r13
            com.bytedance.sdk.openadsdk.EM.Eq.Is((java.lang.String) r1, (com.bytedance.sdk.openadsdk.core.model.feP) r2, (com.bytedance.sdk.openadsdk.core.model.nO) r3, (java.lang.String) r4, (boolean) r5, (java.util.Map<java.lang.String, java.lang.Object>) r6, (int) r7)
        L_0x03c4:
            com.bytedance.sdk.openadsdk.core.vDE.vDE$Is r1 = r10.eAq
            if (r1 == 0) goto L_0x03cb
            r1.Is(r12, r0)
        L_0x03cb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.vDE.Is.Is(android.view.View, float, float, float, float, android.util.SparseArray, boolean):void");
    }

    public void vDE(boolean z) {
        this.vDE = z;
    }

    private String vDE(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1695837674:
                if (str.equals("banner_ad")) {
                    c = 0;
                    break;
                }
                break;
            case -1263194568:
                if (str.equals("open_ad")) {
                    c = 1;
                    break;
                }
                break;
            case -712491894:
                if (str.equals("embeded_ad")) {
                    c = 2;
                    break;
                }
                break;
            case 1844104722:
                if (str.equals("interaction")) {
                    c = 3;
                    break;
                }
                break;
            case 2091589896:
                if (str.equals("slide_banner_ad")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return "banner_call";
            case 1:
                return "open_ad";
            case 2:
                return "feed_call";
            case 3:
                return "interaction_call";
            case 4:
                return "banner_call";
            default:
                return "";
        }
    }

    public void EM(boolean z) {
        this.Zgl = z;
    }

    public boolean Is() {
        feP fep = this.rJU;
        if (fep == null) {
            return true;
        }
        int vDE2 = uQ.EM().vDE(fep.aqf());
        int Eq2 = ID.Eq(uQ.Is());
        if (vDE2 == 1) {
            return sp.EM(Eq2);
        }
        if (vDE2 != 2) {
            if (vDE2 == 3) {
                return false;
            }
            if (vDE2 == 5 && !sp.EM(Eq2) && !sp.rJU(Eq2)) {
                return false;
            }
            return true;
        } else if (sp.eV(Eq2) || sp.EM(Eq2) || sp.rJU(Eq2)) {
            return true;
        } else {
            return false;
        }
    }

    public void Is(C0087Is is) {
        this.jT = new WeakReference<>(is);
    }
}
