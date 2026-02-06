package com.ironsource;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import oOOO0O0O.o000Oooo.C1531OooOoo0;
import oOOO0O0O.o0oo0OoO.C6599OooOo0;
import oOOO0O0O.o0oo0OoO.C6610SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class w6 extends FrameLayout {
    @NotNull
    private final xw a = new a(this);

    public static final class a implements xw {
        final /* synthetic */ w6 a;

        public a(w6 w6Var) {
            this.a = w6Var;
        }

        /* access modifiers changed from: private */
        public static final void a(View view) {
            C8255OooO0o0.OooOOO0(view, "$this_apply");
            view.setEnabled(false);
            view.setClickable(false);
        }

        /* access modifiers changed from: private */
        public static final void b(u2 u2Var, long j) {
            C8255OooO0o0.OooOOO0(u2Var, "$adTools");
            u2Var.e().h().a(true, j);
        }

        /* access modifiers changed from: private */
        public static final void c(u2 u2Var, long j) {
            C8255OooO0o0.OooOOO0(u2Var, "$adTools");
            u2Var.d(new C6599OooOo0(u2Var, j, 3));
        }

        /* access modifiers changed from: private */
        public static final void d(u2 u2Var, long j) {
            C8255OooO0o0.OooOOO0(u2Var, "$adTools");
            u2Var.e().h().a(j);
        }

        public void a(@NotNull View view, @NotNull FrameLayout.LayoutParams layoutParams, @NotNull u2 u2Var) {
            C8255OooO0o0.OooOOO0(view, "view");
            C8255OooO0o0.OooOOO0(layoutParams, "layoutParams");
            C8255OooO0o0.OooOOO0(u2Var, "adTools");
            View childAt = this.a.getChildAt(0);
            long e = on.s.d().d().e();
            if (e <= 0) {
                this.a.removeView(childAt);
                this.a.addView(view, layoutParams);
                u2Var.d(new C6599OooOo0(u2Var, e, 0));
                return;
            }
            u2Var.d(new C6599OooOo0(u2Var, e, 1));
            view.setAlpha(0.0f);
            this.a.addView(view, layoutParams);
            if (childAt != null) {
                childAt.animate().alpha(0.0f).setDuration(e).withStartAction(new C1531OooOoo0(2, childAt)).withEndAction(new C6610SJowARcXwM(this.a, 6, childAt, childAt)).start();
            }
            view.animate().alpha(1.0f).setDuration(e).withEndAction(new C6599OooOo0(u2Var, e, 2)).start();
        }

        /* access modifiers changed from: private */
        public static final void a(u2 u2Var, long j) {
            C8255OooO0o0.OooOOO0(u2Var, "$adTools");
            u2Var.e().h().a(false, j);
        }

        /* access modifiers changed from: private */
        public static final void a(w6 w6Var, View view, View view2) {
            C8255OooO0o0.OooOOO0(w6Var, "this$0");
            C8255OooO0o0.OooOOO0(view2, "$this_apply");
            w6Var.removeView(view);
            view2.setEnabled(true);
            view2.setClickable(true);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public w6(@NotNull Context context) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
    }

    @NotNull
    public final xw getViewBinder() {
        return this.a;
    }
}
