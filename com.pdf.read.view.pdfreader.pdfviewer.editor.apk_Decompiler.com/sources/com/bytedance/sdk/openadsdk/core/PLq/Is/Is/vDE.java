package com.bytedance.sdk.openadsdk.core.PLq.Is.Is;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.PLq.Is;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class vDE {
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00aa, code lost:
        if (r15.getEventType() != 3) goto L_0x00b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00b4, code lost:
        if ("Extensions".equals(r15.getName()) != false) goto L_0x0015;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00b6, code lost:
        r15.next();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00bd, code lost:
        if (r15.getEventType() != 2) goto L_0x00a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00c7, code lost:
        if ("AdVerifications".equals(r15.getName()) == false) goto L_0x00a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00c9, code lost:
        r13.Is(com.bytedance.sdk.openadsdk.core.PLq.Is.Is.EM.Is(r15));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.bytedance.sdk.openadsdk.core.PLq.Is Is(android.content.Context r14, org.xmlpull.v1.XmlPullParser r15, java.util.List<com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq> r16, int r17, double r18) throws java.io.IOException, org.xmlpull.v1.XmlPullParserException {
        /*
            r6 = r15
            r7 = r16
            java.lang.String r8 = "Extensions"
            java.lang.String r9 = "AdVerifications"
            r10 = 3
            java.lang.String r0 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.bTR
            r11 = 2
            java.lang.String r12 = "InLine"
            r15.require(r11, r0, r12)
            com.bytedance.sdk.openadsdk.core.PLq.Is r13 = new com.bytedance.sdk.openadsdk.core.PLq.Is
            r13.<init>()
        L_0x0015:
            int r0 = r15.next()
            if (r0 != r10) goto L_0x002e
            java.lang.String r0 = r15.getName()
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x0026
            goto L_0x002e
        L_0x0026:
            com.bytedance.sdk.openadsdk.core.PLq.EM r0 = r13.Is()
            r0.nO(r7)
            return r13
        L_0x002e:
            int r0 = r15.getEventType()
            if (r0 != r11) goto L_0x0015
            java.lang.String r0 = r15.getName()
            r0.getClass()
            r1 = -1
            int r2 = r0.hashCode()
            switch(r2) {
                case -2077435339: goto L_0x0084;
                case -1692490108: goto L_0x0079;
                case -56677412: goto L_0x006e;
                case 67232232: goto L_0x0063;
                case 184043572: goto L_0x005a;
                case 501930965: goto L_0x004f;
                case 2114088489: goto L_0x0044;
                default: goto L_0x0043;
            }
        L_0x0043:
            goto L_0x008c
        L_0x0044:
            java.lang.String r2 = "Impression"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L_0x004d
            goto L_0x008c
        L_0x004d:
            r1 = 6
            goto L_0x008c
        L_0x004f:
            java.lang.String r2 = "AdTitle"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L_0x0058
            goto L_0x008c
        L_0x0058:
            r1 = 5
            goto L_0x008c
        L_0x005a:
            boolean r2 = r0.equals(r8)
            if (r2 != 0) goto L_0x0061
            goto L_0x008c
        L_0x0061:
            r1 = 4
            goto L_0x008c
        L_0x0063:
            java.lang.String r2 = "Error"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L_0x006c
            goto L_0x008c
        L_0x006c:
            r1 = r10
            goto L_0x008c
        L_0x006e:
            java.lang.String r2 = "Description"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L_0x0077
            goto L_0x008c
        L_0x0077:
            r1 = r11
            goto L_0x008c
        L_0x0079:
            java.lang.String r2 = "Creatives"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L_0x0082
            goto L_0x008c
        L_0x0082:
            r1 = 1
            goto L_0x008c
        L_0x0084:
            boolean r2 = r0.equals(r9)
            if (r2 != 0) goto L_0x008b
            goto L_0x008c
        L_0x008b:
            r1 = 0
        L_0x008c:
            switch(r1) {
                case 0: goto L_0x0120;
                case 1: goto L_0x00e3;
                case 2: goto L_0x00da;
                case 3: goto L_0x00d1;
                case 4: goto L_0x00a6;
                case 5: goto L_0x009d;
                case 6: goto L_0x0090;
                default: goto L_0x008f;
            }
        L_0x008f:
            goto L_0x00f4
        L_0x0090:
            com.bytedance.sdk.openadsdk.core.PLq.EM r1 = r13.Is()
            java.util.List r0 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.Is((org.xmlpull.v1.XmlPullParser) r15, (java.lang.String) r0)
            r1.Is((java.util.List<com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq>) r0)
            goto L_0x0015
        L_0x009d:
            java.lang.String r0 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE((org.xmlpull.v1.XmlPullParser) r15, (java.lang.String) r0)
            r13.Is((java.lang.String) r0)
            goto L_0x0015
        L_0x00a6:
            int r0 = r15.getEventType()
            if (r0 != r10) goto L_0x00b6
            java.lang.String r0 = r15.getName()
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0015
        L_0x00b6:
            r15.next()
            int r0 = r15.getEventType()
            if (r0 != r11) goto L_0x00a6
            java.lang.String r0 = r15.getName()
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L_0x00a6
            java.util.Set r0 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.EM.Is(r15)
            r13.Is((java.util.Set<com.bytedance.sdk.openadsdk.core.PLq.nO>) r0)
            goto L_0x00a6
        L_0x00d1:
            java.util.List r0 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.Is((org.xmlpull.v1.XmlPullParser) r15, (java.lang.String) r0)
            r7.addAll(r0)
            goto L_0x0015
        L_0x00da:
            java.lang.String r0 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.vDE((org.xmlpull.v1.XmlPullParser) r15, (java.lang.String) r0)
            r13.vDE((java.lang.String) r0)
            goto L_0x0015
        L_0x00e3:
            java.lang.String r0 = r13.bTR()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x00f9
            com.bytedance.sdk.openadsdk.core.PLq.Eq r0 = r13.Eq()
            if (r0 != 0) goto L_0x00f4
            goto L_0x00f9
        L_0x00f4:
            com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.Is((org.xmlpull.v1.XmlPullParser) r15)
            goto L_0x0015
        L_0x00f9:
            int r0 = r15.next()
            if (r0 == r10) goto L_0x0015
            int r0 = r15.getEventType()
            if (r0 != r11) goto L_0x00f9
            java.lang.String r0 = r15.getName()
            java.lang.String r1 = "Creative"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x011c
            r0 = r14
            r1 = r15
            r2 = r13
            r3 = r17
            r4 = r18
            Is((android.content.Context) r0, (org.xmlpull.v1.XmlPullParser) r1, (com.bytedance.sdk.openadsdk.core.PLq.Is) r2, (int) r3, (double) r4)
            goto L_0x00f9
        L_0x011c:
            com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV.Is((org.xmlpull.v1.XmlPullParser) r15)
            goto L_0x00f9
        L_0x0120:
            java.util.Set r0 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is.EM.Is(r15)
            r13.Is((java.util.Set<com.bytedance.sdk.openadsdk.core.PLq.nO>) r0)
            goto L_0x0015
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.PLq.Is.Is.vDE.Is(android.content.Context, org.xmlpull.v1.XmlPullParser, java.util.List, int, double):com.bytedance.sdk.openadsdk.core.PLq.Is");
    }

    public static void Is(Context context, XmlPullParser xmlPullParser, Is is, int i, double d) throws IOException, XmlPullParserException {
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if ("Linear".equals(xmlPullParser.getName()) && TextUtils.isEmpty(is.bTR())) {
                    Eq.Is(xmlPullParser, is, i, d);
                } else if (!"CompanionAds".equals(xmlPullParser.getName()) || is.Eq() != null) {
                    eV.Is(xmlPullParser);
                } else {
                    is.Is(Is.Is(context, xmlPullParser));
                }
            }
        }
    }
}
