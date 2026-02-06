package com.moloco.sdk.acm.eventprocessing;

import android.database.sqlite.SQLiteException;
import com.moloco.sdk.acm.db.b;
import com.moloco.sdk.acm.db.c;
import com.moloco.sdk.acm.services.DxDJysLV5r;
import com.moloco.sdk.acm.services.eyd3OXAZgV;
import java.util.List;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.acm.eventprocessing.EventProcessorImpl$processEvent$2", f = "EventProcessor.kt", l = {79, 80}, m = "invokeSuspend")
public final class i$c extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f4145b;
    public final /* synthetic */ BsUTWEAMAI c;
    public final /* synthetic */ c d;
    public final /* synthetic */ long e;
    public final /* synthetic */ List<String> f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i$c(String str, BsUTWEAMAI bsUTWEAMAI, c cVar, long j, List<String> list, C9872eyd3OXAZgV<? super i$c> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f4145b = str;
        this.c = bsUTWEAMAI;
        this.d = cVar;
        this.e = j;
        this.f = list;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((i$c) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new i$c(this.f4145b, this.c, this.d, this.e, this.f, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            String str = this.f4145b;
            this.c.Wja3o2vx62.getClass();
            this.c.HISPj7KHQ7.HISPj7KHQ7(new b(0, str, System.currentTimeMillis(), this.d, new Long(this.e), this.f));
            cWbN6pumKk cwbn6pumkk = this.c.eyd3OXAZgV;
            this.a = 1;
            if (((SJowARcXwM) cwbn6pumkk).eyd3OXAZgV(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else if (i == 2) {
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (SQLiteException e2) {
                C8577R7N8DF4OVS r7n8df4ovs = DxDJysLV5r.HISPj7KHQ7;
                DxDJysLV5r.Wja3o2vx62("EventProcessor", "Database error: " + e2.getMessage());
            } catch (Exception e3) {
                C8577R7N8DF4OVS r7n8df4ovs2 = DxDJysLV5r.HISPj7KHQ7;
                DxDJysLV5r.Wja3o2vx62("EventProcessor", "Unexpected error while processing event: " + e3.getMessage());
            }
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        com.moloco.sdk.acm.services.Wja3o2vx62 wja3o2vx62 = this.c.DxDJysLV5r;
        this.a = 2;
        if (((eyd3OXAZgV) wja3o2vx62).HISPj7KHQ7(this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.INSTANCE;
    }
}
