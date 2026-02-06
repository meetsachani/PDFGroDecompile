package com.bytedance.sdk.component.adexpress.dynamic.eV;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;
import com.bytedance.sdk.component.adexpress.dynamic.EM.VH;
import com.bytedance.sdk.component.adexpress.dynamic.EM.rJU;
import com.bytedance.sdk.component.adexpress.dynamic.EM.vDE;
import com.bytedance.sdk.component.adexpress.dynamic.eV.vDE;
import com.bytedance.sdk.component.adexpress.vDE.vZ;
import java.util.List;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;

public class eV {
    private Is EM;
    private Da Eq;
    public vDE Is;
    protected vDE vDE;

    public static class Is {
        float Eq;
        float Is;
        float vDE;
    }

    public eV(double d, int i, double d2, String str, vZ vZVar) {
        this.vDE = new vDE(d, i, d2, str, vZVar);
    }

    public void Is(Is is) {
        this.EM = is;
    }

    public void Is() {
        this.vDE.Is();
    }

    public void Is(Da da, float f, float f2) {
        if (da != null) {
            this.Eq = da;
        }
        Da da2 = this.Eq;
        float Da = da2.Da();
        float VH = da2.VH();
        float f3 = TextUtils.equals(da2.nO().eV().hi(), "fixed") ? VH : 65536.0f;
        this.vDE.Is();
        this.vDE.Eq(da2, Da, f3);
        vDE.Eq Is2 = this.vDE.Is(da2);
        com.bytedance.sdk.component.adexpress.dynamic.EM.vDE vde = new com.bytedance.sdk.component.adexpress.dynamic.EM.vDE();
        vde.Is = f;
        vde.vDE = f2;
        if (Is2 != null) {
            Da = Is2.Is;
        }
        vde.Eq = Da;
        if (Is2 != null) {
            VH = Is2.vDE;
        }
        vde.EM = VH;
        vde.eV = "root";
        vde.VH = 1280.0f;
        vde.rJU = da2;
        da2.Eq(f);
        vde.rJU.EM(vde.vDE);
        vde.rJU.eV(vde.Eq);
        vde.rJU.rJU(vde.EM);
        com.bytedance.sdk.component.adexpress.dynamic.EM.vDE Is3 = Is(vde, 0.0f);
        this.Is = Is3;
        Is(Is3);
    }

    public void Is(com.bytedance.sdk.component.adexpress.dynamic.EM.vDE vde) {
        if (vde != null) {
            vde.rJU.nO().vDE();
            List<List<com.bytedance.sdk.component.adexpress.dynamic.EM.vDE>> list = vde.bTR;
            if (list != null && list.size() > 0) {
                for (List<com.bytedance.sdk.component.adexpress.dynamic.EM.vDE> next : list) {
                    if (next != null && next.size() > 0) {
                        for (com.bytedance.sdk.component.adexpress.dynamic.EM.vDE Is2 : next) {
                            Is(Is2);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:106:0x025c  */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x03a3  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x03b7  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00e6  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x020c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.bytedance.sdk.component.adexpress.dynamic.EM.vDE Is(com.bytedance.sdk.component.adexpress.dynamic.EM.vDE r37, float r38) {
        /*
            r36 = this;
            r0 = r36
            r1 = r37
            java.lang.String r2 = "center"
            java.lang.String r3 = "flex-end"
            com.bytedance.sdk.component.adexpress.dynamic.EM.Da r5 = r1.rJU
            if (r5 != 0) goto L_0x000d
            return r1
        L_0x000d:
            r5.feP()
            java.util.List r6 = r5.uQ()
            if (r6 == 0) goto L_0x001c
            int r7 = r6.size()
            if (r7 > 0) goto L_0x001f
        L_0x001c:
            r5 = r1
            goto L_0x03f4
        L_0x001f:
            com.bytedance.sdk.component.adexpress.dynamic.EM.eV r7 = r5.nO()
            com.bytedance.sdk.component.adexpress.dynamic.EM.rJU r7 = r7.eV()
            float r8 = r7.uQ()
            float r9 = r7.YWK()
            float r10 = r7.Bm()
            float r11 = r7.sWS()
            float r12 = r7.eAq()
            java.lang.String r13 = r7.Ki()
            java.lang.String r14 = r7.oGK()
            float r15 = r1.Is
            float r15 = r15 + r11
            float r4 = r1.vDE
            float r4 = r4 + r8
            r17 = r7
            float r7 = r1.Eq
            float r7 = r7 - r11
            float r7 = r7 - r9
            r9 = 1073741824(0x40000000, float:2.0)
            float r12 = r12 * r9
            float r7 = r7 - r12
            float r11 = r1.EM
            float r11 = r11 - r8
            float r11 = r11 - r10
            float r11 = r11 - r12
            com.bytedance.sdk.component.adexpress.dynamic.EM.VH r8 = new com.bytedance.sdk.component.adexpress.dynamic.EM.VH
            r8.<init>(r15, r4)
            java.util.List<java.util.List<com.bytedance.sdk.component.adexpress.dynamic.EM.vDE>> r4 = r1.bTR
            if (r4 != 0) goto L_0x0068
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r1.bTR = r4
        L_0x0068:
            java.util.Iterator r4 = r6.iterator()
            r12 = 0
        L_0x006d:
            boolean r18 = r4.hasNext()
            if (r18 == 0) goto L_0x0089
            java.lang.Object r18 = r4.next()
            r10 = r18
            java.util.List r10 = (java.util.List) r10
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE r9 = r0.vDE
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r9 = r9.Is((java.util.List<com.bytedance.sdk.component.adexpress.dynamic.EM.Da>) r10)
            if (r9 == 0) goto L_0x0086
            float r9 = r9.vDE
            float r12 = r12 + r9
        L_0x0086:
            r9 = 1073741824(0x40000000, float:2.0)
            goto L_0x006d
        L_0x0089:
            int r4 = (r12 > r11 ? 1 : (r12 == r11 ? 0 : -1))
            java.lang.String r9 = "space-between"
            java.lang.String r10 = "space-around"
            if (r4 >= 0) goto L_0x00d6
            boolean r4 = android.text.TextUtils.equals(r14, r2)
            if (r4 == 0) goto L_0x009d
            float r11 = r11 - r12
            r4 = 1073741824(0x40000000, float:2.0)
            float r11 = r11 / r4
        L_0x009b:
            r4 = 0
            goto L_0x00d8
        L_0x009d:
            boolean r4 = android.text.TextUtils.equals(r14, r3)
            if (r4 == 0) goto L_0x00a5
            float r11 = r11 - r12
            goto L_0x009b
        L_0x00a5:
            boolean r4 = android.text.TextUtils.equals(r14, r10)
            if (r4 == 0) goto L_0x00ba
            float r11 = r11 - r12
            int r4 = r6.size()
            r12 = 1
            int r4 = r4 + r12
            float r4 = (float) r4
            float r11 = r11 / r4
            float r11 = com.bytedance.sdk.component.adexpress.dynamic.eV.nO.Is(r11)
            r4 = r11
            goto L_0x00d8
        L_0x00ba:
            r4 = 1
            boolean r14 = android.text.TextUtils.equals(r14, r9)
            if (r14 == 0) goto L_0x00d6
            int r14 = r6.size()
            if (r14 <= r4) goto L_0x00d6
            float r11 = r11 - r12
            int r12 = r6.size()
            int r12 = r12 - r4
            float r4 = (float) r12
            float r11 = r11 / r4
            float r11 = com.bytedance.sdk.component.adexpress.dynamic.eV.nO.Is(r11)
            r4 = r11
        L_0x00d4:
            r11 = 0
            goto L_0x00d8
        L_0x00d6:
            r4 = 0
            goto L_0x00d4
        L_0x00d8:
            float r12 = r8.vDE
            float r12 = r12 + r11
            r8.vDE = r12
            r12 = r38
            r14 = 0
        L_0x00e0:
            int r11 = r6.size()
            if (r14 >= r11) goto L_0x03f3
            java.lang.Object r11 = r6.get(r14)
            java.util.List r11 = (java.util.List) r11
            r16 = 1
            int r14 = r14 + 1
            r20 = r6
            java.util.List<java.util.List<com.bytedance.sdk.component.adexpress.dynamic.EM.vDE>> r6 = r1.bTR
            int r6 = r6.size()
            if (r14 < r6) goto L_0x0123
            java.util.List<java.util.List<com.bytedance.sdk.component.adexpress.dynamic.EM.vDE>> r6 = r1.bTR
            int r6 = r6.size()
            int r6 = r14 - r6
            int r6 = r6 + 1
            r38 = r12
            r12 = 0
        L_0x0107:
            if (r12 >= r6) goto L_0x0120
            r21 = r6
            java.util.List<java.util.List<com.bytedance.sdk.component.adexpress.dynamic.EM.vDE>> r6 = r1.bTR
            r22 = r4
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r6.add(r4)
            int r12 = r12 + 1
            r6 = r21
            r4 = r22
            r16 = 1
            goto L_0x0107
        L_0x0120:
            r22 = r4
            goto L_0x0127
        L_0x0123:
            r22 = r4
            r38 = r12
        L_0x0127:
            java.util.Iterator r4 = r11.iterator()
            r6 = 0
        L_0x012c:
            boolean r12 = r4.hasNext()
            r21 = r15
            if (r12 == 0) goto L_0x016c
            java.lang.Object r12 = r4.next()
            com.bytedance.sdk.component.adexpress.dynamic.EM.Da r12 = (com.bytedance.sdk.component.adexpress.dynamic.EM.Da) r12
            com.bytedance.sdk.component.adexpress.dynamic.EM.eV r23 = r12.nO()
            com.bytedance.sdk.component.adexpress.dynamic.EM.rJU r23 = r23.eV()
            java.lang.String r15 = r23.zN()
            r24 = r4
            int r4 = r23.pM()
            java.lang.String r1 = "flex"
            boolean r1 = android.text.TextUtils.equals(r15, r1)
            if (r1 != 0) goto L_0x0165
            r1 = 1
            if (r4 == r1) goto L_0x0165
            r1 = 2
            if (r4 == r1) goto L_0x0165
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE r1 = r0.vDE
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r1 = r1.Is((com.bytedance.sdk.component.adexpress.dynamic.EM.Da) r12)
            if (r1 == 0) goto L_0x0165
            float r1 = r1.Is
            float r6 = r6 + r1
        L_0x0165:
            r1 = r37
            r15 = r21
            r4 = r24
            goto L_0x012c
        L_0x016c:
            float r1 = r7 - r6
            r4 = 0
            float r1 = java.lang.Math.max(r1, r4)
            java.util.Iterator r6 = r11.iterator()
            r12 = r4
        L_0x0178:
            boolean r15 = r6.hasNext()
            if (r15 == 0) goto L_0x01ab
            java.lang.Object r15 = r6.next()
            com.bytedance.sdk.component.adexpress.dynamic.EM.Da r15 = (com.bytedance.sdk.component.adexpress.dynamic.EM.Da) r15
            com.bytedance.sdk.component.adexpress.dynamic.EM.eV r19 = r15.nO()
            com.bytedance.sdk.component.adexpress.dynamic.EM.rJU r19 = r19.eV()
            int r4 = r19.pM()
            r24 = r6
            r6 = 1
            if (r4 == r6) goto L_0x01a7
            int r4 = r19.pM()
            r6 = 2
            if (r4 == r6) goto L_0x01a7
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE r4 = r0.vDE
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r4 = r4.Is((com.bytedance.sdk.component.adexpress.dynamic.EM.Da) r15)
            if (r4 == 0) goto L_0x01a7
            float r4 = r4.Is
            float r12 = r12 + r4
        L_0x01a7:
            r6 = r24
            r4 = 0
            goto L_0x0178
        L_0x01ab:
            int r4 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r4 >= 0) goto L_0x01fa
            boolean r4 = android.text.TextUtils.equals(r13, r2)
            if (r4 == 0) goto L_0x01bc
            float r4 = r7 - r12
            r6 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r6
        L_0x01ba:
            r6 = 0
            goto L_0x01fc
        L_0x01bc:
            boolean r4 = android.text.TextUtils.equals(r13, r3)
            if (r4 == 0) goto L_0x01c5
            float r4 = r7 - r12
            goto L_0x01ba
        L_0x01c5:
            boolean r4 = android.text.TextUtils.equals(r13, r10)
            if (r4 == 0) goto L_0x01db
            float r4 = r7 - r12
            int r6 = r11.size()
            r15 = 1
            int r6 = r6 + r15
            float r6 = (float) r6
            float r4 = r4 / r6
            float r4 = com.bytedance.sdk.component.adexpress.dynamic.eV.nO.Is(r4)
            r6 = r4
            goto L_0x01fc
        L_0x01db:
            r15 = 1
            boolean r4 = android.text.TextUtils.equals(r13, r9)
            if (r4 == 0) goto L_0x01fa
            int r4 = r11.size()
            if (r4 <= r15) goto L_0x01fa
            float r4 = r7 - r12
            int r6 = r11.size()
            float r6 = (float) r6
            r12 = 1065353216(0x3f800000, float:1.0)
            float r6 = r6 - r12
            float r4 = r4 / r6
            float r4 = com.bytedance.sdk.component.adexpress.dynamic.eV.nO.Is(r4)
            r6 = r4
            r4 = 0
            goto L_0x01fc
        L_0x01fa:
            r4 = 0
            goto L_0x01ba
        L_0x01fc:
            float r12 = r8.Is
            float r12 = r12 + r4
            r8.Is = r12
            java.util.Iterator r4 = r11.iterator()
            r12 = 0
        L_0x0206:
            boolean r15 = r4.hasNext()
            if (r15 == 0) goto L_0x024e
            java.lang.Object r15 = r4.next()
            com.bytedance.sdk.component.adexpress.dynamic.EM.Da r15 = (com.bytedance.sdk.component.adexpress.dynamic.EM.Da) r15
            r19 = r4
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE r4 = r0.vDE
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r4 = r4.Is((com.bytedance.sdk.component.adexpress.dynamic.EM.Da) r15)
            if (r4 == 0) goto L_0x0225
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE r4 = r0.vDE
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r4 = r4.Is((com.bytedance.sdk.component.adexpress.dynamic.EM.Da) r15)
            float r4 = r4.vDE
            goto L_0x0226
        L_0x0225:
            r4 = 0
        L_0x0226:
            com.bytedance.sdk.component.adexpress.dynamic.EM.eV r15 = r15.nO()
            com.bytedance.sdk.component.adexpress.dynamic.EM.rJU r15 = r15.eV()
            r24 = r4
            int r4 = r15.pM()
            r25 = r7
            r7 = 1
            if (r4 == r7) goto L_0x0244
            int r4 = r15.pM()
            r7 = 2
            if (r4 != r7) goto L_0x0241
            goto L_0x0244
        L_0x0241:
            r4 = r24
            goto L_0x0245
        L_0x0244:
            r4 = 0
        L_0x0245:
            float r12 = java.lang.Math.max(r12, r4)
            r4 = r19
            r7 = r25
            goto L_0x0206
        L_0x024e:
            r25 = r7
            java.util.Iterator r4 = r11.iterator()
            r7 = r38
        L_0x0256:
            boolean r15 = r4.hasNext()
            if (r15 == 0) goto L_0x03cb
            java.lang.Object r15 = r4.next()
            com.bytedance.sdk.component.adexpress.dynamic.EM.Da r15 = (com.bytedance.sdk.component.adexpress.dynamic.EM.Da) r15
            r38 = r4
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE r4 = r0.vDE
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r4 = r4.Is((com.bytedance.sdk.component.adexpress.dynamic.EM.Da) r15)
            com.bytedance.sdk.component.adexpress.dynamic.EM.eV r19 = r15.nO()
            r24 = r7
            com.bytedance.sdk.component.adexpress.dynamic.EM.rJU r7 = r19.eV()
            r19 = r9
            int r9 = r7.UYW()
            float r9 = (float) r9
            r26 = r10
            int r10 = r7.qeX()
            float r10 = (float) r10
            r27 = r13
            int r13 = r7.sO()
            float r13 = (float) r13
            r28 = r6
            int r6 = r7.vNj()
            float r6 = (float) r6
            r29 = r8
            if (r4 != 0) goto L_0x0296
            r8 = 0
            goto L_0x0298
        L_0x0296:
            float r8 = r4.Is
        L_0x0298:
            if (r4 != 0) goto L_0x029e
            r30 = r11
            r4 = 0
            goto L_0x02a2
        L_0x029e:
            float r4 = r4.vDE
            r30 = r11
        L_0x02a2:
            java.lang.String r11 = r5.Eq()
            r31 = r5
            java.lang.String r5 = "root"
            boolean r5 = android.text.TextUtils.equals(r11, r5)
            if (r5 == 0) goto L_0x02b2
            float r5 = (float) r14
            goto L_0x02b4
        L_0x02b2:
            r5 = r24
        L_0x02b4:
            int r11 = r7.pM()
            r32 = r14
            r14 = 1
            if (r11 != r14) goto L_0x02cc
            float r11 = r8 - r10
            float r11 = r11 - r6
            float r14 = r4 - r9
            float r14 = r14 - r13
            r24 = r5
            r5 = r37
            com.bytedance.sdk.component.adexpress.dynamic.EM.VH r11 = r0.Is(r5, r7, r11, r14)
            goto L_0x02d2
        L_0x02cc:
            r24 = r5
            r5 = r37
            r11 = r29
        L_0x02d2:
            int r14 = r7.pM()
            r33 = r11
            r11 = 2
            if (r14 != r11) goto L_0x02f8
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE r11 = r0.vDE
            com.bytedance.sdk.component.adexpress.dynamic.EM.Da r14 = r0.Eq
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r11 = r11.Is((com.bytedance.sdk.component.adexpress.dynamic.EM.Da) r14)
            float r14 = r8 - r10
            float r14 = r14 - r6
            float r33 = r4 - r9
            r34 = r1
            float r1 = r33 - r13
            r35 = r15
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r15 = new com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq
            r15.<init>(r14, r1)
            com.bytedance.sdk.component.adexpress.dynamic.EM.VH r11 = r0.Is((com.bytedance.sdk.component.adexpress.dynamic.EM.rJU) r7, (com.bytedance.sdk.component.adexpress.dynamic.eV.vDE.Eq) r11, (com.bytedance.sdk.component.adexpress.dynamic.eV.vDE.Eq) r15)
            goto L_0x02fe
        L_0x02f8:
            r34 = r1
            r35 = r15
            r11 = r33
        L_0x02fe:
            java.lang.String r1 = r17.NGr()
            int r14 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r14 <= 0) goto L_0x031d
            java.lang.String r14 = "flex-start"
            boolean r14 = android.text.TextUtils.equals(r1, r14)
            if (r14 != 0) goto L_0x031d
            r1.getClass()
            boolean r14 = r1.equals(r2)
            if (r14 != 0) goto L_0x0325
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x0320
        L_0x031d:
            r14 = 1073741824(0x40000000, float:2.0)
            goto L_0x032b
        L_0x0320:
            float r1 = r12 - r4
            r14 = 1073741824(0x40000000, float:2.0)
            goto L_0x032c
        L_0x0325:
            float r1 = r12 - r4
            r14 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r14
            goto L_0x032c
        L_0x032b:
            r1 = 0
        L_0x032c:
            com.bytedance.sdk.component.adexpress.dynamic.EM.vDE r15 = new com.bytedance.sdk.component.adexpress.dynamic.EM.vDE
            r15.<init>()
            float r14 = r11.Is
            float r14 = r14 + r6
            r15.Is = r14
            float r11 = r11.vDE
            float r11 = r11 + r9
            float r11 = r11 + r1
            r15.vDE = r11
            float r1 = r8 - r10
            float r1 = r1 - r6
            r15.Eq = r1
            float r4 = r4 - r9
            float r4 = r4 - r13
            r15.EM = r4
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = r5.eV
            r1.append(r4)
            java.lang.String r4 = "."
            r1.append(r4)
            java.lang.String r4 = r35.Eq()
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            r15.eV = r1
            r15.Da = r5
            r1 = r35
            r15.rJU = r1
            r4 = r34
            r15.VH = r4
            r11 = r30
            r15.nO = r11
            float r6 = r15.Is
            r1.Eq((float) r6)
            com.bytedance.sdk.component.adexpress.dynamic.EM.Da r1 = r15.rJU
            float r6 = r15.vDE
            r1.EM(r6)
            com.bytedance.sdk.component.adexpress.dynamic.EM.Da r1 = r15.rJU
            float r6 = r15.Eq
            r1.eV(r6)
            com.bytedance.sdk.component.adexpress.dynamic.EM.Da r1 = r15.rJU
            float r6 = r15.EM
            r1.rJU(r6)
            r1 = r24
            com.bytedance.sdk.component.adexpress.dynamic.EM.vDE r6 = r0.Is(r15, r1)
            java.util.List<java.util.List<com.bytedance.sdk.component.adexpress.dynamic.EM.vDE>> r9 = r5.bTR
            r14 = r32
            java.lang.Object r9 = r9.get(r14)
            java.util.List r9 = (java.util.List) r9
            r9.add(r6)
            int r6 = r7.pM()
            r9 = 1
            if (r6 == r9) goto L_0x03b7
            int r6 = r7.pM()
            r7 = 2
            if (r6 == r7) goto L_0x03b4
            r6 = r29
            float r10 = r6.Is
            float r8 = r8 + r28
            float r8 = r8 + r10
            r6.Is = r8
            goto L_0x03ba
        L_0x03b4:
            r6 = r29
            goto L_0x03ba
        L_0x03b7:
            r6 = r29
            r7 = 2
        L_0x03ba:
            r7 = r1
            r1 = r4
            r8 = r6
            r9 = r19
            r10 = r26
            r13 = r27
            r6 = r28
            r5 = r31
            r4 = r38
            goto L_0x0256
        L_0x03cb:
            r31 = r5
            r24 = r7
            r6 = r8
            r19 = r9
            r26 = r10
            r27 = r13
            r15 = r21
            r9 = 1
            r5 = r37
            r6.Is = r15
            float r1 = r6.vDE
            float r12 = r12 + r22
            float r12 = r12 + r1
            r6.vDE = r12
            r1 = r5
            r9 = r19
            r6 = r20
            r4 = r22
            r12 = r24
            r7 = r25
            r5 = r31
            goto L_0x00e0
        L_0x03f3:
            r5 = r1
        L_0x03f4:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.eV.eV.Is(com.bytedance.sdk.component.adexpress.dynamic.EM.vDE, float):com.bytedance.sdk.component.adexpress.dynamic.EM.vDE");
    }

    private VH Is(rJU rju, vDE.Eq eq, vDE.Eq eq2) {
        float Jx = (float) rju.Jx();
        float sY = (float) rju.sY();
        float Pal = (float) rju.Pal();
        float yy = (float) rju.yy();
        boolean Lv = rju.Lv();
        boolean Hnc = rju.Hnc();
        boolean vH = rju.vH();
        boolean cW = rju.cW();
        if (!Lv) {
            if (Hnc) {
                float f = this.EM.Is;
                Jx = ((f != 0.0f ? Math.min(f, eq.Is) : eq.Is) - Pal) - eq2.Is;
            } else {
                Jx = 0.0f;
            }
        }
        if (!vH) {
            if (cW) {
                float f2 = this.EM.vDE;
                if (f2 == 0.0f) {
                    f2 = eq.vDE;
                }
                sY = (f2 - yy) - eq2.vDE;
            } else {
                sY = 0.0f;
            }
        }
        return new VH(Jx, sY);
    }

    private VH Is(com.bytedance.sdk.component.adexpress.dynamic.EM.vDE vde, rJU rju, float f, float f2) {
        float f3;
        float f4;
        com.bytedance.sdk.component.adexpress.dynamic.EM.vDE vde2 = vde;
        float f5 = vde2.Is;
        float f6 = vde2.vDE;
        float Jx = (float) rju.Jx();
        float sY = (float) rju.sY();
        float Pal = (float) rju.Pal();
        float yy = (float) rju.yy();
        boolean Lv = rju.Lv();
        boolean Hnc = rju.Hnc();
        boolean vH = rju.vH();
        boolean cW = rju.cW();
        String lc = rju.lc();
        float f7 = vde2.Eq;
        float f8 = vde2.EM;
        if (TextUtils.equals(lc, "0")) {
            if (Lv) {
                f5 = vde2.Is + Jx;
            } else if (Hnc) {
                f5 = ((vde2.Is + f7) - Pal) - f;
            }
            if (vH) {
                f4 = vde2.vDE;
            } else {
                if (cW) {
                    f3 = vde2.vDE;
                    f6 = ((f3 + f8) - yy) - f2;
                }
                return new VH(f5, f6);
            }
        } else {
            if (TextUtils.equals(lc, "1")) {
                f5 = vde2.Is + ((f7 - f) / 2.0f);
                if (vH) {
                    f4 = vde2.vDE;
                } else if (cW) {
                    f3 = vde2.vDE;
                    f6 = ((f3 + f8) - yy) - f2;
                }
            } else if (TextUtils.equals(lc, "2")) {
                f6 = vde2.vDE + ((f8 - f2) / 2.0f);
                if (Lv) {
                    f5 = vde2.Is + Jx;
                } else if (Hnc) {
                    f5 = ((vde2.Is + f7) - Pal) - f;
                }
            } else if (TextUtils.equals(lc, C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER)) {
                f5 = vde2.Is + ((f7 - f) / 2.0f);
                f6 = ((f8 - f2) / 2.0f) + vde2.vDE;
            }
            return new VH(f5, f6);
        }
        f6 = f4 + sY;
        return new VH(f5, f6);
    }
}
