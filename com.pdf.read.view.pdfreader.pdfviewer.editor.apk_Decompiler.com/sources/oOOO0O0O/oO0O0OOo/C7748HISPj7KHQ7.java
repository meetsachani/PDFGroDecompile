package oOOO0O0O.oO0O0ooo;

import com.ironsource.m5;
import oOOO0O0O.oO0OO00.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0O0ooo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7748HISPj7KHQ7 implements BsUTWEAMAI {
    public final Object OooooO0() {
        return C7750eyd3OXAZgV.Empty;
    }

    public final void close() {
    }

    public final void o00000O0(Object obj) {
        C7750eyd3OXAZgV eyd3oxazgv = (C7750eyd3OXAZgV) obj;
        C8255OooO0o0.OooOOO0(eyd3oxazgv, m5.p);
        if (eyd3oxazgv != C7750eyd3OXAZgV.Empty) {
            throw new IllegalArgumentException("Only ChunkBuffer.Empty instance could be recycled.".toString());
        }
    }
}
