package oOOO0O0O.Oooo000;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.activity.ComponentActivity;
import com.facebook.appevents.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Oooo000.OooO0Oo  reason: case insensitive filesystem */
public final class C0587OooO0Oo implements OooO0OO, ViewTreeObserver.OnDrawListener, Runnable {
    private Runnable currentRunnable;
    private final long endWatchTimeMillis = (SystemClock.uptimeMillis() + ((long) 10000));
    public final /* synthetic */ ComponentActivity o0000OO0;
    private boolean onDrawScheduled;

    public C0587OooO0Oo(ComponentActivity componentActivity) {
        this.o0000OO0 = componentActivity;
    }

    public static void HISPj7KHQ7(C0587OooO0Oo oooO0Oo) {
        Runnable runnable = oooO0Oo.currentRunnable;
        if (runnable != null) {
            runnable.run();
            oooO0Oo.currentRunnable = null;
        }
    }

    public final void Wja3o2vx62(View view) {
        if (!this.onDrawScheduled) {
            this.onDrawScheduled = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }
    }

    public final void execute(Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "runnable");
        this.currentRunnable = runnable;
        View decorView = this.o0000OO0.getWindow().getDecorView();
        C8255OooO0o0.OooOO0o(decorView, "window.decorView");
        if (!this.onDrawScheduled) {
            decorView.postOnAnimation(new DxDJysLV5r(this, 13));
        } else if (C8255OooO0o0.OooO0o(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    public final void onDraw() {
        Runnable runnable = this.currentRunnable;
        ComponentActivity componentActivity = this.o0000OO0;
        if (runnable != null) {
            runnable.run();
            this.currentRunnable = null;
            if (componentActivity.getFullyDrawnReporter().BsUTWEAMAI()) {
                this.onDrawScheduled = false;
                componentActivity.getWindow().getDecorView().post(this);
            }
        } else if (SystemClock.uptimeMillis() > this.endWatchTimeMillis) {
            this.onDrawScheduled = false;
            componentActivity.getWindow().getDecorView().post(this);
        }
    }

    public final void run() {
        this.o0000OO0.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
