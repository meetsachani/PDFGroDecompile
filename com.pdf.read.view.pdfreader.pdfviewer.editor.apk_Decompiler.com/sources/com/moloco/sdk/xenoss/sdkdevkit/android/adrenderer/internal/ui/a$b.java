package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

public final class a$b extends Lambda implements Function0<Unit> {
    public final /* synthetic */ Function1<String, Unit> a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f6551b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a$b(Function1<? super String, Unit> function1, String str) {
        super(0);
        this.a = function1;
        this.f6551b = str;
    }

    public final void a() {
        this.a.invoke(this.f6551b);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.INSTANCE;
    }
}
