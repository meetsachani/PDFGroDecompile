package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.HISPj7KHQ7;
import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.ChunkedMediaDownloaderImpl$downloadMedia$2", f = "ChunkedMediaDownloader.kt", l = {94, 105, 137, 148}, m = "invokeSuspend")
public final class b$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super cWbN6pumKk>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public int f6478b;
    public int c;
    public int d;
    public long e;
    public Object f;
    public int g;
    public final /* synthetic */ HISPj7KHQ7 h;
    public final /* synthetic */ String i;
    public final /* synthetic */ File j;
    public final /* synthetic */ HISPj7KHQ7 k;
    public final /* synthetic */ String l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b$b(HISPj7KHQ7 hISPj7KHQ7, String str, File file, HISPj7KHQ7 hISPj7KHQ72, String str2, C9872eyd3OXAZgV<? super b$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.h = hISPj7KHQ7;
        this.i = str;
        this.j = file;
        this.k = hISPj7KHQ72;
        this.l = str2;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super cWbN6pumKk> eyd3oxazgv) {
        return ((b$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new b$b(this.h, this.i, this.j, this.k, this.l, eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x0384 A[Catch:{ Exception -> 0x0039 }] */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x03a5 A[Catch:{ Exception -> 0x0039 }] */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x03ab A[Catch:{ Exception -> 0x0039 }] */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x03c2 A[Catch:{ Exception -> 0x0039 }] */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x044b A[Catch:{ Exception -> 0x0039 }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0116 A[Catch:{ Exception -> 0x0039 }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x015c A[Catch:{ Exception -> 0x0039 }] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x017d A[Catch:{ Exception -> 0x0039 }] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x019e A[Catch:{ Exception -> 0x0039 }] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0239 A[Catch:{ Exception -> 0x0039 }] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r35) {
        /*
            r34 = this;
            r8 = r34
            java.lang.String r9 = "-"
            java.lang.String r10 = ": "
            java.lang.String r1 = "Previous tmpfile bytes: "
            java.lang.String r0 = "Fetching asset from network: "
            kotlin.coroutines.intrinsics.CoroutineSingletons r11 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r8.g
            r12 = 6
            r13 = 0
            r14 = 4
            r15 = 3
            java.lang.String r16 = "/"
            r7 = 2
            r6 = 1
            if (r2 == 0) goto L_0x0096
            if (r2 == r6) goto L_0x007c
            if (r2 == r7) goto L_0x0065
            if (r2 == r15) goto L_0x0045
            if (r2 != r14) goto L_0x003d
            int r0 = r8.c
            long r1 = r8.e
            int r3 = r8.f6478b
            int r4 = r8.a
            java.lang.Object r5 = r8.f
            java.lang.String r5 = (java.lang.String) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r35)     // Catch:{ Exception -> 0x0039 }
            r22 = r7
            r35 = r10
            r12 = r11
            r10 = r14
            r6 = r15
            r15 = r13
            goto L_0x0443
        L_0x0039:
            r0 = move-exception
            r4 = r0
            goto L_0x0456
        L_0x003d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0045:
            int r0 = r8.d
            long r1 = r8.e
            int r3 = r8.c
            int r4 = r8.f6478b
            int r5 = r8.a
            java.lang.Object r14 = r8.f
            java.lang.String r14 = (java.lang.String) r14
            kotlin.Wja3o2vx62.Wja3o2vx62(r35)     // Catch:{ Exception -> 0x0039 }
            r6 = r4
            r4 = r5
            r22 = r7
            r35 = r10
            r12 = r11
            r5 = r14
            r32 = r15
            r15 = r13
            r13 = r32
            goto L_0x0380
        L_0x0065:
            int r0 = r8.c
            long r1 = r8.e
            int r3 = r8.f6478b
            int r4 = r8.a
            java.lang.Object r5 = r8.f
            java.lang.String r5 = (java.lang.String) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r35)     // Catch:{ Exception -> 0x0039 }
            r13 = r1
            r15 = r6
            r22 = r7
            r1 = r35
            goto L_0x0228
        L_0x007c:
            int r0 = r8.c
            long r1 = r8.e
            int r3 = r8.f6478b
            int r4 = r8.a
            java.lang.Object r5 = r8.f
            java.lang.String r5 = (java.lang.String) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r35)     // Catch:{ Exception -> 0x0039 }
            r12 = r35
        L_0x008d:
            r13 = r1
            r32 = r5
            r5 = r3
            r3 = r4
            r4 = r32
            goto L_0x01b7
        L_0x0096:
            kotlin.Wja3o2vx62.Wja3o2vx62(r35)
            com.moloco.sdk.internal.MolocoLogger r17 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r2 = r8.h     // Catch:{ Exception -> 0x0039 }
            r2.getClass()     // Catch:{ Exception -> 0x0039 }
            java.lang.String r18 = "ChunkedMediaDownloader"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0039 }
            r2.<init>(r0)     // Catch:{ Exception -> 0x0039 }
            java.lang.String r0 = r8.i     // Catch:{ Exception -> 0x0039 }
            r2.append(r0)     // Catch:{ Exception -> 0x0039 }
            java.lang.String r19 = r2.toString()     // Catch:{ Exception -> 0x0039 }
            r20 = 0
            r21 = 0
            r22 = 12
            r23 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ Exception -> 0x0039 }
            r2 = 0
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r0 = r8.h     // Catch:{ NumberFormatException -> 0x00ea }
            java.io.File r3 = r8.j     // Catch:{ NumberFormatException -> 0x00ea }
            r0.getClass()     // Catch:{ NumberFormatException -> 0x00ea }
            java.io.File r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7.OyIbF7L6XB(r3)     // Catch:{ NumberFormatException -> 0x00ea }
            boolean r3 = r0.exists()     // Catch:{ NumberFormatException -> 0x00ea }
            if (r3 == 0) goto L_0x00d2
            java.lang.String r0 = oOOO0O0O.oO0oO.OyIbF7L6XB.Oooo0O0(r0)     // Catch:{ NumberFormatException -> 0x00ea }
            goto L_0x00d3
        L_0x00d2:
            r0 = r2
        L_0x00d3:
            if (r0 == 0) goto L_0x010f
            java.lang.String[] r3 = new java.lang.String[]{r16}     // Catch:{ NumberFormatException -> 0x00ea }
            java.util.List r0 = oOOO0O0O.oO0oOo00.OooOO0.o0000OO(r0, r3, r13, r12)     // Catch:{ NumberFormatException -> 0x00ea }
            java.lang.Object r0 = oOOO0O0O.oO0oO0.OooOO0.o000OO(r0)     // Catch:{ NumberFormatException -> 0x00ea }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ NumberFormatException -> 0x00ea }
            if (r0 == 0) goto L_0x010f
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x00ea }
            goto L_0x0112
        L_0x00ea:
            r0 = move-exception
            r20 = r0
            com.moloco.sdk.internal.MolocoLogger r17 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r0 = r8.h     // Catch:{ Exception -> 0x0039 }
            r0.getClass()     // Catch:{ Exception -> 0x0039 }
            java.lang.String r18 = "ChunkedMediaDownloader"
            java.lang.String r19 = "Failed to read range file"
            r23 = 0
            r21 = 0
            r22 = 8
            com.moloco.sdk.internal.MolocoLogger.error$default(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r0 = r8.h     // Catch:{ Exception -> 0x0039 }
            java.io.File r3 = r8.j     // Catch:{ Exception -> 0x0039 }
            r0.getClass()     // Catch:{ Exception -> 0x0039 }
            java.io.File r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7.OyIbF7L6XB(r3)     // Catch:{ Exception -> 0x0039 }
            r0.delete()     // Catch:{ Exception -> 0x0039 }
        L_0x010f:
            r0 = 2147483647(0x7fffffff, float:NaN)
        L_0x0112:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.HISPj7KHQ7 r3 = r8.k     // Catch:{ Exception -> 0x0039 }
            if (r3 == 0) goto L_0x012f
            java.io.File r4 = r8.j     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.R7N8DF4OVS r5 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.SJowARcXwM.HISPj7KHQ7     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.Wja3o2vx62 r3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.Wja3o2vx62) r3     // Catch:{ Exception -> 0x0039 }
            java.lang.String r14 = "file"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r14)     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.BsUTWEAMAI r14 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.BsUTWEAMAI     // Catch:{ Exception -> 0x0039 }
            r14.<init>(r4, r5)     // Catch:{ Exception -> 0x0039 }
            r3.HISPj7KHQ7 = r14     // Catch:{ Exception -> 0x0039 }
            kotlin.jvm.functions.Function2 r3 = r3.eyd3OXAZgV     // Catch:{ Exception -> 0x0039 }
            if (r3 == 0) goto L_0x012f
            r3.invoke(r4, r5)     // Catch:{ Exception -> 0x0039 }
        L_0x012f:
            java.io.File r3 = r8.j     // Catch:{ Exception -> 0x0039 }
            long r3 = r3.length()     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r5 = r8.h     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.internal.MolocoLogger r14 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ Exception -> 0x0039 }
            r5.getClass()     // Catch:{ Exception -> 0x0039 }
            java.lang.String r18 = "ChunkedMediaDownloader"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0039 }
            r5.<init>(r1)     // Catch:{ Exception -> 0x0039 }
            r5.append(r3)     // Catch:{ Exception -> 0x0039 }
            java.lang.String r19 = r5.toString()     // Catch:{ Exception -> 0x0039 }
            r20 = 0
            r21 = 0
            r22 = 12
            r23 = 0
            r17 = r14
            com.moloco.sdk.internal.MolocoLogger.info$default(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ Exception -> 0x0039 }
            long r12 = (long) r0     // Catch:{ Exception -> 0x0039 }
            int r1 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r1 != 0) goto L_0x017d
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r0 = r8.h     // Catch:{ Exception -> 0x0039 }
            r0.getClass()     // Catch:{ Exception -> 0x0039 }
            java.lang.String r18 = "ChunkedMediaDownloader"
            java.lang.String r19 = "File already downloaded, skipping download"
            r20 = 0
            r21 = 0
            r22 = 12
            r23 = 0
            r17 = r14
            com.moloco.sdk.internal.MolocoLogger.info$default(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r0 = r8.h     // Catch:{ Exception -> 0x0039 }
            java.io.File r1 = r8.j     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.HISPj7KHQ7 r2 = r8.k     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.R7N8DF4OVS r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7.HISPj7KHQ7(r0, r1, r2)     // Catch:{ Exception -> 0x0039 }
            return r0
        L_0x017d:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r1 = r8.h     // Catch:{ Exception -> 0x0039 }
            java.io.File r5 = r8.j     // Catch:{ Exception -> 0x0039 }
            r1.getClass()     // Catch:{ Exception -> 0x0039 }
            java.io.File r1 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7.SJowARcXwM(r5)     // Catch:{ Exception -> 0x0039 }
            boolean r5 = r1.exists()     // Catch:{ Exception -> 0x0039 }
            if (r5 == 0) goto L_0x0192
            java.lang.String r2 = oOOO0O0O.oO0oO.OyIbF7L6XB.Oooo0O0(r1)     // Catch:{ Exception -> 0x0039 }
        L_0x0192:
            r1 = -1
            r5 = r2
            r12 = r6
            r32 = r3
            r4 = r0
            r3 = r1
            r1 = r32
            r0 = 0
        L_0x019c:
            if (r12 == 0) goto L_0x044b
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r12 = r8.h     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.internal.services.OooOOO r12 = r12.Wja3o2vx62     // Catch:{ Exception -> 0x0039 }
            r8.f = r5     // Catch:{ Exception -> 0x0039 }
            r8.a = r4     // Catch:{ Exception -> 0x0039 }
            r8.f6478b = r3     // Catch:{ Exception -> 0x0039 }
            r8.e = r1     // Catch:{ Exception -> 0x0039 }
            r8.c = r0     // Catch:{ Exception -> 0x0039 }
            r8.g = r6     // Catch:{ Exception -> 0x0039 }
            r13 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r12 = r12.HISPj7KHQ7(r13, r8)     // Catch:{ Exception -> 0x0039 }
            if (r12 != r11) goto L_0x008d
            return r11
        L_0x01b7:
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch:{ Exception -> 0x0039 }
            boolean r1 = r12.booleanValue()     // Catch:{ Exception -> 0x0039 }
            if (r1 != 0) goto L_0x01d0
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.HISPj7KHQ7 r0 = r8.k     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r r1 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.OooO0o0
            if (r0 == 0) goto L_0x01cf
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.DxDJysLV5r r2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.DxDJysLV5r     // Catch:{ Exception -> 0x0039 }
            r2.<init>(r1)     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.Wja3o2vx62 r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.Wja3o2vx62) r0     // Catch:{ Exception -> 0x0039 }
            r0.HISPj7KHQ7(r2)     // Catch:{ Exception -> 0x0039 }
        L_0x01cf:
            return r1
        L_0x01d0:
            int r0 = r0 + r6
            com.moloco.sdk.internal.MolocoLogger r19 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r1 = r8.h     // Catch:{ Exception -> 0x0039 }
            r1.getClass()     // Catch:{ Exception -> 0x0039 }
            java.lang.String r20 = "ChunkedMediaDownloader"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0039 }
            r1.<init>()     // Catch:{ Exception -> 0x0039 }
            java.lang.String r2 = "Making request to fetch chunk: "
            r1.append(r2)     // Catch:{ Exception -> 0x0039 }
            r1.append(r0)     // Catch:{ Exception -> 0x0039 }
            java.lang.String r2 = " for remainingBytes: "
            r1.append(r2)     // Catch:{ Exception -> 0x0039 }
            r1.append(r5)     // Catch:{ Exception -> 0x0039 }
            java.lang.String r21 = r1.toString()     // Catch:{ Exception -> 0x0039 }
            r22 = 0
            r23 = 0
            r24 = 12
            r25 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r1 = r8.h     // Catch:{ Exception -> 0x0039 }
            java.lang.String r2 = r8.i     // Catch:{ Exception -> 0x0039 }
            r8.f = r4     // Catch:{ Exception -> 0x0039 }
            r8.a = r3     // Catch:{ Exception -> 0x0039 }
            r8.f6478b = r5     // Catch:{ Exception -> 0x0039 }
            r8.e = r13     // Catch:{ Exception -> 0x0039 }
            r8.c = r0     // Catch:{ Exception -> 0x0039 }
            r8.g = r7     // Catch:{ Exception -> 0x0039 }
            r12 = r3
            r19 = r4
            r3 = r13
            r20 = r5
            r5 = r12
            r15 = r6
            r6 = r19
            r22 = r7
            r7 = r34
            java.lang.Object r1 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7.DxDJysLV5r(r1, r2, r3, r5, r6, r7)     // Catch:{ Exception -> 0x0039 }
            if (r1 != r11) goto L_0x0223
            return r11
        L_0x0223:
            r4 = r12
            r5 = r19
            r3 = r20
        L_0x0228:
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r1 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r1     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r2 = r8.h     // Catch:{ Exception -> 0x0039 }
            java.io.File r6 = r8.j     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.HISPj7KHQ7 r7 = r8.k     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.cWbN6pumKk r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7.Wja3o2vx62(r2, r6, r1, r7)     // Catch:{ Exception -> 0x0039 }
            boolean r6 = r2 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.BsUTWEAMAI     // Catch:{ Exception -> 0x0039 }
            if (r6 == 0) goto L_0x0239
            return r2
        L_0x0239:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r2 = r8.h     // Catch:{ Exception -> 0x0039 }
            java.io.File r6 = r8.j     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7.BsUTWEAMAI(r2, r6, r1)     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.internal.MolocoLogger r2 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r6 = r8.h     // Catch:{ Exception -> 0x0039 }
            r6.getClass()     // Catch:{ Exception -> 0x0039 }
            java.lang.String r24 = "ChunkedMediaDownloader"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0039 }
            r6.<init>()     // Catch:{ Exception -> 0x0039 }
            java.lang.String r7 = "ResponseCode: "
            r6.append(r7)     // Catch:{ Exception -> 0x0039 }
            oOOO0O0O.oO0O0O.OooOOOO r7 = r1.R7N8DF4OVS()     // Catch:{ Exception -> 0x0039 }
            int r7 = r7.OooO0oo()     // Catch:{ Exception -> 0x0039 }
            r6.append(r7)     // Catch:{ Exception -> 0x0039 }
            java.lang.String r7 = ", "
            r6.append(r7)     // Catch:{ Exception -> 0x0039 }
            java.lang.String r7 = oOOO0O0O.oO0O0O.OooOO0.cWbN6pumKk()     // Catch:{ Exception -> 0x0039 }
            r6.append(r7)     // Catch:{ Exception -> 0x0039 }
            r6.append(r10)     // Catch:{ Exception -> 0x0039 }
            java.lang.Long r7 = oOOO0O0O.o0ooO00o.C6676OooO0o.o000oOoO(r1)     // Catch:{ Exception -> 0x0039 }
            r6.append(r7)     // Catch:{ Exception -> 0x0039 }
            java.lang.String r25 = r6.toString()     // Catch:{ Exception -> 0x0039 }
            r26 = 0
            r27 = 0
            r28 = 12
            r29 = 0
            r23 = r2
            com.moloco.sdk.internal.MolocoLogger.info$default(r23, r24, r25, r26, r27, r28, r29)     // Catch:{ Exception -> 0x0039 }
            oOOO0O0O.oO0O0O.OooO0oO r6 = r1.HISPj7KHQ7()     // Catch:{ Exception -> 0x0039 }
            java.lang.String r7 = oOOO0O0O.oO0O0O.OooOO0.SJowARcXwM()     // Catch:{ Exception -> 0x0039 }
            java.lang.String r6 = r6.eyd3OXAZgV(r7)     // Catch:{ Exception -> 0x0039 }
            if (r6 == 0) goto L_0x03ec
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r3 = r8.h     // Catch:{ Exception -> 0x0039 }
            r3.getClass()     // Catch:{ Exception -> 0x0039 }
            java.lang.String r24 = "ChunkedMediaDownloader"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0039 }
            r3.<init>()     // Catch:{ Exception -> 0x0039 }
            java.lang.String r4 = "Content range header is available, "
            r3.append(r4)     // Catch:{ Exception -> 0x0039 }
            java.lang.String r4 = oOOO0O0O.oO0O0O.OooOO0.SJowARcXwM()     // Catch:{ Exception -> 0x0039 }
            r3.append(r4)     // Catch:{ Exception -> 0x0039 }
            r3.append(r10)     // Catch:{ Exception -> 0x0039 }
            r3.append(r6)     // Catch:{ Exception -> 0x0039 }
            java.lang.String r25 = r3.toString()     // Catch:{ Exception -> 0x0039 }
            r26 = 0
            r27 = 0
            r28 = 12
            r29 = 0
            r23 = r2
            com.moloco.sdk.internal.MolocoLogger.info$default(r23, r24, r25, r26, r27, r28, r29)     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r3 = r8.h     // Catch:{ Exception -> 0x0039 }
            java.io.File r4 = r8.j     // Catch:{ Exception -> 0x0039 }
            r3.getClass()     // Catch:{ Exception -> 0x0039 }
            java.io.File r3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7.OyIbF7L6XB(r4)     // Catch:{ Exception -> 0x0039 }
            java.nio.charset.Charset r4 = oOOO0O0O.oO0oOo00.eyd3OXAZgV.HISPj7KHQ7     // Catch:{ Exception -> 0x0039 }
            oOOO0O0O.oO0oO.OyIbF7L6XB.Oooo0o0(r3, r6, r4)     // Catch:{ Exception -> 0x0039 }
            java.lang.String[] r3 = new java.lang.String[]{r16}     // Catch:{ Exception -> 0x0039 }
            r4 = 6
            r7 = 0
            java.util.List r3 = oOOO0O0O.oO0oOo00.OooOO0.o0000OO(r6, r3, r7, r4)     // Catch:{ Exception -> 0x0039 }
            java.lang.Object r3 = oOOO0O0O.oO0oO0.OooOO0.o000OO(r3)     // Catch:{ Exception -> 0x0039 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x0039 }
            int r3 = java.lang.Integer.parseInt(r3)     // Catch:{ Exception -> 0x0039 }
            java.lang.Long r4 = oOOO0O0O.o0ooO00o.C6676OooO0o.o000oOoO(r1)     // Catch:{ Exception -> 0x0039 }
            if (r4 == 0) goto L_0x02f5
            long r19 = r4.longValue()     // Catch:{ Exception -> 0x0039 }
        L_0x02f0:
            r7 = r10
            r12 = r11
            r10 = r19
            goto L_0x02f8
        L_0x02f5:
            r19 = 0
            goto L_0x02f0
        L_0x02f8:
            java.lang.String[] r4 = new java.lang.String[]{r16}     // Catch:{ Exception -> 0x0039 }
            r35 = r7
            r7 = 6
            r15 = 0
            java.util.List r4 = oOOO0O0O.oO0oOo00.OooOO0.o0000OO(r6, r4, r15, r7)     // Catch:{ Exception -> 0x0039 }
            java.lang.Object r4 = oOOO0O0O.oO0oO0.OooOO0.o00000oO(r4)     // Catch:{ Exception -> 0x0039 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x0039 }
            boolean r6 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r4, r9, r15)     // Catch:{ Exception -> 0x0039 }
            if (r6 != 0) goto L_0x0313
            r4 = r3
            r7 = 6
            goto L_0x0329
        L_0x0313:
            r7 = 1
            if (r6 != r7) goto L_0x03e6
            java.lang.String[] r6 = new java.lang.String[]{r9}     // Catch:{ Exception -> 0x0039 }
            r7 = 6
            java.util.List r4 = oOOO0O0O.oO0oOo00.OooOO0.o0000OO(r4, r6, r15, r7)     // Catch:{ Exception -> 0x0039 }
            java.lang.Object r4 = oOOO0O0O.oO0oO0.OooOO0.o000OO(r4)     // Catch:{ Exception -> 0x0039 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x0039 }
            int r4 = java.lang.Integer.parseInt(r4)     // Catch:{ Exception -> 0x0039 }
        L_0x0329:
            int r4 = r3 - r4
            r6 = 1
            int r4 = r4 - r6
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r6 = r8.h     // Catch:{ Exception -> 0x0039 }
            r6.getClass()     // Catch:{ Exception -> 0x0039 }
            java.lang.String r24 = "ChunkedMediaDownloader"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0039 }
            r6.<init>()     // Catch:{ Exception -> 0x0039 }
            java.lang.String r7 = "maxRange: "
            r6.append(r7)     // Catch:{ Exception -> 0x0039 }
            r6.append(r3)     // Catch:{ Exception -> 0x0039 }
            java.lang.String r7 = ", Response contentLength: "
            r6.append(r7)     // Catch:{ Exception -> 0x0039 }
            r6.append(r10)     // Catch:{ Exception -> 0x0039 }
            java.lang.String r25 = r6.toString()     // Catch:{ Exception -> 0x0039 }
            r26 = 0
            r27 = 0
            r28 = 12
            r29 = 0
            r23 = r2
            com.moloco.sdk.internal.MolocoLogger.info$default(r23, r24, r25, r26, r27, r28, r29)     // Catch:{ Exception -> 0x0039 }
            if (r4 <= 0) goto L_0x035e
            r6 = 1
            goto L_0x035f
        L_0x035e:
            r6 = r15
        L_0x035f:
            long r10 = r10 + r13
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r2 = r8.h     // Catch:{ Exception -> 0x0039 }
            java.io.File r7 = r8.j     // Catch:{ Exception -> 0x0039 }
            r8.f = r5     // Catch:{ Exception -> 0x0039 }
            r8.a = r3     // Catch:{ Exception -> 0x0039 }
            r8.f6478b = r6     // Catch:{ Exception -> 0x0039 }
            r8.c = r4     // Catch:{ Exception -> 0x0039 }
            r8.e = r10     // Catch:{ Exception -> 0x0039 }
            r8.d = r0     // Catch:{ Exception -> 0x0039 }
            r13 = 3
            r8.g = r13     // Catch:{ Exception -> 0x0039 }
            java.lang.Object r1 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7.R7N8DF4OVS(r2, r7, r1, r8)     // Catch:{ Exception -> 0x0039 }
            if (r1 != r12) goto L_0x037a
            return r12
        L_0x037a:
            r1 = r10
            r32 = r4
            r4 = r3
            r3 = r32
        L_0x0380:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.HISPj7KHQ7 r7 = r8.k     // Catch:{ Exception -> 0x0039 }
            if (r7 == 0) goto L_0x03a5
            java.io.File r10 = r8.j     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.R7N8DF4OVS r11 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.R7N8DF4OVS     // Catch:{ Exception -> 0x0039 }
            long r13 = r10.length()     // Catch:{ Exception -> 0x0039 }
            r18 = r0
            r23 = r1
            long r0 = (long) r4     // Catch:{ Exception -> 0x0039 }
            r11.<init>(r13, r0)     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.Wja3o2vx62 r7 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.Wja3o2vx62) r7     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.BsUTWEAMAI r0 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.BsUTWEAMAI     // Catch:{ Exception -> 0x0039 }
            r0.<init>(r10, r11)     // Catch:{ Exception -> 0x0039 }
            r7.HISPj7KHQ7 = r0     // Catch:{ Exception -> 0x0039 }
            kotlin.jvm.functions.Function2 r0 = r7.eyd3OXAZgV     // Catch:{ Exception -> 0x0039 }
            if (r0 == 0) goto L_0x03a9
            r0.invoke(r10, r11)     // Catch:{ Exception -> 0x0039 }
            goto L_0x03a9
        L_0x03a5:
            r18 = r0
            r23 = r1
        L_0x03a9:
            if (r6 == 0) goto L_0x03c2
            com.moloco.sdk.internal.MolocoLogger r25 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r0 = r8.h     // Catch:{ Exception -> 0x0039 }
            r0.getClass()     // Catch:{ Exception -> 0x0039 }
            java.lang.String r26 = "ChunkedMediaDownloader"
            java.lang.String r27 = "Server has more data"
            r28 = 0
            r29 = 0
            r30 = 12
            r31 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r25, r26, r27, r28, r29, r30, r31)     // Catch:{ Exception -> 0x0039 }
            goto L_0x03d8
        L_0x03c2:
            com.moloco.sdk.internal.MolocoLogger r25 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r0 = r8.h     // Catch:{ Exception -> 0x0039 }
            r0.getClass()     // Catch:{ Exception -> 0x0039 }
            java.lang.String r26 = "ChunkedMediaDownloader"
            java.lang.String r27 = "Server does not have more data to send"
            r28 = 0
            r29 = 0
            r30 = 12
            r31 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r25, r26, r27, r28, r29, r30, r31)     // Catch:{ Exception -> 0x0039 }
        L_0x03d8:
            r10 = r35
            r11 = r12
            r0 = r18
            r7 = r22
            r1 = r23
            r15 = 3
            r12 = r6
        L_0x03e3:
            r6 = 1
            goto L_0x019c
        L_0x03e6:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException     // Catch:{ Exception -> 0x0039 }
            r0.<init>()     // Catch:{ Exception -> 0x0039 }
            throw r0     // Catch:{ Exception -> 0x0039 }
        L_0x03ec:
            r35 = r10
            r12 = r11
            r6 = 3
            r15 = 0
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r7 = r8.h     // Catch:{ Exception -> 0x0039 }
            r7.getClass()     // Catch:{ Exception -> 0x0039 }
            java.lang.String r24 = "ChunkedMediaDownloader"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0039 }
            r7.<init>()     // Catch:{ Exception -> 0x0039 }
            java.lang.String r10 = oOOO0O0O.oO0O0O.OooOO0.SJowARcXwM()     // Catch:{ Exception -> 0x0039 }
            r7.append(r10)     // Catch:{ Exception -> 0x0039 }
            java.lang.String r10 = " is not available"
            r7.append(r10)     // Catch:{ Exception -> 0x0039 }
            java.lang.String r25 = r7.toString()     // Catch:{ Exception -> 0x0039 }
            r26 = 0
            r27 = 0
            r28 = 12
            r29 = 0
            r23 = r2
            com.moloco.sdk.internal.MolocoLogger.warn$default(r23, r24, r25, r26, r27, r28, r29)     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r2 = r8.h     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.internal.error.Wja3o2vx62 r2 = r2.eyd3OXAZgV     // Catch:{ Exception -> 0x0039 }
            java.lang.String r7 = "CONTENT_RANGE_NOT_AVAILABLE"
            com.moloco.sdk.internal.error.HISPj7KHQ7 r10 = new com.moloco.sdk.internal.error.HISPj7KHQ7     // Catch:{ Exception -> 0x0039 }
            java.lang.String r11 = r8.l     // Catch:{ Exception -> 0x0039 }
            r10.<init>(r11)     // Catch:{ Exception -> 0x0039 }
            r2.HISPj7KHQ7(r7, r10)     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r2 = r8.h     // Catch:{ Exception -> 0x0039 }
            java.io.File r7 = r8.j     // Catch:{ Exception -> 0x0039 }
            r8.f = r5     // Catch:{ Exception -> 0x0039 }
            r8.a = r4     // Catch:{ Exception -> 0x0039 }
            r8.f6478b = r3     // Catch:{ Exception -> 0x0039 }
            r8.e = r13     // Catch:{ Exception -> 0x0039 }
            r8.c = r0     // Catch:{ Exception -> 0x0039 }
            r10 = 4
            r8.g = r10     // Catch:{ Exception -> 0x0039 }
            java.lang.Object r1 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7.eyd3OXAZgV(r2, r7, r1, r8)     // Catch:{ Exception -> 0x0039 }
            if (r1 != r12) goto L_0x0442
            return r12
        L_0x0442:
            r1 = r13
        L_0x0443:
            r10 = r35
            r11 = r12
            r12 = r15
            r7 = r22
            r15 = r6
            goto L_0x03e3
        L_0x044b:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r0 = r8.h     // Catch:{ Exception -> 0x0039 }
            java.io.File r1 = r8.j     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.HISPj7KHQ7 r2 = r8.k     // Catch:{ Exception -> 0x0039 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.R7N8DF4OVS r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7.HISPj7KHQ7(r0, r1, r2)     // Catch:{ Exception -> 0x0039 }
            goto L_0x0490
        L_0x0456:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.BsUTWEAMAI r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.OooO00o.HISPj7KHQ7(r4)
            com.moloco.sdk.internal.MolocoLogger r1 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r2 = r8.h
            r2.getClass()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to fetch media from url: "
            r2.<init>(r3)
            java.lang.String r3 = r8.i
            r2.append(r3)
            java.lang.String r3 = " due to error: "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r3 = r2.toString()
            java.lang.String r2 = "ChunkedMediaDownloader"
            r5 = 0
            r6 = 8
            r7 = 0
            com.moloco.sdk.internal.MolocoLogger.error$default(r1, r2, r3, r4, r5, r6, r7)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.HISPj7KHQ7 r1 = r8.k
            if (r1 == 0) goto L_0x0490
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.DxDJysLV5r r2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.DxDJysLV5r
            r2.<init>(r0)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.Wja3o2vx62 r1 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.Wja3o2vx62) r1
            r1.HISPj7KHQ7(r2)
        L_0x0490:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b$b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
