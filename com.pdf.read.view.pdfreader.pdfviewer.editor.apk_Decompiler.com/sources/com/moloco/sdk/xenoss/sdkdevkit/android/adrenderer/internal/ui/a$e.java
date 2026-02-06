package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6920OooOOOo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOOO;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class a$e extends Lambda implements Function1<String, Unit> {
    public final /* synthetic */ OooOOOO a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f6553b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a$e(OooOOOO oooOOOO, String str) {
        super(1);
        this.a = oooOOOO;
        this.f6553b = str;
    }

    public final void a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "it");
        ((C6920OooOOOo) this.a).HISPj7KHQ7(this.f6553b);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((String) obj);
        return Unit.INSTANCE;
    }
}
