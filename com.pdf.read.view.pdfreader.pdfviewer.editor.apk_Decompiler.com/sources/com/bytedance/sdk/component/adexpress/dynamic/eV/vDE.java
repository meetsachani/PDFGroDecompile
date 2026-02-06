package com.bytedance.sdk.component.adexpress.dynamic.eV;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;
import com.bytedance.sdk.component.adexpress.dynamic.EM.eV;
import com.bytedance.sdk.component.adexpress.dynamic.EM.rJU;
import com.bytedance.sdk.component.adexpress.vDE.vZ;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONException;
import org.json.JSONObject;

public class vDE {
    private String Da;
    private double EM = Math.random();
    public Map<String, Eq> Eq = new HashMap();
    public Map<String, Eq> Is = new HashMap();
    private vZ VH;
    private double bTR;
    private double eV;
    private int rJU;
    public Map<String, Eq> vDE = new HashMap();

    public static class Eq {
        float Is;
        float vDE;

        public Eq() {
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("UnitSize{width=");
            sb.append(this.Is);
            sb.append(", height=");
            return C2371HISPj7KHQ7.OooO0OO(sb, this.vDE, '}');
        }

        public Eq(float f, float f2) {
            this.Is = f;
            this.vDE = f2;
        }
    }

    public static class Is implements Cloneable {
        float Eq;
        float Is;
        boolean vDE;

        public Object clone() {
            try {
                return (Is) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$vDE  reason: collision with other inner class name */
    public static class C0050vDE {
        double EM;
        int Eq;
        float Is;
        float eV;
        int vDE;

        public static JSONObject Is(C0050vDE vde) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(TtmlNode.ATTR_TTS_FONT_SIZE, (double) vde.Is);
                jSONObject.put("letterSpacing", vde.vDE);
                jSONObject.put("lineHeight", vde.EM);
                jSONObject.put("maxWidth", (double) vde.eV);
                jSONObject.put(TtmlNode.ATTR_TTS_FONT_WEIGHT, vde.Eq);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    public vDE(double d, int i, double d2, String str, vZ vZVar) {
        this.eV = d;
        this.rJU = i;
        this.bTR = d2;
        this.Da = str;
        this.VH = vZVar;
    }

    private Eq eV(Da da, float f, float f2) {
        String str = da.Eq() + "_" + f + "_" + f2;
        if (this.Eq.containsKey(str)) {
            return this.Eq.get(str);
        }
        Eq rJU2 = rJU(da, f, f2);
        this.Eq.put(str, rJU2);
        return rJU2;
    }

    private Eq rJU(Da da, float f, float f2) {
        new Eq();
        rJU eV2 = da.nO().eV();
        da.nO().Eq();
        eV2.Zc();
        float ID = eV2.ID();
        int SFV = eV2.SFV();
        double Dr = eV2.Dr();
        int sIi = eV2.sIi();
        boolean qE = eV2.qE();
        boolean UJ = eV2.UJ();
        int OD = eV2.OD();
        C0050vDE vde = new C0050vDE();
        vde.Is = ID;
        vde.vDE = SFV;
        vde.Eq = sIi;
        vde.EM = Dr;
        vde.eV = f;
        return Is(da.nO().Eq(), vde, qE, UJ, OD, da);
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00ec  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0115  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0120  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.bytedance.sdk.component.adexpress.dynamic.eV.vDE.Eq EM(com.bytedance.sdk.component.adexpress.dynamic.EM.Da r21, float r22, float r23) {
        /*
            r20 = this;
            r0 = r20
            r1 = r22
            r2 = r23
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r3 = new com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq
            r3.<init>()
            r4 = 0
            int r5 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r5 <= 0) goto L_0x0146
            int r5 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r5 > 0) goto L_0x0016
            goto L_0x0146
        L_0x0016:
            boolean r5 = r21.ID()
            if (r5 == 0) goto L_0x0021
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r1 = r20.Is((com.bytedance.sdk.component.adexpress.dynamic.EM.Da) r21, (float) r22, (float) r23)
            return r1
        L_0x0021:
            float r5 = r21.Da()
            float r6 = r21.VH()
            float r7 = r21.sWS()
            float r8 = r21.YWK()
            com.bytedance.sdk.component.adexpress.dynamic.EM.eV r9 = r21.nO()
            com.bytedance.sdk.component.adexpress.dynamic.EM.rJU r9 = r9.eV()
            java.lang.String r10 = r9.zN()
            java.lang.String r9 = r9.hi()
            java.lang.String r11 = "flex"
            boolean r12 = android.text.TextUtils.equals(r10, r11)
            java.lang.String r13 = "auto"
            if (r12 != 0) goto L_0x0057
            boolean r12 = android.text.TextUtils.equals(r10, r13)
            if (r12 == 0) goto L_0x0052
            goto L_0x0057
        L_0x0052:
            float r5 = java.lang.Math.min(r5, r1)
            goto L_0x0058
        L_0x0057:
            r5 = r1
        L_0x0058:
            float r5 = r5 - r7
            java.lang.String r12 = "scale"
            boolean r12 = android.text.TextUtils.equals(r9, r12)
            if (r12 == 0) goto L_0x0076
            float r12 = r5 / r6
            int r12 = java.lang.Math.round(r12)
            float r12 = (float) r12
            float r12 = r12 + r8
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 <= 0) goto L_0x0089
            float r5 = r2 - r8
            float r5 = r5 * r6
            int r5 = java.lang.Math.round(r5)
            float r5 = (float) r5
            goto L_0x0088
        L_0x0076:
            boolean r12 = android.text.TextUtils.equals(r9, r13)
            if (r12 != 0) goto L_0x0088
            boolean r12 = android.text.TextUtils.equals(r9, r11)
            if (r12 == 0) goto L_0x0083
            goto L_0x0088
        L_0x0083:
            float r12 = java.lang.Math.min(r6, r2)
            goto L_0x0089
        L_0x0088:
            r12 = r2
        L_0x0089:
            float r12 = r12 - r8
            java.util.List r6 = r21.uQ()
            java.util.Iterator r14 = r6.iterator()
            r15 = r4
            r16 = r15
        L_0x0095:
            boolean r17 = r14.hasNext()
            if (r17 == 0) goto L_0x00e4
            java.lang.Object r17 = r14.next()
            r18 = r14
            r14 = r17
            java.util.List r14 = (java.util.List) r14
            r17 = r3
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r3 = r0.vDE((java.util.List<com.bytedance.sdk.component.adexpress.dynamic.EM.Da>) r14, (float) r5, (float) r12)
            boolean r14 = r0.vDE((java.util.List<com.bytedance.sdk.component.adexpress.dynamic.EM.Da>) r14)
            if (r14 == 0) goto L_0x00b5
            r14 = 1065353216(0x3f800000, float:1.0)
            float r4 = r4 + r14
            goto L_0x00bc
        L_0x00b5:
            float r14 = r3.Is
            float r14 = java.lang.Math.max(r15, r14)
            r15 = r14
        L_0x00bc:
            com.bytedance.sdk.component.adexpress.dynamic.EM.eV r14 = r21.nO()
            java.lang.String r14 = r14.vDE()
            r19 = r4
            java.lang.String r4 = "carousel"
            boolean r4 = r14.equals(r4)
            if (r4 == 0) goto L_0x00df
            float r4 = r21.VH()
            float r3 = r3.vDE
            float r16 = java.lang.Math.max(r4, r3)
        L_0x00d8:
            r3 = r17
            r14 = r18
            r4 = r19
            goto L_0x0095
        L_0x00df:
            float r3 = r3.vDE
            float r16 = r16 + r3
            goto L_0x00d8
        L_0x00e4:
            r17 = r3
            boolean r3 = android.text.TextUtils.equals(r10, r13)
            if (r3 == 0) goto L_0x010f
            int r3 = r6.size()
            float r3 = (float) r3
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 != 0) goto L_0x00f7
            r5 = r1
            goto L_0x010f
        L_0x00f7:
            java.util.Iterator r3 = r6.iterator()
        L_0x00fb:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x010e
            java.lang.Object r4 = r3.next()
            java.util.List r4 = (java.util.List) r4
            r0.Eq((java.util.List<com.bytedance.sdk.component.adexpress.dynamic.EM.Da>) r4)
            r0.vDE((java.util.List<com.bytedance.sdk.component.adexpress.dynamic.EM.Da>) r4, (float) r15, (float) r12)
            goto L_0x00fb
        L_0x010e:
            r5 = r15
        L_0x010f:
            boolean r3 = android.text.TextUtils.equals(r9, r13)
            if (r3 == 0) goto L_0x0120
            int r3 = (r16 > r2 ? 1 : (r16 == r2 ? 0 : -1))
            if (r3 > 0) goto L_0x011c
            r12 = r16
            goto L_0x0135
        L_0x011c:
            r0.Is((java.util.List<java.util.List<com.bytedance.sdk.component.adexpress.dynamic.EM.Da>>) r6, (float) r5, (float) r12)
            goto L_0x0135
        L_0x0120:
            java.lang.String r3 = "fixed"
            boolean r3 = android.text.TextUtils.equals(r9, r3)
            if (r3 != 0) goto L_0x012e
            boolean r3 = android.text.TextUtils.equals(r9, r11)
            if (r3 == 0) goto L_0x0135
        L_0x012e:
            int r3 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r3 >= 0) goto L_0x0135
            r0.Is((java.util.List<java.util.List<com.bytedance.sdk.component.adexpress.dynamic.EM.Da>>) r6, (float) r5, (float) r12)
        L_0x0135:
            float r5 = r5 + r7
            float r12 = r12 + r8
            float r1 = java.lang.Math.min(r5, r1)
            r3 = r17
            r3.Is = r1
            float r1 = java.lang.Math.min(r12, r2)
            r3.vDE = r1
            return r3
        L_0x0146:
            r3.Is = r4
            r3.vDE = r4
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.eV.vDE.EM(com.bytedance.sdk.component.adexpress.dynamic.EM.Da, float, float):com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq");
    }

    public Eq Eq(Da da, float f, float f2) {
        if (da == null) {
            return null;
        }
        Eq Is2 = Is(da);
        if (Is2 != null && (Is2.Is != 0.0f || Is2.vDE != 0.0f)) {
            return Is2;
        }
        Eq EM2 = EM(da, f, f2);
        Is(da, EM2);
        return EM2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00d1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.bytedance.sdk.component.adexpress.dynamic.eV.vDE.Eq Is(com.bytedance.sdk.component.adexpress.dynamic.EM.Da r13, float r14, float r15) {
        /*
            r12 = this;
            com.bytedance.sdk.component.adexpress.dynamic.EM.eV r0 = r13.nO()
            java.lang.String r0 = r0.Eq()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 0
            if (r0 == 0) goto L_0x0023
            com.bytedance.sdk.component.adexpress.dynamic.EM.eV r0 = r13.nO()
            com.bytedance.sdk.component.adexpress.dynamic.EM.rJU r0 = r0.eV()
            java.lang.String r0 = r0.fbV()
            if (r0 != 0) goto L_0x0023
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r13 = new com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq
            r13.<init>(r1, r1)
            return r13
        L_0x0023:
            java.lang.String r0 = "creative-playable-bait"
            boolean r0 = oOOO0O0O.o00oO0o.C3038OoooO.OooOOOo(r13, r0)
            if (r0 == 0) goto L_0x0031
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r13 = new com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq
            r13.<init>(r1, r1)
            return r13
        L_0x0031:
            float r0 = r13.Da()
            float r1 = r13.VH()
            com.bytedance.sdk.component.adexpress.dynamic.EM.eV r2 = r13.nO()
            com.bytedance.sdk.component.adexpress.dynamic.EM.rJU r2 = r2.eV()
            java.lang.String r3 = r2.zN()
            java.lang.String r2 = r2.hi()
            int r4 = r13.vZ()
            float r4 = (float) r4
            int r5 = r13.Bm()
            float r5 = (float) r5
            float r6 = r13.sWS()
            float r7 = r13.YWK()
            java.lang.String r8 = "fixed"
            boolean r9 = android.text.TextUtils.equals(r3, r8)
            java.lang.String r10 = "flex"
            java.lang.String r11 = "auto"
            if (r9 == 0) goto L_0x007e
            float r14 = java.lang.Math.min(r0, r14)
            boolean r0 = android.text.TextUtils.equals(r2, r11)
            if (r0 == 0) goto L_0x00af
            float r0 = r14 - r6
            float r1 = r15 - r7
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r13 = r12.vDE((com.bytedance.sdk.component.adexpress.dynamic.EM.Da) r13, (float) r0, (float) r1)
            float r13 = r13.vDE
        L_0x007b:
            float r1 = r13 + r7
            goto L_0x00af
        L_0x007e:
            boolean r9 = android.text.TextUtils.equals(r3, r11)
            if (r9 == 0) goto L_0x0097
            float r14 = r14 - r6
            float r0 = r15 - r7
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r13 = r12.vDE((com.bytedance.sdk.component.adexpress.dynamic.EM.Da) r13, (float) r14, (float) r0)
            float r14 = r13.Is
            float r14 = r14 + r6
            boolean r0 = android.text.TextUtils.equals(r2, r11)
            if (r0 == 0) goto L_0x00af
            float r13 = r13.vDE
            goto L_0x007b
        L_0x0097:
            boolean r3 = android.text.TextUtils.equals(r3, r10)
            if (r3 == 0) goto L_0x00ae
            boolean r0 = android.text.TextUtils.equals(r2, r11)
            if (r0 == 0) goto L_0x00af
            float r0 = r14 - r6
            float r1 = r15 - r7
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r13 = r12.vDE((com.bytedance.sdk.component.adexpress.dynamic.EM.Da) r13, (float) r0, (float) r1)
            float r13 = r13.vDE
            goto L_0x007b
        L_0x00ae:
            r14 = r0
        L_0x00af:
            java.lang.String r13 = "scale"
            boolean r13 = android.text.TextUtils.equals(r2, r13)
            if (r13 == 0) goto L_0x00d1
            float r13 = r14 - r4
            float r13 = r13 / r1
            int r13 = java.lang.Math.round(r13)
            float r13 = (float) r13
            float r13 = r13 + r5
            int r0 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r0 <= 0) goto L_0x00cf
            float r13 = r15 - r5
            float r13 = r13 * r1
            int r13 = java.lang.Math.round(r13)
            float r13 = (float) r13
            float r14 = r13 + r4
            goto L_0x00e5
        L_0x00cf:
            r15 = r13
            goto L_0x00e5
        L_0x00d1:
            boolean r13 = android.text.TextUtils.equals(r2, r8)
            if (r13 == 0) goto L_0x00dd
            float r1 = r1 + r5
            float r15 = java.lang.Math.min(r1, r15)
            goto L_0x00e5
        L_0x00dd:
            boolean r13 = android.text.TextUtils.equals(r2, r10)
            if (r13 == 0) goto L_0x00e4
            goto L_0x00e5
        L_0x00e4:
            r15 = r1
        L_0x00e5:
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r13 = new com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq
            r13.<init>()
            r13.Is = r14
            r13.vDE = r15
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.eV.vDE.Is(com.bytedance.sdk.component.adexpress.dynamic.EM.Da, float, float):com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq");
    }

    public Eq vDE(Da da, float f, float f2) {
        Eq eq = new Eq();
        if (da.nO().eV() == null) {
            return eq;
        }
        Eq eV2 = eV(da, f, f2);
        float f3 = eV2.Is;
        float f4 = eV2.vDE;
        eq.Is = Math.min(f3, f);
        eq.vDE = Math.min(f4, f2);
        return eq;
    }

    private Eq Eq(List<Da> list, float f, float f2) {
        float f3;
        EM(list);
        Eq eq = new Eq();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Da next : list) {
            rJU eV2 = next.nO().eV();
            if (eV2.pM() == 1 || eV2.pM() == 2) {
                arrayList.add(next);
            }
            if (!(eV2.pM() == 1 || eV2.pM() == 2)) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Eq((Da) it2.next(), f, f2);
        }
        if (arrayList2.size() <= 0) {
            return eq;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Float.valueOf(Eq((Da) it3.next(), f, f2).Is));
        }
        ArrayList arrayList4 = new ArrayList();
        int i = 0;
        while (true) {
            f3 = 0.0f;
            if (i >= arrayList2.size()) {
                break;
            }
            Da da = (Da) arrayList2.get(i);
            String zN = da.nO().eV().zN();
            float Da2 = da.Da();
            boolean equals = TextUtils.equals(zN, "flex");
            if (TextUtils.equals(zN, "auto")) {
                List<List<Da>> uQ = da.uQ();
                if (uQ != null && uQ.size() > 0) {
                    Iterator<List<Da>> it4 = uQ.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            if (vDE(it4.next())) {
                                equals = true;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                equals = false;
            }
            Is is = new Is();
            if (!equals) {
                Da2 = ((Float) arrayList3.get(i)).floatValue();
            }
            is.Is = Da2;
            is.vDE = !equals;
            if (equals) {
                f3 = ((Float) arrayList3.get(i)).floatValue();
            }
            is.Eq = f3;
            arrayList4.add(is);
            i++;
        }
        Is((List<Is>) arrayList4, f, (List<Da>) arrayList2);
        List<Is> Is2 = nO.Is(f, arrayList4);
        float f4 = 0.0f;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            f4 += Is2.get(i2).Is;
            if (((Float) arrayList3.get(i2)).floatValue() != Is2.get(i2).Is) {
                EM((Da) arrayList2.get(i2));
            }
        }
        Iterator it5 = arrayList2.iterator();
        int i3 = 0;
        boolean z = false;
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            i3++;
            if (!vDE((Da) it5.next())) {
                z = false;
                break;
            } else if (i3 == arrayList2.size()) {
                z = true;
            }
        }
        if (z) {
            f3 = f2;
        }
        ArrayList arrayList5 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            Da da2 = (Da) arrayList2.get(i4);
            Eq Eq2 = Eq(da2, Is2.get(i4).Is, f2);
            if (!vDE(da2)) {
                f3 = Math.max(f3, Eq2.vDE);
            }
            arrayList5.add(Eq2);
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it6 = arrayList5.iterator();
        while (it6.hasNext()) {
            arrayList6.add(Float.valueOf(((Eq) it6.next()).vDE));
        }
        if (!z) {
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                Da da3 = (Da) arrayList2.get(i5);
                if (vDE(da3) && ((Float) arrayList6.get(i5)).floatValue() != f3) {
                    EM(da3);
                    Eq(da3, Is2.get(i5).Is, f3);
                }
            }
        }
        eq.Is = f4;
        eq.vDE = f3;
        return eq;
    }

    private boolean vDE(List<Da> list) {
        List<List<Da>> uQ;
        for (Da nO : list) {
            if (TextUtils.equals(nO.nO().eV().zN(), "flex")) {
                return true;
            }
        }
        Iterator<Da> it2 = list.iterator();
        while (true) {
            boolean z = false;
            while (true) {
                if (!it2.hasNext()) {
                    return z;
                }
                Da next = it2.next();
                if (TextUtils.equals(next.nO().eV().zN(), "auto") && (uQ = next.uQ()) != null) {
                    Iterator<List<Da>> it3 = uQ.iterator();
                    int i = 0;
                    while (true) {
                        if (!it3.hasNext()) {
                            continue;
                            break;
                        }
                        List next2 = it3.next();
                        i++;
                        if (vDE((List<Da>) next2)) {
                            if (i == next2.size()) {
                                z = true;
                            }
                        }
                    }
                }
            }
        }
    }

    private String eV(Da da) {
        return da.Eq();
    }

    private Eq vDE(List<Da> list, float f, float f2) {
        Eq Is2 = Is(list);
        if (Is2 != null && (Is2.Is != 0.0f || Is2.vDE != 0.0f)) {
            return Is2;
        }
        Eq Eq2 = Eq(list, f, f2);
        Is(list, Eq2);
        return Eq2;
    }

    private boolean vDE(Da da) {
        if (da == null) {
            return false;
        }
        if (TextUtils.equals(da.nO().eV().hi(), "flex")) {
            return true;
        }
        return Eq(da);
    }

    private Eq Is(String str, C0050vDE vde, boolean z, boolean z2, int i, Da da) {
        return PLq.Is(str, da.nO().vDE(), C0050vDE.Is(vde).toString(), z, z2, i, da, this.eV, this.rJU, this.bTR, this.Da, this.VH);
    }

    private void EM(Da da) {
        this.Is.remove(eV(da));
        List<List<Da>> uQ = da.uQ();
        if (uQ != null && uQ.size() > 0) {
            for (List<Da> Eq2 : uQ) {
                Eq(Eq2);
            }
        }
    }

    private void Is(List<List<Da>> list, float f, float f2) {
        float f3;
        if (list != null && list.size() > 0) {
            boolean z = false;
            for (List<Da> Is2 : list) {
                if (Is(Is2, false)) {
                    z = true;
                }
            }
            ArrayList arrayList = new ArrayList();
            for (List next : list) {
                Is is = new Is();
                boolean Is3 = Is((List<Da>) next, !z);
                Eq vDE2 = vDE((List<Da>) next, f, f2);
                if (Is3) {
                    f3 = 1.0f;
                } else {
                    f3 = vDE2.vDE;
                }
                is.Is = f3;
                is.vDE = !Is3;
                arrayList.add(is);
            }
            List<Is> Is4 = nO.Is(f2, arrayList);
            for (int i = 0; i < list.size(); i++) {
                if (((Is) arrayList.get(i)).Is != Is4.get(i).Is) {
                    List list2 = list.get(i);
                    Eq((List<Da>) list2);
                    vDE((List<Da>) list2, f, Is4.get(i).Is);
                }
            }
        }
    }

    private String EM(List<Da> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            String Eq2 = list.get(i).Eq();
            if (i < list.size() - 1) {
                sb.append(Eq2);
                sb.append("-");
            } else {
                sb.append(Eq2);
            }
        }
        return sb.toString();
    }

    private boolean Is(List<Da> list, boolean z) {
        for (Da next : list) {
            rJU eV2 = next.nO().eV();
            String hi = eV2.hi();
            if (TextUtils.equals(hi, "flex") || (z && ((TextUtils.equals(eV2.zN(), "flex") && TextUtils.equals(eV2.hi(), "scale") && eV.Is.get(next.nO().vDE()).intValue() == 7) || TextUtils.equals(hi, "flex")))) {
                return true;
            }
        }
        for (Da Eq2 : list) {
            if (Eq(Eq2)) {
                return true;
            }
        }
        return false;
    }

    private boolean Eq(Da da) {
        List<List<Da>> uQ;
        if (!da.ID() && TextUtils.equals(da.nO().eV().hi(), "auto") && (uQ = da.uQ()) != null && uQ.size() > 0) {
            if (uQ.size() == 1) {
                for (Da vDE2 : uQ.get(0)) {
                    if (!vDE(vDE2)) {
                        return false;
                    }
                }
                return true;
            }
            for (List<Da> Is2 : uQ) {
                if (Is(Is2, true)) {
                    return true;
                }
            }
        }
        return false;
    }

    private void Is(List<Is> list, float f, List<Da> list2) {
        float f2 = 0.0f;
        for (Is next : list) {
            if (next.vDE) {
                f2 += next.Is;
            }
        }
        if (f2 > f) {
            int i = 0;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (list.get(i2).vDE && list2.get(i2).HO()) {
                    i++;
                }
            }
            if (i > 0) {
                float ceil = (float) (Math.ceil((double) (((f2 - f) / ((float) i)) * 1000.0f)) / 1000.0d);
                for (int i3 = 0; i3 < list2.size(); i3++) {
                    Is is = list.get(i3);
                    if (is.vDE && list2.get(i3).HO()) {
                        is.Is -= ceil;
                    }
                }
            }
        }
    }

    private void Eq(List<Da> list) {
        if (list != null && list.size() > 0) {
            this.vDE.remove(EM(list));
            for (Da EM2 : list) {
                EM(EM2);
            }
        }
    }

    public void Is() {
        this.Eq.clear();
        this.Is.clear();
        this.vDE.clear();
    }

    public Eq Is(Da da) {
        return this.Is.get(eV(da));
    }

    public Eq Is(List<Da> list) {
        return this.vDE.get(EM(list));
    }

    private void Is(Da da, Eq eq) {
        this.Is.put(eV(da), eq);
    }

    private void Is(List<Da> list, Eq eq) {
        this.vDE.put(EM(list), eq);
    }
}
