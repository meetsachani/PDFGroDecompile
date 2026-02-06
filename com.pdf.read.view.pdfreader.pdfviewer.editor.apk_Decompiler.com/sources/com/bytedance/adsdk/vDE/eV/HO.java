package com.bytedance.adsdk.vDE.eV;

import android.graphics.Rect;
import com.bytedance.adsdk.vDE.Eq.Eq.eV;
import com.bytedance.adsdk.vDE.Eq.Is.PLq;
import com.bytedance.adsdk.vDE.Eq.Is.eAq;
import com.bytedance.adsdk.vDE.Eq.Is.nO;
import com.bytedance.adsdk.vDE.Eq.Is.vDE;
import com.bytedance.adsdk.vDE.Eq.vDE.Is;
import com.bytedance.adsdk.vDE.bTR;
import java.util.Collections;
import java.util.List;

public class HO {

    /* renamed from: com.bytedance.adsdk.vDE.eV.HO$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] Is;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.bytedance.adsdk.vDE.Eq.Eq.eV$vDE[] r0 = com.bytedance.adsdk.vDE.Eq.Eq.eV.vDE.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Is = r0
                com.bytedance.adsdk.vDE.Eq.Eq.eV$vDE r1 = com.bytedance.adsdk.vDE.Eq.Eq.eV.vDE.LUMA     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x001d }
                com.bytedance.adsdk.vDE.Eq.Eq.eV$vDE r1 = com.bytedance.adsdk.vDE.Eq.Eq.eV.vDE.LUMA_INVERTED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.eV.HO.AnonymousClass1.<clinit>():void");
        }
    }

    public static eV Is(bTR btr) {
        Rect EM = btr.EM();
        List emptyList = Collections.emptyList();
        eV.Is is = eV.Is.PRE_COMP;
        List emptyList2 = Collections.emptyList();
        eAq eaq = r4;
        eAq eaq2 = new eAq();
        return new eV(emptyList, btr, "__container", -1, is, -1, (String) null, emptyList2, eaq, 0, 0, 0, 0.0f, 0.0f, (float) EM.width(), (float) EM.height(), (nO) null, (PLq) null, Collections.emptyList(), eV.vDE.NONE, (vDE) null, false, (Is) null, (nO) null);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0237, code lost:
        r3 = 2;
        r4 = 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.bytedance.adsdk.vDE.Eq.Eq.eV Is(android.util.JsonReader r41, com.bytedance.adsdk.vDE.bTR r42) throws java.io.IOException {
        /*
            r0 = r41
            r7 = r42
            java.lang.String r1 = "ty"
            java.lang.String r2 = "nm"
            r3 = 2
            r4 = 1
            com.bytedance.adsdk.vDE.Eq.Eq.eV$vDE r5 = com.bytedance.adsdk.vDE.Eq.Eq.eV.vDE.NONE
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r41.beginObject()
            java.lang.String r6 = "UNSET"
            r9 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            java.lang.Float r15 = java.lang.Float.valueOf(r14)
            r16 = -1
            r18 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r19 = java.lang.Float.valueOf(r18)
            r32 = r5
            r22 = r9
            r30 = r22
            r31 = r30
            r33 = r31
            r35 = r33
            r36 = r35
            r23 = r13
            r24 = r23
            r25 = r24
            r34 = r25
            r27 = r14
            r28 = r27
            r29 = r28
            r37 = r29
            r20 = r16
            r26 = r18
            r17 = r36
            r18 = r17
            r16 = r37
            r9 = r6
            r6 = r18
        L_0x0057:
            boolean r5 = r41.hasNext()
            if (r5 == 0) goto L_0x036e
            java.lang.String r5 = r41.nextName()
            r5.getClass()
            r38 = -1
            int r39 = r5.hashCode()
            switch(r39) {
                case -995424086: goto L_0x0191;
                case -903568142: goto L_0x0185;
                case 104: goto L_0x0179;
                case 116: goto L_0x016d;
                case 119: goto L_0x0161;
                case 3177: goto L_0x0155;
                case 3233: goto L_0x0149;
                case 3324: goto L_0x013d;
                case 3367: goto L_0x012f;
                case 3432: goto L_0x0121;
                case 3519: goto L_0x0115;
                case 3553: goto L_0x0107;
                case 3664: goto L_0x00f9;
                case 3669: goto L_0x00eb;
                case 3679: goto L_0x00dd;
                case 3681: goto L_0x00cf;
                case 3684: goto L_0x00c1;
                case 3705: goto L_0x00b3;
                case 3712: goto L_0x00a5;
                case 3717: goto L_0x0099;
                case 104415: goto L_0x008b;
                case 108390670: goto L_0x007d;
                case 1441620890: goto L_0x006f;
                default: goto L_0x006d;
            }
        L_0x006d:
            goto L_0x019c
        L_0x006f:
            java.lang.String r14 = "masksProperties"
            boolean r5 = r5.equals(r14)
            if (r5 != 0) goto L_0x0079
            goto L_0x019c
        L_0x0079:
            r38 = 22
            goto L_0x019c
        L_0x007d:
            java.lang.String r14 = "refId"
            boolean r5 = r5.equals(r14)
            if (r5 != 0) goto L_0x0087
            goto L_0x019c
        L_0x0087:
            r38 = 21
            goto L_0x019c
        L_0x008b:
            java.lang.String r14 = "ind"
            boolean r5 = r5.equals(r14)
            if (r5 != 0) goto L_0x0095
            goto L_0x019c
        L_0x0095:
            r38 = 20
            goto L_0x019c
        L_0x0099:
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L_0x00a1
            goto L_0x019c
        L_0x00a1:
            r38 = 19
            goto L_0x019c
        L_0x00a5:
            java.lang.String r14 = "tt"
            boolean r5 = r5.equals(r14)
            if (r5 != 0) goto L_0x00af
            goto L_0x019c
        L_0x00af:
            r38 = 18
            goto L_0x019c
        L_0x00b3:
            java.lang.String r14 = "tm"
            boolean r5 = r5.equals(r14)
            if (r5 != 0) goto L_0x00bd
            goto L_0x019c
        L_0x00bd:
            r38 = 17
            goto L_0x019c
        L_0x00c1:
            java.lang.String r14 = "sw"
            boolean r5 = r5.equals(r14)
            if (r5 != 0) goto L_0x00cb
            goto L_0x019c
        L_0x00cb:
            r38 = 16
            goto L_0x019c
        L_0x00cf:
            java.lang.String r14 = "st"
            boolean r5 = r5.equals(r14)
            if (r5 != 0) goto L_0x00d9
            goto L_0x019c
        L_0x00d9:
            r38 = 15
            goto L_0x019c
        L_0x00dd:
            java.lang.String r14 = "sr"
            boolean r5 = r5.equals(r14)
            if (r5 != 0) goto L_0x00e7
            goto L_0x019c
        L_0x00e7:
            r38 = 14
            goto L_0x019c
        L_0x00eb:
            java.lang.String r14 = "sh"
            boolean r5 = r5.equals(r14)
            if (r5 != 0) goto L_0x00f5
            goto L_0x019c
        L_0x00f5:
            r38 = 13
            goto L_0x019c
        L_0x00f9:
            java.lang.String r14 = "sc"
            boolean r5 = r5.equals(r14)
            if (r5 != 0) goto L_0x0103
            goto L_0x019c
        L_0x0103:
            r38 = 12
            goto L_0x019c
        L_0x0107:
            java.lang.String r14 = "op"
            boolean r5 = r5.equals(r14)
            if (r5 != 0) goto L_0x0111
            goto L_0x019c
        L_0x0111:
            r38 = 11
            goto L_0x019c
        L_0x0115:
            boolean r5 = r5.equals(r2)
            if (r5 != 0) goto L_0x011d
            goto L_0x019c
        L_0x011d:
            r38 = 10
            goto L_0x019c
        L_0x0121:
            java.lang.String r14 = "ks"
            boolean r5 = r5.equals(r14)
            if (r5 != 0) goto L_0x012b
            goto L_0x019c
        L_0x012b:
            r38 = 9
            goto L_0x019c
        L_0x012f:
            java.lang.String r14 = "ip"
            boolean r5 = r5.equals(r14)
            if (r5 != 0) goto L_0x0139
            goto L_0x019c
        L_0x0139:
            r38 = 8
            goto L_0x019c
        L_0x013d:
            java.lang.String r14 = "hd"
            boolean r5 = r5.equals(r14)
            if (r5 != 0) goto L_0x0146
            goto L_0x019c
        L_0x0146:
            r38 = 7
            goto L_0x019c
        L_0x0149:
            java.lang.String r14 = "ef"
            boolean r5 = r5.equals(r14)
            if (r5 != 0) goto L_0x0152
            goto L_0x019c
        L_0x0152:
            r38 = 6
            goto L_0x019c
        L_0x0155:
            java.lang.String r14 = "cl"
            boolean r5 = r5.equals(r14)
            if (r5 != 0) goto L_0x015e
            goto L_0x019c
        L_0x015e:
            r38 = 5
            goto L_0x019c
        L_0x0161:
            java.lang.String r14 = "w"
            boolean r5 = r5.equals(r14)
            if (r5 != 0) goto L_0x016a
            goto L_0x019c
        L_0x016a:
            r38 = 4
            goto L_0x019c
        L_0x016d:
            java.lang.String r14 = "t"
            boolean r5 = r5.equals(r14)
            if (r5 != 0) goto L_0x0176
            goto L_0x019c
        L_0x0176:
            r38 = 3
            goto L_0x019c
        L_0x0179:
            java.lang.String r14 = "h"
            boolean r5 = r5.equals(r14)
            if (r5 != 0) goto L_0x0182
            goto L_0x019c
        L_0x0182:
            r38 = r3
            goto L_0x019c
        L_0x0185:
            java.lang.String r14 = "shapes"
            boolean r5 = r5.equals(r14)
            if (r5 != 0) goto L_0x018e
            goto L_0x019c
        L_0x018e:
            r38 = r4
            goto L_0x019c
        L_0x0191:
            java.lang.String r14 = "parent"
            boolean r5 = r5.equals(r14)
            if (r5 != 0) goto L_0x019a
            goto L_0x019c
        L_0x019a:
            r38 = r13
        L_0x019c:
            switch(r38) {
                case 0: goto L_0x0366;
                case 1: goto L_0x034f;
                case 2: goto L_0x0341;
                case 3: goto L_0x02f7;
                case 4: goto L_0x02e5;
                case 5: goto L_0x02df;
                case 6: goto L_0x0278;
                case 7: goto L_0x0273;
                case 8: goto L_0x026b;
                case 9: goto L_0x0266;
                case 10: goto L_0x0261;
                case 11: goto L_0x0259;
                case 12: goto L_0x0250;
                case 13: goto L_0x0242;
                case 14: goto L_0x023a;
                case 15: goto L_0x0230;
                case 16: goto L_0x0222;
                case 17: goto L_0x021d;
                case 18: goto L_0x01e1;
                case 19: goto L_0x01ce;
                case 20: goto L_0x01c8;
                case 21: goto L_0x01c1;
                case 22: goto L_0x01a4;
                default: goto L_0x019f;
            }
        L_0x019f:
            r41.skipValue()
            goto L_0x02f2
        L_0x01a4:
            r41.beginArray()
        L_0x01a7:
            boolean r5 = r41.hasNext()
            if (r5 == 0) goto L_0x01b5
            com.bytedance.adsdk.vDE.Eq.vDE.Da r5 = com.bytedance.adsdk.vDE.eV.Xfp.Is(r41, r42)
            r10.add(r5)
            goto L_0x01a7
        L_0x01b5:
            int r5 = r10.size()
            r7.Is((int) r5)
            r41.endArray()
            goto L_0x02f2
        L_0x01c1:
            java.lang.String r18 = r41.nextString()
        L_0x01c5:
            r14 = 0
            goto L_0x0057
        L_0x01c8:
            int r5 = r41.nextInt()
            long r11 = (long) r5
            goto L_0x01c5
        L_0x01ce:
            int r5 = r41.nextInt()
            com.bytedance.adsdk.vDE.Eq.Eq.eV$Is r17 = com.bytedance.adsdk.vDE.Eq.Eq.eV.Is.UNKNOWN
            int r14 = r17.ordinal()
            if (r5 >= r14) goto L_0x01c5
            com.bytedance.adsdk.vDE.Eq.Eq.eV$Is[] r14 = com.bytedance.adsdk.vDE.Eq.Eq.eV.Is.values()
            r17 = r14[r5]
            goto L_0x01c5
        L_0x01e1:
            int r5 = r41.nextInt()
            com.bytedance.adsdk.vDE.Eq.Eq.eV$vDE[] r14 = com.bytedance.adsdk.vDE.Eq.Eq.eV.vDE.values()
            int r14 = r14.length
            if (r5 < r14) goto L_0x01fb
            java.lang.String r14 = "Unsupported matte type: "
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.String r5 = r14.concat(r5)
            r7.Is((java.lang.String) r5)
            goto L_0x02f2
        L_0x01fb:
            com.bytedance.adsdk.vDE.Eq.Eq.eV$vDE[] r14 = com.bytedance.adsdk.vDE.Eq.Eq.eV.vDE.values()
            r32 = r14[r5]
            int[] r5 = com.bytedance.adsdk.vDE.eV.HO.AnonymousClass1.Is
            int r14 = r32.ordinal()
            r5 = r5[r14]
            if (r5 == r4) goto L_0x0214
            if (r5 == r3) goto L_0x020e
            goto L_0x0219
        L_0x020e:
            java.lang.String r5 = "Unsupported matte type: Luma Inverted"
            r7.Is((java.lang.String) r5)
            goto L_0x0219
        L_0x0214:
            java.lang.String r5 = "Unsupported matte type: Luma"
            r7.Is((java.lang.String) r5)
        L_0x0219:
            r7.Is((int) r4)
            goto L_0x01c5
        L_0x021d:
            com.bytedance.adsdk.vDE.Eq.Is.vDE r33 = com.bytedance.adsdk.vDE.eV.EM.Is((android.util.JsonReader) r0, (com.bytedance.adsdk.vDE.bTR) r7, (boolean) r13)
            goto L_0x01c5
        L_0x0222:
            int r5 = r41.nextInt()
            float r5 = (float) r5
            float r14 = com.bytedance.adsdk.vDE.rJU.rJU.Is()
            float r14 = r14 * r5
            int r5 = (int) r14
            r23 = r5
            goto L_0x01c5
        L_0x0230:
            double r3 = r41.nextDouble()
            float r3 = (float) r3
            r27 = r3
        L_0x0237:
            r3 = 2
            r4 = 1
            goto L_0x01c5
        L_0x023a:
            double r3 = r41.nextDouble()
            float r3 = (float) r3
            r26 = r3
            goto L_0x0237
        L_0x0242:
            int r3 = r41.nextInt()
            float r3 = (float) r3
            float r4 = com.bytedance.adsdk.vDE.rJU.rJU.Is()
            float r4 = r4 * r3
            int r3 = (int) r4
            r24 = r3
            goto L_0x0237
        L_0x0250:
            java.lang.String r3 = r41.nextString()
            int r25 = android.graphics.Color.parseColor(r3)
            goto L_0x0237
        L_0x0259:
            double r3 = r41.nextDouble()
            float r3 = (float) r3
            r37 = r3
            goto L_0x0237
        L_0x0261:
            java.lang.String r9 = r41.nextString()
            goto L_0x0237
        L_0x0266:
            com.bytedance.adsdk.vDE.Eq.Is.eAq r22 = com.bytedance.adsdk.vDE.eV.Eq.Is(r41, r42)
            goto L_0x0237
        L_0x026b:
            double r3 = r41.nextDouble()
            float r3 = (float) r3
            r16 = r3
            goto L_0x0237
        L_0x0273:
            boolean r34 = r41.nextBoolean()
            goto L_0x0237
        L_0x0278:
            r41.beginArray()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L_0x0280:
            boolean r4 = r41.hasNext()
            if (r4 == 0) goto L_0x02cd
            r41.beginObject()
        L_0x0289:
            boolean r4 = r41.hasNext()
            if (r4 == 0) goto L_0x02c9
            java.lang.String r4 = r41.nextName()
            r4.getClass()
            boolean r38 = r4.equals(r2)
            if (r38 != 0) goto L_0x02c1
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L_0x02a6
            r41.skipValue()
            goto L_0x0289
        L_0x02a6:
            int r4 = r41.nextInt()
            r5 = 29
            if (r4 != r5) goto L_0x02b3
            com.bytedance.adsdk.vDE.Eq.vDE.Is r35 = com.bytedance.adsdk.vDE.eV.eV.Is(r41, r42)
            goto L_0x0289
        L_0x02b3:
            r5 = 25
            if (r4 != r5) goto L_0x0289
            com.bytedance.adsdk.vDE.eV.PLq r4 = new com.bytedance.adsdk.vDE.eV.PLq
            r4.<init>()
            com.bytedance.adsdk.vDE.eV.nO r36 = r4.Is(r0, r7)
            goto L_0x0289
        L_0x02c1:
            java.lang.String r4 = r41.nextString()
            r3.add(r4)
            goto L_0x0289
        L_0x02c9:
            r41.endObject()
            goto L_0x0280
        L_0x02cd:
            r41.endArray()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: "
            java.lang.String r3 = r4.concat(r3)
            r7.Is((java.lang.String) r3)
            goto L_0x0237
        L_0x02df:
            java.lang.String r6 = r41.nextString()
            goto L_0x0237
        L_0x02e5:
            double r3 = r41.nextDouble()
            float r5 = com.bytedance.adsdk.vDE.rJU.rJU.Is()
            double r13 = (double) r5
            double r3 = r3 * r13
            float r3 = (float) r3
            r28 = r3
        L_0x02f2:
            r3 = 2
            r4 = 1
            r13 = 0
            goto L_0x01c5
        L_0x02f7:
            r41.beginObject()
        L_0x02fa:
            boolean r3 = r41.hasNext()
            if (r3 == 0) goto L_0x033d
            java.lang.String r3 = r41.nextName()
            r3.getClass()
            java.lang.String r4 = "a"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x0320
            java.lang.String r4 = "d"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x031b
            r41.skipValue()
            goto L_0x02fa
        L_0x031b:
            com.bytedance.adsdk.vDE.Eq.Is.nO r30 = com.bytedance.adsdk.vDE.eV.EM.rJU(r41, r42)
            goto L_0x02fa
        L_0x0320:
            r41.beginArray()
            boolean r3 = r41.hasNext()
            if (r3 == 0) goto L_0x032f
            com.bytedance.adsdk.vDE.Eq.Is.PLq r3 = com.bytedance.adsdk.vDE.eV.vDE.Is(r41, r42)
            r31 = r3
        L_0x032f:
            boolean r3 = r41.hasNext()
            if (r3 == 0) goto L_0x0339
            r41.skipValue()
            goto L_0x032f
        L_0x0339:
            r41.endArray()
            goto L_0x02fa
        L_0x033d:
            r41.endObject()
            goto L_0x02f2
        L_0x0341:
            double r3 = r41.nextDouble()
            float r5 = com.bytedance.adsdk.vDE.rJU.rJU.Is()
            double r13 = (double) r5
            double r3 = r3 * r13
            float r3 = (float) r3
            r29 = r3
            goto L_0x02f2
        L_0x034f:
            r41.beginArray()
        L_0x0352:
            boolean r3 = r41.hasNext()
            if (r3 == 0) goto L_0x0362
            com.bytedance.adsdk.vDE.Eq.vDE.Eq r3 = com.bytedance.adsdk.vDE.eV.Da.Is(r41, r42)
            if (r3 == 0) goto L_0x0352
            r8.add(r3)
            goto L_0x0352
        L_0x0362:
            r41.endArray()
            goto L_0x02f2
        L_0x0366:
            int r3 = r41.nextInt()
            long r3 = (long) r3
            r20 = r3
            goto L_0x02f2
        L_0x036e:
            r41.endObject()
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            r0 = 0
            int r1 = (r16 > r0 ? 1 : (r16 == r0 ? 0 : -1))
            if (r1 <= 0) goto L_0x0395
            com.bytedance.adsdk.vDE.bTR.Is r13 = new com.bytedance.adsdk.vDE.bTR.Is
            java.lang.Float r38 = java.lang.Float.valueOf(r16)
            r4 = 0
            r5 = 0
            r0 = r13
            r1 = r42
            r2 = r15
            r3 = r15
            r40 = r10
            r10 = r6
            r6 = r38
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r14.add(r13)
        L_0x0393:
            r0 = 0
            goto L_0x0399
        L_0x0395:
            r40 = r10
            r10 = r6
            goto L_0x0393
        L_0x0399:
            int r0 = (r37 > r0 ? 1 : (r37 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x039e
            goto L_0x03a4
        L_0x039e:
            float r0 = r42.bTR()
            r37 = r0
        L_0x03a4:
            com.bytedance.adsdk.vDE.bTR.Is r13 = new com.bytedance.adsdk.vDE.bTR.Is
            java.lang.Float r6 = java.lang.Float.valueOf(r37)
            r4 = 0
            r0 = r13
            r1 = r42
            r2 = r19
            r3 = r19
            r5 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r14.add(r13)
            com.bytedance.adsdk.vDE.bTR.Is r13 = new com.bytedance.adsdk.vDE.bTR.Is
            r0 = 2139095039(0x7f7fffff, float:3.4028235E38)
            java.lang.Float r6 = java.lang.Float.valueOf(r0)
            r0 = r13
            r2 = r15
            r3 = r15
            r5 = r37
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r14.add(r13)
            java.lang.String r0 = ".ai"
            boolean r0 = r9.endsWith(r0)
            if (r0 != 0) goto L_0x03de
            java.lang.String r0 = "ai"
            boolean r0 = r0.equals(r10)
            if (r0 == 0) goto L_0x03e3
        L_0x03de:
            java.lang.String r0 = "Convert your Illustrator layers to shape layers."
            r7.Is((java.lang.String) r0)
        L_0x03e3:
            com.bytedance.adsdk.vDE.Eq.Eq.eV r37 = new com.bytedance.adsdk.vDE.Eq.Eq.eV
            r0 = r37
            r1 = r8
            r2 = r42
            r3 = r9
            r4 = r11
            r6 = r17
            r7 = r20
            r9 = r18
            r10 = r40
            r11 = r22
            r12 = r23
            r13 = r24
            r21 = r14
            r14 = r25
            r15 = r26
            r16 = r27
            r17 = r28
            r18 = r29
            r19 = r30
            r20 = r31
            r22 = r32
            r23 = r33
            r24 = r34
            r25 = r35
            r26 = r36
            r0.<init>(r1, r2, r3, r4, r6, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return r37
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.eV.HO.Is(android.util.JsonReader, com.bytedance.adsdk.vDE.bTR):com.bytedance.adsdk.vDE.Eq.Eq.eV");
    }
}
