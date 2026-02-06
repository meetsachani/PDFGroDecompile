package com.moloco.sdk.internal.services.bidtoken;

import com.itextpdf.text.pdf.PdfBoolean;
import com.moloco.sdk.acm.DxDJysLV5r;
import com.moloco.sdk.acm.HISPj7KHQ7;
import com.moloco.sdk.internal.client_metrics_data.a;
import com.moloco.sdk.internal.client_metrics_data.c;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.o0ooOOo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.services.bidtoken.ServerBidTokenServiceImpl$bidToken$2", f = "ServerBidTokenService.kt", l = {190, 215}, m = "invokeSuspend")
public final class z$a extends SuspendLambda implements Function1<C9872eyd3OXAZgV<? super OyIbF7L6XB>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OooOO0 f6373b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public z$a(OooOO0 oooOO0, C9872eyd3OXAZgV<? super z$a> eyd3oxazgv) {
        super(1, eyd3oxazgv);
        this.f6373b = oooOO0;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@Nullable C9872eyd3OXAZgV<? super OyIbF7L6XB> eyd3oxazgv) {
        return ((z$a) create(eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new z$a(this.f6373b, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            this.f6373b.getClass();
            OooOO0.DxDJysLV5r("[Thread: " + Thread.currentThread().getName() + "] Acquired lock, fetching status of current token");
            OooO oooO = this.f6373b.eyd3OXAZgV;
            this.a = 1;
            obj = oooO.HISPj7KHQ7(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else if (i == 2) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b0 b0Var = (b0) obj;
        OooOO0.eyd3OXAZgV(this.f6373b, "[Thread: " + Thread.currentThread().getName() + "] bidToken status: " + b0Var);
        boolean z = false;
        if (b0Var.b()) {
            HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7;
            DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(a.ServerBidTokenCached.b());
            String str = "true";
            dxDJysLV5r.BsUTWEAMAI(c.Result.b(), str);
            dxDJysLV5r.BsUTWEAMAI("initial_fetch", PdfBoolean.FALSE);
            b0 b0Var2 = b0.EXPIRING;
            if (b0Var != b0Var2) {
                str = PdfBoolean.FALSE;
            }
            dxDJysLV5r.BsUTWEAMAI("expiring", str);
            HISPj7KHQ7.OooO0oO(dxDJysLV5r);
            OooOO0 oooOO0 = this.f6373b;
            OyIbF7L6XB oyIbF7L6XB = oooOO0.eyd3OXAZgV.eyd3OXAZgV;
            if (b0Var == b0Var2) {
                OooOO0.eyd3OXAZgV(oooOO0, "[Thread: " + Thread.currentThread().getName() + "] bidToken is expiring, returning cached, and refreshing async");
                OooOO0 oooOO02 = this.f6373b;
                oooOO02.getClass();
                OooOO0.DxDJysLV5r("[Thread: " + Thread.currentThread().getName() + "] Refreshing token async");
                DxDJysLV5r dxDJysLV5r2 = new DxDJysLV5r(a.ServerBidTokenAsyncRefresh.b());
                o0ooOOo o0ooooo = oooOO02.R7N8DF4OVS;
                if (o0ooooo != null) {
                    z = o0ooooo.isActive();
                }
                dxDJysLV5r2.BsUTWEAMAI("async", String.valueOf(z));
                HISPj7KHQ7.OooO0oO(dxDJysLV5r2);
                o0ooOOo o0ooooo2 = oooOO02.R7N8DF4OVS;
                if (o0ooooo2 == null || !o0ooooo2.isActive()) {
                    OooOO0.DxDJysLV5r("[Thread: " + Thread.currentThread().getName() + "] Scheduling to fetch token from server");
                    oooOO02.R7N8DF4OVS = kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(oooOO02.Wja3o2vx62, (C9869SJowARcXwM) null, (CoroutineStart) null, new z$d(oooOO02, (C9872eyd3OXAZgV<? super z$d>) null), 3);
                } else {
                    OooOO0.DxDJysLV5r("[Thread: " + Thread.currentThread().getName() + "] Async refresh already in progress. Returning");
                }
            } else {
                OooOO0.eyd3OXAZgV(oooOO0, "[Thread: " + Thread.currentThread().getName() + "] bidToken doesn't need refresh, returning cached");
            }
            return oyIbF7L6XB;
        }
        this.f6373b.getClass();
        OooOO0.DxDJysLV5r("[Thread: " + Thread.currentThread().getName() + "] bidToken needs refresh, fetching new token");
        OooOO0 oooOO03 = this.f6373b;
        OyIbF7L6XB oyIbF7L6XB2 = eyd3OXAZgV.Wja3o2vx62;
        this.a = 2;
        obj = oooOO03.HISPj7KHQ7(oyIbF7L6XB2, false, false, this);
        return obj == coroutineSingletons ? coroutineSingletons : obj;
    }
}
