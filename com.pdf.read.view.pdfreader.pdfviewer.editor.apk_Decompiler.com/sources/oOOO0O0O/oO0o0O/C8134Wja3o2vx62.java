package oOOO0O0O.oO0o0o;

import java.lang.ref.WeakReference;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0o0o.Wja3o2vx62  reason: case insensitive filesystem */
public final class C8134Wja3o2vx62 {
    private final Object value;
    @NotNull
    private final WeakReference<Object> weakReference;

    public C8134Wja3o2vx62(Object obj) {
        this.value = obj;
        this.weakReference = new WeakReference<>(obj);
    }

    public final Object HISPj7KHQ7() {
        if (this.weakReference.get() == null) {
            return this.value;
        }
        Object obj = this.weakReference.get();
        C8255OooO0o0.OooOO0(obj);
        return obj;
    }
}
