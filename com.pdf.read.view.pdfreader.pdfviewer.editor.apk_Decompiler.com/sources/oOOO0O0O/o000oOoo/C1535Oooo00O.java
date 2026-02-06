package oOOO0O0O.o000Oooo;

import android.os.Build;
import android.view.View;
import android.view.WindowInsetsController;

/* renamed from: oOOO0O0O.o000Oooo.Oooo00O  reason: case insensitive filesystem */
public final class C1535Oooo00O {
    private final Oooo000 mImpl;

    public C1535Oooo00O(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.mImpl = new C1533OooOooo(view);
        } else {
            this.mImpl = new C1530OooOoo(view);
        }
    }

    public final void HISPj7KHQ7() {
        this.mImpl.HISPj7KHQ7();
    }

    public final void Wja3o2vx62() {
        this.mImpl.Wja3o2vx62();
    }

    public C1535Oooo00O(WindowInsetsController windowInsetsController) {
        this.mImpl = new C1533OooOooo(windowInsetsController);
    }
}
