package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.acm.HISPj7KHQ7;
import com.moloco.sdk.acm.SJowARcXwM;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.OooOOO0;
import com.moloco.sdk.internal.client_metrics_data.d;
import com.moloco.sdk.internal.services.init.OyIbF7L6XB;
import com.moloco.sdk.publisher.MediationInfo;
import com.moloco.sdk.service_locator.R7N8DF4OVS;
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

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.InitializationHandler$startInitialization$2", f = "InitializationHandler.kt", l = {132, 136}, m = "invokeSuspend")
public final class v$f extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super OooOOO0>, Object> {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public long f6358b;
    public int c;
    public final /* synthetic */ OooOo00 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ MediationInfo f;
    public final /* synthetic */ OyIbF7L6XB g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public v$f(OooOo00 oooOo00, String str, MediationInfo mediationInfo, OyIbF7L6XB oyIbF7L6XB, C9872eyd3OXAZgV<? super v$f> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.d = oooOo00;
        this.e = str;
        this.f = mediationInfo;
        this.g = oyIbF7L6XB;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super OooOOO0> eyd3oxazgv) {
        return ((v$f) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new v$f(this.d, this.e, this.f, this.g, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        SJowARcXwM sJowARcXwM;
        long j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.c;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "InitializationHandler", "startInitialization switch to Dispatchers.IO", (Throwable) null, false, 12, (Object) null);
            HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7;
            SJowARcXwM OooO = HISPj7KHQ7.OooO(d.SDKInit.b());
            this.d.HISPj7KHQ7.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            R7N8DF4OVS r7n8df4ovs = R7N8DF4OVS.HISPj7KHQ7;
            String str = this.e;
            MediationInfo mediationInfo = this.f;
            this.a = OooO;
            this.f6358b = currentTimeMillis;
            this.c = 1;
            obj = ((com.moloco.sdk.internal.services.init.SJowARcXwM) R7N8DF4OVS.BsUTWEAMAI.getValue()).HISPj7KHQ7(str, mediationInfo, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            sJowARcXwM = OooO;
            j = currentTimeMillis;
        } else if (i == 1) {
            j = this.f6358b;
            Wja3o2vx62.Wja3o2vx62(obj);
            sJowARcXwM = (SJowARcXwM) this.a;
        } else if (i == 2) {
            OooOOO0 oooOOO0 = (OooOOO0) this.a;
            Wja3o2vx62.Wja3o2vx62(obj);
            return oooOOO0;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        OooOOO0 oooOOO02 = (OooOOO0) obj;
        this.d.HISPj7KHQ7.getClass();
        long currentTimeMillis2 = System.currentTimeMillis() - j;
        OooOo00 oooOo00 = this.d;
        OyIbF7L6XB oyIbF7L6XB = this.g;
        this.a = oooOOO02;
        this.c = 2;
        return OooOo00.HISPj7KHQ7(oooOo00, oooOOO02, currentTimeMillis2, oyIbF7L6XB, sJowARcXwM, this) == coroutineSingletons ? coroutineSingletons : oooOOO02;
    }
}
