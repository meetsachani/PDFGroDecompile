package oOOO0O0O.o00oOOO0;

import java.io.Closeable;
import oOOO0O0O.oO0oooOO.C8787OooOo;

/* renamed from: oOOO0O0O.o00oOOO0.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C3093OyIbF7L6XB implements Closeable {
    private final C3089BsUTWEAMAI snapshot;

    public C3093OyIbF7L6XB(C3089BsUTWEAMAI bsUTWEAMAI) {
        this.snapshot = bsUTWEAMAI;
    }

    public final C8787OooOo DxDJysLV5r() {
        return this.snapshot.eyd3OXAZgV(0);
    }

    public final C3095SJowARcXwM Wja3o2vx62() {
        C3098eyd3OXAZgV Wja3o2vx62 = this.snapshot.Wja3o2vx62();
        if (Wja3o2vx62 != null) {
            return new C3095SJowARcXwM(Wja3o2vx62);
        }
        return null;
    }

    public final void close() {
        this.snapshot.close();
    }

    public final C8787OooOo eyd3OXAZgV() {
        return this.snapshot.eyd3OXAZgV(1);
    }
}
