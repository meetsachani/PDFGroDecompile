package com.moloco.sdk.internal;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000Oooo.C1550OoooOo0;

public final class b0$b extends Lambda implements Function0<Unit> {
    public final /* synthetic */ View a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ cWbN6pumKk f6267b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b0$b(View view, cWbN6pumKk cwbn6pumkk) {
        super(0);
        this.a = view;
        this.f6267b = cwbn6pumkk;
    }

    public final void a() {
        View view = this.a;
        cWbN6pumKk cwbn6pumkk = this.f6267b;
        int i = C1550OoooOo0.HISPj7KHQ7;
        if (view.isAttachedToWindow()) {
            cWbN6pumKk.HISPj7KHQ7(view, cwbn6pumkk);
        } else {
            view.addOnAttachStateChangeListener(new R7N8DF4OVS(view, cwbn6pumkk, view));
        }
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.INSTANCE;
    }
}
