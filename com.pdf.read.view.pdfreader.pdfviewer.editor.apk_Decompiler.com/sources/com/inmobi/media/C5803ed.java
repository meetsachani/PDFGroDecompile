package com.inmobi.media;

import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.core.app.NotificationCompat;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.io.StringReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* renamed from: com.inmobi.media.ed  reason: case insensitive filesystem */
public final class C5803ed {
    public static final HashMap f = HISPj7KHQ7.cWbN6pumKk(new Pair("Error", "error"), new Pair("Impression", "Impression"), new Pair("ClickTracking", "click"), new Pair("creativeView", "creativeView"), new Pair("start", "start"), new Pair("firstQuartile", "firstQuartile"), new Pair(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT, CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT), new Pair("thirdQuartile", "thirdQuartile"), new Pair(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE), new Pair(CampaignEx.JSON_NATIVE_VIDEO_MUTE, CampaignEx.JSON_NATIVE_VIDEO_MUTE), new Pair(CampaignEx.JSON_NATIVE_VIDEO_UNMUTE, CampaignEx.JSON_NATIVE_VIDEO_UNMUTE), new Pair(CampaignEx.JSON_NATIVE_VIDEO_PAUSE, CampaignEx.JSON_NATIVE_VIDEO_PAUSE), new Pair(CampaignEx.JSON_NATIVE_VIDEO_RESUME, CampaignEx.JSON_NATIVE_VIDEO_RESUME), new Pair(C7804OooO0Oo.TEMPLATE_TYPE_FULLSCREEN, C7804OooO0Oo.TEMPLATE_TYPE_FULLSCREEN), new Pair("exitFullscreen", "exitFullscreen"), new Pair("closeEndCard", "closeEndCard"));
    public final AdConfig.VastVideoConfig a;

    /* renamed from: b  reason: collision with root package name */
    public final C5810f5 f4489b;
    public final C5878jd c;
    public boolean d;
    public int e;

    public C5803ed(AdConfig.VastVideoConfig vastVideoConfig, C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(vastVideoConfig, "mVastVideoConfig");
        this.a = vastVideoConfig;
        this.f4489b = f5Var;
        this.c = new C5878jd(EmptyList.INSTANCE, vastVideoConfig);
    }

    public static boolean b(int i) {
        return i == 3;
    }

    public final C5878jd a(String str) {
        C5810f5 f5Var = this.f4489b;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("ed", C5886k6.a("ed", "TAG", "vastXML = ", str));
        }
        try {
            if (TextUtils.isEmpty(str)) {
                c(303);
                return this.c;
            }
            XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
            newPullParser.setInput(new StringReader(str));
            String[] strArr = {"Wrapper", "InLine"};
            a(newPullParser, "VAST");
            if ("VAST".equals(newPullParser.getName())) {
                a(newPullParser, "Ad");
                if ("Ad".equals(newPullParser.getName())) {
                    a(newPullParser, strArr);
                    if ("InLine".equals(newPullParser.getName())) {
                        c(newPullParser);
                    } else if ("Wrapper".equals(newPullParser.getName())) {
                        f(newPullParser);
                    } else {
                        C5810f5 f5Var2 = this.f4489b;
                        if (f5Var2 != null) {
                            ((C5825g5) f5Var2).b("ed", "VAST Schema validation error: InLine node or Wrapper node at appropriate hierarchy not found");
                        }
                        c(101);
                    }
                } else {
                    C5810f5 f5Var3 = this.f4489b;
                    if (f5Var3 != null) {
                        ((C5825g5) f5Var3).b("ed", "VAST Schema validation error: Ad node at appropriate hierarchy not found");
                    }
                    c(303);
                }
            } else {
                C5810f5 f5Var4 = this.f4489b;
                if (f5Var4 != null) {
                    ((C5825g5) f5Var4).b("ed", "VAST Schema validation error: VAST node at appropriate hierarchy not found");
                }
                c(101);
            }
            return this.c;
        } catch (XmlPullParserException e2) {
            c(100);
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e2));
        } catch (Exception e3) {
            c((int) DescriptorProtos$Edition.EDITION_LEGACY_VALUE);
            C6058w5 w5Var2 = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e3, NotificationCompat.CATEGORY_EVENT));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:113:0x01ef  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x01f9 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:234:0x03fb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(org.xmlpull.v1.XmlPullParser r29) {
        /*
            r28 = this;
            r0 = r28
            r1 = r29
            java.lang.String r2 = "getAttributeValue(...)"
            int r3 = r28.d(r29)
            r5 = 0
            r6 = 0
        L_0x000c:
            java.lang.String r7 = r29.getName()
            r8 = 101(0x65, float:1.42E-43)
            java.lang.String r9 = "ed"
            if (r7 == 0) goto L_0x003c
            java.lang.String r7 = r29.getName()
            java.lang.String r10 = "InLine"
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r10)
            if (r7 == 0) goto L_0x003c
            boolean r7 = b((int) r3)
            if (r7 != 0) goto L_0x0029
            goto L_0x003c
        L_0x0029:
            if (r5 == 0) goto L_0x002d
            if (r6 != 0) goto L_0x003b
        L_0x002d:
            com.inmobi.media.f5 r1 = r0.f4489b
            if (r1 == 0) goto L_0x0038
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            java.lang.String r2 = "VAST Schema validation error: Creatives at appropriate hierarchy  not found"
            r1.b(r9, r2)
        L_0x0038:
            r0.c((int) r8)
        L_0x003b:
            return
        L_0x003c:
            java.lang.String r7 = r29.getName()
            if (r7 == 0) goto L_0x0058
            boolean r3 = b((int) r3)
            if (r3 != 0) goto L_0x0058
            java.lang.String r3 = r29.getName()
            if (r3 == 0) goto L_0x0058
            int r7 = r3.hashCode()
            java.lang.String r10 = "getText(...)"
            r11 = 4
            switch(r7) {
                case -2077435339: goto L_0x0914;
                case -1692490108: goto L_0x00b4;
                case 67232232: goto L_0x009b;
                case 184043572: goto L_0x008e;
                case 2114088489: goto L_0x005e;
                default: goto L_0x0058;
            }
        L_0x0058:
            r20 = r2
            r22 = r6
            goto L_0x0924
        L_0x005e:
            java.lang.String r7 = "Impression"
            boolean r3 = r3.equals(r7)
            if (r3 != 0) goto L_0x0067
            goto L_0x0058
        L_0x0067:
            int r3 = r28.d(r29)
            if (r3 != r11) goto L_0x007c
            java.lang.String r3 = r29.getText()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r10)
            r0.a((java.lang.String) r7, (java.lang.String) r3)
            r20 = r2
            r6 = 1
            goto L_0x0926
        L_0x007c:
            com.inmobi.media.f5 r7 = r0.f4489b
            if (r7 == 0) goto L_0x0058
            java.lang.String r8 = "TAG"
            java.lang.String r10 = "VAST Schema Error: VastAdTagUri at appropriate hierarchy not found or invalid - "
            java.lang.String r3 = com.inmobi.media.C6075x8.a(r9, r8, r10, r3)
            com.inmobi.media.g5 r7 = (com.inmobi.media.C5825g5) r7
            r7.b(r9, r3)
            goto L_0x0058
        L_0x008e:
            java.lang.String r7 = "Extensions"
            boolean r3 = r3.equals(r7)
            if (r3 != 0) goto L_0x0097
            goto L_0x0058
        L_0x0097:
            r28.b((org.xmlpull.v1.XmlPullParser) r29)
            goto L_0x0058
        L_0x009b:
            java.lang.String r7 = "Error"
            boolean r3 = r3.equals(r7)
            if (r3 != 0) goto L_0x00a4
            goto L_0x0058
        L_0x00a4:
            r28.d(r29)
            java.lang.String r3 = r29.getText()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r10)
            java.lang.String r7 = "error"
            r0.a((java.lang.String) r7, (java.lang.String) r3)
            goto L_0x0058
        L_0x00b4:
            java.lang.String r7 = "Creatives"
            boolean r3 = r3.equals(r7)
            if (r3 != 0) goto L_0x00bd
            goto L_0x0058
        L_0x00bd:
            int r3 = r28.d(r29)
            r5 = 0
            r13 = 0
            r14 = 0
        L_0x00c4:
            java.lang.String r15 = r29.getName()
            if (r15 == 0) goto L_0x0109
            java.lang.String r15 = r29.getName()
            boolean r15 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r15, r7)
            if (r15 == 0) goto L_0x0109
            boolean r15 = b((int) r3)
            if (r15 != 0) goto L_0x00db
            goto L_0x0109
        L_0x00db:
            if (r5 != 0) goto L_0x00eb
            com.inmobi.media.f5 r3 = r0.f4489b
            if (r3 == 0) goto L_0x00e8
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3
            java.lang.String r7 = "VAST Schema validation error: Creative at appropriate hierarchy not found"
            r3.b(r9, r7)
        L_0x00e8:
            r0.c((int) r8)
        L_0x00eb:
            if (r13 != 0) goto L_0x00fd
            com.inmobi.media.f5 r3 = r0.f4489b
            if (r3 == 0) goto L_0x00f8
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3
            java.lang.String r7 = "VAST Schema validation error: Linear Node at appropriate hierarchy not found"
            r3.b(r9, r7)
        L_0x00f8:
            r3 = 201(0xc9, float:2.82E-43)
            r0.c((int) r3)
        L_0x00fd:
            if (r5 == 0) goto L_0x0108
            if (r13 == 0) goto L_0x0108
            if (r14 == 0) goto L_0x0108
            r20 = r2
            r5 = 1
            goto L_0x0926
        L_0x0108:
            return
        L_0x0109:
            java.lang.String r15 = r29.getName()
            if (r15 == 0) goto L_0x08f0
            boolean r3 = b((int) r3)
            if (r3 != 0) goto L_0x08f0
            java.lang.String r3 = r29.getName()
            if (r3 == 0) goto L_0x08f0
            int r15 = r3.hashCode()
            r8 = -2018804923(0xffffffff87ab7b45, float:-2.5801672E-34)
            java.lang.String r4 = "TrackingEvents"
            if (r15 == r8) goto L_0x05f9
            r8 = 1150879268(0x44990624, float:1224.1919)
            if (r15 == r8) goto L_0x0158
            r4 = 1885066191(0x705bd3cf, float:2.7213311E29)
            if (r15 == r4) goto L_0x0142
        L_0x0130:
            r20 = r2
            r19 = r5
            r22 = r6
            r23 = r7
            r4 = r11
            r26 = r13
            r27 = r14
            r2 = 101(0x65, float:1.42E-43)
        L_0x013f:
            r8 = 1
            goto L_0x0900
        L_0x0142:
            java.lang.String r4 = "Creative"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x014b
            goto L_0x0130
        L_0x014b:
            r20 = r2
            r22 = r6
            r23 = r7
            r4 = r11
            r2 = 101(0x65, float:1.42E-43)
            r5 = 1
            r8 = 1
            goto L_0x0906
        L_0x0158:
            java.lang.String r8 = "CompanionAds"
            boolean r3 = r3.equals(r8)
            if (r3 != 0) goto L_0x0161
            goto L_0x0130
        L_0x0161:
            int r3 = r28.d(r29)
            r15 = 0
        L_0x0166:
            java.lang.String r17 = r29.getName()
            if (r17 == 0) goto L_0x01aa
            java.lang.String r11 = r29.getName()
            boolean r11 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r11, r8)
            if (r11 == 0) goto L_0x01aa
            boolean r11 = b((int) r3)
            if (r11 != 0) goto L_0x017d
            goto L_0x01aa
        L_0x017d:
            com.inmobi.media.jd r3 = r0.c
            java.util.ArrayList r3 = r3.i
            int r3 = r3.size()
            if (r3 != 0) goto L_0x01a0
            boolean r4 = r0.d
            if (r4 == 0) goto L_0x01a0
            r3 = 604(0x25c, float:8.46E-43)
            r0.a((int) r3)
        L_0x0190:
            r20 = r2
            r19 = r5
            r22 = r6
            r23 = r7
            r26 = r13
            r27 = r14
        L_0x019c:
            r2 = 101(0x65, float:1.42E-43)
            r4 = 4
            goto L_0x013f
        L_0x01a0:
            if (r15 <= 0) goto L_0x0190
            if (r3 != 0) goto L_0x0190
            r3 = 600(0x258, float:8.41E-43)
            r0.a((int) r3)
            goto L_0x0190
        L_0x01aa:
            java.lang.String r11 = r29.getName()
            if (r11 == 0) goto L_0x05e8
            java.lang.String r11 = r29.getName()
            java.lang.String r12 = "Companion"
            boolean r11 = r12.equals(r11)
            if (r11 == 0) goto L_0x05e8
            boolean r11 = b((int) r3)
            if (r11 != 0) goto L_0x05e8
            int r15 = r15 + 1
            java.lang.String r11 = "width"
            r18 = r3
            r3 = 0
            java.lang.String r11 = r1.getAttributeValue(r3, r11)     // Catch:{ Exception -> 0x01e4 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r11, r2)     // Catch:{ Exception -> 0x01e4 }
            int r11 = java.lang.Integer.parseInt(r11)     // Catch:{ Exception -> 0x01e4 }
            r19 = r5
            java.lang.String r5 = "height"
            java.lang.String r5 = r1.getAttributeValue(r3, r5)     // Catch:{ Exception -> 0x01eb }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r2)     // Catch:{ Exception -> 0x01eb }
            int r3 = java.lang.Integer.parseInt(r5)     // Catch:{ Exception -> 0x01eb }
            goto L_0x01f7
        L_0x01e4:
            r19 = r5
            goto L_0x01ea
        L_0x01e7:
            r18 = r3
            goto L_0x01e4
        L_0x01ea:
            r11 = 0
        L_0x01eb:
            com.inmobi.media.f5 r3 = r0.f4489b
            if (r3 == 0) goto L_0x01f6
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3
            java.lang.String r5 = "Invalid width or height encountered for a companion and ignoring that."
            r3.b(r9, r5)
        L_0x01f6:
            r3 = 0
        L_0x01f7:
            if (r11 <= 0) goto L_0x01fb
            if (r3 > 0) goto L_0x020b
        L_0x01fb:
            r20 = r2
            r22 = r6
            r23 = r7
            r24 = r8
            r26 = r13
            r27 = r14
            r11 = 0
            r12 = 0
            goto L_0x05d4
        L_0x020b:
            java.lang.String r5 = "ID"
            r20 = r2
            r2 = 0
            java.lang.String r5 = r1.getAttributeValue(r2, r5)
            com.inmobi.media.ad r2 = new com.inmobi.media.ad
            r2.<init>(r11, r3, r5)
            int r3 = r28.d(r29)
            r5 = 0
        L_0x021e:
            java.lang.String r11 = r29.getName()
            if (r11 == 0) goto L_0x023d
            java.lang.String r11 = r29.getName()
            boolean r11 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r11, r12)
            if (r11 == 0) goto L_0x023d
            boolean r11 = b((int) r3)
            if (r11 != 0) goto L_0x0235
            goto L_0x023d
        L_0x0235:
            r22 = r6
            r23 = r7
            r24 = r8
            goto L_0x0311
        L_0x023d:
            java.lang.String r11 = r29.getName()
            if (r11 == 0) goto L_0x05ba
            boolean r3 = b((int) r3)
            if (r3 != 0) goto L_0x05ba
            java.lang.String r3 = r29.getName()
            if (r3 == 0) goto L_0x05ba
            int r11 = r3.hashCode()
            r21 = r5
            java.lang.String r5 = "; Discarding this tracker"
            r22 = r6
            java.lang.String r6 = "Malformed URL: "
            switch(r11) {
                case -375340334: goto L_0x0588;
                case -348198615: goto L_0x0521;
                case 611554000: goto L_0x042c;
                case 676623548: goto L_0x0354;
                case 1877773523: goto L_0x0292;
                case 1928285401: goto L_0x026c;
                default: goto L_0x025e;
            }
        L_0x025e:
            r23 = r7
            r24 = r8
            r25 = r12
        L_0x0264:
            r26 = r13
            r27 = r14
            r11 = 0
        L_0x0269:
            r12 = 0
            goto L_0x05c0
        L_0x026c:
            java.lang.String r5 = "HTMLResource"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L_0x0275
            goto L_0x025e
        L_0x0275:
            int r3 = r28.d(r29)
            r5 = 4
            if (r3 != r5) goto L_0x025e
            java.lang.String r3 = r29.getText()
            boolean r5 = android.text.TextUtils.isEmpty(r3)
            if (r5 != 0) goto L_0x025e
            com.inmobi.media.Zc r5 = new com.inmobi.media.Zc
            r6 = 2
            r5.<init>(r6, r3)
            java.util.ArrayList r3 = r2.e
            r3.add(r5)
            goto L_0x025e
        L_0x0292:
            java.lang.String r11 = "CompanionClickTracking"
            boolean r3 = r3.equals(r11)
            if (r3 != 0) goto L_0x029b
            goto L_0x025e
        L_0x029b:
            int r3 = r28.d(r29)
            r11 = 4
            if (r3 != r11) goto L_0x025e
            java.lang.String r3 = r29.getText()
            if (r3 == 0) goto L_0x02ae
            int r11 = r3.length()
            if (r11 != 0) goto L_0x02b5
        L_0x02ae:
            r23 = r7
            r24 = r8
            r25 = r12
            goto L_0x02fd
        L_0x02b5:
            int r11 = r3.length()
            r16 = 1
            int r11 = r11 + -1
            r23 = r7
            r7 = 0
            r21 = 0
        L_0x02c2:
            r24 = r8
            if (r7 > r11) goto L_0x02f5
            if (r21 != 0) goto L_0x02ca
            r8 = r7
            goto L_0x02cb
        L_0x02ca:
            r8 = r11
        L_0x02cb:
            char r8 = r3.charAt(r8)
            r25 = r12
            r12 = 32
            int r8 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r8, r12)
            if (r8 > 0) goto L_0x02db
            r8 = 1
            goto L_0x02dc
        L_0x02db:
            r8 = 0
        L_0x02dc:
            if (r21 != 0) goto L_0x02ee
            if (r8 != 0) goto L_0x02e7
            r8 = r24
            r12 = r25
            r21 = 1
            goto L_0x02c2
        L_0x02e7:
            int r7 = r7 + 1
        L_0x02e9:
            r8 = r24
            r12 = r25
            goto L_0x02c2
        L_0x02ee:
            if (r8 != 0) goto L_0x02f2
        L_0x02f0:
            r8 = 1
            goto L_0x02f8
        L_0x02f2:
            int r11 = r11 + -1
            goto L_0x02e9
        L_0x02f5:
            r25 = r12
            goto L_0x02f0
        L_0x02f8:
            java.lang.String r3 = com.inmobi.media.C5857i7.a(r11, r8, r3, r7)
            goto L_0x02fe
        L_0x02fd:
            r3 = 0
        L_0x02fe:
            boolean r7 = android.webkit.URLUtil.isValidUrl(r3)
            if (r7 != 0) goto L_0x033a
            com.inmobi.media.f5 r7 = r0.f4489b
            if (r7 == 0) goto L_0x0311
            java.lang.String r3 = oOOO0O0O.o000ooo0.OooOOO0.OooO00o(r6, r3, r5)
            com.inmobi.media.g5 r7 = (com.inmobi.media.C5825g5) r7
            r7.b(r9, r3)
        L_0x0311:
            java.util.ArrayList r3 = r2.e
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x0328
            r3 = r18
            r5 = r19
            r2 = r20
            r6 = r22
            r7 = r23
            r8 = r24
        L_0x0325:
            r11 = 4
            goto L_0x0166
        L_0x0328:
            com.inmobi.media.jd r3 = r0.c
            r3.getClass()
            java.util.ArrayList r3 = r3.i
            r3.add(r2)
        L_0x0332:
            r26 = r13
            r27 = r14
            r11 = 0
            r12 = 0
            goto L_0x05f4
        L_0x033a:
            com.inmobi.media.u8 r5 = new com.inmobi.media.u8
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r3)
            java.lang.String r6 = "click"
            r7 = 0
            r8 = 0
            r5.<init>(r3, r7, r6, r8)
            java.util.ArrayList r6 = r2.f
            r6.add(r5)
            r5 = r3
            r11 = r8
            r26 = r13
            r27 = r14
        L_0x0351:
            r12 = 0
            goto L_0x05c2
        L_0x0354:
            r23 = r7
            r24 = r8
            r25 = r12
            r8 = 0
            java.lang.String r5 = "StaticResource"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L_0x036a
            r11 = r8
            r26 = r13
            r27 = r14
            goto L_0x0269
        L_0x036a:
            java.lang.String r3 = "creativeType"
            java.lang.String r3 = r1.getAttributeValue(r8, r3)
            int r5 = r28.d(r29)
            r6 = 4
            if (r5 != r6) goto L_0x03ba
            java.lang.String r5 = r29.getText()
            if (r5 == 0) goto L_0x0383
            int r6 = r5.length()
            if (r6 != 0) goto L_0x0385
        L_0x0383:
            r8 = 1
            goto L_0x03b8
        L_0x0385:
            int r6 = r5.length()
            r7 = 1
            int r6 = r6 - r7
            r7 = 0
            r8 = 0
        L_0x038d:
            if (r7 > r6) goto L_0x03ae
            if (r8 != 0) goto L_0x0393
            r11 = r7
            goto L_0x0394
        L_0x0393:
            r11 = r6
        L_0x0394:
            char r11 = r5.charAt(r11)
            r12 = 32
            int r11 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r11, r12)
            if (r11 > 0) goto L_0x03a2
            r11 = 1
            goto L_0x03a3
        L_0x03a2:
            r11 = 0
        L_0x03a3:
            if (r8 != 0) goto L_0x03ac
            if (r11 != 0) goto L_0x03a9
            r8 = 1
            goto L_0x038d
        L_0x03a9:
            int r7 = r7 + 1
            goto L_0x038d
        L_0x03ac:
            if (r11 != 0) goto L_0x03b0
        L_0x03ae:
            r8 = 1
            goto L_0x03b3
        L_0x03b0:
            int r6 = r6 + -1
            goto L_0x038d
        L_0x03b3:
            java.lang.String r5 = com.inmobi.media.C5857i7.a(r6, r8, r5, r7)
            goto L_0x03bd
        L_0x03b8:
            r5 = 0
            goto L_0x03bd
        L_0x03ba:
            r8 = 1
            r5 = r21
        L_0x03bd:
            if (r3 == 0) goto L_0x0425
            int r6 = r3.length()
            int r6 = r6 - r8
            r7 = 0
            r8 = 0
        L_0x03c6:
            if (r7 > r6) goto L_0x03eb
            if (r8 != 0) goto L_0x03cc
            r11 = r7
            goto L_0x03cd
        L_0x03cc:
            r11 = r6
        L_0x03cd:
            char r11 = r3.charAt(r11)
            r12 = 32
            int r11 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r11, r12)
            if (r11 > 0) goto L_0x03db
            r11 = 1
            goto L_0x03dc
        L_0x03db:
            r11 = 0
        L_0x03dc:
            if (r8 != 0) goto L_0x03e5
            if (r11 != 0) goto L_0x03e2
            r8 = 1
            goto L_0x03c6
        L_0x03e2:
            int r7 = r7 + 1
            goto L_0x03c6
        L_0x03e5:
            if (r11 != 0) goto L_0x03e8
            goto L_0x03eb
        L_0x03e8:
            int r6 = r6 + -1
            goto L_0x03c6
        L_0x03eb:
            int r6 = r6 + 1
            java.lang.CharSequence r6 = r3.subSequence(r7, r6)
            java.lang.String r6 = r6.toString()
            int r6 = r6.length()
            if (r6 <= 0) goto L_0x0425
            java.util.List r6 = com.inmobi.media.C5743ad.h
            int r6 = r6.size()
            r7 = 0
        L_0x0402:
            if (r7 >= r6) goto L_0x0422
            java.util.List r8 = com.inmobi.media.C5743ad.h
            java.lang.Object r8 = r8.get(r7)
            java.lang.String r8 = (java.lang.String) r8
            boolean r8 = r3.equalsIgnoreCase(r8)
            if (r8 == 0) goto L_0x041e
            com.inmobi.media.Zc r3 = new com.inmobi.media.Zc
            r8 = 1
            r3.<init>(r8, r5)
            java.util.ArrayList r6 = r2.e
            r6.add(r3)
            goto L_0x0425
        L_0x041e:
            r8 = 1
            int r7 = r7 + 1
            goto L_0x0402
        L_0x0422:
            r8 = 1
            r0.d = r8
        L_0x0425:
            r26 = r13
            r27 = r14
            r11 = 0
            goto L_0x0351
        L_0x042c:
            r23 = r7
            r24 = r8
            r25 = r12
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x043a
            goto L_0x0264
        L_0x043a:
            int r3 = r28.d(r29)
        L_0x043e:
            java.lang.String r7 = r29.getName()
            if (r7 == 0) goto L_0x0454
            java.lang.String r7 = r29.getName()
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r4)
            if (r7 == 0) goto L_0x0454
            boolean r7 = b((int) r3)
            if (r7 != 0) goto L_0x0264
        L_0x0454:
            java.lang.String r7 = r29.getName()
            java.lang.String r8 = "Tracking"
            boolean r7 = r8.equals(r7)
            if (r7 == 0) goto L_0x0508
            boolean r3 = b((int) r3)
            if (r3 != 0) goto L_0x0508
            int r3 = r29.getAttributeCount()
            r7 = 0
        L_0x046b:
            if (r7 >= r3) goto L_0x0508
            java.lang.String r8 = r1.getAttributeName(r7)
            java.lang.String r11 = "event"
            boolean r8 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r8, r11)
            if (r8 == 0) goto L_0x050d
            java.lang.String r3 = r1.getAttributeValue(r7)
            int r7 = r28.d(r29)
            r8 = 4
            if (r7 != r8) goto L_0x0508
            java.lang.String r7 = r29.getText()
            if (r7 == 0) goto L_0x04cd
            int r8 = r7.length()
            r11 = 1
            int r8 = r8 - r11
            r11 = r8
            r8 = 0
            r12 = 0
        L_0x0493:
            r26 = r13
            if (r8 > r11) goto L_0x04c5
            if (r12 != 0) goto L_0x049b
            r13 = r8
            goto L_0x049c
        L_0x049b:
            r13 = r11
        L_0x049c:
            char r13 = r7.charAt(r13)
            r27 = r14
            r14 = 32
            int r13 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r13, r14)
            if (r13 > 0) goto L_0x04ac
            r13 = 1
            goto L_0x04ad
        L_0x04ac:
            r13 = 0
        L_0x04ad:
            if (r12 != 0) goto L_0x04be
            if (r13 != 0) goto L_0x04b7
            r13 = r26
            r14 = r27
            r12 = 1
            goto L_0x0493
        L_0x04b7:
            int r8 = r8 + 1
        L_0x04b9:
            r13 = r26
            r14 = r27
            goto L_0x0493
        L_0x04be:
            if (r13 != 0) goto L_0x04c2
        L_0x04c0:
            r12 = 1
            goto L_0x04c8
        L_0x04c2:
            int r11 = r11 + -1
            goto L_0x04b9
        L_0x04c5:
            r27 = r14
            goto L_0x04c0
        L_0x04c8:
            java.lang.String r8 = com.inmobi.media.C5857i7.a(r11, r12, r7, r8)
            goto L_0x04d2
        L_0x04cd:
            r26 = r13
            r27 = r14
            r8 = 0
        L_0x04d2:
            boolean r8 = android.webkit.URLUtil.isValidUrl(r8)
            if (r8 != 0) goto L_0x04e8
            com.inmobi.media.f5 r3 = r0.f4489b
            if (r3 == 0) goto L_0x04e5
            java.lang.String r7 = oOOO0O0O.o000ooo0.OooOOO0.OooO00o(r6, r7, r5)
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3
            r3.b(r9, r7)
        L_0x04e5:
            r11 = 0
            r12 = 0
            goto L_0x0517
        L_0x04e8:
            java.util.HashMap r7 = f
            java.lang.Object r3 = r7.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L_0x04f4
            java.lang.String r3 = "unknown"
        L_0x04f4:
            com.inmobi.media.u8 r7 = new com.inmobi.media.u8
            java.lang.String r8 = r29.getText()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r10)
            r11 = 0
            r12 = 0
            r7.<init>(r8, r12, r3, r11)
            java.util.ArrayList r3 = r2.f
            r3.add(r7)
            goto L_0x0517
        L_0x0508:
            r26 = r13
            r27 = r14
            goto L_0x04e5
        L_0x050d:
            r26 = r13
            r27 = r14
            r11 = 0
            r12 = 0
            int r7 = r7 + 1
            goto L_0x046b
        L_0x0517:
            int r3 = r28.d(r29)
            r13 = r26
            r14 = r27
            goto L_0x043e
        L_0x0521:
            r23 = r7
            r24 = r8
            r25 = r12
            r26 = r13
            r27 = r14
            r11 = 0
            r12 = 0
            java.lang.String r5 = "CompanionClickThrough"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L_0x0537
            goto L_0x05c0
        L_0x0537:
            int r3 = r28.d(r29)
            r5 = 4
            if (r3 != r5) goto L_0x05c0
            java.lang.String r3 = r29.getText()
            if (r3 == 0) goto L_0x057e
            int r5 = r3.length()
            if (r5 != 0) goto L_0x054b
            goto L_0x057e
        L_0x054b:
            int r5 = r3.length()
            r6 = 1
            int r5 = r5 - r6
            r6 = r12
            r7 = r6
        L_0x0553:
            if (r7 > r5) goto L_0x0574
            if (r6 != 0) goto L_0x0559
            r8 = r7
            goto L_0x055a
        L_0x0559:
            r8 = r5
        L_0x055a:
            char r8 = r3.charAt(r8)
            r13 = 32
            int r8 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r8, r13)
            if (r8 > 0) goto L_0x0568
            r8 = 1
            goto L_0x0569
        L_0x0568:
            r8 = r12
        L_0x0569:
            if (r6 != 0) goto L_0x0572
            if (r8 != 0) goto L_0x056f
            r6 = 1
            goto L_0x0553
        L_0x056f:
            int r7 = r7 + 1
            goto L_0x0553
        L_0x0572:
            if (r8 != 0) goto L_0x0576
        L_0x0574:
            r6 = 1
            goto L_0x0579
        L_0x0576:
            int r5 = r5 + -1
            goto L_0x0553
        L_0x0579:
            java.lang.String r3 = com.inmobi.media.C5857i7.a(r5, r6, r3, r7)
            goto L_0x057f
        L_0x057e:
            r3 = r11
        L_0x057f:
            boolean r5 = android.webkit.URLUtil.isValidUrl(r3)
            if (r5 == 0) goto L_0x05c0
            r2.c = r3
            goto L_0x05c0
        L_0x0588:
            r23 = r7
            r24 = r8
            r25 = r12
            r26 = r13
            r27 = r14
            r11 = 0
            r12 = 0
            java.lang.String r5 = "IFrameResource"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L_0x059d
            goto L_0x05c0
        L_0x059d:
            int r3 = r28.d(r29)
            r5 = 4
            if (r3 != r5) goto L_0x05c0
            java.lang.String r3 = r29.getText()
            boolean r5 = android.text.TextUtils.isEmpty(r3)
            if (r5 != 0) goto L_0x05c0
            com.inmobi.media.Zc r5 = new com.inmobi.media.Zc
            r6 = 3
            r5.<init>(r6, r3)
            java.util.ArrayList r3 = r2.e
            r3.add(r5)
            goto L_0x05c0
        L_0x05ba:
            r21 = r5
            r22 = r6
            goto L_0x025e
        L_0x05c0:
            r5 = r21
        L_0x05c2:
            int r3 = r28.d(r29)
            r6 = r22
            r7 = r23
            r8 = r24
            r12 = r25
            r13 = r26
            r14 = r27
            goto L_0x021e
        L_0x05d4:
            int r3 = r28.d(r29)
        L_0x05d8:
            r5 = r19
            r2 = r20
            r6 = r22
            r7 = r23
            r8 = r24
            r13 = r26
            r14 = r27
            goto L_0x0325
        L_0x05e8:
            r20 = r2
            r19 = r5
            r22 = r6
            r23 = r7
            r24 = r8
            goto L_0x0332
        L_0x05f4:
            int r3 = r28.d(r29)
            goto L_0x05d8
        L_0x05f9:
            r20 = r2
            r19 = r5
            r22 = r6
            r23 = r7
            r26 = r13
            r27 = r14
            r11 = 0
            r12 = 0
            java.lang.String r2 = "Linear"
            boolean r3 = r3.equals(r2)
            if (r3 != 0) goto L_0x0611
            goto L_0x019c
        L_0x0611:
            int r3 = r28.d(r29)
            r5 = r12
            r6 = r5
            r7 = r6
        L_0x0618:
            java.lang.String r8 = r29.getName()
            if (r8 == 0) goto L_0x0655
            java.lang.String r8 = r29.getName()
            boolean r8 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r8, r2)
            if (r8 == 0) goto L_0x0655
            boolean r8 = b((int) r3)
            if (r8 != 0) goto L_0x062f
            goto L_0x0655
        L_0x062f:
            if (r5 == 0) goto L_0x0633
            if (r6 != 0) goto L_0x0643
        L_0x0633:
            com.inmobi.media.f5 r2 = r0.f4489b
            if (r2 == 0) goto L_0x063e
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2
            java.lang.String r3 = "VAST Schema Validation Error.Duration tag not found"
            r2.b(r9, r3)
        L_0x063e:
            r2 = 101(0x65, float:1.42E-43)
            r0.c((int) r2)
        L_0x0643:
            if (r5 == 0) goto L_0x064f
            if (r6 == 0) goto L_0x064f
            if (r7 == 0) goto L_0x064f
            r2 = 101(0x65, float:1.42E-43)
            r4 = 4
            r14 = 1
            goto L_0x08c6
        L_0x064f:
            r14 = r12
            r2 = 101(0x65, float:1.42E-43)
            r4 = 4
            goto L_0x08c6
        L_0x0655:
            java.lang.String r8 = r29.getName()
            if (r8 == 0) goto L_0x067f
            boolean r3 = b((int) r3)
            if (r3 != 0) goto L_0x067f
            java.lang.String r3 = r29.getName()
            if (r3 == 0) goto L_0x067f
            int r8 = r3.hashCode()
            r13 = -2049897434(0xffffffff85d10c26, float:-1.9658728E-35)
            if (r8 == r13) goto L_0x08ce
            r13 = -1927368268(0xffffffff8d1eb1b4, float:-4.890141E-31)
            if (r8 == r13) goto L_0x0872
            r13 = -385055469(0xffffffffe90c8513, float:-1.0617377E25)
            if (r8 == r13) goto L_0x0692
            r13 = 611554000(0x247392d0, float:5.281658E-17)
            if (r8 == r13) goto L_0x0687
        L_0x067f:
            r18 = r2
            r24 = r4
            r2 = 101(0x65, float:1.42E-43)
            r4 = 4
            goto L_0x06da
        L_0x0687:
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x068e
            goto L_0x067f
        L_0x068e:
            r28.e(r29)
            goto L_0x067f
        L_0x0692:
            java.lang.String r8 = "MediaFiles"
            boolean r3 = r3.equals(r8)
            if (r3 != 0) goto L_0x069b
            goto L_0x067f
        L_0x069b:
            int r3 = r28.d(r29)
            r6 = r12
        L_0x06a0:
            java.lang.String r7 = r29.getName()
            if (r7 == 0) goto L_0x06df
            java.lang.String r7 = r29.getName()
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r8)
            if (r7 == 0) goto L_0x06df
            boolean r7 = b((int) r3)
            if (r7 != 0) goto L_0x06b7
            goto L_0x06df
        L_0x06b7:
            if (r6 != 0) goto L_0x06c0
            r3 = 401(0x191, float:5.62E-43)
            r0.c((int) r3)
        L_0x06be:
            r3 = r12
            goto L_0x06d1
        L_0x06c0:
            com.inmobi.media.jd r3 = r0.c
            java.util.ArrayList r3 = r3.e
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x06d0
            r3 = 403(0x193, float:5.65E-43)
            r0.c((int) r3)
            goto L_0x06be
        L_0x06d0:
            r3 = 1
        L_0x06d1:
            r18 = r2
            r7 = r3
            r24 = r4
            r2 = 101(0x65, float:1.42E-43)
            r4 = 4
            r6 = 1
        L_0x06da:
            r8 = 1
            r12 = 32
            goto L_0x08e4
        L_0x06df:
            java.lang.String r7 = r29.getName()
            if (r7 == 0) goto L_0x0863
            java.lang.String r7 = r29.getName()
            java.lang.String r13 = "MediaFile"
            boolean r7 = r13.equals(r7)
            if (r7 == 0) goto L_0x0863
            boolean r3 = b((int) r3)
            if (r3 != 0) goto L_0x0863
            com.inmobi.commons.core.configs.AdConfig$VastVideoConfig r3 = r0.a
            com.inmobi.commons.core.configs.AdConfig$BitRateConfig r3 = r3.getBitRate()
            int r6 = r29.getAttributeCount()
            r7 = r11
            r13 = r7
            r14 = r12
            r15 = r14
        L_0x0705:
            if (r14 >= r6) goto L_0x0772
            java.lang.String r11 = r1.getAttributeName(r14)
            if (r11 == 0) goto L_0x0769
            int r12 = r11.hashCode()
            r18 = r2
            r2 = -102270099(0xfffffffff9e77b6d, float:-1.5024049E35)
            if (r12 == r2) goto L_0x0741
            r2 = 3575610(0x368f3a, float:5.010497E-39)
            if (r12 == r2) goto L_0x0732
            r2 = 823466996(0x31151bf4, float:2.1698243E-9)
            if (r12 == r2) goto L_0x0723
            goto L_0x076b
        L_0x0723:
            java.lang.String r2 = "delivery"
            boolean r2 = r11.equals(r2)
            if (r2 != 0) goto L_0x072c
            goto L_0x076b
        L_0x072c:
            java.lang.String r2 = r1.getAttributeValue(r14)
            r7 = r2
            goto L_0x076b
        L_0x0732:
            java.lang.String r2 = "type"
            boolean r2 = r11.equals(r2)
            if (r2 != 0) goto L_0x073b
            goto L_0x076b
        L_0x073b:
            java.lang.String r2 = r1.getAttributeValue(r14)
            r13 = r2
            goto L_0x076b
        L_0x0741:
            java.lang.String r2 = "bitrate"
            boolean r2 = r11.equals(r2)
            if (r2 != 0) goto L_0x074a
            goto L_0x076b
        L_0x074a:
            java.lang.String r2 = r1.getAttributeValue(r14)     // Catch:{ Exception -> 0x075d }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ Exception -> 0x075d }
            java.lang.String r11 = "valueOf(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r11)     // Catch:{ Exception -> 0x075d }
            int r2 = r2.intValue()     // Catch:{ Exception -> 0x075d }
            r15 = r2
            goto L_0x076b
        L_0x075d:
            com.inmobi.media.f5 r2 = r0.f4489b
            if (r2 == 0) goto L_0x076b
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2
            java.lang.String r11 = "Invalid value found for BitRate."
            r2.b(r9, r11)
            goto L_0x076b
        L_0x0769:
            r18 = r2
        L_0x076b:
            int r14 = r14 + 1
            r2 = r18
            r11 = 0
            r12 = 0
            goto L_0x0705
        L_0x0772:
            r18 = r2
            int r2 = r28.d(r29)
            r6 = 4
            if (r2 != r6) goto L_0x085d
            java.lang.String r6 = r29.getText()
            if (r6 == 0) goto L_0x0787
            int r11 = r6.length()
            if (r11 != 0) goto L_0x078c
        L_0x0787:
            r21 = r2
            r24 = r4
            goto L_0x07cf
        L_0x078c:
            int r11 = r6.length()
            r12 = 1
            int r11 = r11 - r12
            r12 = r11
            r11 = 0
            r14 = 0
        L_0x0795:
            r21 = r2
            if (r11 > r12) goto L_0x07c7
            if (r14 != 0) goto L_0x079d
            r2 = r11
            goto L_0x079e
        L_0x079d:
            r2 = r12
        L_0x079e:
            char r2 = r6.charAt(r2)
            r24 = r4
            r4 = 32
            int r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r2, r4)
            if (r2 > 0) goto L_0x07ae
            r2 = 1
            goto L_0x07af
        L_0x07ae:
            r2 = 0
        L_0x07af:
            if (r14 != 0) goto L_0x07c0
            if (r2 != 0) goto L_0x07b9
            r2 = r21
            r4 = r24
            r14 = 1
            goto L_0x0795
        L_0x07b9:
            int r11 = r11 + 1
        L_0x07bb:
            r2 = r21
            r4 = r24
            goto L_0x0795
        L_0x07c0:
            if (r2 != 0) goto L_0x07c4
        L_0x07c2:
            r2 = 1
            goto L_0x07ca
        L_0x07c4:
            int r12 = r12 + -1
            goto L_0x07bb
        L_0x07c7:
            r24 = r4
            goto L_0x07c2
        L_0x07ca:
            java.lang.String r4 = com.inmobi.media.C5857i7.a(r12, r2, r6, r11)
            goto L_0x07d0
        L_0x07cf:
            r4 = 0
        L_0x07d0:
            boolean r2 = android.webkit.URLUtil.isValidUrl(r4)
            if (r2 != 0) goto L_0x07da
        L_0x07d6:
            r12 = 32
            goto L_0x0852
        L_0x07da:
            boolean r2 = r3.isBitRateMandatory()
            if (r2 == 0) goto L_0x07e2
            if (r15 <= 0) goto L_0x07d6
        L_0x07e2:
            if (r7 == 0) goto L_0x07d6
            int r2 = r7.length()
            r3 = 1
            int r2 = r2 - r3
            r3 = 0
            r6 = 0
        L_0x07ec:
            if (r3 > r2) goto L_0x0812
            if (r6 != 0) goto L_0x07f2
            r11 = r3
            goto L_0x07f3
        L_0x07f2:
            r11 = r2
        L_0x07f3:
            char r11 = r7.charAt(r11)
            r12 = 32
            int r11 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r11, r12)
            if (r11 > 0) goto L_0x0801
            r11 = 1
            goto L_0x0802
        L_0x0801:
            r11 = 0
        L_0x0802:
            if (r6 != 0) goto L_0x080b
            if (r11 != 0) goto L_0x0808
            r6 = 1
            goto L_0x07ec
        L_0x0808:
            int r3 = r3 + 1
            goto L_0x07ec
        L_0x080b:
            if (r11 != 0) goto L_0x080f
        L_0x080d:
            r6 = 1
            goto L_0x0815
        L_0x080f:
            int r2 = r2 + -1
            goto L_0x07ec
        L_0x0812:
            r12 = 32
            goto L_0x080d
        L_0x0815:
            java.lang.String r2 = com.inmobi.media.C5857i7.a(r2, r6, r7, r3)
            java.lang.String r3 = "Progressive"
            boolean r2 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00Oo0(r2, r3, r6)
            if (r2 != 0) goto L_0x0822
            goto L_0x0852
        L_0x0822:
            com.inmobi.commons.core.configs.AdConfig$VastVideoConfig r2 = r0.a
            java.util.List r2 = r2.getAllowedContentType()
            if (r13 == 0) goto L_0x0861
            int r3 = r2.size()
            r7 = 0
        L_0x082f:
            if (r7 >= r3) goto L_0x0861
            java.lang.Object r6 = r2.get(r7)
            java.lang.String r6 = (java.lang.String) r6
            boolean r6 = r13.equalsIgnoreCase(r6)
            if (r6 == 0) goto L_0x084f
            com.inmobi.media.jd r6 = r0.c
            com.inmobi.media.bd r11 = new com.inmobi.media.bd
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r4)
            r11.<init>(r4, r15)
            r6.getClass()
            java.util.ArrayList r6 = r6.e
            r6.add(r11)
        L_0x084f:
            int r7 = r7 + 1
            goto L_0x082f
        L_0x0852:
            r2 = r18
            r3 = r21
            r4 = r24
            r6 = 1
        L_0x0859:
            r11 = 0
            r12 = 0
            goto L_0x06a0
        L_0x085d:
            r24 = r4
            r12 = 32
        L_0x0861:
            r6 = 1
            goto L_0x0869
        L_0x0863:
            r18 = r2
            r24 = r4
            r12 = 32
        L_0x0869:
            int r3 = r28.d(r29)
            r2 = r18
            r4 = r24
            goto L_0x0859
        L_0x0872:
            r18 = r2
            r24 = r4
            r12 = 32
            java.lang.String r2 = "Duration"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x0884
            r2 = 101(0x65, float:1.42E-43)
            r4 = 4
            goto L_0x08ad
        L_0x0884:
            int r2 = r28.d(r29)
            r4 = 4
            if (r2 != r4) goto L_0x08cb
            java.lang.String r2 = r29.getText()
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L_0x08af
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2)
            kotlin.text.Regex r3 = new kotlin.text.Regex
            java.lang.String r5 = "^(?:[01]\\d|2[0-3]):[0-5]\\d:[0-5]\\d(?:\\.\\d{1,3})?$"
            r3.<init>((java.lang.String) r5)
            boolean r3 = r3.matches(r2)
            if (r3 != 0) goto L_0x08a6
            goto L_0x08af
        L_0x08a6:
            com.inmobi.media.jd r3 = r0.c
            r3.g = r2
            r2 = 101(0x65, float:1.42E-43)
            r5 = 1
        L_0x08ad:
            r8 = 1
            goto L_0x08e4
        L_0x08af:
            com.inmobi.media.f5 r3 = r0.f4489b
            if (r3 == 0) goto L_0x08c0
            java.lang.String r5 = "VAST Schema Validation Error. "
            java.lang.String r6 = " Media Duration invalid."
            java.lang.String r2 = oOOO0O0O.o000ooo0.OooOOO0.OooO00o(r5, r2, r6)
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3
            r3.b(r9, r2)
        L_0x08c0:
            r2 = 101(0x65, float:1.42E-43)
            r0.c((int) r2)
            r14 = 0
        L_0x08c6:
            r5 = r19
            r8 = 1
            r13 = 1
            goto L_0x0906
        L_0x08cb:
            r2 = 101(0x65, float:1.42E-43)
            goto L_0x08ad
        L_0x08ce:
            r18 = r2
            r24 = r4
            r2 = 101(0x65, float:1.42E-43)
            r4 = 4
            r12 = 32
            java.lang.String r8 = "VideoClicks"
            boolean r3 = r3.equals(r8)
            if (r3 != 0) goto L_0x08e0
            goto L_0x08ad
        L_0x08e0:
            r8 = 1
            r0.a((org.xmlpull.v1.XmlPullParser) r1, (boolean) r8)
        L_0x08e4:
            int r3 = r28.d(r29)
            r2 = r18
            r4 = r24
            r11 = 0
            r12 = 0
            goto L_0x0618
        L_0x08f0:
            r20 = r2
            r19 = r5
            r22 = r6
            r23 = r7
            r2 = r8
            r4 = r11
            r26 = r13
            r27 = r14
            goto L_0x013f
        L_0x0900:
            r5 = r19
            r13 = r26
            r14 = r27
        L_0x0906:
            int r3 = r28.d(r29)
            r8 = r2
            r11 = r4
            r2 = r20
            r6 = r22
            r7 = r23
            goto L_0x00c4
        L_0x0914:
            r20 = r2
            r22 = r6
            java.lang.String r2 = "AdVerifications"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x0921
            goto L_0x0924
        L_0x0921:
            r28.a((org.xmlpull.v1.XmlPullParser) r29)
        L_0x0924:
            r6 = r22
        L_0x0926:
            int r3 = r28.d(r29)
            r2 = r20
            goto L_0x000c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5803ed.c(org.xmlpull.v1.XmlPullParser):void");
    }

    public final int d(XmlPullParser xmlPullParser) {
        try {
            return xmlPullParser.next();
        } catch (IOException unused) {
            C5810f5 f5Var = this.f4489b;
            if (f5Var == null) {
                return -1;
            }
            ((C5825g5) f5Var).b("ed", "Parsing failed.");
            return -1;
        } catch (XmlPullParserException unused2) {
            C5810f5 f5Var2 = this.f4489b;
            if (f5Var2 == null) {
                return -1;
            }
            ((C5825g5) f5Var2).b("ed", "VAST Schema validation error: VAST node at appropriate hierarchy not found.");
            return -1;
        }
    }

    public final void e(XmlPullParser xmlPullParser) {
        int d2 = d(xmlPullParser);
        while (true) {
            if (xmlPullParser.getName() == null || !C8255OooO0o0.OooO0o(xmlPullParser.getName(), "TrackingEvents") || !b(d2)) {
                if (xmlPullParser.getName() != null && "Tracking".equals(xmlPullParser.getName()) && !b(d2)) {
                    int attributeCount = xmlPullParser.getAttributeCount();
                    int i = 0;
                    while (true) {
                        if (i >= attributeCount) {
                            break;
                        } else if (C8255OooO0o0.OooO0o(xmlPullParser.getAttributeName(i), NotificationCompat.CATEGORY_EVENT)) {
                            String attributeValue = xmlPullParser.getAttributeValue(i);
                            if (d(xmlPullParser) == 4) {
                                HashMap hashMap = f;
                                if (hashMap.containsKey(attributeValue)) {
                                    Object obj = hashMap.get(attributeValue);
                                    C8255OooO0o0.OooOO0(obj);
                                    String text = xmlPullParser.getText();
                                    C8255OooO0o0.OooOO0o(text, "getText(...)");
                                    a((String) obj, text);
                                }
                            }
                        } else {
                            i++;
                        }
                    }
                }
                d2 = d(xmlPullParser);
            } else {
                return;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:119:0x019f, code lost:
        continue;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(org.xmlpull.v1.XmlPullParser r12) {
        /*
            r11 = this;
            int r0 = r11.e
            r1 = 1
            int r0 = r0 + r1
            r11.e = r0
            com.inmobi.commons.core.configs.AdConfig$VastVideoConfig r2 = r11.a
            int r2 = r2.getMaxWrapperLimit()
            java.lang.String r3 = "ed"
            if (r0 <= r2) goto L_0x0021
            com.inmobi.media.f5 r12 = r11.f4489b
            if (r12 == 0) goto L_0x001b
            com.inmobi.media.g5 r12 = (com.inmobi.media.C5825g5) r12
            java.lang.String r0 = "Schema Validation Error:Max VAST wrapper limit exceeded"
            r12.b(r3, r0)
        L_0x001b:
            r12 = 302(0x12e, float:4.23E-43)
            r11.c((int) r12)
            return
        L_0x0021:
            int r0 = r11.d(r12)
            r2 = 0
            r4 = r2
            r5 = r4
        L_0x0028:
            java.lang.String r6 = r12.getName()
            r7 = 101(0x65, float:1.42E-43)
            java.lang.String r8 = "VAST Wrapper Error: VastAdTagUri at appropriate hierarchy not found or invalid"
            if (r6 == 0) goto L_0x0056
            java.lang.String r6 = r12.getName()
            java.lang.String r9 = "Wrapper"
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6, r9)
            if (r6 == 0) goto L_0x0056
            boolean r6 = b((int) r0)
            if (r6 != 0) goto L_0x0045
            goto L_0x0056
        L_0x0045:
            if (r4 == 0) goto L_0x0049
            if (r5 != 0) goto L_0x0055
        L_0x0049:
            com.inmobi.media.f5 r12 = r11.f4489b
            if (r12 == 0) goto L_0x0052
            com.inmobi.media.g5 r12 = (com.inmobi.media.C5825g5) r12
            r12.b(r3, r8)
        L_0x0052:
            r11.c((int) r7)
        L_0x0055:
            return
        L_0x0056:
            java.lang.String r6 = r12.getName()
            if (r6 == 0) goto L_0x019f
            boolean r0 = b((int) r0)
            if (r0 != 0) goto L_0x019f
            java.lang.String r0 = r12.getName()
            if (r0 == 0) goto L_0x019f
            int r6 = r0.hashCode()
            java.lang.String r9 = "getText(...)"
            r10 = 4
            switch(r6) {
                case -2077435339: goto L_0x0193;
                case -2049897434: goto L_0x0186;
                case -587420703: goto L_0x00e0;
                case 67232232: goto L_0x00c2;
                case 184043572: goto L_0x00b3;
                case 611554000: goto L_0x00a4;
                case 2114088489: goto L_0x0074;
                default: goto L_0x0072;
            }
        L_0x0072:
            goto L_0x019f
        L_0x0074:
            java.lang.String r6 = "Impression"
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L_0x007e
            goto L_0x019f
        L_0x007e:
            int r0 = r11.d(r12)
            if (r0 != r10) goto L_0x0091
            java.lang.String r0 = r12.getText()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r9)
            r11.a((java.lang.String) r6, (java.lang.String) r0)
            r5 = r1
            goto L_0x019f
        L_0x0091:
            com.inmobi.media.f5 r6 = r11.f4489b
            if (r6 == 0) goto L_0x019f
            java.lang.String r7 = "TAG"
            java.lang.String r8 = "VAST Wrapper Error: VastAdTagUri at appropriate hierarchy not found or invalid - "
            java.lang.String r0 = com.inmobi.media.C6075x8.a(r3, r7, r8, r0)
            com.inmobi.media.g5 r6 = (com.inmobi.media.C5825g5) r6
            r6.b(r3, r0)
            goto L_0x019f
        L_0x00a4:
            java.lang.String r6 = "TrackingEvents"
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L_0x00ae
            goto L_0x019f
        L_0x00ae:
            r11.e(r12)
            goto L_0x019f
        L_0x00b3:
            java.lang.String r6 = "Extensions"
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L_0x00bd
            goto L_0x019f
        L_0x00bd:
            r11.b((org.xmlpull.v1.XmlPullParser) r12)
            goto L_0x019f
        L_0x00c2:
            java.lang.String r6 = "Error"
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L_0x00cc
            goto L_0x019f
        L_0x00cc:
            int r0 = r11.d(r12)
            if (r0 != r10) goto L_0x019f
            java.lang.String r0 = r12.getText()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r9)
            java.lang.String r6 = "error"
            r11.a((java.lang.String) r6, (java.lang.String) r0)
            goto L_0x019f
        L_0x00e0:
            java.lang.String r6 = "VASTAdTagURI"
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L_0x00ea
            goto L_0x019f
        L_0x00ea:
            int r0 = r11.d(r12)
            if (r0 != r10) goto L_0x0179
            java.lang.String r0 = r12.getText()
            if (r0 == 0) goto L_0x012e
            int r4 = r0.length()
            if (r4 != 0) goto L_0x00fd
            goto L_0x012e
        L_0x00fd:
            int r4 = r0.length()
            int r4 = r4 - r1
            r6 = r2
            r7 = r6
        L_0x0104:
            if (r6 > r4) goto L_0x0129
            if (r7 != 0) goto L_0x010a
            r9 = r6
            goto L_0x010b
        L_0x010a:
            r9 = r4
        L_0x010b:
            char r9 = r0.charAt(r9)
            r10 = 32
            int r9 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r9, r10)
            if (r9 > 0) goto L_0x0119
            r9 = r1
            goto L_0x011a
        L_0x0119:
            r9 = r2
        L_0x011a:
            if (r7 != 0) goto L_0x0123
            if (r9 != 0) goto L_0x0120
            r7 = r1
            goto L_0x0104
        L_0x0120:
            int r6 = r6 + 1
            goto L_0x0104
        L_0x0123:
            if (r9 != 0) goto L_0x0126
            goto L_0x0129
        L_0x0126:
            int r4 = r4 + -1
            goto L_0x0104
        L_0x0129:
            java.lang.String r0 = com.inmobi.media.C5857i7.a(r4, r1, r0, r6)
            goto L_0x012f
        L_0x012e:
            r0 = 0
        L_0x012f:
            r4 = 300(0x12c, float:4.2E-43)
            if (r0 != 0) goto L_0x0140
            com.inmobi.media.f5 r12 = r11.f4489b
            if (r12 == 0) goto L_0x013c
            com.inmobi.media.g5 r12 = (com.inmobi.media.C5825g5) r12
            r12.b(r3, r8)
        L_0x013c:
            r11.c((int) r4)
            return
        L_0x0140:
            boolean r6 = android.webkit.URLUtil.isValidUrl(r0)
            if (r6 == 0) goto L_0x016d
            com.inmobi.media.l9 r4 = new com.inmobi.media.l9
            com.inmobi.media.f5 r6 = r11.f4489b
            r4.<init>(r0, r6)
            r4.t = r2
            r4.u = r2
            r4.x = r2
            r4.r = r1
            com.inmobi.media.m9 r0 = r4.b()
            boolean r4 = r0.b()
            if (r4 == 0) goto L_0x0165
            r0 = 301(0x12d, float:4.22E-43)
            r11.c((int) r0)
            goto L_0x0170
        L_0x0165:
            java.lang.String r0 = r0.a()
            r11.a((java.lang.String) r0)
            goto L_0x0170
        L_0x016d:
            r11.c((int) r4)
        L_0x0170:
            com.inmobi.media.jd r0 = r11.c
            int r0 = r0.l
            if (r0 == 0) goto L_0x0177
            return
        L_0x0177:
            r4 = r1
            goto L_0x019f
        L_0x0179:
            com.inmobi.media.f5 r12 = r11.f4489b
            if (r12 == 0) goto L_0x0182
            com.inmobi.media.g5 r12 = (com.inmobi.media.C5825g5) r12
            r12.b(r3, r8)
        L_0x0182:
            r11.c((int) r7)
            return
        L_0x0186:
            java.lang.String r6 = "VideoClicks"
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L_0x018f
            goto L_0x019f
        L_0x018f:
            r11.a((org.xmlpull.v1.XmlPullParser) r12, (boolean) r2)
            goto L_0x019f
        L_0x0193:
            java.lang.String r6 = "AdVerifications"
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L_0x019c
            goto L_0x019f
        L_0x019c:
            r11.a((org.xmlpull.v1.XmlPullParser) r12)
        L_0x019f:
            int r0 = r11.d(r12)
            goto L_0x0028
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5803ed.f(org.xmlpull.v1.XmlPullParser):void");
    }

    public final void b(XmlPullParser xmlPullParser) {
        int d2 = d(xmlPullParser);
        while (true) {
            if (xmlPullParser.getName() == null || !C8255OooO0o0.OooO0o(xmlPullParser.getName(), "Extensions") || !b(d2)) {
                if (xmlPullParser.getName() != null && !b(d2)) {
                    String name = xmlPullParser.getName();
                    if (C8255OooO0o0.OooO0o(name, "CompanionAdTracking")) {
                        int d3 = d(xmlPullParser);
                        while (true) {
                            if (xmlPullParser.getName() != null && C8255OooO0o0.OooO0o(xmlPullParser.getName(), "CompanionAdTracking") && b(d3)) {
                                break;
                            }
                            if (xmlPullParser.getName() != null && !b(d3) && "TrackingEvents".equals(xmlPullParser.getName())) {
                                e(xmlPullParser);
                            }
                            d3 = d(xmlPullParser);
                        }
                    } else if (C8255OooO0o0.OooO0o(name, "Extension") && C8255OooO0o0.OooO0o(xmlPullParser.getAttributeValue((String) null, "type"), "AdVerifications")) {
                        a(xmlPullParser);
                    }
                }
                d2 = d(xmlPullParser);
            } else {
                return;
            }
        }
    }

    public final void a(XmlPullParser xmlPullParser, String str) {
        C5810f5 f5Var = this.f4489b;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("ed", "name=".concat(str));
        }
        int i = 0;
        while (true) {
            try {
                i = xmlPullParser.next();
            } catch (IOException e2) {
                C5810f5 f5Var2 = this.f4489b;
                if (f5Var2 != null) {
                    StringBuilder a2 = C5871j6.a("ed", "TAG", "Parsing failed. ");
                    a2.append(Arrays.toString(e2.getStackTrace()));
                    ((C5825g5) f5Var2).b("ed", a2.toString());
                }
            } catch (XmlPullParserException e3) {
                C5810f5 f5Var3 = this.f4489b;
                if (f5Var3 != null) {
                    StringBuilder a3 = C5871j6.a("ed", "TAG", "VAST Schema validation error: VAST node at appropriate hierarchy not found. ");
                    a3.append(Arrays.toString(e3.getStackTrace()));
                    ((C5825g5) f5Var3).b("ed", a3.toString());
                }
            }
            if (i != 1) {
                if (xmlPullParser.getName() != null && C8255OooO0o0.OooO0o(xmlPullParser.getName(), str)) {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final void a(XmlPullParser xmlPullParser, String[] strArr) {
        int i = 0;
        boolean z = false;
        do {
            try {
                i = xmlPullParser.next();
            } catch (IOException unused) {
                C5810f5 f5Var = this.f4489b;
                if (f5Var != null) {
                    ((C5825g5) f5Var).b("ed", "Parsing failed.");
                }
            } catch (XmlPullParserException unused2) {
                C5810f5 f5Var2 = this.f4489b;
                if (f5Var2 != null) {
                    ((C5825g5) f5Var2).b("ed", "VAST Schema validation error: VAST node at appropriate hierarchy not found.");
                }
            }
            if (i != 1) {
                if (xmlPullParser.getName() != null) {
                    int length = strArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            continue;
                            break;
                        }
                        if (C8255OooO0o0.OooO0o(xmlPullParser.getName(), strArr[i2])) {
                            z = true;
                            continue;
                            break;
                        }
                        i2++;
                    }
                }
            } else {
                return;
            }
        } while (!z);
    }

    public final void a(XmlPullParser xmlPullParser, boolean z) {
        String str;
        int d2 = d(xmlPullParser);
        while (true) {
            if (xmlPullParser.getName() == null || !C8255OooO0o0.OooO0o(xmlPullParser.getName(), "VideoClicks") || !b(d2)) {
                if (xmlPullParser.getName() != null && !b(d2)) {
                    String name = xmlPullParser.getName();
                    if (C8255OooO0o0.OooO0o(name, "ClickThrough")) {
                        if (z) {
                            if (d(xmlPullParser) == 4) {
                                String text = xmlPullParser.getText();
                                if (text == null || text.length() == 0) {
                                    str = null;
                                } else {
                                    int length = text.length() - 1;
                                    int i = 0;
                                    boolean z2 = false;
                                    while (i <= length) {
                                        boolean z3 = C8255OooO0o0.OooOOo(text.charAt(!z2 ? i : length), 32) <= 0;
                                        if (!z2) {
                                            if (!z3) {
                                                z2 = true;
                                            } else {
                                                i++;
                                            }
                                        } else if (!z3) {
                                            break;
                                        } else {
                                            length--;
                                        }
                                    }
                                    str = C5857i7.a(length, 1, text, i);
                                }
                                this.c.k = str;
                            }
                        } else {
                            return;
                        }
                    } else if (C8255OooO0o0.OooO0o(name, "ClickTracking") && d(xmlPullParser) == 4) {
                        String text2 = xmlPullParser.getText();
                        C8255OooO0o0.OooOO0o(text2, "getText(...)");
                        a("click", text2);
                    }
                }
                d2 = d(xmlPullParser);
            } else {
                return;
            }
        }
    }

    public final void a(XmlPullParser xmlPullParser) {
        String attributeValue;
        int d2;
        int d3 = d(xmlPullParser);
        while (true) {
            if (xmlPullParser.getName() == null || !C8255OooO0o0.OooO0o(xmlPullParser.getName(), "AdVerifications") || !b(d3)) {
                if (xmlPullParser.getName() != null && !b(d3) && C8255OooO0o0.OooO0o(xmlPullParser.getName(), "Verification") && (attributeValue = xmlPullParser.getAttributeValue((String) null, "vendor")) != null) {
                    int d4 = d(xmlPullParser);
                    String str = null;
                    String str2 = null;
                    while (true) {
                        if (xmlPullParser.getName() != null && C8255OooO0o0.OooO0o(xmlPullParser.getName(), "Verification") && b(d4)) {
                            break;
                        }
                        if (xmlPullParser.getName() != null && !b(d4)) {
                            String name = xmlPullParser.getName();
                            if (C8255OooO0o0.OooO0o(name, "JavaScriptResource")) {
                                String attributeValue2 = xmlPullParser.getAttributeValue((String) null, "apiFramework");
                                if (attributeValue2 != null && C8337OooOOo0.o0ooOOo(attributeValue2, CampaignEx.KEY_OMID, false) && d(xmlPullParser) == 4) {
                                    String text = xmlPullParser.getText();
                                    if (text == null || text.length() == 0) {
                                        str = null;
                                    } else {
                                        int length = text.length() - 1;
                                        int i = 0;
                                        boolean z = false;
                                        while (i <= length) {
                                            boolean z2 = C8255OooO0o0.OooOOo(text.charAt(!z ? i : length), 32) <= 0;
                                            if (!z) {
                                                if (!z2) {
                                                    z = true;
                                                } else {
                                                    i++;
                                                }
                                            } else if (!z2) {
                                                break;
                                            } else {
                                                length--;
                                            }
                                        }
                                        str = C5857i7.a(length, 1, text, i);
                                    }
                                }
                            } else if (C8255OooO0o0.OooO0o(name, "VerificationParameters") && ((d2 = d(xmlPullParser)) == 4 || d2 == 5)) {
                                String text2 = xmlPullParser.getText();
                                if (text2 == null || text2.length() == 0) {
                                    str2 = null;
                                } else {
                                    String text3 = xmlPullParser.getText();
                                    C8255OooO0o0.OooOO0o(text3, "getText(...)");
                                    str2 = OooOO0.o0000ooO(text3).toString();
                                }
                            }
                        }
                        d4 = d(xmlPullParser);
                    }
                    if (URLUtil.isValidUrl(str)) {
                        C8255OooO0o0.OooOO0(str);
                        A9 a9 = new A9(attributeValue, str2, str, (HashMap) null);
                        C5878jd jdVar = this.c;
                        jdVar.getClass();
                        jdVar.h.add(a9);
                        C5810f5 f5Var = this.f4489b;
                        if (f5Var != null) {
                            ((C5825g5) f5Var).b("ed", "Omid JavaScript URL found inside VAST : ".concat(str));
                        }
                    }
                }
                d3 = d(xmlPullParser);
            } else {
                return;
            }
        }
    }

    public final void a(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("[ERRORCODE]", String.valueOf(i));
        Iterator it2 = this.c.h.iterator();
        while (it2.hasNext()) {
            C6033u8 u8Var = (C6033u8) it2.next();
            if ("error".equals(u8Var.f4576b)) {
                C6027u2.a.a(C5964p9.a(u8Var.d, hashMap), u8Var.c, true, (X1) null, V9.c, this.f4489b);
            }
        }
    }

    public final void a(String str, String str2) {
        String str3;
        if (str2.length() == 0) {
            str3 = null;
        } else {
            int length = str2.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = C8255OooO0o0.OooOOo(str2.charAt(!z ? i : length), 32) <= 0;
                if (!z) {
                    if (!z2) {
                        z = true;
                    } else {
                        i++;
                    }
                } else if (!z2) {
                    break;
                } else {
                    length--;
                }
            }
            str3 = C5857i7.a(length, 1, str2, i);
        }
        if (!URLUtil.isValidUrl(str3)) {
            C5810f5 f5Var = this.f4489b;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("ed", OooOOO0.OooO00o("Malformed URL ", str3, " Discarding this tracker"));
            }
            C8255OooO0o0.OooO0o(str, "Impression");
            return;
        }
        C8255OooO0o0.OooOO0(str3);
        C6033u8 u8Var = new C6033u8(str3, 0, str, (HashMap) null);
        C5878jd jdVar = this.c;
        jdVar.getClass();
        jdVar.h.add(u8Var);
    }

    public final void c(int i) {
        this.c.l = i;
        a(i);
    }
}
