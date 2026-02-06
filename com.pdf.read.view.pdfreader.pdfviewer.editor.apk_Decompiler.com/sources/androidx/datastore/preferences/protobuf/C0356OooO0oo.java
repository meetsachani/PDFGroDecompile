package androidx.datastore.preferences.protobuf;

import java.util.NoSuchElementException;
import oOOO0O0O.o000oOoo.C1676OooO0OO;
import oOOO0O0O.o000oOoo.C1678OooO0o;

/* renamed from: androidx.datastore.preferences.protobuf.OooO0oo  reason: case insensitive filesystem */
public final class C0356OooO0oo extends C1676OooO0OO {
    public C1678OooO0o o0000OO;
    public final OooOO0 o0000OO0;

    public C0356OooO0oo(RopeByteString ropeByteString) {
        OooOO0 oooOO0 = new OooOO0(ropeByteString);
        this.o0000OO0 = oooOO0;
        this.o0000OO = oooOO0.hasNext() ? oooOO0.next().iterator() : null;
    }

    public final boolean hasNext() {
        return this.o0000OO != null;
    }

    public final byte nextByte() {
        C1678OooO0o oooO0o = this.o0000OO;
        if (oooO0o != null) {
            byte nextByte = oooO0o.nextByte();
            if (!this.o0000OO.hasNext()) {
                OooOO0 oooOO0 = this.o0000OO0;
                this.o0000OO = oooOO0.hasNext() ? oooOO0.next().iterator() : null;
            }
            return nextByte;
        }
        throw new NoSuchElementException();
    }
}
