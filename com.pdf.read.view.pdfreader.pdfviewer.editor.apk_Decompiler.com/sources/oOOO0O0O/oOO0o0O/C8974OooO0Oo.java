package oOOO0O0O.oOO0O0o;

import java.security.AccessController;
import org.bouncycastle.jcajce.provider.drbg.Wja3o2vx62;

/* renamed from: oOOO0O0O.oOO0O0o.OooO0Oo  reason: case insensitive filesystem */
public final class C8974OooO0Oo implements OyIbF7L6XB {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ C8975OooO0o0 Wja3o2vx62;
    private final int numBytes;

    public C8974OooO0Oo(C8975OooO0o0 oooO0o0, int i) {
        this.Wja3o2vx62 = oooO0o0;
        this.HISPj7KHQ7 = i;
        this.numBytes = (i + 7) / 8;
    }

    public final byte[] HISPj7KHQ7(long j) {
        int i = this.numBytes;
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 != i) {
            C8975OooO0o0 oooO0o0 = this.Wja3o2vx62;
            oooO0o0.getClass();
            int intValue = ((Integer) AccessController.doPrivileged(new OooO0OO(oooO0o0, bArr, i2, i - i2))).intValue();
            if (intValue <= -1) {
                break;
            }
            i2 += intValue;
            int i3 = Wja3o2vx62.HISPj7KHQ7;
            try {
                Thread.sleep(j);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        if (i2 == i) {
            return bArr;
        }
        throw new InternalError("unable to fully read random source");
    }

    public final byte[] Wja3o2vx62() {
        return HISPj7KHQ7(0);
    }

    public final int eyd3OXAZgV() {
        return this.HISPj7KHQ7;
    }
}
