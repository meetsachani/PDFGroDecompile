package com.bytedance.sdk.openadsdk.core.PLq.Is.Is;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.PLq.Eq.Is;
import com.bytedance.sdk.openadsdk.core.PLq.Is.vDE;
import com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class eV extends vDE {
    public static final String bTR = null;

    public eV(Context context, int i, int i2) {
        super(context, i, i2);
    }

    private static List<Eq> EM(String str) {
        return Is(str, false);
    }

    private void Eq(String str) {
        if (!TextUtils.isEmpty(str)) {
            Eq.Is(Eq.Is(Collections.singletonList(new Eq.Is(str).Is()), this.Is > 0 ? com.bytedance.sdk.openadsdk.core.PLq.Is.Is.NO_ADS_VAST_RESPONSE : com.bytedance.sdk.openadsdk.core.PLq.Is.Is.UNDEFINED_ERROR, -1, (String) null), (Eq.vDE) null);
        }
    }

    public static int vDE(String str) {
        if (TextUtils.isEmpty(str)) {
            return Integer.MIN_VALUE;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return Integer.MIN_VALUE;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0049 A[SYNTHETIC, Splitter:B:26:0x0049] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x004f A[SYNTHETIC, Splitter:B:31:0x004f] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.bytedance.sdk.openadsdk.core.PLq.Is Is(java.lang.String r6, java.util.List<com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq> r7) {
        /*
            r5 = this;
            java.lang.String r0 = "UTF-8"
            r1 = 0
            r5.eV = r1
            android.content.Context r2 = r5.vDE
            r3 = 0
            if (r2 != 0) goto L_0x000e
            r6 = -1
            r5.eV = r6
            return r3
        L_0x000e:
            boolean r2 = android.text.TextUtils.isEmpty(r6)
            if (r2 == 0) goto L_0x0018
            r6 = -2
            r5.eV = r6
            return r3
        L_0x0018:
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ Exception -> 0x0040, all -> 0x003e }
            byte[] r6 = r6.getBytes(r0)     // Catch:{ Exception -> 0x0040, all -> 0x003e }
            r2.<init>(r6)     // Catch:{ Exception -> 0x0040, all -> 0x003e }
            org.xmlpull.v1.XmlPullParser r6 = android.util.Xml.newPullParser()     // Catch:{ Exception -> 0x0041 }
            java.lang.String r4 = "http://xmlpull.org/v1/doc/features.html#process-namespaces"
            r6.setFeature(r4, r1)     // Catch:{ Exception -> 0x0041 }
            r6.setInput(r2, r0)     // Catch:{ Exception -> 0x0041 }
            r6.nextTag()     // Catch:{ Exception -> 0x0041 }
            com.bytedance.sdk.openadsdk.core.PLq.Is r6 = r5.Is((org.xmlpull.v1.XmlPullParser) r6, (java.util.List<com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq>) r7)     // Catch:{ Exception -> 0x0041 }
            r5.Is((com.bytedance.sdk.openadsdk.core.PLq.Is) r6)     // Catch:{ Exception -> 0x0041 }
            r2.close()     // Catch:{ IOException -> 0x003a }
        L_0x003a:
            return r6
        L_0x003b:
            r6 = move-exception
            r3 = r2
            goto L_0x004d
        L_0x003e:
            r6 = move-exception
            goto L_0x004d
        L_0x0040:
            r2 = r3
        L_0x0041:
            r6 = -3
            r5.eV = r6     // Catch:{ all -> 0x003b }
            r5.Is((com.bytedance.sdk.openadsdk.core.PLq.Is) r3)     // Catch:{ all -> 0x003b }
            if (r2 == 0) goto L_0x004c
            r2.close()     // Catch:{ IOException -> 0x004c }
        L_0x004c:
            return r3
        L_0x004d:
            if (r3 == 0) goto L_0x0052
            r3.close()     // Catch:{ IOException -> 0x0052 }
        L_0x0052:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.Is(java.lang.String, java.util.List):com.bytedance.sdk.openadsdk.core.PLq.Is");
    }

    public static class Is {
        String EM;
        Is.vDE Eq;
        String Is;
        float bTR = Float.MIN_VALUE;
        final List<Eq> eV = new ArrayList();
        final List<Eq> rJU = new ArrayList();
        Is.C0075Is vDE;

        public Is() {
        }

        public void Is(String str, Is.C0075Is is, Is.vDE vde) {
            this.Is = str;
            this.vDE = is;
            this.Eq = vde;
        }

        public void vDE(String str) {
            this.rJU.add(new Eq.Is(str).Is());
        }

        public void Is(String str) {
            this.eV.add(new Eq.Is(str).Is());
        }

        public Is(String str, Is.C0075Is is, Is.vDE vde) {
            Is(str, is, vde);
        }
    }

    public static String vDE(XmlPullParser xmlPullParser, String str) throws IOException, XmlPullParserException {
        String str2;
        String str3 = bTR;
        xmlPullParser.require(2, str3, str);
        if (xmlPullParser.next() == 4) {
            str2 = xmlPullParser.getText().trim();
            xmlPullParser.nextTag();
        } else {
            str2 = "";
        }
        xmlPullParser.require(3, str3, str);
        return str2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00e4, code lost:
        continue;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.bytedance.sdk.openadsdk.core.PLq.Is vDE(org.xmlpull.v1.XmlPullParser r18, java.util.List<com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq> r19) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            java.lang.String r3 = "ClickTracking"
            java.lang.String r4 = "Error"
            java.lang.String r5 = "VASTAdTagURI"
            r6 = 2
            r7 = 3
            int r8 = r0.Is
            r9 = 5
            r10 = 0
            if (r8 < r9) goto L_0x0018
            Is((org.xmlpull.v1.XmlPullParser) r18)
            return r10
        L_0x0018:
            com.bytedance.sdk.openadsdk.core.PLq.EM r8 = new com.bytedance.sdk.openadsdk.core.PLq.EM
            r8.<init>(r10)
            r11 = r10
            r12 = r11
        L_0x001f:
            int r13 = r18.getEventType()
            java.lang.String r14 = "Wrapper"
            if (r13 != r7) goto L_0x0049
            java.lang.String r13 = r18.getName()
            boolean r13 = r14.equals(r13)
            if (r13 != 0) goto L_0x0032
            goto L_0x0049
        L_0x0032:
            com.bytedance.sdk.openadsdk.core.PLq.Is r1 = r0.Is((java.lang.String) r11, (java.util.List<com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq>) r2)
            if (r1 == 0) goto L_0x0048
            com.bytedance.sdk.openadsdk.core.PLq.Eq r2 = r1.Eq()
            if (r2 != 0) goto L_0x0041
            r1.Is((com.bytedance.sdk.openadsdk.core.PLq.Eq) r12)
        L_0x0041:
            com.bytedance.sdk.openadsdk.core.PLq.EM r2 = r1.Is()
            r2.Is((com.bytedance.sdk.openadsdk.core.PLq.EM) r8)
        L_0x0048:
            return r1
        L_0x0049:
            r18.next()
            int r13 = r18.getEventType()
            if (r13 != r6) goto L_0x00e4
            java.lang.String r13 = r18.getName()
            r13.getClass()
            r15 = -1
            int r16 = r13.hashCode()
            switch(r16) {
                case -587420703: goto L_0x0095;
                case 67232232: goto L_0x008c;
                case 611554000: goto L_0x0081;
                case 1150879268: goto L_0x0076;
                case 2107600959: goto L_0x006d;
                case 2114088489: goto L_0x0062;
                default: goto L_0x0061;
            }
        L_0x0061:
            goto L_0x009d
        L_0x0062:
            java.lang.String r6 = "Impression"
            boolean r6 = r13.equals(r6)
            if (r6 != 0) goto L_0x006b
            goto L_0x009d
        L_0x006b:
            r15 = r9
            goto L_0x009d
        L_0x006d:
            boolean r6 = r13.equals(r3)
            if (r6 != 0) goto L_0x0074
            goto L_0x009d
        L_0x0074:
            r15 = 4
            goto L_0x009d
        L_0x0076:
            java.lang.String r6 = "CompanionAds"
            boolean r6 = r13.equals(r6)
            if (r6 != 0) goto L_0x007f
            goto L_0x009d
        L_0x007f:
            r15 = r7
            goto L_0x009d
        L_0x0081:
            java.lang.String r6 = "TrackingEvents"
            boolean r6 = r13.equals(r6)
            if (r6 != 0) goto L_0x008a
            goto L_0x009d
        L_0x008a:
            r15 = 2
            goto L_0x009d
        L_0x008c:
            boolean r6 = r13.equals(r4)
            if (r6 != 0) goto L_0x0093
            goto L_0x009d
        L_0x0093:
            r15 = 1
            goto L_0x009d
        L_0x0095:
            boolean r6 = r13.equals(r5)
            if (r6 != 0) goto L_0x009c
            goto L_0x009d
        L_0x009c:
            r15 = 0
        L_0x009d:
            switch(r15) {
                case 0: goto L_0x00ce;
                case 1: goto L_0x00bd;
                case 2: goto L_0x00b9;
                case 3: goto L_0x00b1;
                case 4: goto L_0x00a9;
                case 5: goto L_0x00a1;
                default: goto L_0x00a0;
            }
        L_0x00a0:
            goto L_0x00e4
        L_0x00a1:
            java.util.List r6 = Is((org.xmlpull.v1.XmlPullParser) r1, (java.lang.String) r13)
            r8.Is((java.util.List<com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq>) r6)
            goto L_0x00e4
        L_0x00a9:
            java.util.List r6 = Is((org.xmlpull.v1.XmlPullParser) r1, (java.lang.String) r3)
            r8.bTR((java.util.List<com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq>) r6)
            goto L_0x00e4
        L_0x00b1:
            android.content.Context r6 = r0.vDE
            com.bytedance.sdk.openadsdk.core.PLq.Eq r6 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.Is.Is(r6, r1)
            r12 = r6
            goto L_0x00e4
        L_0x00b9:
            com.bytedance.sdk.openadsdk.core.PLq.Is.Is.Eq.Is((org.xmlpull.v1.XmlPullParser) r1, (com.bytedance.sdk.openadsdk.core.PLq.EM) r8)
            goto L_0x00e4
        L_0x00bd:
            com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq$Is r6 = new com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq$Is
            java.lang.String r13 = vDE((org.xmlpull.v1.XmlPullParser) r1, (java.lang.String) r4)
            r6.<init>(r13)
            com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq r6 = r6.Is()
            r2.add(r6)
            goto L_0x00e4
        L_0x00ce:
            java.lang.String r6 = vDE((org.xmlpull.v1.XmlPullParser) r1, (java.lang.String) r5)
            java.lang.String r6 = r0.vDE(r6, r2)
            boolean r11 = android.text.TextUtils.isEmpty(r6)
            if (r11 == 0) goto L_0x00e3
            Is(r1, r14, r7)
            r1 = -2
            r0.eV = r1
            return r10
        L_0x00e3:
            r11 = r6
        L_0x00e4:
            r6 = 2
            goto L_0x001f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE(org.xmlpull.v1.XmlPullParser, java.util.List):com.bytedance.sdk.openadsdk.core.PLq.Is");
    }

    private void Is(com.bytedance.sdk.openadsdk.core.PLq.Is is) {
        if (this.rJU == null) {
            this.rJU = new vDE.Is();
        }
        vDE.Is is2 = this.rJU;
        is2.Is = this.eV;
        is2.vDE = this.Is;
        if (is != null) {
            is2.Eq = is.Is().vDE.size() <= 0;
        }
    }

    private com.bytedance.sdk.openadsdk.core.PLq.Is Is(XmlPullParser xmlPullParser, List<Eq> list) throws IOException, XmlPullParserException {
        xmlPullParser.require(2, bTR, "VAST");
        boolean z = false;
        String str = null;
        while (xmlPullParser.next() != 1) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if ("Error".equals(name)) {
                    str = vDE(xmlPullParser, name);
                } else if ("Ad".equals(name)) {
                    if (Is(xmlPullParser.getAttributeValue(bTR, "sequence"))) {
                        while (true) {
                            if (xmlPullParser.next() == 3 && "Ad".equals(xmlPullParser.getName())) {
                                break;
                            } else if (xmlPullParser.getEventType() == 2) {
                                String name2 = xmlPullParser.getName();
                                if ("InLine".equals(name2)) {
                                    com.bytedance.sdk.openadsdk.core.PLq.Is Is2 = vDE.Is(this.vDE, xmlPullParser, list, this.Eq, this.EM);
                                    if (Is2 != null) {
                                        if (!TextUtils.isEmpty(Is2.bTR())) {
                                            return Is2;
                                        }
                                        this.eV = -6;
                                        return null;
                                    }
                                } else if ("Wrapper".equals(name2)) {
                                    com.bytedance.sdk.openadsdk.core.PLq.Is vDE = vDE(xmlPullParser, list);
                                    if (vDE != null) {
                                        return vDE;
                                    }
                                } else {
                                    Is(xmlPullParser);
                                }
                            }
                        }
                    } else {
                        Is(xmlPullParser);
                    }
                    z = true;
                } else {
                    Is(xmlPullParser);
                }
            }
        }
        if (!z) {
            this.eV = -4;
            Eq(str);
        }
        if (this.eV == 0) {
            this.eV = -5;
        }
        return null;
    }

    public static List<Eq> Is(XmlPullParser xmlPullParser, String str) throws IOException, XmlPullParserException {
        return EM(vDE(xmlPullParser, str));
    }

    public static void Is(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() == 2) {
            int i = 1;
            while (i != 0) {
                int next = xmlPullParser.next();
                if (next == 2) {
                    i++;
                } else if (next == 3) {
                    i--;
                }
            }
            return;
        }
        throw new IllegalStateException();
    }

    public static void Is(XmlPullParser xmlPullParser, String str, int i) throws XmlPullParserException, IOException {
        while (xmlPullParser.getEventType() != 1) {
            if (!str.equals(xmlPullParser.getName()) || xmlPullParser.getEventType() != i) {
                xmlPullParser.next();
            } else {
                return;
            }
        }
    }

    private static List<Eq> Is(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        return Collections.singletonList(new Eq.Is(str).Is(z).Is());
    }
}
