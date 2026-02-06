package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class q$f extends Lambda implements Function1<Context, FrameLayout> {
    public final /* synthetic */ View a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public q$f(View view) {
        super(1);
        this.a = view;
    }

    @NotNull
    /* renamed from: a */
    public final FrameLayout invoke(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "it");
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, new ViewGroup.LayoutParams(-1, -1));
        return frameLayout;
    }
}
