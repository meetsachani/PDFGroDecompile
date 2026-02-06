package io.ktor.client.engine;

import io.ktor.client.HISPj7KHQ7;
import io.ktor.http.UnsafeHeaderException;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.reflect.KType;
import kotlin.reflect.TypesJVMKt;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0O00.R7N8DF4OVS;
import oOOO0O0O.oO0O0O.OooOO0;
import oOOO0O0O.oO0O0O0.eyd3OXAZgV;
import oOOO0O0O.oO0O0o0O.BsUTWEAMAI;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8261OooOOO;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OOo.C9764HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.oOo0oooO.C9931HISPj7KHQ7;
import oOOO0O0O.oOo0oooO.C9935R7N8DF4OVS;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.engine.HttpClientEngine$install$1", f = "HttpClientEngine.kt", l = {70, 82}, m = "invokeSuspend")
final class HttpClientEngine$install$1 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, Object, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ HISPj7KHQ7 $client;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ oOOO0O0O.oO0O00.HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpClientEngine$install$1(HISPj7KHQ7 hISPj7KHQ7, oOOO0O0O.oO0O00.HISPj7KHQ7 hISPj7KHQ72, C9872eyd3OXAZgV<? super HttpClientEngine$install$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$client = hISPj7KHQ7;
        this.this$0 = hISPj7KHQ72;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        C7730eyd3OXAZgV eyd3oxazgv;
        eyd3OXAZgV eyd3oxazgv2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7730eyd3OXAZgV eyd3oxazgv3 = (C7730eyd3OXAZgV) this.L$0;
            Object obj2 = this.L$1;
            io.ktor.client.request.Wja3o2vx62 wja3o2vx62 = new io.ktor.client.request.Wja3o2vx62();
            wja3o2vx62.OooO0oO((io.ktor.client.request.Wja3o2vx62) eyd3oxazgv3.DxDJysLV5r());
            Class<Object> cls = Object.class;
            if (obj2 == null) {
                wja3o2vx62.OooO00o(C9931HISPj7KHQ7.HISPj7KHQ7);
                C8261OooOOO OooO0Oo = C8256OooO0oO.OooO0Oo(cls);
                wja3o2vx62.OooO0O0(oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOo0o(TypesJVMKt.getJavaType((KType) OooO0Oo), C8256OooO0oO.Wja3o2vx62(cls), OooO0Oo));
            } else if (obj2 instanceof C9935R7N8DF4OVS) {
                wja3o2vx62.OooO00o(obj2);
                wja3o2vx62.OooO0O0((C9764HISPj7KHQ7) null);
            } else {
                wja3o2vx62.OooO00o(obj2);
                C8261OooOOO OooO0Oo2 = C8256OooO0oO.OooO0Oo(cls);
                wja3o2vx62.OooO0O0(oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOo0o(TypesJVMKt.getJavaType((KType) OooO0Oo2), C8256OooO0oO.Wja3o2vx62(cls), OooO0Oo2));
            }
            this.$client.OooO0oo().HISPj7KHQ7(oOOO0O0O.oO0O0O0o.HISPj7KHQ7.Wja3o2vx62());
            eyd3oxazgv2 = wja3o2vx62.Wja3o2vx62();
            HISPj7KHQ7 hISPj7KHQ7 = this.$client;
            ((BsUTWEAMAI) eyd3oxazgv2.HISPj7KHQ7()).BsUTWEAMAI(R7N8DF4OVS.Wja3o2vx62(), hISPj7KHQ7.DxDJysLV5r());
            ArrayList arrayList = new ArrayList();
            for (Object next : eyd3oxazgv2.BsUTWEAMAI().names()) {
                if (OooOO0.OooOOo().contains((String) next)) {
                    arrayList.add(next);
                }
            }
            if (!(!arrayList.isEmpty())) {
                oOOO0O0O.oO0O00.HISPj7KHQ7 hISPj7KHQ72 = this.this$0;
                for (oOOO0O0O.oO0O00.Wja3o2vx62 wja3o2vx622 : eyd3oxazgv2.cWbN6pumKk()) {
                    if (!hISPj7KHQ72.OoooooO().contains(wja3o2vx622)) {
                        throw new IllegalArgumentException(("Engine doesn't support " + wja3o2vx622).toString());
                    }
                }
                oOOO0O0O.oO0O00.HISPj7KHQ7 hISPj7KHQ73 = this.this$0;
                this.L$0 = eyd3oxazgv3;
                this.L$1 = eyd3oxazgv2;
                this.label = 1;
                Object HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7(hISPj7KHQ73, eyd3oxazgv2, this);
                if (HISPj7KHQ7 == coroutineSingletons) {
                    return coroutineSingletons;
                }
                Object obj3 = HISPj7KHQ7;
                eyd3oxazgv = eyd3oxazgv3;
                obj = obj3;
            } else {
                throw new UnsafeHeaderException(arrayList.toString());
            }
        } else if (i == 1) {
            eyd3oxazgv2 = (eyd3OXAZgV) this.L$1;
            eyd3oxazgv = (C7730eyd3OXAZgV) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else if (i == 2) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        io.ktor.client.call.HISPj7KHQ7 hISPj7KHQ74 = new io.ktor.client.call.HISPj7KHQ7(this.$client, eyd3oxazgv2, (oOOO0O0O.oO0O0O0.BsUTWEAMAI) obj);
        final C9972eyd3OXAZgV R7N8DF4OVS = hISPj7KHQ74.R7N8DF4OVS();
        this.$client.OooO0oo().HISPj7KHQ7(oOOO0O0O.oO0O0O0o.HISPj7KHQ7.BsUTWEAMAI());
        C8395OoooOoO OooOOOO = SJowARcXwM.OooOOOO(R7N8DF4OVS.getCoroutineContext());
        final HISPj7KHQ7 hISPj7KHQ75 = this.$client;
        OooOOOO.Oooo000(new Function1<Throwable, Unit>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@Nullable Throwable th) {
                if (th != null) {
                    hISPj7KHQ75.OooO0oo().HISPj7KHQ7(oOOO0O0O.oO0O0O0o.HISPj7KHQ7.eyd3OXAZgV());
                }
            }
        });
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        if (eyd3oxazgv.cWbN6pumKk(hISPj7KHQ74, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull C7730eyd3OXAZgV eyd3oxazgv, @NotNull Object obj, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv2) {
        HttpClientEngine$install$1 httpClientEngine$install$1 = new HttpClientEngine$install$1(this.$client, this.this$0, eyd3oxazgv2);
        httpClientEngine$install$1.L$0 = eyd3oxazgv;
        httpClientEngine$install$1.L$1 = obj;
        return httpClientEngine$install$1.invokeSuspend(Unit.INSTANCE);
    }
}
