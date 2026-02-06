package com.inmobi.media;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.SparseArray;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.ironsource.d9;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.o6  reason: case insensitive filesystem */
public final class C5946o6 {
    public static final /* synthetic */ int i = 0;
    public final Context a;

    /* renamed from: b  reason: collision with root package name */
    public final C5961p6 f4549b;
    public final C5762c2 c;
    public final Ra d;
    public final V1 e;
    public final C6031u6 f;
    public final C5810f5 g;
    public int h;

    public C5946o6(Context context, C5961p6 p6Var, C5762c2 c2Var, Ra ra, Aa aa, C6031u6 u6Var, C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(p6Var, "landingPageState");
        C8255OooO0o0.OooOOO0(aa, "redirectionValidator");
        this.a = context;
        this.f4549b = p6Var;
        this.c = c2Var;
        this.d = ra;
        this.e = (V1) aa;
        this.f = u6Var;
        this.g = f5Var;
    }

    /* JADX WARNING: type inference failed for: r6v4, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    /* JADX WARNING: type inference failed for: r0v6, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    /* JADX WARNING: type inference failed for: r5v5, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x01bc, code lost:
        r13 = r8.g;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x01be, code lost:
        if (r13 == null) goto L_0x01c7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x01c0, code lost:
        ((com.inmobi.media.C5825g5) r13).c("o6", "default - internal native");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x01c7, code lost:
        r0 = r8.c(r9, r10, r11, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x011d, code lost:
        if (r13.equals("IN_NATIVE") == false) goto L_0x01ac;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01aa, code lost:
        if (r13.equals("DEFAULT") == false) goto L_0x01ac;
     */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x01cd A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.inmobi.media.C5916m6 a(com.inmobi.media.C5946o6 r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, com.inmobi.media.C6017t6 r12, boolean r13, int r14) {
        /*
            r0 = r14 & 8
            r1 = 0
            if (r0 == 0) goto L_0x0006
            r12 = r1
        L_0x0006:
            r14 = r14 & 16
            r0 = 0
            if (r14 == 0) goto L_0x000c
            r13 = r0
        L_0x000c:
            r8.getClass()
            java.lang.String r14 = "api"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r14)
            com.inmobi.media.f5 r14 = r8.g
            java.lang.String r2 = "o6"
            if (r14 == 0) goto L_0x0027
            java.lang.String r3 = "TAG"
            java.lang.String r4 = "processing URL - "
            java.lang.String r3 = com.inmobi.media.C5886k6.a(r2, r3, r4, r11)
            com.inmobi.media.g5 r14 = (com.inmobi.media.C5825g5) r14
            r14.c(r2, r3)
        L_0x0027:
            r14 = 1
            if (r12 != 0) goto L_0x0049
            com.inmobi.media.u6 r12 = r8.f
            if (r12 == 0) goto L_0x0048
            com.inmobi.media.p6 r3 = r8.f4549b
            boolean r3 = r3.a
            if (r3 != 0) goto L_0x0048
            if (r13 != 0) goto L_0x0048
            com.inmobi.media.t6 r13 = new com.inmobi.media.t6
            java.lang.String r3 = com.inmobi.media.C5901l6.a(r11)
            int r4 = r8.h
            int r4 = r4 + r14
            r8.h = r4
            r5 = 8
            r13.<init>((com.inmobi.media.C6031u6) r12, (java.lang.String) r3, (int) r4, (int) r5)
            r12 = r13
            goto L_0x0049
        L_0x0048:
            r12 = r1
        L_0x0049:
            com.inmobi.media.h6 r13 = com.inmobi.media.C5841h6.LPClickStart
            java.lang.String r3 = "funnelState"
            com.inmobi.media.n6 r4 = com.inmobi.media.C5856i6.a(r13, r3, r8)
            com.inmobi.media.C5901l6.a((com.inmobi.media.C5841h6) r13, (com.inmobi.media.C6017t6) r12, (java.lang.Integer) r1, (kotlin.jvm.functions.Function2) r4)
            r13 = 3
            r4 = 2
            if (r11 == 0) goto L_0x0274
            int r5 = r11.length()
            if (r5 != 0) goto L_0x0060
            goto L_0x0274
        L_0x0060:
            android.net.Uri r5 = android.net.Uri.parse(r11)
            java.lang.String r6 = r5.getScheme()
            if (r6 == 0) goto L_0x024e
            int r6 = r6.length()
            if (r6 != 0) goto L_0x0072
            goto L_0x024e
        L_0x0072:
            java.lang.String r13 = r5.getScheme()
            java.lang.String r6 = "inmobinativebrowser"
            boolean r13 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r13, r6)
            if (r13 == 0) goto L_0x008f
            com.inmobi.media.f5 r13 = r8.g
            if (r13 == 0) goto L_0x0089
            com.inmobi.media.g5 r13 = (com.inmobi.media.C5825g5) r13
            java.lang.String r14 = "inmobi native browser scheme"
            r13.c(r2, r14)
        L_0x0089:
            com.inmobi.media.m6 r8 = r8.b(r9, r10, r11, r12)
            goto L_0x0298
        L_0x008f:
            java.lang.String r13 = r5.getScheme()
            java.lang.String r6 = "inmobideeplink"
            boolean r13 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r13, r6)
            if (r13 == 0) goto L_0x00ac
            com.inmobi.media.f5 r13 = r8.g
            if (r13 == 0) goto L_0x00a6
            com.inmobi.media.g5 r13 = (com.inmobi.media.C5825g5) r13
            java.lang.String r14 = "inmobi deeplink scheme"
            r13.c(r2, r14)
        L_0x00a6:
            com.inmobi.media.m6 r8 = r8.a(r9, r10, r11, r12)
            goto L_0x0298
        L_0x00ac:
            android.content.Context r13 = r8.a
            com.inmobi.media.V1 r6 = r8.e
            com.inmobi.media.f5 r7 = r8.g
            boolean r13 = com.inmobi.media.C5866j1.a(r13, r11, r6, r9, r7)
            java.lang.String r6 = "EX_NATIVE"
            if (r13 == 0) goto L_0x00dd
            com.inmobi.media.f5 r13 = r8.g
            if (r13 == 0) goto L_0x00c5
            com.inmobi.media.g5 r13 = (com.inmobi.media.C5825g5) r13
            java.lang.String r0 = "appstore link"
            r13.c(r2, r0)
        L_0x00c5:
            r8.c(r9, r10, r11)
            if (r12 != 0) goto L_0x00cb
            goto L_0x00cd
        L_0x00cb:
            r12.g = r6
        L_0x00cd:
            com.inmobi.media.h6 r9 = com.inmobi.media.C5841h6.LPStartSuccess
            com.inmobi.media.n6 r8 = com.inmobi.media.C5856i6.a(r9, r3, r8)
            com.inmobi.media.C5901l6.a((com.inmobi.media.C5841h6) r9, (com.inmobi.media.C6017t6) r12, (java.lang.Integer) r1, (kotlin.jvm.functions.Function2) r8)
            com.inmobi.media.m6 r8 = new com.inmobi.media.m6
            r8.<init>(r14)
            goto L_0x0298
        L_0x00dd:
            boolean r13 = com.inmobi.media.C6055w2.a((android.net.Uri) r5)
            if (r13 == 0) goto L_0x01f8
            com.inmobi.media.f5 r13 = r8.g
            if (r13 == 0) goto L_0x00ee
            com.inmobi.media.g5 r13 = (com.inmobi.media.C5825g5) r13
            java.lang.String r5 = "http link"
            r13.c(r2, r5)
        L_0x00ee:
            com.inmobi.media.p6 r13 = r8.f4549b
            boolean r5 = r13.a
            if (r5 == 0) goto L_0x00fb
            com.inmobi.media.m6 r8 = new com.inmobi.media.m6
            r8.<init>(r0)
            goto L_0x0298
        L_0x00fb:
            java.lang.String r13 = r13.f4553b
            int r5 = r13.hashCode()
            r7 = -2032180703(0xffffffff86df6221, float:-8.4027464E-35)
            if (r5 == r7) goto L_0x01a4
            r7 = -702637789(0xffffffffd61e9923, float:-4.3595139E13)
            if (r5 == r7) goto L_0x0156
            r0 = 112775115(0x6b8cfcb, float:6.951843E-35)
            if (r5 == r0) goto L_0x0121
            r0 = 409244785(0x18649471, float:2.9543253E-24)
            if (r5 == r0) goto L_0x0117
            goto L_0x01ac
        L_0x0117:
            java.lang.String r0 = "IN_NATIVE"
            boolean r13 = r13.equals(r0)
            if (r13 != 0) goto L_0x01bc
            goto L_0x01ac
        L_0x0121:
            java.lang.String r0 = "IN_CUSTOM"
            boolean r13 = r13.equals(r0)
            if (r13 != 0) goto L_0x012b
            goto L_0x01ac
        L_0x012b:
            com.inmobi.media.f5 r10 = r8.g
            if (r10 == 0) goto L_0x0136
            com.inmobi.media.g5 r10 = (com.inmobi.media.C5825g5) r10
            java.lang.String r13 = "open internal custom"
            r10.c(r2, r13)
        L_0x0136:
            com.inmobi.media.f5 r10 = r8.g
            if (r10 == 0) goto L_0x0141
            com.inmobi.media.g5 r10 = (com.inmobi.media.C5825g5) r10
            java.lang.String r13 = "In processOpenInternalCustomRequest"
            r10.a(r2, r13)
        L_0x0141:
            int r0 = r8.a((java.lang.String) r11, (java.lang.String) r9, (com.inmobi.media.C6017t6) r12)
            if (r0 == 0) goto L_0x0149
            if (r0 != r14) goto L_0x01cb
        L_0x0149:
            com.inmobi.media.f5 r9 = r8.g
            if (r9 == 0) goto L_0x01cb
            com.inmobi.media.g5 r9 = (com.inmobi.media.C5825g5) r9
            java.lang.String r10 = "Internal Custom handled successfully"
            r9.c(r2, r10)
            goto L_0x01cb
        L_0x0156:
            boolean r13 = r13.equals(r6)
            if (r13 != 0) goto L_0x015d
            goto L_0x01ac
        L_0x015d:
            com.inmobi.media.f5 r13 = r8.g
            if (r13 == 0) goto L_0x0168
            com.inmobi.media.g5 r13 = (com.inmobi.media.C5825g5) r13
            java.lang.String r5 = "open external native"
            r13.c(r2, r5)
        L_0x0168:
            com.inmobi.media.f5 r13 = r8.g
            if (r13 == 0) goto L_0x0173
            com.inmobi.media.g5 r13 = (com.inmobi.media.C5825g5) r13
            java.lang.String r5 = "In processOpenExternalNativeRequest"
            r13.a(r2, r5)
        L_0x0173:
            android.content.Context r13 = r8.a
            com.inmobi.media.V1 r5 = r8.e
            com.inmobi.media.f5 r7 = r8.g
            int r13 = com.inmobi.media.C6070x3.a(r13, r11, r5, r9, r7)
            if (r13 == 0) goto L_0x0187
            if (r13 != r14) goto L_0x0182
            goto L_0x0187
        L_0x0182:
            int r0 = r8.d(r9, r10, r11, r12)
            goto L_0x01cb
        L_0x0187:
            if (r12 != 0) goto L_0x018a
            goto L_0x018c
        L_0x018a:
            r12.g = r6
        L_0x018c:
            com.inmobi.media.h6 r13 = com.inmobi.media.C5841h6.LPStartSuccess
            com.inmobi.media.n6 r5 = com.inmobi.media.C5856i6.a(r13, r3, r8)
            com.inmobi.media.C5901l6.a((com.inmobi.media.C5841h6) r13, (com.inmobi.media.C6017t6) r12, (java.lang.Integer) r1, (kotlin.jvm.functions.Function2) r5)
            r8.c(r9, r10, r11)
            com.inmobi.media.f5 r9 = r8.g
            if (r9 == 0) goto L_0x01cb
            com.inmobi.media.g5 r9 = (com.inmobi.media.C5825g5) r9
            java.lang.String r10 = "External Native handled successfully"
            r9.c(r2, r10)
            goto L_0x01cb
        L_0x01a4:
            java.lang.String r0 = "DEFAULT"
            boolean r13 = r13.equals(r0)
            if (r13 != 0) goto L_0x01bc
        L_0x01ac:
            com.inmobi.media.f5 r13 = r8.g
            if (r13 == 0) goto L_0x01b7
            com.inmobi.media.g5 r13 = (com.inmobi.media.C5825g5) r13
            java.lang.String r0 = "invalid scheme - open internal native"
            r13.c(r2, r0)
        L_0x01b7:
            int r0 = r8.c(r9, r10, r11, r12)
            goto L_0x01cb
        L_0x01bc:
            com.inmobi.media.f5 r13 = r8.g
            if (r13 == 0) goto L_0x01c7
            com.inmobi.media.g5 r13 = (com.inmobi.media.C5825g5) r13
            java.lang.String r0 = "default - internal native"
            r13.c(r2, r0)
        L_0x01c7:
            int r0 = r8.c(r9, r10, r11, r12)
        L_0x01cb:
            if (r0 == 0) goto L_0x01f1
            if (r0 != r14) goto L_0x01d0
            goto L_0x01f1
        L_0x01d0:
            if (r12 != 0) goto L_0x01d3
            goto L_0x01d9
        L_0x01d3:
            com.inmobi.media.p6 r9 = r8.f4549b
            java.lang.String r9 = r9.f4553b
            r12.g = r9
        L_0x01d9:
            com.inmobi.media.h6 r9 = com.inmobi.media.C5841h6.LPBrowserOpenFailed
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
            com.inmobi.media.n6 r8 = com.inmobi.media.C5856i6.a(r9, r3, r8)
            com.inmobi.media.C5901l6.a((com.inmobi.media.C5841h6) r9, (com.inmobi.media.C6017t6) r12, (java.lang.Integer) r10, (kotlin.jvm.functions.Function2) r8)
            com.inmobi.media.m6 r8 = new com.inmobi.media.m6
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            r8.<init>(r4, r9)
            goto L_0x0298
        L_0x01f1:
            com.inmobi.media.m6 r8 = new com.inmobi.media.m6
            r8.<init>(r14)
            goto L_0x0298
        L_0x01f8:
            android.content.Context r13 = r8.a
            com.inmobi.media.V1 r0 = r8.e
            com.inmobi.media.f5 r5 = r8.g
            int r13 = com.inmobi.media.C6070x3.a(r13, r11, r0, r9, r5)
            if (r12 != 0) goto L_0x0205
            goto L_0x0207
        L_0x0205:
            r12.g = r6
        L_0x0207:
            if (r13 == 0) goto L_0x0231
            if (r13 != r14) goto L_0x020c
            goto L_0x0231
        L_0x020c:
            com.inmobi.media.f5 r14 = r8.g
            if (r14 == 0) goto L_0x0217
            com.inmobi.media.g5 r14 = (com.inmobi.media.C5825g5) r14
            java.lang.String r0 = "In processOpenRequest else"
            r14.c(r2, r0)
        L_0x0217:
            r8.b(r9, r10, r11)
            com.inmobi.media.h6 r9 = com.inmobi.media.C5841h6.LPBrowserOpenFailed
            java.lang.Integer r10 = java.lang.Integer.valueOf(r13)
            com.inmobi.media.n6 r8 = com.inmobi.media.C5856i6.a(r9, r3, r8)
            com.inmobi.media.C5901l6.a((com.inmobi.media.C5841h6) r9, (com.inmobi.media.C6017t6) r12, (java.lang.Integer) r10, (kotlin.jvm.functions.Function2) r8)
            com.inmobi.media.m6 r8 = new com.inmobi.media.m6
            java.lang.Integer r9 = java.lang.Integer.valueOf(r13)
            r8.<init>(r4, r9)
            goto L_0x0298
        L_0x0231:
            com.inmobi.media.h6 r13 = com.inmobi.media.C5841h6.LPStartSuccess
            com.inmobi.media.n6 r0 = com.inmobi.media.C5856i6.a(r13, r3, r8)
            com.inmobi.media.C5901l6.a((com.inmobi.media.C5841h6) r13, (com.inmobi.media.C6017t6) r12, (java.lang.Integer) r1, (kotlin.jvm.functions.Function2) r0)
            r8.c(r9, r10, r11)
            com.inmobi.media.f5 r8 = r8.g
            if (r8 == 0) goto L_0x0248
            com.inmobi.media.g5 r8 = (com.inmobi.media.C5825g5) r8
            java.lang.String r9 = "Deeplink url handled successfully"
            r8.c(r2, r9)
        L_0x0248:
            com.inmobi.media.m6 r8 = new com.inmobi.media.m6
            r8.<init>(r14)
            goto L_0x0298
        L_0x024e:
            com.inmobi.media.f5 r14 = r8.g
            if (r14 == 0) goto L_0x0259
            com.inmobi.media.g5 r14 = (com.inmobi.media.C5825g5) r14
            java.lang.String r0 = "url scheme is empty"
            r14.c(r2, r0)
        L_0x0259:
            com.inmobi.media.h6 r14 = com.inmobi.media.C5841h6.LPStartFailed
            r0 = 4
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            com.inmobi.media.n6 r2 = com.inmobi.media.C5856i6.a(r14, r3, r8)
            com.inmobi.media.C5901l6.a((com.inmobi.media.C5841h6) r14, (com.inmobi.media.C6017t6) r12, (java.lang.Integer) r1, (kotlin.jvm.functions.Function2) r2)
            r8.b(r9, r10, r11)
            com.inmobi.media.m6 r8 = new com.inmobi.media.m6
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            r8.<init>(r13, r9)
            goto L_0x0298
        L_0x0274:
            com.inmobi.media.f5 r14 = r8.g
            if (r14 == 0) goto L_0x027f
            com.inmobi.media.g5 r14 = (com.inmobi.media.C5825g5) r14
            java.lang.String r0 = "url is empty"
            r14.c(r2, r0)
        L_0x027f:
            com.inmobi.media.h6 r14 = com.inmobi.media.C5841h6.LPStartFailed
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            com.inmobi.media.n6 r1 = com.inmobi.media.C5856i6.a(r14, r3, r8)
            com.inmobi.media.C5901l6.a((com.inmobi.media.C5841h6) r14, (com.inmobi.media.C6017t6) r12, (java.lang.Integer) r0, (kotlin.jvm.functions.Function2) r1)
            r8.b(r9, r10, r11)
            com.inmobi.media.m6 r8 = new com.inmobi.media.m6
            java.lang.Integer r9 = java.lang.Integer.valueOf(r4)
            r8.<init>(r13, r9)
        L_0x0298:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5946o6.a(com.inmobi.media.o6, java.lang.String, java.lang.String, java.lang.String, com.inmobi.media.t6, boolean, int):com.inmobi.media.m6");
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    public final C5916m6 b(String str, String str2, String str3, C6017t6 t6Var) {
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("o6", "In processInMobiNativeBrowserScheme");
        }
        String queryParameter = Uri.parse(str3).getQueryParameter("url");
        if (queryParameter == null || queryParameter.length() == 0) {
            Ra ra = this.d;
            if (ra != null) {
                ra.a.a(str2, "Invalid URL", str);
            }
            C5810f5 f5Var2 = this.g;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).c("o6", "InMobiNativeBrowserScheme url is Empty or null");
            }
            C5841h6 h6Var = C5841h6.LPStartFailed;
            C5901l6.a(h6Var, t6Var, (Integer) 8001, (Function2) C5856i6.a(h6Var, "funnelState", this));
            return new C5916m6(3, 8001);
        }
        int a2 = C6070x3.a(this.a, queryParameter, this.e, str, this.g);
        if (t6Var != null) {
            t6Var.g = "EX_NATIVE";
        }
        if (a2 == 0 || a2 == 1) {
            C5841h6 h6Var2 = C5841h6.LPStartSuccess;
            C5901l6.a(h6Var2, t6Var, (Integer) null, (Function2) C5856i6.a(h6Var2, "funnelState", this));
            c(str, str2, str3);
            C5810f5 f5Var3 = this.g;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).c("o6", "InmobiNativeBrowser scheme url handled successfully");
            }
            return new C5916m6(1);
        }
        Ra ra2 = this.d;
        if (ra2 != null) {
            ra2.a.a(str2, "Invalid URL", str);
        }
        C5810f5 f5Var4 = this.g;
        if (f5Var4 != null) {
            ((C5825g5) f5Var4).c("o6", "InmobiNativeBrowser scheme url handling failed");
        }
        C5841h6 h6Var3 = C5841h6.LPBrowserOpenFailed;
        C5901l6.a(h6Var3, t6Var, Integer.valueOf(a2), (Function2) C5856i6.a(h6Var3, "funnelState", this));
        return new C5916m6(2, Integer.valueOf(a2));
    }

    public final int c(String str, String str2, String str3, C6017t6 t6Var) {
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("o6", "In processInternalNativeRequest");
        }
        try {
            return d(str, str2, str3, t6Var);
        } catch (Exception e2) {
            Ra ra = this.d;
            if (ra != null) {
                ra.a.a(str2, "Unexpected error", MRAIDPresenter.OPEN);
            }
            I6.a((byte) 1, "InMobi", "Failed to open URL SDK encountered unexpected error");
            C5810f5 f5Var2 = this.g;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).b("o6", Ed.a(e2, C5871j6.a("o6", "TAG", "SDK encountered unexpected error in handling open() request from creative ")));
            }
            return 9;
        }
    }

    /* JADX WARNING: type inference failed for: r3v5, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    /* JADX WARNING: type inference failed for: r7v0, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        r2 = com.inmobi.media.C6055w2.a(r1.a, r11, (com.inmobi.media.Aa) r1.e, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0088, code lost:
        if (r2 == 0) goto L_0x008d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x008d, code lost:
        r3 = r1.d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x008f, code lost:
        if (r3 != null) goto L_0x0091;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0091, code lost:
        com.inmobi.media.Ya.a(r3.a, r0, r10, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0097, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0099, code lost:
        r0 = r1.d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x009b, code lost:
        if (r0 != null) goto L_0x009d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x009d, code lost:
        r0.a.getListener().a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00a6, code lost:
        if (r12 == null) goto L_0x00a8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00a9, code lost:
        r12.g = "EX_NATIVE";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00ad, code lost:
        r0 = com.inmobi.media.C5841h6.LPStartSuccess;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, "funnelState");
        com.inmobi.media.C5901l6.a(r0, r12, (java.lang.Integer) null, (kotlin.jvm.functions.Function2) new com.inmobi.media.C5931n6(r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00bc, code lost:
        r2 = r1.g;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00be, code lost:
        if (r2 != null) goto L_0x00c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00c0, code lost:
        ((com.inmobi.media.C5825g5) r2).a("o6", "Exception occurred while opening External ", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00c7, code lost:
        return 9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:?, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:?, code lost:
        return r2;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:24:0x0080 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int d(java.lang.String r18, java.lang.String r19, java.lang.String r20, com.inmobi.media.C6017t6 r21) {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            r10 = r19
            r11 = r20
            r12 = r21
            java.lang.String r2 = "api"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r2)
            com.inmobi.media.f5 r2 = r1.g
            java.lang.String r13 = "o6"
            if (r2 == 0) goto L_0x0022
            java.lang.String r3 = "TAG"
            java.lang.String r4 = "processOpenCCTRequest - url - "
            java.lang.String r3 = com.inmobi.media.C5886k6.a(r13, r3, r4, r11)
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2
            r2.c(r13, r3)
        L_0x0022:
            if (r12 != 0) goto L_0x0025
            goto L_0x0029
        L_0x0025:
            java.lang.String r2 = "IN_NATIVE"
            r12.g = r2
        L_0x0029:
            java.lang.String r14 = "funnelState"
            if (r11 == 0) goto L_0x00ca
            java.lang.String r2 = "http"
            r15 = 0
            boolean r2 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r11, r2, r15)
            if (r2 == 0) goto L_0x003e
            boolean r2 = android.webkit.URLUtil.isValidUrl(r20)
            if (r2 != 0) goto L_0x003e
            goto L_0x00ca
        L_0x003e:
            android.content.Context r2 = r1.a
            java.lang.String r2 = com.inmobi.media.C6000s3.a(r2)
            com.inmobi.media.p6 r3 = r1.f4549b     // Catch:{ Exception -> 0x0080 }
            boolean r3 = r3.c     // Catch:{ Exception -> 0x0080 }
            if (r2 == 0) goto L_0x0070
            if (r3 != 0) goto L_0x004d
            goto L_0x0070
        L_0x004d:
            com.inmobi.media.h2 r16 = new com.inmobi.media.h2     // Catch:{ Exception -> 0x0080 }
            android.content.Context r5 = r1.a     // Catch:{ Exception -> 0x0080 }
            com.inmobi.media.c2 r6 = r1.c     // Catch:{ Exception -> 0x0080 }
            com.inmobi.media.V1 r7 = r1.e     // Catch:{ Exception -> 0x0080 }
            r4 = 0
            r2 = r16
            r3 = r20
            r8 = r21
            r9 = r18
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x0080 }
            r16.a()     // Catch:{ Exception -> 0x0080 }
            com.inmobi.media.f5 r2 = r1.g     // Catch:{ Exception -> 0x0080 }
            if (r2 == 0) goto L_0x007f
            java.lang.String r3 = "Default and Internal Native handled successfully"
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2     // Catch:{ Exception -> 0x0080 }
            r2.c(r13, r3)     // Catch:{ Exception -> 0x0080 }
            goto L_0x007f
        L_0x0070:
            com.inmobi.media.f5 r2 = r1.g     // Catch:{ Exception -> 0x0080 }
            if (r2 == 0) goto L_0x007b
            java.lang.String r3 = "ChromeCustomTab fallback to Embedded"
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2     // Catch:{ Exception -> 0x0080 }
            r2.a(r13, r3)     // Catch:{ Exception -> 0x0080 }
        L_0x007b:
            int r15 = r1.a((java.lang.String) r11, (java.lang.String) r0, (com.inmobi.media.C6017t6) r12)     // Catch:{ Exception -> 0x0080 }
        L_0x007f:
            return r15
        L_0x0080:
            android.content.Context r2 = r1.a     // Catch:{ Exception -> 0x0097 }
            com.inmobi.media.V1 r3 = r1.e     // Catch:{ Exception -> 0x0097 }
            int r2 = com.inmobi.media.C6055w2.a((android.content.Context) r2, (java.lang.String) r11, (com.inmobi.media.Aa) r3, (java.lang.String) r0)     // Catch:{ Exception -> 0x0097 }
            if (r2 == 0) goto L_0x008d
            r3 = 1
            if (r2 != r3) goto L_0x00c9
        L_0x008d:
            com.inmobi.media.Ra r3 = r1.d     // Catch:{ Exception -> 0x0097 }
            if (r3 == 0) goto L_0x0099
            com.inmobi.media.Ya r3 = r3.a     // Catch:{ Exception -> 0x0097 }
            com.inmobi.media.Ya.a(r3, r0, r10, r11)     // Catch:{ Exception -> 0x0097 }
            goto L_0x0099
        L_0x0097:
            r0 = move-exception
            goto L_0x00bc
        L_0x0099:
            com.inmobi.media.Ra r0 = r1.d     // Catch:{ Exception -> 0x0097 }
            if (r0 == 0) goto L_0x00a6
            com.inmobi.media.Ya r0 = r0.a     // Catch:{ Exception -> 0x0097 }
            com.inmobi.media.ab r0 = r0.getListener()     // Catch:{ Exception -> 0x0097 }
            r0.a()     // Catch:{ Exception -> 0x0097 }
        L_0x00a6:
            if (r12 != 0) goto L_0x00a9
            goto L_0x00ad
        L_0x00a9:
            java.lang.String r0 = "EX_NATIVE"
            r12.g = r0     // Catch:{ Exception -> 0x0097 }
        L_0x00ad:
            com.inmobi.media.h6 r0 = com.inmobi.media.C5841h6.LPStartSuccess     // Catch:{ Exception -> 0x0097 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r14)     // Catch:{ Exception -> 0x0097 }
            com.inmobi.media.n6 r3 = new com.inmobi.media.n6     // Catch:{ Exception -> 0x0097 }
            r3.<init>(r1)     // Catch:{ Exception -> 0x0097 }
            r4 = 0
            com.inmobi.media.C5901l6.a((com.inmobi.media.C5841h6) r0, (com.inmobi.media.C6017t6) r12, (java.lang.Integer) r4, (kotlin.jvm.functions.Function2) r3)     // Catch:{ Exception -> 0x0097 }
            goto L_0x00c9
        L_0x00bc:
            com.inmobi.media.f5 r2 = r1.g
            if (r2 == 0) goto L_0x00c7
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2
            java.lang.String r3 = "Exception occurred while opening External "
            r2.a(r13, r3, r0)
        L_0x00c7:
            r2 = 9
        L_0x00c9:
            return r2
        L_0x00ca:
            com.inmobi.media.f5 r2 = r1.g
            if (r2 == 0) goto L_0x00ec
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            java.lang.String r4 = " called with invalid url ("
            r3.append(r4)
            r3.append(r11)
            r4 = 41
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2
            r2.c(r13, r3)
        L_0x00ec:
            com.inmobi.media.Ra r2 = r1.d
            if (r2 == 0) goto L_0x00f7
            java.lang.String r3 = "Invalid URL"
            com.inmobi.media.Ya r2 = r2.a
            r2.a((java.lang.String) r10, (java.lang.String) r3, (java.lang.String) r0)
        L_0x00f7:
            com.inmobi.media.h6 r0 = com.inmobi.media.C5841h6.LPStartFailed
            r2 = 3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            com.inmobi.media.n6 r4 = com.inmobi.media.C5856i6.a(r0, r14, r1)
            com.inmobi.media.C5901l6.a((com.inmobi.media.C5841h6) r0, (com.inmobi.media.C6017t6) r12, (java.lang.Integer) r3, (kotlin.jvm.functions.Function2) r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5946o6.d(java.lang.String, java.lang.String, java.lang.String, com.inmobi.media.t6):int");
    }

    /* JADX WARNING: type inference failed for: r3v3, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    public final void e(String str, String str2, String str3, C6017t6 t6Var) {
        try {
            C6055w2.a(this.a, str2, (Aa) this.e, "openExternal");
            C5841h6 h6Var = C5841h6.LPStartSuccess;
            C5901l6.a(h6Var, t6Var, (Integer) null, (Function2) C5856i6.a(h6Var, "funnelState", this));
            c("openExternal", str, str2);
        } catch (URISyntaxException e2) {
            a(this, str, str2, str3, t6Var, e2);
        } catch (ActivityNotFoundException e3) {
            a(this, str, str2, str3, t6Var, e3);
        } catch (NullPointerException e4) {
            a(this, str, str2, str3, t6Var, e4);
        } catch (Exception e5) {
            C5841h6 h6Var2 = C5841h6.LPBrowserOpenFailed;
            C5901l6.a(h6Var2, t6Var, (Integer) 9, (Function2) C5856i6.a(h6Var2, "funnelState", this));
            Ra ra = this.d;
            if (ra != null) {
                ra.a.a(str, "Unexpected error", "openExternal");
            }
            I6.a((byte) 1, "o6", "Could not open URL SDK encountered an unexpected error");
            C5810f5 f5Var = this.g;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("o6", Ed.a(e5, C5871j6.a("o6", "TAG", "SDK encountered unexpected error in handling openExternal() request from creative ")));
            }
        }
    }

    public final void c(String str, String str2, String str3) {
        Ra ra = this.d;
        if (ra != null) {
            ra.a.getListener().a();
        }
        Ra ra2 = this.d;
        if (ra2 != null) {
            Ya.a(ra2.a, str, str2, str3);
        }
    }

    public final void b(String str, String str2, String str3) {
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("o6", str + " called with invalid url (" + str3 + ')');
        }
        Ra ra = this.d;
        if (ra != null) {
            ra.a.a(str2, "Invalid URL", str);
        }
    }

    /* JADX WARNING: type inference failed for: r14v0 */
    /* JADX WARNING: type inference failed for: r2v5, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    /* JADX WARNING: type inference failed for: r2v6, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    /* JADX WARNING: type inference failed for: r14v5 */
    /* JADX WARNING: type inference failed for: r7v1, types: [com.inmobi.media.Aa] */
    /* JADX WARNING: type inference failed for: r14v7 */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0053, code lost:
        if (a(r20, r21, r22, r23).a == 1) goto L_0x003e;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0114 A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0116  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int a(java.lang.String r20, java.lang.String r21, java.lang.String r22, com.inmobi.media.C6017t6 r23, com.inmobi.media.C5822g2 r24) {
        /*
            r19 = this;
            r1 = r19
            r10 = r20
            r11 = r22
            r12 = r23
            java.lang.String r0 = "api"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r0)
            r14 = 1
            java.lang.String r15 = "funnelState"
            if (r11 == 0) goto L_0x0018
            int r0 = r22.length()
            if (r0 != 0) goto L_0x001b
        L_0x0018:
            r2 = r14
            goto L_0x0170
        L_0x001b:
            android.net.Uri r16 = android.net.Uri.parse(r22)
            java.lang.String r0 = r16.getScheme()
            r17 = 4
            if (r0 == 0) goto L_0x015e
            int r0 = r0.length()
            if (r0 != 0) goto L_0x002f
            goto L_0x015e
        L_0x002f:
            java.lang.String r0 = r16.getScheme()
            java.lang.String r2 = "inmobinativebrowser"
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r2)
            if (r0 == 0) goto L_0x0041
            r19.b(r20, r21, r22, r23)
        L_0x003e:
            r13 = 2
            goto L_0x015d
        L_0x0041:
            java.lang.String r0 = r16.getScheme()
            java.lang.String r2 = "inmobideeplink"
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r2)
            if (r0 == 0) goto L_0x0056
            com.inmobi.media.m6 r0 = r19.a(r20, r21, r22, r23)
            int r0 = r0.a
            if (r0 != r14) goto L_0x0141
            goto L_0x003e
        L_0x0056:
            android.content.Context r0 = r1.a
            com.inmobi.media.V1 r2 = r1.e
            com.inmobi.media.f5 r3 = r1.g
            boolean r0 = com.inmobi.media.C5866j1.a(r0, r11, r2, r10, r3)
            java.lang.String r9 = "EX_NATIVE"
            r8 = 0
            if (r0 == 0) goto L_0x0077
            r19.c(r20, r21, r22)
            if (r12 != 0) goto L_0x006b
            goto L_0x006d
        L_0x006b:
            r12.g = r9
        L_0x006d:
            com.inmobi.media.h6 r0 = com.inmobi.media.C5841h6.LPStartSuccess
            com.inmobi.media.n6 r2 = com.inmobi.media.C5856i6.a(r0, r15, r1)
            com.inmobi.media.C5901l6.a((com.inmobi.media.C5841h6) r0, (com.inmobi.media.C6017t6) r12, (java.lang.Integer) r8, (kotlin.jvm.functions.Function2) r2)
            goto L_0x003e
        L_0x0077:
            boolean r0 = com.inmobi.media.C6055w2.a((android.net.Uri) r16)
            java.lang.String r7 = "o6"
            if (r0 == 0) goto L_0x00f6
            java.lang.String r0 = "Partial tabs not supported: packageName - "
            com.inmobi.media.p6 r2 = r1.f4549b     // Catch:{ Exception -> 0x00da }
            boolean r2 = r2.d     // Catch:{ Exception -> 0x00da }
            if (r2 == 0) goto L_0x00f6
            if (r24 == 0) goto L_0x00f6
            android.content.Context r2 = r1.a     // Catch:{ Exception -> 0x00da }
            java.lang.String r2 = com.inmobi.media.C6000s3.a(r2)     // Catch:{ Exception -> 0x00da }
            if (r2 == 0) goto L_0x00de
            byte r3 = com.inmobi.media.N3.g()     // Catch:{ Error | Exception -> 0x00de }
            com.inmobi.media.I9 r3 = com.inmobi.media.J9.a((byte) r3)     // Catch:{ Error | Exception -> 0x00de }
            boolean r3 = com.inmobi.media.J9.b(r3)     // Catch:{ Error | Exception -> 0x00de }
            java.lang.Class<oOOO0O0O.o000oOoO.OooO0o> r4 = oOOO0O0O.o000oOoO.C1656OooO0o.class
            if (r3 == 0) goto L_0x00ad
            java.lang.String r3 = "OooO0OO"
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch:{ Error | Exception -> 0x00de }
            java.lang.Class[] r5 = new java.lang.Class[]{r5}     // Catch:{ Error | Exception -> 0x00de }
            r4.getDeclaredMethod(r3, r5)     // Catch:{ Error | Exception -> 0x00de }
            goto L_0x00b8
        L_0x00ad:
            java.lang.String r3 = "OooO00o"
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch:{ Error | Exception -> 0x00de }
            java.lang.Class[] r5 = new java.lang.Class[]{r5}     // Catch:{ Error | Exception -> 0x00de }
            r4.getDeclaredMethod(r3, r5)     // Catch:{ Error | Exception -> 0x00de }
        L_0x00b8:
            com.inmobi.media.h2 r0 = new com.inmobi.media.h2     // Catch:{ Exception -> 0x00da }
            android.content.Context r5 = r1.a     // Catch:{ Exception -> 0x00da }
            com.inmobi.media.c2 r6 = r1.c     // Catch:{ Exception -> 0x00da }
            com.inmobi.media.V1 r4 = r1.e     // Catch:{ Exception -> 0x00da }
            r2 = r0
            r3 = r22
            r18 = r4
            r4 = r24
            r13 = r7
            r7 = r18
            r8 = r23
            r14 = r9
            r9 = r20
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x00d8 }
            r0.a()     // Catch:{ Exception -> 0x00d8 }
            r13 = 5
            goto L_0x015d
        L_0x00d8:
            r0 = move-exception
            goto L_0x00f9
        L_0x00da:
            r0 = move-exception
            r13 = r7
            r14 = r9
            goto L_0x00f9
        L_0x00de:
            r13 = r7
            r14 = r9
            com.inmobi.media.f5 r3 = r1.g     // Catch:{ Exception -> 0x00d8 }
            if (r3 == 0) goto L_0x010e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00d8 }
            r4.<init>(r0)     // Catch:{ Exception -> 0x00d8 }
            r4.append(r2)     // Catch:{ Exception -> 0x00d8 }
            java.lang.String r0 = r4.toString()     // Catch:{ Exception -> 0x00d8 }
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3     // Catch:{ Exception -> 0x00d8 }
            r3.c(r13, r0)     // Catch:{ Exception -> 0x00d8 }
            goto L_0x010e
        L_0x00f6:
            r13 = r7
            r14 = r9
            goto L_0x010e
        L_0x00f9:
            com.inmobi.media.f5 r2 = r1.g
            if (r2 == 0) goto L_0x010e
            java.lang.String r3 = "TAG"
            java.lang.String r4 = "Error while opening partial tab: "
            java.lang.StringBuilder r3 = com.inmobi.media.C5871j6.a(r13, r3, r4)
            java.lang.String r0 = com.inmobi.media.Ed.a(r0, r3)
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2
            r2.c(r13, r0)
        L_0x010e:
            boolean r0 = com.inmobi.media.C6055w2.a((android.net.Uri) r16)
            if (r0 == 0) goto L_0x0116
            r13 = 3
            goto L_0x015d
        L_0x0116:
            android.content.Context r0 = r1.a
            com.inmobi.media.V1 r2 = r1.e
            com.inmobi.media.f5 r3 = r1.g
            int r0 = com.inmobi.media.C6070x3.a(r0, r11, r2, r10, r3)
            if (r12 != 0) goto L_0x0123
            goto L_0x0125
        L_0x0123:
            r12.g = r14
        L_0x0125:
            if (r0 == 0) goto L_0x012a
            r2 = 1
            if (r0 != r2) goto L_0x012c
        L_0x012a:
            r3 = 0
            goto L_0x0144
        L_0x012c:
            com.inmobi.media.f5 r0 = r1.g
            if (r0 == 0) goto L_0x0137
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            java.lang.String r2 = "CustomExpand handling failed"
            r0.b(r13, r2)
        L_0x0137:
            com.inmobi.media.h6 r0 = com.inmobi.media.C5841h6.LPCompleteFailed
            com.inmobi.media.n6 r2 = com.inmobi.media.C5856i6.a(r0, r15, r1)
            r3 = 0
            com.inmobi.media.C5901l6.a((com.inmobi.media.C5841h6) r0, (com.inmobi.media.C6017t6) r12, (java.lang.Integer) r3, (kotlin.jvm.functions.Function2) r2)
        L_0x0141:
            r13 = r17
            goto L_0x015d
        L_0x0144:
            r19.c(r20, r21, r22)
            com.inmobi.media.h6 r0 = com.inmobi.media.C5841h6.LPStartSuccess
            com.inmobi.media.n6 r2 = com.inmobi.media.C5856i6.a(r0, r15, r1)
            com.inmobi.media.C5901l6.a((com.inmobi.media.C5841h6) r0, (com.inmobi.media.C6017t6) r12, (java.lang.Integer) r3, (kotlin.jvm.functions.Function2) r2)
            com.inmobi.media.f5 r0 = r1.g
            if (r0 == 0) goto L_0x003e
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            java.lang.String r2 = "Deeplink url handled successfully"
            r0.c(r13, r2)
            goto L_0x003e
        L_0x015d:
            return r13
        L_0x015e:
            r19.b(r20, r21, r22)
            com.inmobi.media.h6 r0 = com.inmobi.media.C5841h6.LPStartFailed
            java.lang.Integer r2 = java.lang.Integer.valueOf(r17)
            com.inmobi.media.n6 r3 = com.inmobi.media.C5856i6.a(r0, r15, r1)
            com.inmobi.media.C5901l6.a((com.inmobi.media.C5841h6) r0, (com.inmobi.media.C6017t6) r12, (java.lang.Integer) r2, (kotlin.jvm.functions.Function2) r3)
            r2 = 1
            return r2
        L_0x0170:
            r19.b(r20, r21, r22)
            com.inmobi.media.h6 r0 = com.inmobi.media.C5841h6.LPStartFailed
            r3 = 2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.inmobi.media.n6 r4 = com.inmobi.media.C5856i6.a(r0, r15, r1)
            com.inmobi.media.C5901l6.a((com.inmobi.media.C5841h6) r0, (com.inmobi.media.C6017t6) r12, (java.lang.Integer) r3, (kotlin.jvm.functions.Function2) r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5946o6.a(java.lang.String, java.lang.String, java.lang.String, com.inmobi.media.t6, com.inmobi.media.g2):int");
    }

    public final C5916m6 a(String str, String str2, String str3, C6017t6 t6Var) {
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("o6", "In processInMobiDeepLinkScheme");
        }
        Uri parse = Uri.parse(str3);
        int a2 = a(str, parse.getQueryParameter("primaryUrl"), parse.getQueryParameter("primaryTrackingUrl"));
        if (a2 == 0 || a2 == 1) {
            C5810f5 f5Var2 = this.g;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).c("o6", "InMobiDeepLinkScheme Primary Url handled successfully");
            }
            if (t6Var != null) {
                t6Var.g = "EX_NATIVE";
            }
            C5841h6 h6Var = C5841h6.LPStartSuccess;
            C5901l6.a(h6Var, t6Var, (Integer) null, (Function2) C5856i6.a(h6Var, "funnelState", this));
            c(str, str2, str3);
            return new C5916m6(1);
        }
        int a3 = a(str, parse.getQueryParameter("fallbackUrl"), parse.getQueryParameter("fallbackTrackingUrl"));
        if (t6Var != null) {
            t6Var.g = "EX_NATIVE";
        }
        if (a3 == 0 || a3 == 1) {
            C5810f5 f5Var3 = this.g;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).c("o6", "InMobiDeepLinkScheme Fallback Url handled successfully");
            }
            C5841h6 h6Var2 = C5841h6.LPStartSuccess;
            C5901l6.a(h6Var2, t6Var, (Integer) null, (Function2) C5856i6.a(h6Var2, "funnelState", this));
            c(str, str2, str3);
            return new C5916m6(1);
        }
        Ra ra = this.d;
        if (ra != null) {
            ra.a.a(str2, "Invalid URL", str);
        }
        C5810f5 f5Var4 = this.g;
        if (f5Var4 != null) {
            ((C5825g5) f5Var4).c("o6", "InMobiDeepLinkScheme Fallback Url handling failed");
        }
        C5841h6 h6Var3 = C5841h6.LPBrowserOpenFailed;
        C5901l6.a(h6Var3, t6Var, Integer.valueOf(a3), (Function2) C5856i6.a(h6Var3, "funnelState", this));
        return new C5916m6(2, Integer.valueOf(a3));
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    public final int a(String str, String str2, String str3) {
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("o6", OooOOO0.OooO0O0("inMobiDeepLinkSchemeUrlHandled - url - ", str2, " trackingUrl ", str3));
        }
        if (str2 == null || str2.length() == 0) {
            C5810f5 f5Var2 = this.g;
            if (f5Var2 == null) {
                return 2;
            }
            ((C5825g5) f5Var2).b("o6", "InMobiDeepLinkScheme url is Empty or null");
            return 2;
        }
        int a2 = C6070x3.a(this.a, str2, this.e, str, this.g);
        if (a2 == 0 || a2 == 1) {
            if (C6083y2.a(str3)) {
                C6027u2 u2Var = C6027u2.a;
                C8255OooO0o0.OooOO0(str3);
                u2Var.a(str3, true, this.g);
            } else {
                C5810f5 f5Var3 = this.g;
                if (f5Var3 != null) {
                    ((C5825g5) f5Var3).b("o6", "InMobiDeepLinkScheme scheme tracking url handling is invalid ");
                }
            }
            C5810f5 f5Var4 = this.g;
            if (f5Var4 != null) {
                ((C5825g5) f5Var4).c("o6", "InMobiDeepLinkScheme scheme applink/http url handled successfully");
            }
            return 0;
        }
        C5810f5 f5Var5 = this.g;
        if (f5Var5 == null) {
            return a2;
        }
        ((C5825g5) f5Var5).c("o6", "InMobiDeepLinkScheme scheme applink/http url handling failed");
        return a2;
    }

    /* JADX WARNING: type inference failed for: r9v0, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    /* JADX WARNING: type inference failed for: r4v8, types: [com.inmobi.media.V1, com.inmobi.media.Aa] */
    public final int a(String str, String str2, C6017t6 t6Var) {
        C6017t6 t6Var2;
        String str3 = str;
        String str4 = str2;
        C6017t6 t6Var3 = t6Var;
        C8255OooO0o0.OooOOO0(str3, "url");
        C8255OooO0o0.OooOOO0(str4, "api");
        if (t6Var3 != null) {
            t6Var3.g = "IN_CUSTOM";
        }
        if (str.length() == 0) {
            C5810f5 f5Var = this.g;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("o6", "processOpenEmbeddedRequest failed due to empty URL");
            }
            C5841h6 h6Var = C5841h6.LPStartFailed;
            C5901l6.a(h6Var, t6Var3, (Integer) null, (Function2) C5856i6.a(h6Var, "funnelState", this));
            return 2;
        } else if (C5866j1.a(this.a, str3, this.e, str4, this.g)) {
            return 0;
        } else {
            Uri parse = Uri.parse(str);
            C8255OooO0o0.OooOO0o(parse, "parse(...)");
            if (C6055w2.a(parse)) {
                Intent intent = new Intent(this.a, InMobiAdActivity.class);
                intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 100);
                intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.IN_APP_BROWSER_URL", str3);
                intent.putExtra("viewTouchTimestamp", this.e.getViewTouchTimestamp());
                if (t6Var3 != null) {
                    C6031u6 u6Var = t6Var3.a;
                    String str5 = t6Var3.f4568b;
                    int i2 = t6Var3.c;
                    long j = t6Var3.d;
                    C8255OooO0o0.OooOOO0(u6Var, "landingPageTelemetryMetaData");
                    C8255OooO0o0.OooOOO0(str5, "urlType");
                    t6Var2 = new C6017t6(u6Var, str5, i2, j);
                    C5841h6 h6Var2 = C5841h6.LPClickStart;
                    t6Var2.f = 2;
                    Unit unit = Unit.INSTANCE;
                } else {
                    t6Var2 = null;
                }
                intent.putExtra("lpTelemetryControlInfo", t6Var2);
                C5810f5 f5Var2 = this.g;
                if (f5Var2 != null) {
                    String cWbN6pumKk = OooOOO0.cWbN6pumKk("toString(...)");
                    HashMap hashMap = S4.a;
                    S4.a.put(cWbN6pumKk, new WeakReference(f5Var2));
                    intent.putExtra("loggerCacheKey", cWbN6pumKk);
                }
                Ra ra = this.d;
                if (ra != null) {
                    intent.putExtra("creativeId", ra.a.getCreativeId());
                    intent.putExtra("impressionId", ra.a.getImpressionId());
                    intent.putExtra(d9.j, ra.a.getPlacementId());
                    SparseArray sparseArray = InMobiAdActivity.k;
                    Ya ya = ra.a;
                    InMobiAdActivity.l = ya;
                    Kb.a.a(ya.getContainerContext(), intent);
                }
                C5841h6 h6Var3 = C5841h6.LPStartSuccess;
                C5901l6.a(h6Var3, t6Var3, (Integer) null, (Function2) C5856i6.a(h6Var3, "funnelState", this));
                Ra ra2 = this.d;
                if (ra2 != null) {
                    Ya.a(ra2.a, (String) null, (String) null, str3);
                }
                return 1;
            }
            C5810f5 f5Var3 = this.g;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).b("o6", "Embedded request unable to handle ".concat(str3));
            }
            return 10;
        }
    }

    public static final void a(C5946o6 o6Var, String str, String str2, String str3, C6017t6 t6Var, Exception exc) {
        C5810f5 f5Var = o6Var.g;
        if (f5Var != null) {
            ((C5825g5) f5Var).b("o6", Ed.a(exc, C5871j6.a("o6", "TAG", "Error message in processing openExternal: ")));
        }
        Ra ra = o6Var.d;
        if (ra != null) {
            StringBuilder sb = new StringBuilder("Cannot resolve URI (");
            try {
                String encode = URLEncoder.encode(str2, C.UTF8_NAME);
                C8255OooO0o0.OooOO0(encode);
                str2 = encode;
            } catch (UnsupportedEncodingException unused) {
            }
            sb.append(str2);
            sb.append(')');
            String sb2 = sb.toString();
            C8255OooO0o0.OooOOO0(sb2, "message");
            ra.a.a(str, sb2, "openExternal");
        }
        if (str3 != null) {
            o6Var.e(str, str3, (String) null, t6Var);
        }
    }
}
