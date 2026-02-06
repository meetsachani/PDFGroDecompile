package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render;

import android.content.Context;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOOO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6952OooOo0o;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.VastPrivacyIconImpl$1", f = "VastPrivacyIcon.kt", l = {67}, m = "invokeSuspend")
public final class o$a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OooOOO f6777b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Integer d;
    public final /* synthetic */ Integer e;

    public static final class a extends Lambda implements Function0<Unit> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        public final void a() {
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    public static final class b extends Lambda implements Function1<HISPj7KHQ7, Unit> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        public final void a(@NotNull HISPj7KHQ7 hISPj7KHQ7) {
            C8255OooO0o0.OooOOO0(hISPj7KHQ7, "it");
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((HISPj7KHQ7) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o$a(OooOOO oooOOO, Context context, Integer num, Integer num2, C9872eyd3OXAZgV<? super o$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6777b = oooOOO;
        this.c = context;
        this.d = num;
        this.e = num2;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((o$a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new o$a(this.f6777b, this.c, this.d, this.e, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        OooOO0O oooOO0O = null;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            OooOOO oooOOO = this.f6777b;
            C6952OooOo0o oooOo0o = oooOOO.o0000OO0;
            if (oooOo0o != null) {
                Context context = this.c;
                OyIbF7L6XB oyIbF7L6XB = oooOOO.o0000OOO;
                OooOOOO oooOOOO = oooOOO.o0000OOo;
                Integer num = this.d;
                int intValue = num != null ? num.intValue() : 0;
                Integer num2 = this.e;
                int intValue2 = num2 != null ? num2.intValue() : 0;
                a aVar = a.a;
                b bVar = b.a;
                this.a = 1;
                obj = SJowARcXwM.BsUTWEAMAI(oooOo0o, context, oyIbF7L6XB, oooOOOO, intValue, intValue2, aVar, bVar, false, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            this.f6777b.o0000OoO.OooO0Oo(oooOO0O);
            return Unit.INSTANCE;
        } else if (i == 1) {
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (Exception unused) {
                if (oooOO0O != null) {
                    oooOO0O.destroy();
                }
                this.f6777b.destroy();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        oooOO0O = (OooOO0O) obj;
        this.f6777b.o0000OoO.OooO0Oo(oooOO0O);
        return Unit.INSTANCE;
    }
}
