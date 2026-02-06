package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.publisher.MolocoInitStatus;
import com.moloco.sdk.publisher.MolocoInitializationListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class w$a extends Lambda implements Function0<Unit> {
    public final /* synthetic */ MolocoInitializationListener a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MolocoInitStatus f6359b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public w$a(MolocoInitializationListener molocoInitializationListener, MolocoInitStatus molocoInitStatus) {
        super(0);
        this.a = molocoInitializationListener;
        this.f6359b = molocoInitStatus;
    }

    public final void a() {
        this.a.onMolocoInitializationStatus(this.f6359b);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.INSTANCE;
    }
}
