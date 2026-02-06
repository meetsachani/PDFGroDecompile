package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oOoo0.C8491OoooOO0;

public final class b$d extends Lambda implements Function0<Unit> {
    public final /* synthetic */ C8491OoooOO0 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f6790b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b$d(C8491OoooOO0 ooooOO0, Function0<Unit> function0) {
        super(0);
        this.a = ooooOO0;
        this.f6790b = function0;
    }

    public final void a() {
        C8491OoooOO0 ooooOO0 = this.a;
        Function0<Unit> function0 = this.f6790b;
        float f = HISPj7KHQ7.HISPj7KHQ7;
        if (((Boolean) ((C7031OooOo0o) ooooOO0).getValue()).booleanValue()) {
            function0.invoke();
        }
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.INSTANCE;
    }
}
