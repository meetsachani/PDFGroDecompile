package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.LegacyMediaDownloader$downloadMedia$2", f = "LegacyMediaDownloader.kt", l = {42, 52, 63, 63}, m = "invokeSuspend")
public final class d$a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super cWbN6pumKk>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6481b;
    public int c;
    public final /* synthetic */ Wja3o2vx62 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ File f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d$a(Wja3o2vx62 wja3o2vx62, String str, File file, C9872eyd3OXAZgV<? super d$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.d = wja3o2vx62;
        this.e = str;
        this.f = file;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super cWbN6pumKk> eyd3oxazgv) {
        return ((d$a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new d$a(this.d, this.e, this.f, eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0027, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0049, code lost:
        r8 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x01b1, code lost:
        r4 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x01b6, code lost:
        r2 = com.moloco.sdk.internal.MolocoLogger.INSTANCE;
        r1.d.getClass();
        com.moloco.sdk.internal.MolocoLogger.error$default(r2, "LegacyMediaDownloader", "Failed to fetch media from url: " + r1.e, r0, false, 8, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:?, code lost:
        return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.OooO00o.HISPj7KHQ7(r0);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:14:0x0038, B:32:0x008a] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:18:0x0041, B:32:0x008a] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:7:0x0020, B:32:0x008a] */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027 A[ExcHandler: Exception (r0v20 'e' java.lang.Exception A[CUSTOM_DECLARE]), Splitter:B:32:0x008a] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0115 A[Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0142 A[Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0168 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0169  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x01e0  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x01e3  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x01ea  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x020c  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r20) {
        /*
            r19 = this;
            r1 = r19
            java.lang.String r0 = "Downloaded full response: "
            java.lang.String r2 = "Fetching asset from network: "
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r1.c
            r5 = 4
            r6 = 3
            r7 = 2
            r8 = 1
            java.lang.String r9 = "Failed to fetch media from url: "
            if (r4 == 0) goto L_0x0055
            if (r4 == r8) goto L_0x004c
            if (r4 == r7) goto L_0x003f
            if (r4 == r6) goto L_0x0032
            if (r4 != r5) goto L_0x002a
            int r2 = r1.a
            java.lang.Object r3 = r1.f6481b
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r3 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r20)     // Catch:{ TimeoutCancellationException -> 0x01b1, Exception -> 0x0027 }
            r4 = r20
            goto L_0x016b
        L_0x0027:
            r0 = move-exception
            goto L_0x01b6
        L_0x002a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0032:
            int r8 = r1.a
            java.lang.Object r2 = r1.f6481b
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r2 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r20)     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            r4 = r20
            goto L_0x014f
        L_0x003f:
            int r2 = r1.a
            kotlin.Wja3o2vx62.Wja3o2vx62(r20)     // Catch:{ TimeoutCancellationException -> 0x0049, Exception -> 0x0027 }
            r4 = r2
            r2 = r20
            goto L_0x00c5
        L_0x0049:
            r8 = r2
            goto L_0x01b4
        L_0x004c:
            int r2 = r1.a
            kotlin.Wja3o2vx62.Wja3o2vx62(r20)     // Catch:{ TimeoutCancellationException -> 0x0049, Exception -> 0x0027 }
            r4 = r2
            r2 = r20
            goto L_0x008a
        L_0x0055:
            kotlin.Wja3o2vx62.Wja3o2vx62(r20)
            r4 = 0
            com.moloco.sdk.internal.MolocoLogger r10 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ TimeoutCancellationException -> 0x01da, Exception -> 0x0027 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.Wja3o2vx62 r11 = r1.d     // Catch:{ TimeoutCancellationException -> 0x01da, Exception -> 0x0027 }
            r11.getClass()     // Catch:{ TimeoutCancellationException -> 0x01da, Exception -> 0x0027 }
            java.lang.String r11 = "LegacyMediaDownloader"
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ TimeoutCancellationException -> 0x01da, Exception -> 0x0027 }
            r12.<init>(r2)     // Catch:{ TimeoutCancellationException -> 0x01da, Exception -> 0x0027 }
            java.lang.String r2 = r1.e     // Catch:{ TimeoutCancellationException -> 0x01da, Exception -> 0x0027 }
            r12.append(r2)     // Catch:{ TimeoutCancellationException -> 0x01da, Exception -> 0x0027 }
            java.lang.String r12 = r12.toString()     // Catch:{ TimeoutCancellationException -> 0x01da, Exception -> 0x0027 }
            r13 = 0
            r14 = 0
            r15 = 12
            r16 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r10, r11, r12, r13, r14, r15, r16)     // Catch:{ TimeoutCancellationException -> 0x01da, Exception -> 0x0027 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.Wja3o2vx62 r2 = r1.d     // Catch:{ TimeoutCancellationException -> 0x01da, Exception -> 0x0027 }
            com.moloco.sdk.internal.services.OooOOO r2 = r2.HISPj7KHQ7     // Catch:{ TimeoutCancellationException -> 0x01da, Exception -> 0x0027 }
            r1.a = r4     // Catch:{ TimeoutCancellationException -> 0x01da, Exception -> 0x0027 }
            r1.c = r8     // Catch:{ TimeoutCancellationException -> 0x01da, Exception -> 0x0027 }
            r10 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r2 = r2.HISPj7KHQ7(r10, r1)     // Catch:{ TimeoutCancellationException -> 0x01da, Exception -> 0x0027 }
            if (r2 != r3) goto L_0x008a
            return r3
        L_0x008a:
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ TimeoutCancellationException -> 0x01b3, Exception -> 0x0027 }
            boolean r2 = r2.booleanValue()     // Catch:{ TimeoutCancellationException -> 0x01b3, Exception -> 0x0027 }
            if (r2 != 0) goto L_0x0095
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.OooO0o0     // Catch:{ TimeoutCancellationException -> 0x01b3, Exception -> 0x0027 }
            return r0
        L_0x0095:
            java.io.File r2 = r1.f     // Catch:{ TimeoutCancellationException -> 0x01b3, Exception -> 0x0027 }
            boolean r2 = r2.exists()     // Catch:{ TimeoutCancellationException -> 0x01b3, Exception -> 0x0027 }
            if (r2 == 0) goto L_0x00b6
            com.moloco.sdk.internal.MolocoLogger r10 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ TimeoutCancellationException -> 0x01b3, Exception -> 0x0027 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.Wja3o2vx62 r2 = r1.d     // Catch:{ TimeoutCancellationException -> 0x01b3, Exception -> 0x0027 }
            r2.getClass()     // Catch:{ TimeoutCancellationException -> 0x01b3, Exception -> 0x0027 }
            java.lang.String r11 = "LegacyMediaDownloader"
            java.lang.String r12 = "Deleting existing file and re-downloading it"
            r13 = 0
            r14 = 0
            r15 = 12
            r16 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r10, r11, r12, r13, r14, r15, r16)     // Catch:{ TimeoutCancellationException -> 0x01b3, Exception -> 0x0027 }
            java.io.File r2 = r1.f     // Catch:{ TimeoutCancellationException -> 0x01b3, Exception -> 0x0027 }
            r2.delete()     // Catch:{ TimeoutCancellationException -> 0x01b3, Exception -> 0x0027 }
        L_0x00b6:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.Wja3o2vx62 r2 = r1.d     // Catch:{ TimeoutCancellationException -> 0x01b3, Exception -> 0x0027 }
            java.lang.String r10 = r1.e     // Catch:{ TimeoutCancellationException -> 0x01b3, Exception -> 0x0027 }
            r1.a = r4     // Catch:{ TimeoutCancellationException -> 0x01b3, Exception -> 0x0027 }
            r1.c = r7     // Catch:{ TimeoutCancellationException -> 0x01b3, Exception -> 0x0027 }
            java.lang.Object r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.Wja3o2vx62.HISPj7KHQ7(r2, r10, r1)     // Catch:{ TimeoutCancellationException -> 0x01b3, Exception -> 0x0027 }
            if (r2 != r3) goto L_0x00c5
            return r3
        L_0x00c5:
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r2 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r2     // Catch:{ TimeoutCancellationException -> 0x01b3, Exception -> 0x0027 }
            oOOO0O0O.oO0O0O.OooOOOO r4 = r2.R7N8DF4OVS()     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            int r4 = r4.OooO0oo()     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            r7 = 400(0x190, float:5.6E-43)
            java.lang.String r10 = ", status: "
            r11 = 500(0x1f4, float:7.0E-43)
            if (r7 > r4) goto L_0x0107
            if (r4 >= r11) goto L_0x0107
            com.moloco.sdk.internal.MolocoLogger r12 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.Wja3o2vx62 r0 = r1.d     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            r0.getClass()     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            java.lang.String r13 = "LegacyMediaDownloader"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            r0.<init>(r9)     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            java.lang.String r3 = r1.e     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            r0.append(r3)     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            r0.append(r10)     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            oOOO0O0O.oO0O0O.OooOOOO r2 = r2.R7N8DF4OVS()     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            r0.append(r2)     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            java.lang.String r14 = r0.toString()     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            r15 = 0
            r16 = 0
            r17 = 12
            r18 = 0
            com.moloco.sdk.internal.MolocoLogger.error$default(r12, r13, r14, r15, r16, r17, r18)     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.BsUTWEAMAI     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            return r0
        L_0x0107:
            oOOO0O0O.oO0O0O.OooOOOO r4 = r2.R7N8DF4OVS()     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            int r4 = r4.OooO0oo()     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            if (r11 > r4) goto L_0x0142
            r7 = 600(0x258, float:8.41E-43)
            if (r4 >= r7) goto L_0x0142
            com.moloco.sdk.internal.MolocoLogger r11 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.Wja3o2vx62 r0 = r1.d     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            r0.getClass()     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            java.lang.String r12 = "LegacyMediaDownloader"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            r0.<init>(r9)     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            java.lang.String r3 = r1.e     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            r0.append(r3)     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            r0.append(r10)     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            oOOO0O0O.oO0O0O.OooOOOO r2 = r2.R7N8DF4OVS()     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            r0.append(r2)     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            java.lang.String r13 = r0.toString()     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            r14 = 0
            r15 = 0
            r16 = 12
            r17 = 0
            com.moloco.sdk.internal.MolocoLogger.error$default(r11, r12, r13, r14, r15, r16, r17)     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.SJowARcXwM     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            return r0
        L_0x0142:
            r1.f6481b = r2     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            r1.a = r8     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            r1.c = r6     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            java.lang.Object r4 = io.ktor.client.statement.HISPj7KHQ7.HISPj7KHQ7(r2, r1)     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            if (r4 != r3) goto L_0x014f
            return r3
        L_0x014f:
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r4 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r4     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            java.io.File r6 = r1.f     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            oOOO0O0O.oO0O0oo0.Wja3o2vx62 r6 = io.ktor.util.cio.HISPj7KHQ7.HISPj7KHQ7(r6)     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            r1.f6481b = r2     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            r1.a = r8     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            r1.c = r5     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            r10 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.Object r4 = io.ktor.utils.io.DxDJysLV5r.DxDJysLV5r(r4, r6, r10, r1)     // Catch:{ TimeoutCancellationException -> 0x01b4, Exception -> 0x0027 }
            if (r4 != r3) goto L_0x0169
            return r3
        L_0x0169:
            r3 = r2
            r2 = r8
        L_0x016b:
            java.lang.Number r4 = (java.lang.Number) r4     // Catch:{ TimeoutCancellationException -> 0x01b1, Exception -> 0x0027 }
            long r4 = r4.longValue()     // Catch:{ TimeoutCancellationException -> 0x01b1, Exception -> 0x0027 }
            com.moloco.sdk.internal.MolocoLogger r10 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ TimeoutCancellationException -> 0x01b1, Exception -> 0x0027 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.Wja3o2vx62 r6 = r1.d     // Catch:{ TimeoutCancellationException -> 0x01b1, Exception -> 0x0027 }
            r6.getClass()     // Catch:{ TimeoutCancellationException -> 0x01b1, Exception -> 0x0027 }
            java.lang.String r11 = "LegacyMediaDownloader"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ TimeoutCancellationException -> 0x01b1, Exception -> 0x0027 }
            r6.<init>(r0)     // Catch:{ TimeoutCancellationException -> 0x01b1, Exception -> 0x0027 }
            java.lang.Long r0 = oOOO0O0O.o0ooO00o.C6676OooO0o.o000oOoO(r3)     // Catch:{ TimeoutCancellationException -> 0x01b1, Exception -> 0x0027 }
            r6.append(r0)     // Catch:{ TimeoutCancellationException -> 0x01b1, Exception -> 0x0027 }
            java.lang.String r0 = " and saved to disk: "
            r6.append(r0)     // Catch:{ TimeoutCancellationException -> 0x01b1, Exception -> 0x0027 }
            r6.append(r4)     // Catch:{ TimeoutCancellationException -> 0x01b1, Exception -> 0x0027 }
            java.lang.String r0 = " bytes, file size: "
            r6.append(r0)     // Catch:{ TimeoutCancellationException -> 0x01b1, Exception -> 0x0027 }
            java.io.File r0 = r1.f     // Catch:{ TimeoutCancellationException -> 0x01b1, Exception -> 0x0027 }
            long r3 = r0.length()     // Catch:{ TimeoutCancellationException -> 0x01b1, Exception -> 0x0027 }
            r6.append(r3)     // Catch:{ TimeoutCancellationException -> 0x01b1, Exception -> 0x0027 }
            java.lang.String r12 = r6.toString()     // Catch:{ TimeoutCancellationException -> 0x01b1, Exception -> 0x0027 }
            r13 = 0
            r14 = 0
            r15 = 12
            r16 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r10, r11, r12, r13, r14, r15, r16)     // Catch:{ TimeoutCancellationException -> 0x01b1, Exception -> 0x0027 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.R7N8DF4OVS r0 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.R7N8DF4OVS     // Catch:{ TimeoutCancellationException -> 0x01b1, Exception -> 0x0027 }
            java.io.File r3 = r1.f     // Catch:{ TimeoutCancellationException -> 0x01b1, Exception -> 0x0027 }
            r0.<init>(r3)     // Catch:{ TimeoutCancellationException -> 0x01b1, Exception -> 0x0027 }
            goto L_0x01d9
        L_0x01b1:
            r4 = r2
            goto L_0x01da
        L_0x01b3:
            r8 = r4
        L_0x01b4:
            r4 = r8
            goto L_0x01da
        L_0x01b6:
            com.moloco.sdk.internal.MolocoLogger r2 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.Wja3o2vx62 r3 = r1.d
            r3.getClass()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r9)
            java.lang.String r4 = r1.e
            r3.append(r4)
            java.lang.String r4 = r3.toString()
            java.lang.String r3 = "LegacyMediaDownloader"
            r6 = 0
            r7 = 8
            r8 = 0
            r5 = r0
            com.moloco.sdk.internal.MolocoLogger.error$default(r2, r3, r4, r5, r6, r7, r8)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.BsUTWEAMAI r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.OooO00o.HISPj7KHQ7(r0)
        L_0x01d9:
            return r0
        L_0x01da:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.Wja3o2vx62 r0 = r1.d
            com.moloco.sdk.internal.error.Wja3o2vx62 r0 = r0.Wja3o2vx62
            if (r4 == 0) goto L_0x01e3
            java.lang.String r2 = "HTTP_REQUEST_COMPLETE_TIMEOUT"
            goto L_0x01e5
        L_0x01e3:
            java.lang.String r2 = "HTTP_REQUEST_NOT_COMPLETE_TIMEOUT"
        L_0x01e5:
            r0.HISPj7KHQ7(r2, new com.moloco.sdk.internal.error.HISPj7KHQ7((java.lang.String) null))
            if (r4 == 0) goto L_0x020c
            com.moloco.sdk.internal.MolocoLogger r5 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.Wja3o2vx62 r0 = r1.d
            r0.getClass()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Timeout occurred after request had completed: "
            r0.<init>(r2)
            java.lang.String r2 = r1.e
            r0.append(r2)
            java.lang.String r7 = r0.toString()
            r8 = 0
            r9 = 0
            java.lang.String r6 = "LegacyMediaDownloader"
            r10 = 12
            r11 = 0
            com.moloco.sdk.internal.MolocoLogger.error$default(r5, r6, r7, r8, r9, r10, r11)
            goto L_0x022f
        L_0x020c:
            com.moloco.sdk.internal.MolocoLogger r12 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.Wja3o2vx62 r0 = r1.d
            r0.getClass()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Timeout occurred when still waiting for request to complete: "
            r0.<init>(r2)
            java.lang.String r2 = r1.e
            r0.append(r2)
            java.lang.String r14 = r0.toString()
            r15 = 0
            r16 = 0
            java.lang.String r13 = "LegacyMediaDownloader"
            r17 = 12
            r18 = 0
            com.moloco.sdk.internal.MolocoLogger.error$default(r12, r13, r14, r15, r16, r17, r18)
        L_0x022f:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.p r0 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.p
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.d$a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
