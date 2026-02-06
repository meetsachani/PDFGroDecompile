package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.g$a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$startCollectingPlaylistItemDisplaying$1$1", f = "TemplateWebView.kt", l = {84}, m = "emit")
public final class b$c$a$a extends ContinuationImpl {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6538b;
    public /* synthetic */ Object c;
    public final /* synthetic */ eyd3OXAZgV d;
    public int e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b$c$a$a(eyd3OXAZgV eyd3oxazgv, C9872eyd3OXAZgV<? super b$c$a$a> eyd3oxazgv2) {
        super(eyd3oxazgv2);
        this.d = eyd3oxazgv;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.emit((g$a) null, this);
    }
}
