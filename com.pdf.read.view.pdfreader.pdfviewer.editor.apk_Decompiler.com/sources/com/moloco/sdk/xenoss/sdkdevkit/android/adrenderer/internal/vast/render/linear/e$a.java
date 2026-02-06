package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x;
import java.util.List;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.LinearControllerImpl$1", f = "LinearControllerImpl.kt", l = {}, m = "invokeSuspend")
public final class e$a extends SuspendLambda implements Function2<Boolean, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ boolean f6772b;
    public final /* synthetic */ BsUTWEAMAI c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e$a(BsUTWEAMAI bsUTWEAMAI, C9872eyd3OXAZgV<? super e$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = bsUTWEAMAI;
    }

    @Nullable
    public final Object a(boolean z, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((e$a) create(Boolean.valueOf(z), eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        e$a e_a = new e$a(this.c, eyd3oxazgv);
        e_a.f6772b = ((Boolean) obj).booleanValue();
        return e_a;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return a(((Boolean) obj).booleanValue(), (C9872eyd3OXAZgV) obj2);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            if (this.f6772b) {
                BsUTWEAMAI bsUTWEAMAI = this.c;
                SJowARcXwM sJowARcXwM = bsUTWEAMAI.o000O0O;
                Integer num = new Integer(bsUTWEAMAI.o000O00O);
                String str = this.c.o0000o0;
                List list = sJowARcXwM.R7N8DF4OVS;
                if (list != null) {
                    sJowARcXwM.OooO0O0.HISPj7KHQ7(list, (x) null, num, str);
                }
            } else {
                BsUTWEAMAI bsUTWEAMAI2 = this.c;
                SJowARcXwM sJowARcXwM2 = bsUTWEAMAI2.o000O0O;
                Integer num2 = new Integer(bsUTWEAMAI2.o000O00O);
                String str2 = this.c.o0000o0;
                List list2 = sJowARcXwM2.BsUTWEAMAI;
                if (list2 != null) {
                    sJowARcXwM2.OooO0O0.HISPj7KHQ7(list2, (x) null, num2, str2);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
