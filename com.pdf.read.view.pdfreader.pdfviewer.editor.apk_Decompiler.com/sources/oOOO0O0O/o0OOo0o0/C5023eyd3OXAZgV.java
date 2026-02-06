package oOOO0O0O.o0OoO0o0;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.WeakReference;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o0OOO0O0.Wja3o2vx62;

/* renamed from: oOOO0O0O.o0OoO0o0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C5023eyd3OXAZgV {
    public final /* synthetic */ BottomSheetBehavior HISPj7KHQ7;
    private final Runnable continueSettlingRunnable = new Wja3o2vx62(this, 4);
    /* access modifiers changed from: private */
    public boolean isContinueSettlingRunnablePosted;
    /* access modifiers changed from: private */
    public int targetState;

    public C5023eyd3OXAZgV(BottomSheetBehavior bottomSheetBehavior) {
        this.HISPj7KHQ7 = bottomSheetBehavior;
    }

    public final void eyd3OXAZgV(int i) {
        BottomSheetBehavior bottomSheetBehavior = this.HISPj7KHQ7;
        WeakReference weakReference = bottomSheetBehavior.o0000oO0;
        if (weakReference != null && weakReference.get() != null) {
            this.targetState = i;
            if (!this.isContinueSettlingRunnablePosted) {
                Runnable runnable = this.continueSettlingRunnable;
                int i2 = C1550OoooOo0.HISPj7KHQ7;
                ((View) bottomSheetBehavior.o0000oO0.get()).postOnAnimation(runnable);
                this.isContinueSettlingRunnablePosted = true;
            }
        }
    }
}
