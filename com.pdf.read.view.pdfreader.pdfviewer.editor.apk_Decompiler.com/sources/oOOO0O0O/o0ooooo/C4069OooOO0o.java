package oOOO0O0O.o0OOOoO;

import java.util.Arrays;

/* renamed from: oOOO0O0O.o0OOOoO.OooOO0o  reason: case insensitive filesystem */
public final class C4069OooOO0o extends C4079OooOoOO {
    private final byte[] clearBlob;
    private final byte[] encryptedBlob;

    public C4069OooOO0o(byte[] bArr, byte[] bArr2) {
        this.clearBlob = bArr;
        this.encryptedBlob = bArr2;
    }

    public final byte[] HISPj7KHQ7() {
        return this.clearBlob;
    }

    public final byte[] Wja3o2vx62() {
        return this.encryptedBlob;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4079OooOoOO)) {
            return false;
        }
        C4079OooOoOO oooOoOO = (C4079OooOoOO) obj;
        boolean z = oooOoOO instanceof C4069OooOO0o;
        if (Arrays.equals(this.clearBlob, z ? ((C4069OooOO0o) oooOoOO).clearBlob : ((C4069OooOO0o) oooOoOO).clearBlob)) {
            if (Arrays.equals(this.encryptedBlob, z ? ((C4069OooOO0o) oooOoOO).encryptedBlob : ((C4069OooOO0o) oooOoOO).encryptedBlob)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Arrays.hashCode(this.clearBlob) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.encryptedBlob);
    }

    public final String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.clearBlob) + ", encryptedBlob=" + Arrays.toString(this.encryptedBlob) + "}";
    }
}
