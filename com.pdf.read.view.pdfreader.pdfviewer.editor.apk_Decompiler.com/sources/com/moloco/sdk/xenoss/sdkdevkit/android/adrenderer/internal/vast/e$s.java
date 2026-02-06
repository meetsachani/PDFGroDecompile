package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import com.moloco.sdk.internal.C6861OooOO0o;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.OooOO0O;
import com.moloco.sdk.internal.OooOOO0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.SJowARcXwM;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j$e;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j$f;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.DxDJysLV5r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.cWbN6pumKk;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.eyd3OXAZgV;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8493OoooOOo;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastAdLoaderImpl$waitForAdLoadToStart$streamStatus$1", f = "VastAdLoader.kt", l = {97}, m = "invokeSuspend")
public final class e$s extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super cWbN6pumKk>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OooO0OO f6620b;
    public final /* synthetic */ HISPj7KHQ7 c;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastAdLoaderImpl$waitForAdLoadToStart$streamStatus$1$1", f = "VastAdLoader.kt", l = {}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<cWbN6pumKk, C9872eyd3OXAZgV<? super Boolean>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ Object f6621b;
        public final /* synthetic */ OooO0OO c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(OooO0OO oooO0OO, C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.c = oooO0OO;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull cWbN6pumKk cwbn6pumkk, @Nullable C9872eyd3OXAZgV<? super Boolean> eyd3oxazgv) {
            return ((a) create(cwbn6pumkk, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            a aVar = new a(this.c, eyd3oxazgv);
            aVar.f6621b = obj;
            return aVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.a == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) this.f6621b;
                if (cwbn6pumkk instanceof BsUTWEAMAI) {
                    MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                    this.c.getClass();
                    StringBuilder sb = new StringBuilder("Stream status: ");
                    BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) cwbn6pumkk;
                    sb.append(bsUTWEAMAI.Wja3o2vx62.HISPj7KHQ7);
                    sb.append('/');
                    MolocoLogger.info$default(molocoLogger, "VastAdLoaderImpl", C2371HISPj7KHQ7.OooO0o(sb, bsUTWEAMAI.Wja3o2vx62.Wja3o2vx62, " bytes downloaded"), (Throwable) null, false, 12, (Object) null);
                }
                return Boolean.valueOf((cwbn6pumkk instanceof eyd3OXAZgV) || (cwbn6pumkk instanceof DxDJysLV5r));
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e$s(OooO0OO oooO0OO, HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super e$s> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6620b = oooO0OO;
        this.c = hISPj7KHQ7;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super cWbN6pumKk> eyd3oxazgv) {
        return ((e$s) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new e$s(this.f6620b, this.c, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        C8507R7N8DF4OVS r7n8df4ovs;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            SJowARcXwM sJowARcXwM = this.f6620b.eyd3OXAZgV;
            String str = this.c.HISPj7KHQ7.DxDJysLV5r;
            sJowARcXwM.getClass();
            C8255OooO0o0.OooOOO0(str, "url");
            OooOOO0 Wja3o2vx62 = sJowARcXwM.Wja3o2vx62();
            if (Wja3o2vx62 instanceof OooOO0O) {
                r7n8df4ovs = new C8493OoooOOo(new j$f(Wja3o2vx62, (C9872eyd3OXAZgV<? super j$f>) null));
            } else if (Wja3o2vx62 instanceof C6861OooOO0o) {
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                MolocoLogger.info$default(molocoLogger, "MediaCacheRepository", "Collecting status for media file: ".concat(str), (Throwable) null, false, 12, (Object) null);
                File file = new File((File) ((C6861OooOO0o) Wja3o2vx62).HISPj7KHQ7, C9591OooOO0o.OyIbF7L6XB(str));
                if (!file.exists() || !sJowARcXwM.eyd3OXAZgV.cWbN6pumKk(file)) {
                    File file2 = file;
                    MolocoLogger.info$default(molocoLogger, "MediaCacheRepository", "Media file needs to be downloaded: ".concat(str), (Throwable) null, false, 12, (Object) null);
                    ConcurrentHashMap concurrentHashMap = sJowARcXwM.SJowARcXwM;
                    Object obj2 = concurrentHashMap.get(str);
                    if (obj2 == null) {
                        MolocoLogger.info$default(molocoLogger, "MediaCacheRepository", "Download has not yet started for: ".concat(str), (Throwable) null, false, 12, (Object) null);
                        obj2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.Wja3o2vx62(new BsUTWEAMAI(file2, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.SJowARcXwM.HISPj7KHQ7));
                        Object putIfAbsent = concurrentHashMap.putIfAbsent(str, obj2);
                        if (putIfAbsent != null) {
                            obj2 = putIfAbsent;
                        }
                    }
                    r7n8df4ovs = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.Wja3o2vx62) obj2).Wja3o2vx62;
                } else {
                    r7n8df4ovs = new C8493OoooOOo(new j$e(file, (C9872eyd3OXAZgV<? super j$e>) null));
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
            a aVar = new a(this.f6620b, (C9872eyd3OXAZgV<? super a>) null);
            this.a = 1;
            Object OooO0OO = kotlinx.coroutines.flow.BsUTWEAMAI.OooO0OO(r7n8df4ovs, aVar, this);
            return OooO0OO == coroutineSingletons ? coroutineSingletons : OooO0OO;
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
