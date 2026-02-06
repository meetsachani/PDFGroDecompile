package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.cWbN6pumKk;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.ProgressiveMediaFileDataSource$streamingStatus$1", f = "ProgressiveMediaFileDataSource.kt", l = {}, m = "invokeSuspend")
public final class b$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super cWbN6pumKk>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DxDJysLV5r f6780b;
    public final /* synthetic */ String c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b$b(DxDJysLV5r dxDJysLV5r, String str, C9872eyd3OXAZgV<? super b$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6780b = dxDJysLV5r;
        this.c = str;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super cWbN6pumKk> eyd3oxazgv) {
        return ((b$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new b$b(this.f6780b, this.c, eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0057, code lost:
        r5 = r5.HISPj7KHQ7;
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
        /*
            r4 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r4.a
            if (r0 != 0) goto L_0x0069
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.DxDJysLV5r r5 = r4.f6780b
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.SJowARcXwM r5 = r5.Wja3o2vx62
            java.lang.String r0 = r4.c
            r5.getClass()
            java.lang.String r1 = "url"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            com.moloco.sdk.internal.OooOOO0 r1 = r5.Wja3o2vx62()
            boolean r2 = r1 instanceof com.moloco.sdk.internal.OooOO0O
            if (r2 == 0) goto L_0x0026
            com.moloco.sdk.internal.OooOO0O r1 = (com.moloco.sdk.internal.OooOO0O) r1
            java.lang.Object r5 = r1.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.cWbN6pumKk r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.cWbN6pumKk) r5
            goto L_0x0062
        L_0x0026:
            boolean r2 = r1 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r2 == 0) goto L_0x0063
            com.moloco.sdk.internal.OooOO0o r1 = (com.moloco.sdk.internal.C6861OooOO0o) r1
            java.lang.Object r1 = r1.HISPj7KHQ7
            java.io.File r1 = (java.io.File) r1
            java.lang.String r2 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.OyIbF7L6XB(r0)
            java.io.File r3 = new java.io.File
            r3.<init>(r1, r2)
            boolean r1 = r3.exists()
            if (r1 == 0) goto L_0x004d
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r1 = r5.eyd3OXAZgV
            boolean r1 = r1.cWbN6pumKk(r3)
            if (r1 == 0) goto L_0x004d
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.eyd3OXAZgV r5 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.eyd3OXAZgV
            r5.<init>(r3)
            goto L_0x0062
        L_0x004d:
            java.util.concurrent.ConcurrentHashMap r5 = r5.SJowARcXwM
            java.lang.Object r5 = r5.get(r0)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.Wja3o2vx62 r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.Wja3o2vx62) r5
            if (r5 == 0) goto L_0x005b
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.cWbN6pumKk r5 = r5.HISPj7KHQ7
            if (r5 != 0) goto L_0x0062
        L_0x005b:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.BsUTWEAMAI r5 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.BsUTWEAMAI
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.R7N8DF4OVS r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.SJowARcXwM.HISPj7KHQ7
            r5.<init>(r3, r0)
        L_0x0062:
            return r5
        L_0x0063:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L_0x0069:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.b$b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
