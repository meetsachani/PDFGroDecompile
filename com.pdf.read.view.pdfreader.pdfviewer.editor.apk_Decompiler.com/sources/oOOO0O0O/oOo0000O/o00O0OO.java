package oOOO0O0O.oOo0000O;

import java.io.Closeable;

public final class o00O0OO implements o000Oo0 {
    private boolean closed;
    private final o000Oo0 delegate;

    public o00O0OO(o000Oo0 o000oo0) {
        this.delegate = o000oo0;
    }

    public final void DxDJysLV5r(boolean z) {
        this.closed = true;
        this.delegate.DxDJysLV5r(z);
    }

    public final void HISPj7KHQ7(C9720o00O0Oo0 o00o0oo0) {
        if (!this.closed) {
            this.delegate.HISPj7KHQ7(o00o0oo0);
        } else if (o00o0oo0 instanceof Closeable) {
            oo000o.eyd3OXAZgV((Closeable) o00o0oo0);
        }
    }

    public final void Wja3o2vx62(int i) {
        this.delegate.Wja3o2vx62(i);
    }

    public final void eyd3OXAZgV(Throwable th) {
        this.closed = true;
        this.delegate.eyd3OXAZgV(th);
    }
}
