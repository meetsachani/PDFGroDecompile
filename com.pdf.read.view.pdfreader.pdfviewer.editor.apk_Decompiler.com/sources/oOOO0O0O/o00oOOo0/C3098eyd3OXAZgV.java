package oOOO0O0O.o00oOOO0;

import coil.disk.HISPj7KHQ7;
import kotlin.Unit;
import oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8787OooOo;

/* renamed from: oOOO0O0O.o00oOOO0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C3098eyd3OXAZgV {
    public final /* synthetic */ HISPj7KHQ7 HISPj7KHQ7;
    private boolean closed;
    private final C3090DxDJysLV5r entry;
    private final boolean[] written;

    public C3098eyd3OXAZgV(HISPj7KHQ7 hISPj7KHQ7, C3090DxDJysLV5r dxDJysLV5r) {
        this.HISPj7KHQ7 = hISPj7KHQ7;
        this.entry = dxDJysLV5r;
        this.written = new boolean[hISPj7KHQ7.valueCount];
    }

    public final C3090DxDJysLV5r BsUTWEAMAI() {
        return this.entry;
    }

    public final C8787OooOo DxDJysLV5r(int i) {
        C8787OooOo oooOo;
        HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
        synchronized (hISPj7KHQ7) {
            if (!this.closed) {
                this.written[i] = true;
                Object obj = this.entry.eyd3OXAZgV().get(i);
                C3094R7N8DF4OVS OyIbF7L6XB = hISPj7KHQ7.fileSystem;
                C8787OooOo oooOo2 = (C8787OooOo) obj;
                if (!OyIbF7L6XB.cWbN6pumKk(oooOo2)) {
                    C3167R7N8DF4OVS.HISPj7KHQ7(OyIbF7L6XB.OooO0o0(oooOo2));
                }
                oooOo = (C8787OooOo) obj;
            } else {
                throw new IllegalStateException("editor is closed".toString());
            }
        }
        return oooOo;
    }

    public final C3089BsUTWEAMAI HISPj7KHQ7() {
        C3089BsUTWEAMAI Oooo00O;
        HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
        synchronized (hISPj7KHQ7) {
            Wja3o2vx62(true);
            Oooo00O = hISPj7KHQ7.Oooo00O(this.entry.DxDJysLV5r());
        }
        return Oooo00O;
    }

    public final boolean[] R7N8DF4OVS() {
        return this.written;
    }

    public final void Wja3o2vx62(boolean z) {
        HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
        synchronized (hISPj7KHQ7) {
            try {
                if (!this.closed) {
                    if (C8255OooO0o0.OooO0o(this.entry.Wja3o2vx62(), this)) {
                        HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, this, z);
                    }
                    this.closed = true;
                    Unit unit = Unit.INSTANCE;
                } else {
                    throw new IllegalStateException("editor is closed".toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void eyd3OXAZgV() {
        if (C8255OooO0o0.OooO0o(this.entry.Wja3o2vx62(), this)) {
            this.entry.OooO0Oo();
        }
    }
}
