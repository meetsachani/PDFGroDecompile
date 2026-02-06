package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.MediaStreamListenerFlow$streamStatusFlow$1", f = "MediaStreamListenerFlow.kt", l = {30}, m = "invokeSuspend")
public final class b$a extends SuspendLambda implements Function2<C8524OooO0o0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6488b;
    public final /* synthetic */ Wja3o2vx62 c;

    public static final class a extends Lambda implements Function1<File, Unit> {
        public final /* synthetic */ C8524OooO0o0 a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(C8524OooO0o0 oooO0o0) {
            super(1);
            this.a = oooO0o0;
        }

        public final void a(@NotNull File file) {
            C8255OooO0o0.OooOOO0(file, "file");
            ((C8529R7N8DF4OVS) this.a).SJowARcXwM(new BsUTWEAMAI(file, new R7N8DF4OVS(0, 0)));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((File) obj);
            return Unit.INSTANCE;
        }
    }

    public static final class b extends Lambda implements Function2<File, R7N8DF4OVS, Unit> {
        public final /* synthetic */ C8524OooO0o0 a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(C8524OooO0o0 oooO0o0) {
            super(2);
            this.a = oooO0o0;
        }

        public final void a(@NotNull File file, @NotNull R7N8DF4OVS r7n8df4ovs) {
            C8255OooO0o0.OooOOO0(file, "file");
            C8255OooO0o0.OooOOO0(r7n8df4ovs, NotificationCompat.CATEGORY_PROGRESS);
            ((C8529R7N8DF4OVS) this.a).SJowARcXwM(new BsUTWEAMAI(file, r7n8df4ovs));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((File) obj, (R7N8DF4OVS) obj2);
            return Unit.INSTANCE;
        }
    }

    public static final class c extends Lambda implements Function1<eyd3OXAZgV, Unit> {
        public final /* synthetic */ C8524OooO0o0 a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(C8524OooO0o0 oooO0o0) {
            super(1);
            this.a = oooO0o0;
        }

        public final void a(@NotNull eyd3OXAZgV eyd3oxazgv) {
            C8255OooO0o0.OooOOO0(eyd3oxazgv, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
            ((C8529R7N8DF4OVS) this.a).SJowARcXwM(eyd3oxazgv);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((eyd3OXAZgV) obj);
            return Unit.INSTANCE;
        }
    }

    public static final class d extends Lambda implements Function1<DxDJysLV5r, Unit> {
        public final /* synthetic */ C8524OooO0o0 a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(C8524OooO0o0 oooO0o0) {
            super(1);
            this.a = oooO0o0;
        }

        public final void a(@NotNull DxDJysLV5r dxDJysLV5r) {
            C8255OooO0o0.OooOOO0(dxDJysLV5r, "error");
            ((C8529R7N8DF4OVS) this.a).SJowARcXwM(dxDJysLV5r);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((DxDJysLV5r) obj);
            return Unit.INSTANCE;
        }
    }

    public static final class e extends Lambda implements Function0<Unit> {
        public final /* synthetic */ Wja3o2vx62 a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(Wja3o2vx62 wja3o2vx62) {
            super(0);
            this.a = wja3o2vx62;
        }

        public final void a() {
            this.a.getClass();
            Wja3o2vx62 wja3o2vx62 = this.a;
            wja3o2vx62.eyd3OXAZgV = null;
            wja3o2vx62.DxDJysLV5r = null;
            wja3o2vx62.BsUTWEAMAI = null;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b$a(Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super b$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = wja3o2vx62;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8524OooO0o0 oooO0o0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((b$a) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        b$a b_a = new b$a(this.c, eyd3oxazgv);
        b_a.f6488b = obj;
        return b_a;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8524OooO0o0 oooO0o0 = (C8524OooO0o0) this.f6488b;
            Wja3o2vx62 wja3o2vx62 = this.c;
            new a(oooO0o0);
            wja3o2vx62.getClass();
            this.c.eyd3OXAZgV = new b(oooO0o0);
            this.c.DxDJysLV5r = new c(oooO0o0);
            this.c.BsUTWEAMAI = new d(oooO0o0);
            e eVar = new e(this.c);
            this.a = 1;
            if (kotlinx.coroutines.channels.Wja3o2vx62.eyd3OXAZgV(oooO0o0, eVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
