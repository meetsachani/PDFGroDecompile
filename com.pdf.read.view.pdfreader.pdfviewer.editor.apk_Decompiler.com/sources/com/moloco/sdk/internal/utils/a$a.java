package com.moloco.sdk.internal.utils;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.utils.CoroutineUtilsKt$withReentrantLock$2", f = "CoroutineUtils.kt", l = {54, 37}, m = "invokeSuspend")
public final class a$a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<Object>, Object> {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6414b;
    public int c;
    public final /* synthetic */ C8593HISPj7KHQ7 d;
    public final /* synthetic */ Function1<C9872eyd3OXAZgV<Object>, Object> e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a$a(C8593HISPj7KHQ7 hISPj7KHQ7, Function1<? super C9872eyd3OXAZgV<Object>, ? extends Object> function1, C9872eyd3OXAZgV<? super a$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.d = hISPj7KHQ7;
        this.e = function1;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<Object> eyd3oxazgv) {
        return ((a$a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new a$a(this.d, this.e, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Throwable th;
        C8593HISPj7KHQ7 hISPj7KHQ7;
        C8593HISPj7KHQ7 hISPj7KHQ72;
        Function1<C9872eyd3OXAZgV<Object>, Object> function1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.c;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            hISPj7KHQ72 = this.d;
            function1 = this.e;
            this.a = hISPj7KHQ72;
            this.f6414b = function1;
            this.c = 1;
            if (hISPj7KHQ72.Wja3o2vx62((Object) null, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            function1 = (Function1) this.f6414b;
            Wja3o2vx62.Wja3o2vx62(obj);
            hISPj7KHQ72 = (C8593HISPj7KHQ7) this.a;
        } else if (i == 2) {
            hISPj7KHQ7 = (C8593HISPj7KHQ7) this.a;
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
                hISPj7KHQ7.OyIbF7L6XB((Object) null);
                return obj;
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            this.a = hISPj7KHQ72;
            this.f6414b = null;
            this.c = 2;
            Object invoke = function1.invoke(this);
            if (invoke == coroutineSingletons) {
                return coroutineSingletons;
            }
            hISPj7KHQ7 = hISPj7KHQ72;
            obj = invoke;
            hISPj7KHQ7.OyIbF7L6XB((Object) null);
            return obj;
        } catch (Throwable th3) {
            Throwable th4 = th3;
            hISPj7KHQ7 = hISPj7KHQ72;
            th = th4;
            hISPj7KHQ7.OyIbF7L6XB((Object) null);
            throw th;
        }
    }
}
