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

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.services.PreferencesDataStoreServiceImpl$getDouble$2", f = "DataStoreService.kt", l = {}, m = "invokeSuspend")
public final class d0$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Double>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SJowARcXwM f6378b;
    public final /* synthetic */ String c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d0$b(SJowARcXwM sJowARcXwM, String str, C9872eyd3OXAZgV<? super d0$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6378b = sJowARcXwM;
        this.c = str;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Double> eyd3oxazgv) {
        return ((d0$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new d0$b(this.f6378b, this.c, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            if (!this.f6378b.HISPj7KHQ7.contains(this.c)) {
                return null;
            }
            try {
                String string = this.f6378b.HISPj7KHQ7.getString(this.c, "0");
                if (string != null) {
                    return new Double(Double.parseDouble(string));
                }
                return null;
            } catch (ClassCastException e) {
                ClassCastException classCastException = e;
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                MolocoLogger.warn$default(molocoLogger, "ContentValues", "Unexpected value type for key: " + this.c, classCastException, false, 8, (Object) null);
                return null;
            } catch (NumberFormatException e2) {
                NumberFormatException numberFormatException = e2;
                MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
                MolocoLogger.warn$default(molocoLogger2, "ContentValues", "Unexpected value type for key: " + this.c, numberFormatException, false, 8, (Object) null);
                return null;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
