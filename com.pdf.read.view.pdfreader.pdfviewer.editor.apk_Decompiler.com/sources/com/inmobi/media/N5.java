package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class N5 extends Lambda implements Function0 {
    public final /* synthetic */ Q5 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ short f4391b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public N5(Q5 q5, short s) {
        super(0);
        this.a = q5;
        this.f4391b = s;
    }

    public final Object invoke() {
        I6.a((byte) 2, "InMobiInterstitial", "RenderProcess of the WebView has crashed. Please create another adUnit");
        C5810f5 f5Var = this.a.j;
        if (f5Var != null) {
            String e = Q5.e();
            C8255OooO0o0.OooOO0o(e, "access$getTAG$cp(...)");
            ((C5825g5) f5Var).b(e, "RenderProcess of the WebView has crashed. Please create another adUnit");
        }
        this.a.a(true, this.f4391b);
        this.a.P = null;
        return Unit.INSTANCE;
    }
}
