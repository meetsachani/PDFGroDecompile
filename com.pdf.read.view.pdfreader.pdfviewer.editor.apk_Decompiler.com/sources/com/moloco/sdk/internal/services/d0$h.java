package com.moloco.sdk.internal.services;

import com.moloco.sdk.internal.MolocoLogger;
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

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.services.PreferencesDataStoreServiceImpl$set$2", f = "DataStoreService.kt", l = {}, m = "invokeSuspend")
public final class d0$h extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f6384b;
    public final /* synthetic */ SJowARcXwM c;
    public final /* synthetic */ String d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d0$h(Object obj, SJowARcXwM sJowARcXwM, String str, C9872eyd3OXAZgV<? super d0$h> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6384b = obj;
        this.c = sJowARcXwM;
        this.d = str;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((d0$h) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new d0$h(this.f6384b, this.c, this.d, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            Object obj2 = this.f6384b;
            if (obj2 instanceof Integer) {
                this.c.HISPj7KHQ7.edit().putInt(this.d, ((Number) this.f6384b).intValue()).apply();
            } else if (obj2 instanceof String) {
                this.c.HISPj7KHQ7.edit().putString(this.d, (String) this.f6384b).apply();
            } else if (obj2 instanceof Float) {
                this.c.HISPj7KHQ7.edit().putFloat(this.d, ((Number) this.f6384b).floatValue()).apply();
            } else if (obj2 instanceof Boolean) {
                this.c.HISPj7KHQ7.edit().putBoolean(this.d, ((Boolean) this.f6384b).booleanValue()).apply();
            } else if (obj2 instanceof Double) {
                this.c.HISPj7KHQ7.edit().putString(this.d, String.valueOf(((Number) this.f6384b).doubleValue())).apply();
            } else if (obj2 instanceof Long) {
                this.c.HISPj7KHQ7.edit().putString(this.d, String.valueOf(((Number) this.f6384b).longValue())).apply();
            } else {
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                MolocoLogger.warn$default(molocoLogger, "ContentValues", "Unexpected value type: " + this.f6384b + " for key: " + this.d, (Throwable) null, false, 12, (Object) null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
