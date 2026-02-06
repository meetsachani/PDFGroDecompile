package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import com.moloco.sdk.internal.C6861OooOO0o;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.OooOO0O;
import com.moloco.sdk.internal.OooOOO0;
import java.io.File;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.MediaCacheRepositoryImpl$tryCleanup$newCleanUpJob$1", f = "MediaCacheRepository.kt", l = {}, m = "invokeSuspend")
public final class j$g extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SJowARcXwM f6487b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j$g(SJowARcXwM sJowARcXwM, C9872eyd3OXAZgV<? super j$g> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6487b = sJowARcXwM;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((j$g) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new j$g(this.f6487b, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            OooOOO0 HISPj7KHQ7 = this.f6487b.DxDJysLV5r.HISPj7KHQ7();
            if (HISPj7KHQ7 instanceof C6861OooOO0o) {
                SJowARcXwM.HISPj7KHQ7(this.f6487b, (File) ((C6861OooOO0o) HISPj7KHQ7).HISPj7KHQ7);
            } else if (HISPj7KHQ7 instanceof OooOO0O) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "MediaCacheRepository", "Failed to cleanup external cache directory", (Throwable) null, false, 12, (Object) null);
            }
            OooOOO0 DxDJysLV5r = this.f6487b.DxDJysLV5r.DxDJysLV5r();
            if (DxDJysLV5r instanceof C6861OooOO0o) {
                SJowARcXwM.HISPj7KHQ7(this.f6487b, (File) ((C6861OooOO0o) DxDJysLV5r).HISPj7KHQ7);
            } else if (DxDJysLV5r instanceof OooOO0O) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "MediaCacheRepository", "Failed to cleanup internal cache directory", (Throwable) null, false, 12, (Object) null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
