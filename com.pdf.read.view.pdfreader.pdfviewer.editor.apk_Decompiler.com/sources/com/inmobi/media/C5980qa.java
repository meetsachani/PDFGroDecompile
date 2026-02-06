package com.inmobi.media;

import java.util.Objects;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00ooO0O.C3336OooO0o0;
import oOOO0O0O.o00ooO0O.C3367R7N8DF4OVS;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.o0oo0OOO.C6559Oooo0oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.qa  reason: case insensitive filesystem */
public final class C5980qa implements C3367R7N8DF4OVS {
    public final /* synthetic */ C6063wa a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C6007sa f4558b;

    public C5980qa(C6063wa waVar, C6007sa saVar) {
        this.a = waVar;
        this.f4558b = saVar;
    }

    public static final void a(Function1 function1, C5965pa paVar) {
        C8255OooO0o0.OooOOO0(function1, "$onComplete");
        C8255OooO0o0.OooOOO0(paVar, "$result");
        function1.invoke(paVar);
    }

    public final void onBillingServiceDisconnected() {
        this.a.getClass();
        Kb.a((Runnable) new C6559Oooo0oo(0, this.a, this.f4558b));
    }

    public final void onBillingSetupFinished(C3336OooO0o0 oooO0o0) {
        Object obj;
        C8255OooO0o0.OooOOO0(oooO0o0, "billingResult");
        this.a.getClass();
        Objects.toString(oooO0o0);
        if (oooO0o0.Wja3o2vx62() == 0) {
            obj = C5950oa.a;
        } else {
            int Wja3o2vx62 = oooO0o0.Wja3o2vx62();
            String HISPj7KHQ7 = oooO0o0.HISPj7KHQ7();
            C8255OooO0o0.OooOO0o(HISPj7KHQ7, "getDebugMessage(...)");
            obj = new C5935na(HISPj7KHQ7, Wja3o2vx62);
        }
        Kb.a((Runnable) new C6530OooOO0o(16, (Object) this.f4558b, obj));
    }

    public static final void a(Function1 function1, C6063wa waVar) {
        C8255OooO0o0.OooOOO0(function1, "$onComplete");
        C8255OooO0o0.OooOOO0(waVar, "this$0");
        function1.invoke(new C5935na("Billing Service Disconnected", -1));
    }
}
