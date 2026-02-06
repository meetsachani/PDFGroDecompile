package com.bytedance.adsdk.vDE.eV;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.SparseArray;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.adsdk.vDE.bTR;
import com.bytedance.adsdk.vDE.bTR.Is;
import com.bytedance.adsdk.vDE.rJU.eV;
import com.bytedance.adsdk.vDE.rJU.rJU;
import com.bytedance.adsdk.vDE.uQ;
import java.io.IOException;
import java.lang.ref.WeakReference;

class ySz {
    private static final Interpolator Is = new LinearInterpolator();
    private static SparseArray<WeakReference<Interpolator>> vDE;

    private static SparseArray<WeakReference<Interpolator>> Is() {
        if (vDE == null) {
            vDE = new SparseArray<>();
        }
        return vDE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00ac, code lost:
        r8 = r22;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0232, code lost:
        r8 = r22;
        r13 = r23;
        r3 = r24;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static <T> com.bytedance.adsdk.vDE.bTR.Is<T> vDE(com.bytedance.adsdk.vDE.bTR r26, android.util.JsonReader r27, float r28, com.bytedance.adsdk.vDE.eV.oGK<T> r29) throws java.io.IOException {
        /*
            r0 = r27
            r1 = r28
            r2 = r29
            java.lang.String r3 = "y"
            java.lang.String r4 = "x"
            r27.beginObject()
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r19 = 0
        L_0x001b:
            boolean r20 = r27.hasNext()
            if (r20 == 0) goto L_0x0277
            java.lang.String r5 = r27.nextName()
            r5.getClass()
            r21 = -1
            int r22 = r5.hashCode()
            switch(r22) {
                case 101: goto L_0x0099;
                case 104: goto L_0x008b;
                case 105: goto L_0x007d;
                case 111: goto L_0x006f;
                case 115: goto L_0x0061;
                case 116: goto L_0x0053;
                case 3701: goto L_0x0045;
                case 3707: goto L_0x0035;
                default: goto L_0x0031;
            }
        L_0x0031:
            r22 = r8
            goto L_0x00a6
        L_0x0035:
            r22 = r8
            java.lang.String r8 = "to"
            boolean r5 = r5.equals(r8)
            if (r5 != 0) goto L_0x0041
            goto L_0x00a6
        L_0x0041:
            r21 = 7
            goto L_0x00a6
        L_0x0045:
            r22 = r8
            java.lang.String r8 = "ti"
            boolean r5 = r5.equals(r8)
            if (r5 != 0) goto L_0x0050
            goto L_0x00a6
        L_0x0050:
            r21 = 6
            goto L_0x00a6
        L_0x0053:
            r22 = r8
            java.lang.String r8 = "t"
            boolean r5 = r5.equals(r8)
            if (r5 != 0) goto L_0x005e
            goto L_0x00a6
        L_0x005e:
            r21 = 5
            goto L_0x00a6
        L_0x0061:
            r22 = r8
            java.lang.String r8 = "s"
            boolean r5 = r5.equals(r8)
            if (r5 != 0) goto L_0x006c
            goto L_0x00a6
        L_0x006c:
            r21 = 4
            goto L_0x00a6
        L_0x006f:
            r22 = r8
            java.lang.String r8 = "o"
            boolean r5 = r5.equals(r8)
            if (r5 != 0) goto L_0x007a
            goto L_0x00a6
        L_0x007a:
            r21 = 3
            goto L_0x00a6
        L_0x007d:
            r22 = r8
            java.lang.String r8 = "i"
            boolean r5 = r5.equals(r8)
            if (r5 != 0) goto L_0x0088
            goto L_0x00a6
        L_0x0088:
            r21 = 2
            goto L_0x00a6
        L_0x008b:
            r22 = r8
            java.lang.String r8 = "h"
            boolean r5 = r5.equals(r8)
            if (r5 != 0) goto L_0x0096
            goto L_0x00a6
        L_0x0096:
            r21 = 1
            goto L_0x00a6
        L_0x0099:
            r22 = r8
            java.lang.String r8 = "e"
            boolean r5 = r5.equals(r8)
            if (r5 != 0) goto L_0x00a4
            goto L_0x00a6
        L_0x00a4:
            r21 = 0
        L_0x00a6:
            switch(r21) {
                case 0: goto L_0x0267;
                case 1: goto L_0x0245;
                case 2: goto L_0x0189;
                case 3: goto L_0x00ce;
                case 4: goto L_0x00c8;
                case 5: goto L_0x00bb;
                case 6: goto L_0x00b5;
                case 7: goto L_0x00b0;
                default: goto L_0x00a9;
            }
        L_0x00a9:
            r27.skipValue()
        L_0x00ac:
            r8 = r22
            goto L_0x001b
        L_0x00b0:
            android.graphics.PointF r7 = com.bytedance.adsdk.vDE.eV.Dv.vDE(r27, r28)
            goto L_0x00ac
        L_0x00b5:
            android.graphics.PointF r8 = com.bytedance.adsdk.vDE.eV.Dv.vDE(r27, r28)
            goto L_0x001b
        L_0x00bb:
            r5 = r7
            double r7 = r27.nextDouble()
            float r7 = (float) r7
            r17 = r7
            r8 = r22
            r7 = r5
            goto L_0x001b
        L_0x00c8:
            r5 = r7
            java.lang.Object r13 = r2.vDE(r0, r1)
            goto L_0x00ac
        L_0x00ce:
            r5 = r7
            android.util.JsonToken r7 = r27.peek()
            android.util.JsonToken r8 = android.util.JsonToken.BEGIN_OBJECT
            if (r7 != r8) goto L_0x017f
            r27.beginObject()
            r7 = 0
            r8 = 0
            r12 = 0
            r14 = 0
        L_0x00de:
            boolean r21 = r27.hasNext()
            if (r21 == 0) goto L_0x0162
            r21 = r5
            java.lang.String r5 = r27.nextName()
            r5.getClass()
            boolean r23 = r5.equals(r4)
            if (r23 != 0) goto L_0x012e
            boolean r5 = r5.equals(r3)
            if (r5 != 0) goto L_0x00ff
            r27.skipValue()
        L_0x00fc:
            r5 = r21
            goto L_0x00de
        L_0x00ff:
            android.util.JsonToken r5 = r27.peek()
            android.util.JsonToken r8 = android.util.JsonToken.NUMBER
            if (r5 != r8) goto L_0x0110
            r5 = r13
            double r13 = r27.nextDouble()
            float r14 = (float) r13
            r13 = r5
            r8 = r14
            goto L_0x00fc
        L_0x0110:
            r5 = r13
            r27.beginArray()
            double r13 = r27.nextDouble()
            float r13 = (float) r13
            android.util.JsonToken r14 = r27.peek()
            if (r14 != r8) goto L_0x0127
            r8 = r13
            double r13 = r27.nextDouble()
            float r13 = (float) r13
            r14 = r13
            goto L_0x0129
        L_0x0127:
            r8 = r13
            r14 = r8
        L_0x0129:
            r27.endArray()
            r13 = r5
            goto L_0x00fc
        L_0x012e:
            r5 = r13
            android.util.JsonToken r7 = r27.peek()
            android.util.JsonToken r12 = android.util.JsonToken.NUMBER
            if (r7 != r12) goto L_0x013f
            double r12 = r27.nextDouble()
            float r12 = (float) r12
            r13 = r5
            r7 = r12
            goto L_0x00fc
        L_0x013f:
            r27.beginArray()
            r23 = r5
            r13 = r6
            double r5 = r27.nextDouble()
            float r7 = (float) r5
            android.util.JsonToken r5 = r27.peek()
            if (r5 != r12) goto L_0x0157
            double r5 = r27.nextDouble()
            float r5 = (float) r5
            r12 = r5
            goto L_0x0158
        L_0x0157:
            r12 = r7
        L_0x0158:
            r27.endArray()
            r6 = r13
            r5 = r21
            r13 = r23
            goto L_0x00de
        L_0x0162:
            r21 = r5
            r23 = r13
            r13 = r6
            android.graphics.PointF r5 = new android.graphics.PointF
            r5.<init>(r7, r8)
            android.graphics.PointF r6 = new android.graphics.PointF
            r6.<init>(r12, r14)
            r27.endObject()
            r12 = r5
            r14 = r6
            r6 = r13
        L_0x0177:
            r7 = r21
            r8 = r22
            r13 = r23
            goto L_0x001b
        L_0x017f:
            r21 = r5
            r23 = r13
            r13 = r6
            android.graphics.PointF r10 = com.bytedance.adsdk.vDE.eV.Dv.vDE(r27, r28)
            goto L_0x0177
        L_0x0189:
            r21 = r7
            r23 = r13
            r13 = r6
            android.util.JsonToken r5 = r27.peek()
            android.util.JsonToken r6 = android.util.JsonToken.BEGIN_OBJECT
            if (r5 != r6) goto L_0x023a
            r27.beginObject()
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
        L_0x019d:
            boolean r13 = r27.hasNext()
            if (r13 == 0) goto L_0x021e
            java.lang.String r13 = r27.nextName()
            r13.getClass()
            boolean r15 = r13.equals(r4)
            if (r15 != 0) goto L_0x01ef
            boolean r13 = r13.equals(r3)
            if (r13 != 0) goto L_0x01ba
            r27.skipValue()
            goto L_0x019d
        L_0x01ba:
            android.util.JsonToken r6 = r27.peek()
            android.util.JsonToken r8 = android.util.JsonToken.NUMBER
            if (r6 != r8) goto L_0x01d1
            r24 = r3
            r25 = r4
            double r3 = r27.nextDouble()
            float r8 = (float) r3
            r6 = r8
        L_0x01cc:
            r3 = r24
            r4 = r25
            goto L_0x019d
        L_0x01d1:
            r24 = r3
            r25 = r4
            r27.beginArray()
            double r3 = r27.nextDouble()
            float r6 = (float) r3
            android.util.JsonToken r3 = r27.peek()
            if (r3 != r8) goto L_0x01ea
            double r3 = r27.nextDouble()
            float r3 = (float) r3
            r8 = r3
            goto L_0x01eb
        L_0x01ea:
            r8 = r6
        L_0x01eb:
            r27.endArray()
            goto L_0x01cc
        L_0x01ef:
            r24 = r3
            r25 = r4
            android.util.JsonToken r3 = r27.peek()
            android.util.JsonToken r4 = android.util.JsonToken.NUMBER
            if (r3 != r4) goto L_0x0202
            double r3 = r27.nextDouble()
            float r7 = (float) r3
            r5 = r7
            goto L_0x01cc
        L_0x0202:
            r27.beginArray()
            r3 = r14
            double r13 = r27.nextDouble()
            float r5 = (float) r13
            android.util.JsonToken r7 = r27.peek()
            if (r7 != r4) goto L_0x0218
            double r13 = r27.nextDouble()
            float r4 = (float) r13
            r7 = r4
            goto L_0x0219
        L_0x0218:
            r7 = r5
        L_0x0219:
            r27.endArray()
            r14 = r3
            goto L_0x01cc
        L_0x021e:
            r24 = r3
            r25 = r4
            r3 = r14
            android.graphics.PointF r15 = new android.graphics.PointF
            r15.<init>(r5, r6)
            android.graphics.PointF r6 = new android.graphics.PointF
            r6.<init>(r7, r8)
            r27.endObject()
        L_0x0230:
            r7 = r21
        L_0x0232:
            r8 = r22
            r13 = r23
            r3 = r24
            goto L_0x001b
        L_0x023a:
            r24 = r3
            r25 = r4
            r3 = r14
            android.graphics.PointF r11 = com.bytedance.adsdk.vDE.eV.Dv.vDE(r27, r28)
            r6 = r13
            goto L_0x0230
        L_0x0245:
            r24 = r3
            r25 = r4
            r21 = r7
            r23 = r13
            r3 = r14
            r13 = r6
            int r4 = r27.nextInt()
            r5 = 1
            if (r4 != r5) goto L_0x0258
            r9 = r5
            goto L_0x0259
        L_0x0258:
            r9 = 0
        L_0x0259:
            r14 = r3
            r6 = r13
            r7 = r21
            r8 = r22
            r13 = r23
            r3 = r24
            r4 = r25
            goto L_0x001b
        L_0x0267:
            r24 = r3
            r25 = r4
            r21 = r7
            r23 = r13
            r3 = r14
            r5 = 1
            r13 = r6
            java.lang.Object r19 = r2.vDE(r0, r1)
            goto L_0x0232
        L_0x0277:
            r21 = r7
            r22 = r8
            r23 = r13
            r3 = r14
            r13 = r6
            r27.endObject()
            if (r9 == 0) goto L_0x0287
            r19 = r23
            goto L_0x02ad
        L_0x0287:
            if (r10 == 0) goto L_0x0295
            if (r11 == 0) goto L_0x0295
            android.view.animation.Interpolator r0 = Is((android.graphics.PointF) r10, (android.graphics.PointF) r11)
        L_0x028f:
            r14 = r19
            r15 = 0
            r16 = 0
            goto L_0x02b0
        L_0x0295:
            if (r12 == 0) goto L_0x02ad
            if (r3 == 0) goto L_0x02ad
            if (r15 == 0) goto L_0x02ad
            if (r13 == 0) goto L_0x02ad
            android.view.animation.Interpolator r0 = Is((android.graphics.PointF) r12, (android.graphics.PointF) r15)
            r6 = r13
            android.view.animation.Interpolator r1 = Is((android.graphics.PointF) r3, (android.graphics.PointF) r6)
            r15 = r0
            r16 = r1
            r14 = r19
            r0 = 0
            goto L_0x02b0
        L_0x02ad:
            android.view.animation.Interpolator r0 = Is
            goto L_0x028f
        L_0x02b0:
            if (r15 == 0) goto L_0x02c3
            if (r16 == 0) goto L_0x02c3
            com.bytedance.adsdk.vDE.bTR.Is r0 = new com.bytedance.adsdk.vDE.bTR.Is
            r18 = 0
            r11 = r0
            r12 = r26
            r13 = r23
            r11.<init>(r12, r13, r14, r15, r16, r17, r18)
        L_0x02c0:
            r7 = r21
            goto L_0x02d5
        L_0x02c3:
            com.bytedance.adsdk.vDE.bTR.Is r1 = new com.bytedance.adsdk.vDE.bTR.Is
            r2 = 0
            r11 = r1
            r12 = r26
            r13 = r23
            r15 = r0
            r16 = r17
            r17 = r2
            r11.<init>(r12, r13, r14, r15, r16, r17)
            r0 = r1
            goto L_0x02c0
        L_0x02d5:
            r0.Da = r7
            r6 = r22
            r0.VH = r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.eV.ySz.vDE(com.bytedance.adsdk.vDE.bTR, android.util.JsonReader, float, com.bytedance.adsdk.vDE.eV.oGK):com.bytedance.adsdk.vDE.bTR.Is");
    }

    private static WeakReference<Interpolator> Is(int i) {
        WeakReference<Interpolator> weakReference;
        synchronized (ySz.class) {
            weakReference = Is().get(i);
        }
        return weakReference;
    }

    private static void Is(int i, WeakReference<Interpolator> weakReference) {
        synchronized (ySz.class) {
            vDE.put(i, weakReference);
        }
    }

    public static <T> Is<T> Is(JsonReader jsonReader, bTR btr, float f, oGK<T> ogk, boolean z, boolean z2) throws IOException {
        if (z && z2) {
            return vDE(btr, jsonReader, f, ogk);
        }
        if (z) {
            return Is(btr, jsonReader, f, ogk);
        }
        return Is(jsonReader, f, ogk);
    }

    private static <T> Is<T> Is(bTR btr, JsonReader jsonReader, float f, oGK<T> ogk) throws IOException {
        Interpolator interpolator;
        JsonReader jsonReader2 = jsonReader;
        float f2 = f;
        oGK<T> ogk2 = ogk;
        jsonReader.beginObject();
        PointF pointF = null;
        T t = null;
        T t2 = null;
        PointF pointF2 = null;
        PointF pointF3 = null;
        float f3 = 0.0f;
        boolean z = false;
        PointF pointF4 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c = 65535;
            switch (nextName.hashCode()) {
                case 101:
                    if (nextName.equals("e")) {
                        c = 0;
                        break;
                    }
                    break;
                case 104:
                    if (nextName.equals("h")) {
                        c = 1;
                        break;
                    }
                    break;
                case 105:
                    if (nextName.equals("i")) {
                        c = 2;
                        break;
                    }
                    break;
                case 111:
                    if (nextName.equals("o")) {
                        c = 3;
                        break;
                    }
                    break;
                case 115:
                    if (nextName.equals("s")) {
                        c = 4;
                        break;
                    }
                    break;
                case 116:
                    if (nextName.equals("t")) {
                        c = 5;
                        break;
                    }
                    break;
                case 3701:
                    if (nextName.equals("ti")) {
                        c = 6;
                        break;
                    }
                    break;
                case 3707:
                    if (nextName.equals("to")) {
                        c = 7;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    t = ogk2.vDE(jsonReader2, f2);
                    break;
                case 1:
                    if (jsonReader.nextInt() != 1) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                case 2:
                    pointF4 = Dv.vDE(jsonReader2, 1.0f);
                    break;
                case 3:
                    pointF = Dv.vDE(jsonReader2, 1.0f);
                    break;
                case 4:
                    t2 = ogk2.vDE(jsonReader2, f2);
                    break;
                case 5:
                    f3 = (float) jsonReader.nextDouble();
                    break;
                case 6:
                    pointF3 = Dv.vDE(jsonReader, f);
                    break;
                case 7:
                    pointF2 = Dv.vDE(jsonReader, f);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (z) {
            t = t2;
            interpolator = Is;
        } else {
            if (!(pointF == null || pointF4 == null)) {
                interpolator = Is(pointF, pointF4);
            }
            interpolator = Is;
        }
        Is is = new Is(btr, t2, t, interpolator, f3, (Float) null);
        is.Da = pointF2;
        is.VH = pointF3;
        return is;
    }

    private static Interpolator Is(PointF pointF, PointF pointF2) {
        Interpolator linearInterpolator;
        pointF.x = eV.vDE(pointF.x, -1.0f, 1.0f);
        pointF.y = eV.vDE(pointF.y, -100.0f, 100.0f);
        pointF2.x = eV.vDE(pointF2.x, -1.0f, 1.0f);
        float vDE2 = eV.vDE(pointF2.y, -100.0f, 100.0f);
        pointF2.y = vDE2;
        int Is2 = rJU.Is(pointF.x, pointF.y, pointF2.x, vDE2);
        Interpolator interpolator = null;
        WeakReference<Interpolator> Is3 = com.bytedance.adsdk.vDE.eV.Is() ? null : Is(Is2);
        if (Is3 != null) {
            interpolator = Is3.get();
        }
        if (Is3 == null || interpolator == null) {
            try {
                linearInterpolator = uQ.Is(pointF.x, pointF.y, pointF2.x, pointF2.y);
            } catch (IllegalArgumentException e) {
                if ("The Path cannot loop back on itself.".equals(e.getMessage())) {
                    linearInterpolator = uQ.Is(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y);
                } else {
                    linearInterpolator = new LinearInterpolator();
                }
            }
            interpolator = linearInterpolator;
            if (!com.bytedance.adsdk.vDE.eV.Is()) {
                try {
                    Is(Is2, (WeakReference<Interpolator>) new WeakReference(interpolator));
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
        }
        return interpolator;
    }

    private static <T> Is<T> Is(JsonReader jsonReader, float f, oGK<T> ogk) throws IOException {
        return new Is<>(ogk.vDE(jsonReader, f));
    }
}
