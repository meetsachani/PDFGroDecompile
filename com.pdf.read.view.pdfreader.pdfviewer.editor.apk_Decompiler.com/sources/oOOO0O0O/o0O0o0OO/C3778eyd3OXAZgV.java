package oOOO0O0O.o0O0O0oo;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.HISPj7KHQ7;
import oOOO0O0O.o0O0O0oO.C3768eyd3OXAZgV;
import oOOO0O0O.o0O0OO0O.OooO0o;

/* renamed from: oOOO0O0O.o0O0O0oo.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C3778eyd3OXAZgV implements C3777cWbN6pumKk {
    private final int height;
    @Nullable
    private C3768eyd3OXAZgV request;
    private final int width;

    public C3778eyd3OXAZgV() {
        if (OooO0o.OyIbF7L6XB(Integer.MIN_VALUE, Integer.MIN_VALUE)) {
            this.width = Integer.MIN_VALUE;
            this.height = Integer.MIN_VALUE;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648");
    }

    @Nullable
    public final C3768eyd3OXAZgV getRequest() {
        return this.request;
    }

    public final void getSize(@NonNull C3774R7N8DF4OVS r7n8df4ovs) {
        ((HISPj7KHQ7) r7n8df4ovs).OooO0Oo(this.width, this.height);
    }

    public void onDestroy() {
    }

    public void onLoadFailed(Drawable drawable) {
    }

    public void onLoadStarted(@Nullable Drawable drawable) {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public final void removeCallback(@NonNull C3774R7N8DF4OVS r7n8df4ovs) {
    }

    public final void setRequest(@Nullable C3768eyd3OXAZgV eyd3oxazgv) {
        this.request = eyd3oxazgv;
    }
}
