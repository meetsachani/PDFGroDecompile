package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import org.jetbrains.annotations.NotNull;

public final class c0$b extends Lambda implements Function0<C8501OooooOo> {
    public final /* synthetic */ BsUTWEAMAI a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c0$b(BsUTWEAMAI bsUTWEAMAI) {
        super(0);
        this.a = bsUTWEAMAI;
    }

    @NotNull
    /* renamed from: a */
    public final C8501OooooOo invoke() {
        return this.a.getAdLoader().isLoaded();
    }
}
