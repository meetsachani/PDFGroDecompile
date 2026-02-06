package oOOO0O0O.o00Oo0;

import androidx.compose.foundation.text.Handle;
import oOOO0O0O.o00000OO.eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00Oo0.OooO0o0  reason: case insensitive filesystem */
public final class C2357OooO0o0 {
    private final Handle handle;
    private final long position;

    public C2357OooO0o0(Handle handle2, long j) {
        this.handle = handle2;
        this.position = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2357OooO0o0)) {
            return false;
        }
        C2357OooO0o0 oooO0o0 = (C2357OooO0o0) obj;
        return this.handle == oooO0o0.handle && eyd3OXAZgV.DxDJysLV5r(this.position, oooO0o0.position);
    }

    public final int hashCode() {
        long j = this.position;
        int i = eyd3OXAZgV.HISPj7KHQ7;
        return Long.hashCode(j) + (this.handle.hashCode() * 31);
    }

    public final String toString() {
        return "SelectionHandleInfo(handle=" + this.handle + ", position=" + eyd3OXAZgV.OooO0O0(this.position) + ')';
    }
}
