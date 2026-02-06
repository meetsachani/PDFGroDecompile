package oOOO0O0O.o0Ooo000;

import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;

/* renamed from: oOOO0O0O.o0Ooo000.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C5319BsUTWEAMAI {
    public final /* synthetic */ SideSheetBehavior HISPj7KHQ7;
    private final Runnable continueSettlingRunnable = new C4299cWbN6pumKk(this, 9);
    private boolean isContinueSettlingRunnablePosted;
    private int targetState;

    public C5319BsUTWEAMAI(SideSheetBehavior sideSheetBehavior) {
        this.HISPj7KHQ7 = sideSheetBehavior;
    }

    public static /* synthetic */ void HISPj7KHQ7(C5319BsUTWEAMAI bsUTWEAMAI) {
        bsUTWEAMAI.isContinueSettlingRunnablePosted = false;
        SideSheetBehavior sideSheetBehavior = bsUTWEAMAI.HISPj7KHQ7;
        if (sideSheetBehavior.viewDragHelper != null && sideSheetBehavior.viewDragHelper.SJowARcXwM()) {
            bsUTWEAMAI.Wja3o2vx62(bsUTWEAMAI.targetState);
        } else if (sideSheetBehavior.state == 2) {
            sideSheetBehavior.OooOooO(bsUTWEAMAI.targetState);
        }
    }

    public final void Wja3o2vx62(int i) {
        SideSheetBehavior sideSheetBehavior = this.HISPj7KHQ7;
        if (sideSheetBehavior.viewRef != null && sideSheetBehavior.viewRef.get() != null) {
            this.targetState = i;
            if (!this.isContinueSettlingRunnablePosted) {
                Runnable runnable = this.continueSettlingRunnable;
                int i2 = C1550OoooOo0.HISPj7KHQ7;
                ((View) sideSheetBehavior.viewRef.get()).postOnAnimation(runnable);
                this.isContinueSettlingRunnablePosted = true;
            }
        }
    }
}
