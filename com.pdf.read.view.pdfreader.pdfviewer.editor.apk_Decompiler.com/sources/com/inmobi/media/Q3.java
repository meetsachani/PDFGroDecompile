package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import oOOO0O0O.o0oo0OOO.C6536OooOOo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Q3 extends RelativeLayout {
    public final Activity a;

    /* renamed from: b  reason: collision with root package name */
    public int f4409b = -1;
    public Y3 c;
    public T3 d;
    public Vc e;
    public C5810f5 f;
    public Pd g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Q3(Activity activity) {
        super(activity);
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.a = activity;
    }

    public final void a(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        Context context = getContext();
        C8255OooO0o0.OooOO0o(context, "getContext(...)");
        C6014t3 t3Var = new C6014t3(context, (byte) 4, this.f);
        t3Var.setId(65503);
        t3Var.setOnTouchListener(new C6536OooOOo0(this, 0));
        linearLayout.addView(t3Var, layoutParams);
    }

    public final void b(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        Context context = getContext();
        C8255OooO0o0.OooOO0o(context, "getContext(...)");
        C6014t3 t3Var = new C6014t3(context, (byte) 2, this.f);
        t3Var.setId(65516);
        t3Var.setOnTouchListener(new C6536OooOOo0(this, 2));
        linearLayout.addView(t3Var, layoutParams);
    }

    public final void c(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        Context context = getContext();
        C8255OooO0o0.OooOO0o(context, "getContext(...)");
        C6014t3 t3Var = new C6014t3(context, (byte) 6, this.f);
        t3Var.setId(1048283);
        t3Var.setOnTouchListener(new C6536OooOOo0(this, 1));
        linearLayout.addView(t3Var, layoutParams);
    }

    public final void d(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        Context context = getContext();
        C8255OooO0o0.OooOO0o(context, "getContext(...)");
        C6014t3 t3Var = new C6014t3(context, (byte) 3, this.f);
        t3Var.setId(65502);
        t3Var.setOnTouchListener(new C6536OooOOo0(this, 3));
        linearLayout.addView(t3Var, layoutParams);
    }

    @Nullable
    public final Vc getUserLeftApplicationListener() {
        return this.e;
    }

    public final void setEmbeddedBrowserUpdateListener(@NotNull T3 t3) {
        C8255OooO0o0.OooOOO0(t3, "browserUpdateListener");
        this.d = t3;
    }

    public final void setLogger(@NotNull C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(f5Var, "logger");
        this.f = f5Var;
    }

    public final void setUserLeftApplicationListener(@Nullable Vc vc) {
        this.e = vc;
    }

    public static final boolean a(Q3 q3, View view, MotionEvent motionEvent) {
        C8255OooO0o0.OooOOO0(q3, "this$0");
        Y3 y3 = q3.c;
        if (y3 == null) {
            T3 t3 = q3.d;
            if (t3 != null) {
                P4.a(((O4) t3).a);
            }
            return true;
        } else if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            if (y3.canGoBack()) {
                y3.goBack();
            } else {
                T3 t32 = q3.d;
                if (t32 != null) {
                    P4.a(((O4) t32).a);
                }
            }
            return true;
        } else {
            if (motionEvent.getAction() == 0) {
                view.setBackgroundColor(-16711681);
            }
            return true;
        }
    }

    public static final boolean b(Q3 q3, View view, MotionEvent motionEvent) {
        U3 u3;
        C8255OooO0o0.OooOOO0(q3, "this$0");
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            Y3 y3 = q3.c;
            if (!(y3 == null || (u3 = y3.g) == null)) {
                U3.a(u3, 5, true, (String) null, 12);
            }
            T3 t3 = q3.d;
            if (t3 != null) {
                P4.a(((O4) t3).a);
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public static final boolean c(Q3 q3, View view, MotionEvent motionEvent) {
        C8255OooO0o0.OooOOO0(q3, "this$0");
        Y3 y3 = q3.c;
        if (y3 == null) {
            return true;
        }
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            if (y3.canGoForward()) {
                y3.goForward();
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public static final boolean d(Q3 q3, View view, MotionEvent motionEvent) {
        U3 u3;
        C8255OooO0o0.OooOOO0(q3, "this$0");
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            Y3 y3 = q3.c;
            if (!(y3 == null || (u3 = y3.g) == null)) {
                U3.a(u3, 6, true, (String) null, 12);
            }
            Y3 y32 = q3.c;
            if (y32 != null) {
                y32.reload();
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }
}
