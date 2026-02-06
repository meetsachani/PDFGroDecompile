package com.moloco.sdk.internal.services.init;

import com.moloco.sdk.C4988OooooOO;
import com.moloco.sdk.internal.MolocoLogger;
import io.ktor.client.call.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KType;
import kotlin.reflect.TypesJVMKt;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8261OooOOO;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OOo.C9764HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.services.init.InitApiImpl$invoke$2", f = "InitApi.kt", l = {137}, m = "invokeSuspend")
public final class e$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super C4988OooooOO>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C9972eyd3OXAZgV f6392b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e$b(C9972eyd3OXAZgV eyd3oxazgv, C9872eyd3OXAZgV<? super e$b> eyd3oxazgv2) {
        super(2, eyd3oxazgv2);
        this.f6392b = eyd3oxazgv;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super C4988OooooOO> eyd3oxazgv) {
        return ((e$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new e$b(this.f6392b, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "InitApi", "Successful Init", (Throwable) null, false, 12, (Object) null);
            HISPj7KHQ7 o0OOO0o = this.f6392b.o0OOO0o();
            Class<byte[]> cls = byte[].class;
            C8261OooOOO OooO0Oo = C8256OooO0oO.OooO0Oo(cls);
            C9764HISPj7KHQ7 OooOo0o = eyd3OXAZgV.OooOo0o(TypesJVMKt.getJavaType((KType) OooO0Oo), C8256OooO0oO.Wja3o2vx62(cls), OooO0Oo);
            this.a = 1;
            obj = o0OOO0o.HISPj7KHQ7(OooOo0o, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (obj != null) {
            return C4988OooooOO.OooO0oO((byte[]) obj);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.ByteArray");
    }
}
