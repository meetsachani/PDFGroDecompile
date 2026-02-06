package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ironsource.d9;
import com.ironsource.on;
import com.ironsource.q9;
import com.ironsource.sdk.controller.v;
import com.ironsource.u5;
import com.ironsource.up;
import com.ironsource.vf;

public class h extends FrameLayout implements up {
    private Context a;

    /* renamed from: b  reason: collision with root package name */
    private v f5158b;
    private final vf c = on.U().f();

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            ViewGroup a2 = h.this.getWindowDecorViewGroup();
            if (a2 != null) {
                a2.addView(h.this);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        public void run() {
            ViewGroup a2 = h.this.getWindowDecorViewGroup();
            if (a2 != null) {
                a2.removeView(h.this);
            }
        }
    }

    public h(Context context) {
        super(context);
        this.a = context;
        setClickable(true);
    }

    private void b() {
        ((Activity) this.a).runOnUiThread(new b());
    }

    private int getNavigationBarPadding() {
        Activity activity = (Activity) this.a;
        try {
            Rect rect = new Rect();
            activity.getWindow().getDecorView().getDrawingRect(rect);
            Rect rect2 = new Rect();
            activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect2);
            if (this.c.H(activity) == 1) {
                int i = rect.bottom - rect2.bottom;
                if (i > 0) {
                    return i;
                }
                return 0;
            }
            int i2 = rect.right - rect2.right;
            if (i2 > 0) {
                return i2;
            }
            return 0;
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            return 0;
        }
    }

    private int getStatusBarHeight() {
        int identifier;
        try {
            Context context = this.a;
            if (context != null && (identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android")) > 0) {
                return this.a.getResources().getDimensionPixelSize(identifier);
            }
        } catch (Exception e) {
            q9.d().a((Throwable) e);
        }
        return 0;
    }

    private int getStatusBarPadding() {
        int statusBarHeight;
        if ((((Activity) this.a).getWindow().getAttributes().flags & 1024) == 0 && (statusBarHeight = getStatusBarHeight()) > 0) {
            return statusBarHeight;
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public ViewGroup getWindowDecorViewGroup() {
        Activity activity = (Activity) this.a;
        if (activity != null) {
            return (ViewGroup) activity.getWindow().getDecorView();
        }
        return null;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f5158b.F();
        this.f5158b.a(true, d9.h.Z);
    }

    public boolean onBackButtonPressed() {
        return u5.a().a((Activity) this.a);
    }

    public void onCloseRequested() {
        b();
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f5158b.B();
        this.f5158b.a(false, d9.h.Z);
        v vVar = this.f5158b;
        if (vVar != null) {
            vVar.a(v.u.Gone);
            this.f5158b.C();
            this.f5158b.D();
        }
        removeAllViews();
    }

    public void onOrientationChanged(String str, int i) {
    }

    private void a() {
        ((Activity) this.a).runOnUiThread(new a());
    }

    private void a(int i, int i2) {
        try {
            Context context = this.a;
            if (context != null) {
                int H = this.c.H(context);
                if (H == 1) {
                    setPadding(0, i, 0, i2);
                } else if (H == 2) {
                    setPadding(0, i, i2, 0);
                }
            }
        } catch (Exception e) {
            q9.d().a((Throwable) e);
        }
    }

    public void a(v vVar) {
        this.f5158b = vVar;
        vVar.a((up) this);
        this.f5158b.E();
        this.a = this.f5158b.q();
        a(getStatusBarPadding(), getNavigationBarPadding());
        a();
    }
}
