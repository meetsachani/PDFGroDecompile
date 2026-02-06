package oOOO0O0O.o000Oooo;

import android.view.WindowInsetsController;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: oOOO0O0O.o000Oooo.OooOooO  reason: case insensitive filesystem */
public final /* synthetic */ class C1532OooOooO implements WindowInsetsController.OnControllableInsetsChangedListener {
    public final /* synthetic */ AtomicBoolean HISPj7KHQ7;

    public /* synthetic */ C1532OooOooO(AtomicBoolean atomicBoolean) {
        this.HISPj7KHQ7 = atomicBoolean;
    }

    public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController, int i) {
        this.HISPj7KHQ7.set((i & 8) != 0);
    }
}
