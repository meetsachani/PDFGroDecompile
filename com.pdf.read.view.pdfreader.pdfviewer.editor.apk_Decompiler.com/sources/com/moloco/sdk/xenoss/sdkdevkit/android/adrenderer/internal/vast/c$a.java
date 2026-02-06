package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import android.content.Context;
import android.view.View;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.C6960OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class c$a extends Lambda implements Function1<Context, View> {
    public final /* synthetic */ Function2<Context, C6960OooO0oO, View> a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HISPj7KHQ7 f6606b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c$a(Function2<? super Context, ? super C6960OooO0oO, ? extends View> function2, HISPj7KHQ7 hISPj7KHQ7) {
        super(1);
        this.a = function2;
        this.f6606b = hISPj7KHQ7;
    }

    @NotNull
    /* renamed from: a */
    public final View invoke(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "ctx");
        return this.a.invoke(context, this.f6606b);
    }
}
