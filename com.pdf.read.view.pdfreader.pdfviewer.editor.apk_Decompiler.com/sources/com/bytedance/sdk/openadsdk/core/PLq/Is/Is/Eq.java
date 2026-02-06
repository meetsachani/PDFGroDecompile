package com.bytedance.sdk.openadsdk.core.PLq.Is.Is;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.core.PLq.Eq.EM;
import com.bytedance.sdk.openadsdk.core.PLq.Is;
import com.bytedance.sdk.openadsdk.core.PLq.vDE;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class Eq {
    private static List<com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq> Eq(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        return eV.Is(xmlPullParser, "Tracking");
    }

    public static void Is(XmlPullParser xmlPullParser, Is is, int i, double d) throws IOException, XmlPullParserException {
        boolean z = false;
        while (true) {
            if (xmlPullParser.next() != 3 || !xmlPullParser.getName().equals("Linear")) {
                if (xmlPullParser.getEventType() == 2) {
                    if (z && TextUtils.isEmpty(is.bTR())) {
                        eV.Is(xmlPullParser);
                    }
                    String name = xmlPullParser.getName();
                    name.getClass();
                    char c = 65535;
                    switch (name.hashCode()) {
                        case -2049897434:
                            if (name.equals("VideoClicks")) {
                                c = 0;
                                break;
                            }
                            break;
                        case -1927368268:
                            if (name.equals("Duration")) {
                                c = 1;
                                break;
                            }
                            break;
                        case -385055469:
                            if (name.equals("MediaFiles")) {
                                c = 2;
                                break;
                            }
                            break;
                        case 70476538:
                            if (name.equals("Icons")) {
                                c = 3;
                                break;
                            }
                            break;
                        case 611554000:
                            if (name.equals("TrackingEvents")) {
                                c = 4;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                            Is(xmlPullParser, is);
                            break;
                        case 1:
                            is.Is(vDE(xmlPullParser));
                            break;
                        case 2:
                            Is(xmlPullParser, i, d, is);
                            z = true;
                            break;
                        case 3:
                            vDE Is = Is(xmlPullParser);
                            if (Is != null && is.vDE() == null) {
                                is.Is(Is);
                                break;
                            }
                        case 4:
                            Is(xmlPullParser, is.Is());
                            break;
                        default:
                            eV.Is(xmlPullParser);
                            break;
                    }
                }
            } else {
                return;
            }
        }
    }

    public static double vDE(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        String[] split = eV.vDE(xmlPullParser, "Duration").split(":");
        if (split.length != 3) {
            return 0.0d;
        }
        try {
            return (double) (((float) ((Integer.parseInt(split[1].trim()) * 60) + (Integer.parseInt(split[0].trim()) * 3600))) + Float.parseFloat(split[2].trim()));
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    private static String Is(XmlPullParser xmlPullParser, int i, double d, Is is) throws IOException, XmlPullParserException {
        XmlPullParser xmlPullParser2 = xmlPullParser;
        Is is2 = is;
        double d2 = Double.NEGATIVE_INFINITY;
        String str = null;
        int i2 = Integer.MIN_VALUE;
        int i3 = Integer.MIN_VALUE;
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("MediaFiles")) {
                break;
            } else if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("MediaFile")) {
                String str2 = eV.bTR;
                String attributeValue = xmlPullParser2.getAttributeValue(str2, "type");
                int vDE = eV.vDE(xmlPullParser2.getAttributeValue(str2, "width"));
                int vDE2 = eV.vDE(xmlPullParser2.getAttributeValue(str2, "height"));
                int vDE3 = eV.vDE(xmlPullParser2.getAttributeValue(str2, "bitrate"));
                String vDE4 = eV.vDE(xmlPullParser2, "MediaFile");
                if (vDE > 0 && vDE2 > 0 && EM.Is.contains(attributeValue) && !TextUtils.isEmpty(vDE4)) {
                    double Is = EM.Is(i, d, vDE, vDE2, vDE3, attributeValue);
                    if (Is > d2) {
                        str = vDE4;
                        d2 = Is;
                        i2 = vDE;
                        i3 = vDE2;
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            is2.EM(str);
            is2.Is(i2);
            is2.vDE(i3);
        }
        return str;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00f5, code lost:
        r18 = r8;
        r8 = r27;
        r7 = r28;
        r4 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00fd, code lost:
        r3 = r30;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00ff, code lost:
        r16 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x012d, code lost:
        r3 = r30;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0171, code lost:
        switch(r16) {
            case 0: goto L_0x024b;
            case 1: goto L_0x0231;
            case 2: goto L_0x01f2;
            case 3: goto L_0x01a8;
            case 4: goto L_0x017a;
            default: goto L_0x0174;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0174, code lost:
        r19 = r1;
        r16 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x017a, code lost:
        if (r5 == null) goto L_0x0189;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x017c, code lost:
        r16 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0182, code lost:
        if (r5.Eq != com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.vDE.IFRAME_RESOURCE) goto L_0x0185;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0185, code lost:
        r19 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0189, code lost:
        r16 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x018b, code lost:
        r19 = r1;
        r5 = new com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.Is(com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE(r0, r1), com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.C0075Is.NONE, com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.vDE.HTML_RESOURCE);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x01a8, code lost:
        r19 = r1;
        r16 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x01b1, code lost:
        if (r31.next() != 3) goto L_0x01bd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x01bb, code lost:
        if (r31.getName().equals(r4) != false) goto L_0x019a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x01c2, code lost:
        if (r31.getEventType() != 2) goto L_0x01ac;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x01ce, code lost:
        if (r31.getName().equals("IconClickThrough") == false) goto L_0x01d5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x01d0, code lost:
        r26 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE(r0, "IconClickThrough");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x01df, code lost:
        if (r31.getName().equals("IconClickTracking") == false) goto L_0x01ac;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x01e1, code lost:
        r10.add(new com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq.Is(com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE(r0, "IconClickTracking")).Is());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x01f2, code lost:
        r19 = r1;
        r16 = r9;
        r1 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.C0075Is.NONE;
        r1 = r0.getAttributeValue(com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.bTR, "creativeType").toLowerCase();
        r2 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.Is;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x020b, code lost:
        if (r2.contains(r1) != false) goto L_0x0218;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0213, code lost:
        if (com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.vDE.contains(r1) == false) goto L_0x0216;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0216, code lost:
        r5 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0218, code lost:
        r5 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE(r0, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0220, code lost:
        if (r2.contains(r1) == false) goto L_0x0225;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0222, code lost:
        r1 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.C0075Is.IMAGE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0225, code lost:
        r1 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.C0075Is.JAVASCRIPT;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0227, code lost:
        r5 = new com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.Is(r5, r1, com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.vDE.STATIC_RESOURCE);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0231, code lost:
        r19 = r1;
        r16 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x0235, code lost:
        if (r5 != null) goto L_0x0246;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0237, code lost:
        r5 = new com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.Is(com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE(r0, r7), com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.C0075Is.NONE, com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.vDE.IFRAME_RESOURCE);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0246, code lost:
        com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.Is(r31);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x024b, code lost:
        r19 = r1;
        r16 = r9;
        r6.add(new com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq.Is(com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE(r0, r8)).Is());
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.bytedance.sdk.openadsdk.core.PLq.vDE Is(org.xmlpull.v1.XmlPullParser r31) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            r0 = r31
            java.lang.String r1 = "HTMLResource"
            java.lang.String r2 = "IconClicks"
            java.lang.String r3 = "StaticResource"
            java.lang.String r4 = "IFrameResource"
            java.lang.String r5 = "IconViewTracking"
            r6 = 2
            r7 = 3
            r9 = 0
        L_0x000f:
            int r10 = r31.getEventType()
            java.lang.String r11 = "Icons"
            if (r10 != r7) goto L_0x0023
            java.lang.String r10 = r31.getName()
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x0022
            goto L_0x0023
        L_0x0022:
            return r9
        L_0x0023:
            r31.next()
            int r10 = r31.getEventType()
            if (r10 != r6) goto L_0x0275
            java.lang.String r10 = r31.getName()
            java.lang.String r12 = "Icon"
            boolean r10 = r10.equals(r12)
            if (r10 == 0) goto L_0x0275
            java.lang.String r10 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.bTR
            java.lang.String r13 = "width"
            java.lang.String r13 = r0.getAttributeValue(r10, r13)
            int r15 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE(r13)
            java.lang.String r13 = "height"
            java.lang.String r13 = r0.getAttributeValue(r10, r13)
            int r13 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE(r13)
            if (r15 <= 0) goto L_0x0058
            r14 = 300(0x12c, float:4.2E-43)
            if (r15 > r14) goto L_0x0058
            if (r13 <= 0) goto L_0x0058
            if (r13 <= r14) goto L_0x0061
        L_0x0058:
            r19 = r1
            r7 = r4
            r8 = r5
            r16 = r9
            r4 = r2
            goto L_0x0271
        L_0x0061:
            java.lang.String r14 = "offset"
            java.lang.String r14 = r0.getAttributeValue(r10, r14)
            int r14 = com.bytedance.sdk.openadsdk.core.PLq.vDE.Is.Is((java.lang.String) r14)
            java.lang.String r8 = "duration"
            java.lang.String r8 = r0.getAttributeValue(r10, r8)
            int r8 = com.bytedance.sdk.openadsdk.core.PLq.vDE.Is.Is((java.lang.String) r8)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r28 = r4
            r27 = r5
            r5 = 0
            r26 = 0
        L_0x0086:
            int r4 = r31.next()
            if (r4 != r7) goto L_0x0096
            java.lang.String r4 = r31.getName()
            boolean r4 = r4.equals(r12)
            if (r4 != 0) goto L_0x009b
        L_0x0096:
            r29 = r2
            r30 = r3
            goto L_0x00e0
        L_0x009b:
            if (r5 == 0) goto L_0x00aa
            if (r9 == 0) goto L_0x00af
            java.lang.String r4 = r9.rJU()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L_0x00aa
            goto L_0x00af
        L_0x00aa:
            r29 = r2
            r30 = r3
            goto L_0x00d5
        L_0x00af:
            com.bytedance.sdk.openadsdk.core.PLq.vDE r4 = new com.bytedance.sdk.openadsdk.core.PLq.vDE
            r29 = r2
            r30 = r3
            long r2 = (long) r14
            long r8 = (long) r8
            com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$Is r12 = r5.vDE
            com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$vDE r14 = r5.Eq
            java.lang.String r5 = r5.Is
            r22 = r14
            r14 = r4
            r16 = r13
            r17 = r2
            r19 = r8
            r21 = r12
            r23 = r5
            r24 = r10
            r25 = r6
            r14.<init>(r15, r16, r17, r19, r21, r22, r23, r24, r25, r26)
            com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.Is(r0, r11, r7)
            r9 = r4
        L_0x00d5:
            r5 = r27
            r4 = r28
            r2 = r29
            r3 = r30
            r6 = 2
            goto L_0x000f
        L_0x00e0:
            int r2 = r31.getEventType()
            r3 = 2
            if (r2 != r3) goto L_0x0261
            java.lang.String r2 = r31.getName()
            r2.getClass()
            int r4 = r2.hashCode()
            switch(r4) {
                case -1044238411: goto L_0x015d;
                case -375340334: goto L_0x0144;
                case 676623548: goto L_0x0130;
                case 1030746596: goto L_0x0116;
                case 1928285401: goto L_0x0103;
                default: goto L_0x00f5;
            }
        L_0x00f5:
            r18 = r8
            r8 = r27
            r7 = r28
            r4 = r29
        L_0x00fd:
            r3 = r30
        L_0x00ff:
            r16 = -1
            goto L_0x0171
        L_0x0103:
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L_0x010a
            goto L_0x00f5
        L_0x010a:
            r3 = 4
            r16 = r3
            r18 = r8
            r8 = r27
            r7 = r28
            r4 = r29
            goto L_0x012d
        L_0x0116:
            r4 = r29
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x0125
            r18 = r8
            r8 = r27
            r7 = r28
            goto L_0x00fd
        L_0x0125:
            r16 = r7
            r18 = r8
            r8 = r27
            r7 = r28
        L_0x012d:
            r3 = r30
            goto L_0x0171
        L_0x0130:
            r4 = r29
            r3 = r30
            boolean r2 = r2.equals(r3)
            r18 = r8
            r8 = r27
            r7 = r28
            if (r2 != 0) goto L_0x0141
            goto L_0x00ff
        L_0x0141:
            r16 = 2
            goto L_0x0171
        L_0x0144:
            r7 = r28
            r4 = r29
            r3 = r30
            boolean r2 = r2.equals(r7)
            if (r2 != 0) goto L_0x0155
            r18 = r8
            r8 = r27
            goto L_0x00ff
        L_0x0155:
            r2 = 1
            r16 = r2
            r18 = r8
            r8 = r27
            goto L_0x0171
        L_0x015d:
            r18 = r8
            r8 = r27
            r7 = r28
            r4 = r29
            r3 = r30
            boolean r2 = r2.equals(r8)
            if (r2 != 0) goto L_0x016e
            goto L_0x00ff
        L_0x016e:
            r2 = 0
            r16 = r2
        L_0x0171:
            switch(r16) {
                case 0: goto L_0x024b;
                case 1: goto L_0x0231;
                case 2: goto L_0x01f2;
                case 3: goto L_0x01a8;
                case 4: goto L_0x017a;
                default: goto L_0x0174;
            }
        L_0x0174:
            r19 = r1
            r16 = r9
            goto L_0x0246
        L_0x017a:
            if (r5 == 0) goto L_0x0189
            com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$vDE r2 = r5.Eq
            r16 = r9
            com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$vDE r9 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.vDE.IFRAME_RESOURCE
            if (r2 != r9) goto L_0x0185
            goto L_0x018b
        L_0x0185:
            r19 = r1
            goto L_0x0246
        L_0x0189:
            r16 = r9
        L_0x018b:
            com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV$Is r5 = new com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV$Is
            java.lang.String r2 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE((org.xmlpull.v1.XmlPullParser) r0, (java.lang.String) r1)
            com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$Is r9 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.C0075Is.NONE
            r19 = r1
            com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$vDE r1 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.vDE.HTML_RESOURCE
            r5.<init>(r2, r9, r1)
        L_0x019a:
            r2 = r4
            r28 = r7
            r27 = r8
            r9 = r16
            r8 = r18
            r1 = r19
            r7 = 3
            goto L_0x0086
        L_0x01a8:
            r19 = r1
            r16 = r9
        L_0x01ac:
            int r1 = r31.next()
            r2 = 3
            if (r1 != r2) goto L_0x01bd
            java.lang.String r1 = r31.getName()
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L_0x019a
        L_0x01bd:
            int r1 = r31.getEventType()
            r9 = 2
            if (r1 != r9) goto L_0x01ac
            java.lang.String r1 = r31.getName()
            java.lang.String r2 = "IconClickThrough"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x01d5
            java.lang.String r26 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE((org.xmlpull.v1.XmlPullParser) r0, (java.lang.String) r2)
            goto L_0x01ac
        L_0x01d5:
            java.lang.String r1 = r31.getName()
            java.lang.String r2 = "IconClickTracking"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x01ac
            com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq$Is r1 = new com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq$Is
            java.lang.String r2 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE((org.xmlpull.v1.XmlPullParser) r0, (java.lang.String) r2)
            r1.<init>(r2)
            com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq r1 = r1.Is()
            r10.add(r1)
            goto L_0x01ac
        L_0x01f2:
            r19 = r1
            r16 = r9
            r9 = 2
            com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$Is r1 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.C0075Is.NONE
            java.lang.String r1 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.bTR
            java.lang.String r2 = "creativeType"
            java.lang.String r1 = r0.getAttributeValue(r1, r2)
            java.lang.String r1 = r1.toLowerCase()
            java.util.Set<java.lang.String> r2 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.Is
            boolean r5 = r2.contains(r1)
            if (r5 != 0) goto L_0x0218
            java.util.Set<java.lang.String> r5 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.vDE
            boolean r5 = r5.contains(r1)
            if (r5 == 0) goto L_0x0216
            goto L_0x0218
        L_0x0216:
            r5 = 0
            goto L_0x021c
        L_0x0218:
            java.lang.String r5 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE((org.xmlpull.v1.XmlPullParser) r0, (java.lang.String) r3)
        L_0x021c:
            boolean r1 = r2.contains(r1)
            if (r1 == 0) goto L_0x0225
            com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$Is r1 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.C0075Is.IMAGE
            goto L_0x0227
        L_0x0225:
            com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$Is r1 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.C0075Is.JAVASCRIPT
        L_0x0227:
            com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV$Is r2 = new com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV$Is
            com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$vDE r9 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.vDE.STATIC_RESOURCE
            r2.<init>(r5, r1, r9)
            r5 = r2
            goto L_0x019a
        L_0x0231:
            r19 = r1
            r16 = r9
            if (r5 != 0) goto L_0x0246
            com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV$Is r5 = new com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV$Is
            java.lang.String r1 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE((org.xmlpull.v1.XmlPullParser) r0, (java.lang.String) r7)
            com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$Is r2 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.C0075Is.NONE
            com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$vDE r9 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.vDE.IFRAME_RESOURCE
            r5.<init>(r1, r2, r9)
            goto L_0x019a
        L_0x0246:
            com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.Is((org.xmlpull.v1.XmlPullParser) r31)
            goto L_0x019a
        L_0x024b:
            r19 = r1
            r16 = r9
            com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq$Is r1 = new com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq$Is
            java.lang.String r2 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE((org.xmlpull.v1.XmlPullParser) r0, (java.lang.String) r8)
            r1.<init>(r2)
            com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq r1 = r1.Is()
            r6.add(r1)
            goto L_0x019a
        L_0x0261:
            r19 = r1
            r18 = r8
            r16 = r9
            r8 = r27
            r7 = r28
            r4 = r29
            r3 = r30
            goto L_0x019a
        L_0x0271:
            com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.Is((org.xmlpull.v1.XmlPullParser) r31)
            goto L_0x027c
        L_0x0275:
            r19 = r1
            r7 = r4
            r8 = r5
            r16 = r9
            r4 = r2
        L_0x027c:
            r2 = r4
            r4 = r7
            r5 = r8
            r9 = r16
            r1 = r19
            r6 = 2
            r7 = 3
            goto L_0x000f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.PLq.Is.Is.Eq.Is(org.xmlpull.v1.XmlPullParser):com.bytedance.sdk.openadsdk.core.PLq.vDE");
    }

    public static void Is(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.PLq.EM em) throws IOException, XmlPullParserException {
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("TrackingEvents")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                if ("Tracking".equals(xmlPullParser.getName())) {
                    String attributeValue = xmlPullParser.getAttributeValue(eV.bTR, NotificationCompat.CATEGORY_EVENT);
                    if (!TextUtils.isEmpty(attributeValue)) {
                        attributeValue.getClass();
                        char c = 65535;
                        switch (attributeValue.hashCode()) {
                            case -1638835128:
                                if (attributeValue.equals(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT)) {
                                    c = 0;
                                    break;
                                }
                                break;
                            case -1337830390:
                                if (attributeValue.equals("thirdQuartile")) {
                                    c = 1;
                                    break;
                                }
                                break;
                            case -934426579:
                                if (attributeValue.equals(CampaignEx.JSON_NATIVE_VIDEO_RESUME)) {
                                    c = 2;
                                    break;
                                }
                                break;
                            case -840405966:
                                if (attributeValue.equals(CampaignEx.JSON_NATIVE_VIDEO_UNMUTE)) {
                                    c = 3;
                                    break;
                                }
                                break;
                            case -599445191:
                                if (attributeValue.equals(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE)) {
                                    c = 4;
                                    break;
                                }
                                break;
                            case 3363353:
                                if (attributeValue.equals(CampaignEx.JSON_NATIVE_VIDEO_MUTE)) {
                                    c = 5;
                                    break;
                                }
                                break;
                            case 3532159:
                                if (attributeValue.equals("skip")) {
                                    c = 6;
                                    break;
                                }
                                break;
                            case 94756344:
                                if (attributeValue.equals("close")) {
                                    c = 7;
                                    break;
                                }
                                break;
                            case 106440182:
                                if (attributeValue.equals(CampaignEx.JSON_NATIVE_VIDEO_PAUSE)) {
                                    c = 8;
                                    break;
                                }
                                break;
                            case 109757538:
                                if (attributeValue.equals("start")) {
                                    c = 9;
                                    break;
                                }
                                break;
                            case 560220243:
                                if (attributeValue.equals("firstQuartile")) {
                                    c = 10;
                                    break;
                                }
                                break;
                            case 1778167540:
                                if (attributeValue.equals("creativeView")) {
                                    c = 11;
                                    break;
                                }
                                break;
                        }
                        switch (c) {
                            case 0:
                                em.Is(eV.vDE(xmlPullParser, "Tracking"), 0.5f);
                                break;
                            case 1:
                                em.Is(eV.vDE(xmlPullParser, "Tracking"), 0.75f);
                                break;
                            case 2:
                                em.Eq(Eq(xmlPullParser));
                                break;
                            case 3:
                                em.eAq(Eq(xmlPullParser));
                                break;
                            case 4:
                                em.EM(Eq(xmlPullParser));
                                break;
                            case 5:
                                em.PLq(Eq(xmlPullParser));
                                break;
                            case 6:
                                em.rJU(Eq(xmlPullParser));
                                break;
                            case 7:
                                em.eV(Eq(xmlPullParser));
                                break;
                            case 8:
                                em.vDE(Eq(xmlPullParser));
                                break;
                            case 9:
                            case 11:
                                em.Is(eV.vDE(xmlPullParser, "Tracking"), 0);
                                break;
                            case 10:
                                em.Is(eV.vDE(xmlPullParser, "Tracking"), 0.25f);
                                break;
                        }
                    } else {
                        eV.Is(xmlPullParser, "Tracking", 3);
                    }
                } else if (xmlPullParser.getEventType() == 4) {
                    xmlPullParser.nextTag();
                } else {
                    eV.Is(xmlPullParser);
                }
            }
        }
    }

    private static void Is(XmlPullParser xmlPullParser, Is is) throws IOException, XmlPullParserException {
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("VideoClicks")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.getClass();
                if (name.equals("ClickThrough")) {
                    is.Eq(eV.vDE(xmlPullParser, "ClickThrough"));
                } else if (!name.equals("ClickTracking")) {
                    eV.Is(xmlPullParser);
                } else {
                    is.Is().bTR(eV.Is(xmlPullParser, "ClickTracking"));
                }
            }
        }
    }
}
