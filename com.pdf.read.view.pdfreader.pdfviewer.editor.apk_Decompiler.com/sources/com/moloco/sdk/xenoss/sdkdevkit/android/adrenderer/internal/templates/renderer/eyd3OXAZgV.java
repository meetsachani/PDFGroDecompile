package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.HISPj7KHQ7;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;

public final class eyd3OXAZgV implements C8510cWbN6pumKk {
    public final /* synthetic */ HISPj7KHQ7 o0000OO;
    public final /* synthetic */ DxDJysLV5r o0000OO0;

    public eyd3OXAZgV(DxDJysLV5r dxDJysLV5r, HISPj7KHQ7 hISPj7KHQ7) {
        this.o0000OO0 = dxDJysLV5r;
        this.o0000OO = hISPj7KHQ7;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00f7 A[Catch:{ Exception -> 0x003a }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002c  */
    /* renamed from: Wja3o2vx62 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object emit(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.g$a r18, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r19) {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            r2 = r19
            java.lang.String r3 = "Playlist item displaying event is MRAID, setting orientation to: "
            java.lang.String r4 = "Set playback: "
            boolean r5 = r2 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b$c$a$a
            if (r5 == 0) goto L_0x001d
            r5 = r2
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b$c$a$a r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b$c$a$a) r5
            int r6 = r5.e
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r6 & r7
            if (r8 == 0) goto L_0x001d
            int r6 = r6 - r7
            r5.e = r6
            goto L_0x0022
        L_0x001d:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b$c$a$a r5 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b$c$a$a
            r5.<init>(r1, r2)
        L_0x0022:
            java.lang.Object r2 = r5.c
            kotlin.coroutines.intrinsics.CoroutineSingletons r6 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r7 = r5.e
            r8 = 1
            r9 = 0
            if (r7 == 0) goto L_0x0046
            if (r7 != r8) goto L_0x003e
            java.lang.Object r0 = r5.f6538b
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.g$a r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.g$a) r0
            java.lang.Object r5 = r5.a
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.eyd3OXAZgV r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.eyd3OXAZgV) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)     // Catch:{ Exception -> 0x003a }
            goto L_0x0062
        L_0x003a:
            r0 = move-exception
            r5 = r0
            goto L_0x0115
        L_0x003e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0046:
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            int r2 = oOOO0O0O.oO0oOoO0.C8374OooOooO.HISPj7KHQ7     // Catch:{ Exception -> 0x003a }
            oOOO0O0O.oO0oOoO0.o00O0O r2 = oOOO0O0O.oO0oo00O.C8562OooO0oo.HISPj7KHQ7     // Catch:{ Exception -> 0x003a }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b$c$a$b r7 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b$c$a$b     // Catch:{ Exception -> 0x003a }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.DxDJysLV5r r10 = r1.o0000OO0     // Catch:{ Exception -> 0x003a }
            r7.<init>(r10, r0, r9)     // Catch:{ Exception -> 0x003a }
            r5.a = r1     // Catch:{ Exception -> 0x003a }
            r5.f6538b = r0     // Catch:{ Exception -> 0x003a }
            r5.e = r8     // Catch:{ Exception -> 0x003a }
            java.lang.Object r2 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r2, r7, r5)     // Catch:{ Exception -> 0x003a }
            if (r2 != r6) goto L_0x0061
            return r6
        L_0x0061:
            r5 = r1
        L_0x0062:
            com.moloco.sdk.internal.MolocoLogger r2 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ Exception -> 0x003a }
            java.lang.String r11 = "TemplateWebView"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003a }
            r6.<init>(r4)     // Catch:{ Exception -> 0x003a }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.DxDJysLV5r r4 = r5.o0000OO0     // Catch:{ Exception -> 0x003a }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.HISPj7KHQ7 r7 = r5.o0000OO
            android.webkit.WebSettings r4 = r4.getSettings()     // Catch:{ Exception -> 0x003a }
            boolean r4 = r4.getMediaPlaybackRequiresUserGesture()     // Catch:{ Exception -> 0x003a }
            r6.append(r4)     // Catch:{ Exception -> 0x003a }
            java.lang.String r12 = r6.toString()     // Catch:{ Exception -> 0x003a }
            r13 = 0
            r14 = 0
            r15 = 12
            r16 = 0
            r10 = r2
            com.moloco.sdk.internal.MolocoLogger.info$default(r10, r11, r12, r13, r14, r15, r16)     // Catch:{ Exception -> 0x003a }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.g$a r4 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.g$a.MRAID     // Catch:{ Exception -> 0x003a }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.DxDJysLV5r r5 = r5.o0000OO0
            if (r0 != r4) goto L_0x00f7
            java.lang.String r11 = "TemplateWebView"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003a }
            r0.<init>(r3)     // Catch:{ Exception -> 0x003a }
            r3 = r7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.Wja3o2vx62 r3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.Wja3o2vx62) r3     // Catch:{ Exception -> 0x003a }
            kotlinx.coroutines.flow.OooOo0o r3 = r3.OooO00o     // Catch:{ Exception -> 0x003a }
            java.lang.Object r3 = r3.getValue()     // Catch:{ Exception -> 0x003a }
            r0.append(r3)     // Catch:{ Exception -> 0x003a }
            java.lang.String r12 = r0.toString()     // Catch:{ Exception -> 0x003a }
            r13 = 0
            r14 = 0
            r15 = 12
            r16 = 0
            r10 = r2
            com.moloco.sdk.internal.MolocoLogger.info$default(r10, r11, r12, r13, r14, r15, r16)     // Catch:{ Exception -> 0x003a }
            kotlinx.coroutines.flow.OooOo0o r0 = r5.o0000OOo     // Catch:{ Exception -> 0x003a }
            r2 = r7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.Wja3o2vx62 r2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.Wja3o2vx62) r2     // Catch:{ Exception -> 0x003a }
            kotlinx.coroutines.flow.OooOo0o r2 = r2.OooO00o     // Catch:{ Exception -> 0x003a }
            java.lang.Object r2 = r2.getValue()     // Catch:{ Exception -> 0x003a }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO0oO r2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.C6929OooO0oO) r2     // Catch:{ Exception -> 0x003a }
            java.lang.String r3 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r3)     // Catch:{ Exception -> 0x003a }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.Wja3o2vx62 r4 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.Wja3o2vx62     // Catch:{ Exception -> 0x003a }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.p r5 = r2.eyd3OXAZgV     // Catch:{ Exception -> 0x003a }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r3)     // Catch:{ Exception -> 0x003a }
            int[] r3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooOO0.HISPj7KHQ7     // Catch:{ Exception -> 0x003a }
            int r5 = r5.ordinal()     // Catch:{ Exception -> 0x003a }
            r3 = r3[r5]     // Catch:{ Exception -> 0x003a }
            if (r3 == r8) goto L_0x00e4
            r5 = 2
            if (r3 == r5) goto L_0x00e1
            r5 = 3
            if (r3 != r5) goto L_0x00db
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a r3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a.None     // Catch:{ Exception -> 0x003a }
            goto L_0x00e6
        L_0x00db:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException     // Catch:{ Exception -> 0x003a }
            r0.<init>()     // Catch:{ Exception -> 0x003a }
            throw r0     // Catch:{ Exception -> 0x003a }
        L_0x00e1:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a r3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a.Landscape     // Catch:{ Exception -> 0x003a }
            goto L_0x00e6
        L_0x00e4:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a r3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a.Portrait     // Catch:{ Exception -> 0x003a }
        L_0x00e6:
            boolean r2 = r2.Wja3o2vx62     // Catch:{ Exception -> 0x003a }
            r4.<init>(r3, r2)     // Catch:{ Exception -> 0x003a }
            r0.getClass()     // Catch:{ Exception -> 0x003a }
            r0.OooO0o0(r9, r4)     // Catch:{ Exception -> 0x003a }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.Wja3o2vx62 r7 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.Wja3o2vx62) r7     // Catch:{ Exception -> 0x003a }
            r7.HISPj7KHQ7()     // Catch:{ Exception -> 0x003a }
            goto L_0x0122
        L_0x00f7:
            java.lang.String r11 = "TemplateWebView"
            java.lang.String r12 = "Playlist item displaying event is not MRAID, setting orientation to none"
            r13 = 0
            r14 = 0
            r15 = 12
            r16 = 0
            r10 = r2
            com.moloco.sdk.internal.MolocoLogger.info$default(r10, r11, r12, r13, r14, r15, r16)     // Catch:{ Exception -> 0x003a }
            kotlinx.coroutines.flow.OooOo0o r0 = r5.o0000OOo     // Catch:{ Exception -> 0x003a }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.Wja3o2vx62 r2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.Wja3o2vx62     // Catch:{ Exception -> 0x003a }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a r3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a.None     // Catch:{ Exception -> 0x003a }
            r2.<init>(r3, r8)     // Catch:{ Exception -> 0x003a }
            r0.getClass()     // Catch:{ Exception -> 0x003a }
            r0.OooO0o0(r9, r2)     // Catch:{ Exception -> 0x003a }
            goto L_0x0122
        L_0x0115:
            com.moloco.sdk.internal.MolocoLogger r2 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.String r4 = "Failed to access WebView settings"
            r6 = 0
            java.lang.String r3 = "TemplateWebView"
            r7 = 8
            r8 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r2, r3, r4, r5, r6, r7, r8)
        L_0x0122:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.eyd3OXAZgV.emit(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.g$a, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
