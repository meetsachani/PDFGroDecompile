package com.ironsource;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import oOOO0O0O.o0000Oo0.OooO0OO;
import oOOO0O0O.o0oo0OoO.C6612cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class cx {
    @NotNull
    private final tp a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private View f4681b;
    private boolean c;
    @NotNull
    private final ViewTreeObserver.OnGlobalLayoutListener d = new OooO0OO(this, 2);
    @NotNull
    private final ViewTreeObserver.OnWindowFocusChangeListener e = new C6612cWbN6pumKk(this, 0);
    @NotNull
    private final Rect f = new Rect();

    public cx(@NotNull tp tpVar) {
        C8255OooO0o0.OooOOO0(tpVar, "onVisibilityChangeListener");
        this.a = tpVar;
    }

    private final void a() {
        boolean c2 = c();
        if (this.c != c2) {
            this.c = c2;
            this.a.a(c2);
        }
    }

    public final void b() {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        View view = this.f4681b;
        if (!(view == null || (viewTreeObserver2 = view.getViewTreeObserver()) == null)) {
            viewTreeObserver2.removeOnGlobalLayoutListener(this.d);
        }
        View view2 = this.f4681b;
        if (!(view2 == null || (viewTreeObserver = view2.getViewTreeObserver()) == null)) {
            viewTreeObserver.removeOnWindowFocusChangeListener(this.e);
        }
        this.f4681b = null;
    }

    public final boolean c() {
        View view = this.f4681b;
        if (view != null) {
            return dx.a(view, this.f);
        }
        return false;
    }

    public final void a(@NotNull View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        this.f4681b = view;
        view.getViewTreeObserver().addOnGlobalLayoutListener(this.d);
        view.getViewTreeObserver().addOnWindowFocusChangeListener(this.e);
    }

    /* access modifiers changed from: private */
    public static final void a(cx cxVar) {
        C8255OooO0o0.OooOOO0(cxVar, "this$0");
        cxVar.a();
    }

    /* access modifiers changed from: private */
    public static final void a(cx cxVar, boolean z) {
        C8255OooO0o0.OooOOO0(cxVar, "this$0");
        cxVar.a();
    }
}
