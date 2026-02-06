package oOOO0O0O.o00oOOO0;

import coil.disk.HISPj7KHQ7;
import java.io.Closeable;
import kotlin.Unit;
import oOOO0O0O.oO0oooOO.C8787OooOo;

/* renamed from: oOOO0O0O.o00oOOO0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C3089BsUTWEAMAI implements Closeable {
    private boolean closed;
    private final C3090DxDJysLV5r entry;
    public final /* synthetic */ HISPj7KHQ7 o0000OO0;

    public C3089BsUTWEAMAI(HISPj7KHQ7 hISPj7KHQ7, C3090DxDJysLV5r dxDJysLV5r) {
        this.o0000OO0 = hISPj7KHQ7;
        this.entry = dxDJysLV5r;
    }

    public final C3098eyd3OXAZgV Wja3o2vx62() {
        C3098eyd3OXAZgV Oooo000;
        HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO0;
        synchronized (hISPj7KHQ7) {
            close();
            Oooo000 = hISPj7KHQ7.Oooo000(this.entry.DxDJysLV5r());
        }
        return Oooo000;
    }

    public final void close() {
        if (!this.closed) {
            this.closed = true;
            HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO0;
            synchronized (hISPj7KHQ7) {
                try {
                    C3090DxDJysLV5r dxDJysLV5r = this.entry;
                    dxDJysLV5r.OooO0O0(dxDJysLV5r.R7N8DF4OVS() - 1);
                    if (this.entry.R7N8DF4OVS() == 0 && this.entry.SJowARcXwM()) {
                        C3090DxDJysLV5r dxDJysLV5r2 = this.entry;
                        int i = HISPj7KHQ7.o0000OO0;
                        hISPj7KHQ7.o0Oo0oo(dxDJysLV5r2);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final C8787OooOo eyd3OXAZgV(int i) {
        if (!this.closed) {
            return (C8787OooOo) this.entry.HISPj7KHQ7().get(i);
        }
        throw new IllegalStateException("snapshot is closed".toString());
    }
}
