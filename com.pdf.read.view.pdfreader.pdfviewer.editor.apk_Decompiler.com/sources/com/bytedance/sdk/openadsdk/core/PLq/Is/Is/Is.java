package com.bytedance.sdk.openadsdk.core.PLq.Is.Is;

public class Is {
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0139, code lost:
        r1 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x01a4, code lost:
        r11 = r30;
        r12 = r31;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x022e, code lost:
        r0 = r1;
        r14 = r7;
        r7 = r21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0232, code lost:
        r15 = r22;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x0234, code lost:
        r2 = r23;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.bytedance.sdk.openadsdk.core.PLq.Eq Is(android.content.Context r32, org.xmlpull.v1.XmlPullParser r33) throws java.io.IOException, org.xmlpull.v1.XmlPullParserException {
        /*
            r0 = r32
            r1 = r33
            java.lang.String r2 = "HTMLResource"
            java.lang.String r3 = "CompanionClickTracking"
            java.lang.String r4 = "StaticResource"
            java.lang.String r5 = "TrackingEvents"
            java.lang.String r6 = "CompanionClickThrough"
            java.lang.String r7 = "IFrameResource"
            r8 = 2
            r9 = 3
            r10 = 0
            if (r0 != 0) goto L_0x0019
            com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.Is((org.xmlpull.v1.XmlPullParser) r33)
            return r10
        L_0x0019:
            android.content.res.Resources r11 = r32.getResources()
            android.util.DisplayMetrics r11 = r11.getDisplayMetrics()
            int r12 = r11.widthPixels
            int r13 = r11.heightPixels
            float r12 = (float) r12
            float r11 = r11.density
            float r12 = r12 / r11
            int r12 = (int) r12
            float r13 = (float) r13
            float r13 = r13 / r11
            int r11 = (int) r13
            r13 = 1
            r20 = r10
        L_0x0030:
            int r14 = r33.getEventType()
            if (r14 != r9) goto L_0x0044
            java.lang.String r14 = r33.getName()
            java.lang.String r15 = "CompanionAds"
            boolean r14 = r14.equals(r15)
            if (r14 != 0) goto L_0x0043
            goto L_0x0044
        L_0x0043:
            return r20
        L_0x0044:
            r33.next()
            int r14 = r33.getEventType()
            if (r14 != r8) goto L_0x02ff
            java.lang.String r14 = r33.getName()
            java.lang.String r15 = "Companion"
            boolean r14 = r14.equals(r15)
            if (r14 == 0) goto L_0x02ff
            java.lang.String r14 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.bTR
            java.lang.String r10 = "width"
            java.lang.String r10 = r1.getAttributeValue(r14, r10)
            int r10 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE(r10)
            java.lang.String r8 = "height"
            java.lang.String r8 = r1.getAttributeValue(r14, r8)
            int r8 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE(r8)
            r14 = 300(0x12c, float:4.2E-43)
            if (r10 < r14) goto L_0x0077
            r14 = 250(0xfa, float:3.5E-43)
            if (r8 >= r14) goto L_0x0084
        L_0x0077:
            r23 = r2
            r30 = r11
            r31 = r12
            r2 = 2
            r11 = r1
            r1 = r0
            r0 = r9
            r9 = r7
            goto L_0x02fb
        L_0x0084:
            com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV$Is r14 = new com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV$Is
            r14.<init>()
        L_0x0089:
            int r1 = r33.getEventType()
            if (r1 != r9) goto L_0x0099
            java.lang.String r1 = r33.getName()
            boolean r1 = r1.equals(r15)
            if (r1 != 0) goto L_0x009e
        L_0x0099:
            r30 = r11
            r31 = r12
            goto L_0x00ea
        L_0x009e:
            java.lang.String r1 = r14.Is
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x00d9
            float r1 = r14.bTR
            int r1 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r1 < 0) goto L_0x00d9
            com.bytedance.sdk.openadsdk.core.PLq.Eq r1 = new com.bytedance.sdk.openadsdk.core.PLq.Eq
            com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$Is r13 = r14.vDE
            com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$vDE r15 = r14.Eq
            java.lang.String r9 = r14.Is
            r30 = r11
            java.util.List<com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq> r11 = r14.eV
            r31 = r12
            java.util.List<com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq> r12 = r14.rJU
            java.lang.String r0 = r14.EM
            r21 = r1
            r22 = r10
            r23 = r8
            r24 = r13
            r25 = r15
            r26 = r9
            r27 = r11
            r28 = r12
            r29 = r0
            r21.<init>(r22, r23, r24, r25, r26, r27, r28, r29)
            float r0 = r14.bTR
            r13 = r0
            r20 = r1
            goto L_0x00dd
        L_0x00d9:
            r30 = r11
            r31 = r12
        L_0x00dd:
            r0 = r32
            r1 = r33
            r11 = r30
            r12 = r31
            r8 = 2
            r9 = 3
            r10 = 0
            goto L_0x0030
        L_0x00ea:
            r33.next()
            int r0 = r33.getEventType()
            r1 = 2
            if (r0 != r1) goto L_0x02f4
            java.lang.String r0 = r33.getName()
            r0.getClass()
            r1 = -1
            int r9 = r0.hashCode()
            switch(r9) {
                case -375340334: goto L_0x0131;
                case -348198615: goto L_0x0128;
                case 611554000: goto L_0x011f;
                case 676623548: goto L_0x0116;
                case 1877773523: goto L_0x010d;
                case 1928285401: goto L_0x0104;
                default: goto L_0x0103;
            }
        L_0x0103:
            goto L_0x013a
        L_0x0104:
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x010b
            goto L_0x013a
        L_0x010b:
            r0 = 5
            goto L_0x0139
        L_0x010d:
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0114
            goto L_0x013a
        L_0x0114:
            r0 = 4
            goto L_0x0139
        L_0x0116:
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L_0x011d
            goto L_0x013a
        L_0x011d:
            r1 = 3
            goto L_0x013a
        L_0x011f:
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto L_0x0126
            goto L_0x013a
        L_0x0126:
            r1 = 2
            goto L_0x013a
        L_0x0128:
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L_0x012f
            goto L_0x013a
        L_0x012f:
            r0 = 1
            goto L_0x0139
        L_0x0131:
            boolean r0 = r0.equals(r7)
            if (r0 != 0) goto L_0x0138
            goto L_0x013a
        L_0x0138:
            r0 = 0
        L_0x0139:
            r1 = r0
        L_0x013a:
            switch(r1) {
                case 0: goto L_0x0293;
                case 1: goto L_0x027d;
                case 2: goto L_0x0246;
                case 3: goto L_0x01be;
                case 4: goto L_0x01aa;
                case 5: goto L_0x014d;
                default: goto L_0x013d;
            }
        L_0x013d:
            com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.Is((org.xmlpull.v1.XmlPullParser) r33)
            r1 = r32
            r11 = r33
            r23 = r2
            r21 = r7
            r7 = r14
            r22 = r15
            goto L_0x022e
        L_0x014d:
            com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$vDE r0 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.vDE.HTML_RESOURCE
            r1 = r32
            android.graphics.Point r9 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.Is(r1, r10, r8, r0)
            int r11 = r9.x
            int r9 = r9.y
            com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$Is r12 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.C0075Is.NONE
            r21 = r7
            r7 = r14
            r14 = r31
            r22 = r15
            r15 = r30
            r16 = r11
            r17 = r9
            r18 = r0
            r19 = r12
            float r9 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is(r14, r15, r16, r17, r18, r19)
            r11 = r33
            java.lang.String r14 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE((org.xmlpull.v1.XmlPullParser) r11, (java.lang.String) r2)
            boolean r15 = android.text.TextUtils.isEmpty(r14)
            if (r15 != 0) goto L_0x0186
            float r15 = r7.bTR
            int r15 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r15 <= 0) goto L_0x0186
            int r15 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r15 > 0) goto L_0x0188
        L_0x0186:
            r0 = 3
            goto L_0x019a
        L_0x0188:
            r7.bTR = r9
            r7.Is(r14, r12, r0)
            r0 = r1
            r14 = r7
            r7 = r21
            r15 = r22
        L_0x0193:
            r11 = r30
            r12 = r31
            r9 = 3
            goto L_0x0089
        L_0x019a:
            com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.Is(r11, r2, r0)
            r9 = r0
            r0 = r1
            r14 = r7
            r7 = r21
            r15 = r22
        L_0x01a4:
            r11 = r30
            r12 = r31
            goto L_0x0089
        L_0x01aa:
            r1 = r32
            r11 = r33
            r21 = r7
            r7 = r14
            r22 = r15
            java.lang.String r0 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE((org.xmlpull.v1.XmlPullParser) r11, (java.lang.String) r3)
            r7.Is(r0)
            r0 = r1
            r7 = r21
            goto L_0x0193
        L_0x01be:
            r1 = r32
            r11 = r33
            r21 = r7
            r7 = r14
            r22 = r15
            com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$Is r0 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.C0075Is.NONE
            java.lang.String r0 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.bTR
            java.lang.String r9 = "creativeType"
            java.lang.String r0 = r11.getAttributeValue(r0, r9)
            java.lang.String r0 = r0.toLowerCase()
            java.util.Set<java.lang.String> r9 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.Is
            boolean r12 = r9.contains(r0)
            if (r12 == 0) goto L_0x01e0
            com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$Is r12 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.C0075Is.IMAGE
            goto L_0x01e2
        L_0x01e0:
            com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$Is r12 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.C0075Is.JAVASCRIPT
        L_0x01e2:
            com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$vDE r15 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.vDE.STATIC_RESOURCE
            android.graphics.Point r14 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.Is(r1, r10, r8, r15)
            r23 = r2
            int r2 = r14.x
            int r14 = r14.y
            r17 = r14
            r14 = r31
            r24 = r15
            r15 = r30
            r16 = r2
            r18 = r24
            r19 = r12
            float r2 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is(r14, r15, r16, r17, r18, r19)
            boolean r9 = r9.contains(r0)
            if (r9 != 0) goto L_0x0211
            java.util.Set<java.lang.String> r9 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.vDE
            boolean r0 = r9.contains(r0)
            if (r0 == 0) goto L_0x020f
            goto L_0x0211
        L_0x020f:
            r0 = 0
            goto L_0x0215
        L_0x0211:
            java.lang.String r0 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE((org.xmlpull.v1.XmlPullParser) r11, (java.lang.String) r4)
        L_0x0215:
            float r9 = r7.bTR
            int r9 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r9 < 0) goto L_0x0225
            int r9 = (r2 > r13 ? 1 : (r2 == r13 ? 0 : -1))
            if (r9 <= 0) goto L_0x0225
            boolean r9 = android.text.TextUtils.isEmpty(r0)
            if (r9 == 0) goto L_0x0227
        L_0x0225:
            r0 = 3
            goto L_0x0238
        L_0x0227:
            r7.bTR = r2
            r2 = r24
            r7.Is(r0, r12, r2)
        L_0x022e:
            r0 = r1
            r14 = r7
            r7 = r21
        L_0x0232:
            r15 = r22
        L_0x0234:
            r2 = r23
            goto L_0x0193
        L_0x0238:
            com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.Is(r11, r4, r0)
            r9 = r0
            r0 = r1
            r14 = r7
            r7 = r21
            r15 = r22
            r2 = r23
            goto L_0x01a4
        L_0x0246:
            r1 = r32
            r11 = r33
            r23 = r2
            r21 = r7
            r7 = r14
            r22 = r15
        L_0x0251:
            r0 = 3
            int r2 = r33.next()
            if (r2 != r0) goto L_0x0262
            java.lang.String r0 = r33.getName()
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto L_0x022e
        L_0x0262:
            int r0 = r33.getEventType()
            r2 = 2
            if (r0 != r2) goto L_0x0251
            java.lang.String r0 = r33.getName()
            java.lang.String r9 = "Tracking"
            boolean r0 = r0.equals(r9)
            if (r0 == 0) goto L_0x0251
            java.lang.String r0 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE((org.xmlpull.v1.XmlPullParser) r11, (java.lang.String) r9)
            r7.vDE(r0)
            goto L_0x0251
        L_0x027d:
            r1 = r32
            r11 = r33
            r23 = r2
            r21 = r7
            r7 = r14
            r22 = r15
            r2 = 2
            java.lang.String r0 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE((org.xmlpull.v1.XmlPullParser) r11, (java.lang.String) r6)
            r7.EM = r0
            r0 = r1
            r7 = r21
            goto L_0x0234
        L_0x0293:
            r1 = r32
            r11 = r33
            r23 = r2
            r21 = r7
            r7 = r14
            r22 = r15
            r2 = 2
            com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$vDE r0 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.vDE.HTML_RESOURCE
            android.graphics.Point r0 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.Is(r1, r10, r8, r0)
            int r9 = r0.x
            int r0 = r0.y
            com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$vDE r12 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.vDE.IFRAME_RESOURCE
            com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$Is r15 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.C0075Is.NONE
            r14 = r31
            r24 = r15
            r15 = r30
            r16 = r9
            r17 = r0
            r18 = r12
            r19 = r24
            float r0 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is(r14, r15, r16, r17, r18, r19)
            r9 = r21
            java.lang.String r14 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE((org.xmlpull.v1.XmlPullParser) r11, (java.lang.String) r9)
            boolean r15 = android.text.TextUtils.isEmpty(r14)
            if (r15 != 0) goto L_0x02d5
            float r15 = r7.bTR
            int r15 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r15 <= 0) goto L_0x02d5
            int r15 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r15 > 0) goto L_0x02d7
        L_0x02d5:
            r0 = 3
            goto L_0x02e3
        L_0x02d7:
            r7.bTR = r0
            r0 = r24
            r7.Is(r14, r0, r12)
            r0 = r1
            r14 = r7
            r7 = r9
            goto L_0x0232
        L_0x02e3:
            com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.Is(r11, r9, r0)
            r14 = r7
            r7 = r9
            r15 = r22
            r2 = r23
            r11 = r30
            r12 = r31
            r9 = r0
            r0 = r1
            goto L_0x0089
        L_0x02f4:
            r11 = r33
            r9 = r7
            r0 = r32
            goto L_0x0193
        L_0x02fb:
            com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.Is((org.xmlpull.v1.XmlPullParser) r33)
            goto L_0x030a
        L_0x02ff:
            r23 = r2
            r2 = r8
            r30 = r11
            r31 = r12
            r11 = r1
            r1 = r0
            r0 = r9
            r9 = r7
        L_0x030a:
            r8 = r2
            r7 = r9
            r2 = r23
            r12 = r31
            r10 = 0
            r9 = r0
            r0 = r1
            r1 = r11
            r11 = r30
            goto L_0x0030
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.PLq.Is.Is.Is.Is(android.content.Context, org.xmlpull.v1.XmlPullParser):com.bytedance.sdk.openadsdk.core.PLq.Eq");
    }
}
