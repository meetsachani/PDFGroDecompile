package oOOO0O0O.OooO;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Paint;
import android.view.View;
import oOOO0O0O.OooOo0O.C0456R7N8DF4OVS;

/* renamed from: oOOO0O0O.OooO.OooOO0o  reason: case insensitive filesystem */
public final class C0379OooOO0o extends AnimatorListenerAdapter {
    private final View a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f3624b = false;

    public C0379OooOO0o(View view) {
        this.a = view;
    }

    public final void onAnimationEnd(Animator animator) {
        eyd3OXAZgV.HISPj7KHQ7(this.a, 1.0f);
        if (this.f3624b) {
            this.a.setLayerType(0, (Paint) null);
        }
    }

    public final void onAnimationStart(Animator animator) {
        View view = this.a;
        int i = C0456R7N8DF4OVS.HISPj7KHQ7;
        if (view.hasOverlappingRendering() && this.a.getLayerType() == 0) {
            this.f3624b = true;
            this.a.setLayerType(2, (Paint) null);
        }
    }
}
