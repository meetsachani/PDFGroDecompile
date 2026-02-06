package oOOO0O0O.oO0000oO;

import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;

/* renamed from: oOOO0O0O.oO0000oO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C7191HISPj7KHQ7 extends Handler {
    private final WeakReference<Object> mOwnerInstanceRef;

    public C7191HISPj7KHQ7(Object obj) {
        super(Looper.myLooper());
        this.mOwnerInstanceRef = new WeakReference<>(obj);
    }
}
