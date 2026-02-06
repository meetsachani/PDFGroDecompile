package oOOO0O0O.oOO0O0o;

import java.io.IOException;
import java.security.PrivilegedAction;

public final class OooO0OO implements PrivilegedAction {
    public final /* synthetic */ C8975OooO0o0 DxDJysLV5r;
    public final /* synthetic */ byte[] HISPj7KHQ7;
    public final /* synthetic */ int Wja3o2vx62;
    public final /* synthetic */ int eyd3OXAZgV;

    public OooO0OO(C8975OooO0o0 oooO0o0, byte[] bArr, int i, int i2) {
        this.DxDJysLV5r = oooO0o0;
        this.HISPj7KHQ7 = bArr;
        this.Wja3o2vx62 = i;
        this.eyd3OXAZgV = i2;
    }

    public final Object run() {
        try {
            return Integer.valueOf(this.DxDJysLV5r.seedStream.read(this.HISPj7KHQ7, this.Wja3o2vx62, this.eyd3OXAZgV));
        } catch (IOException unused) {
            throw new InternalError("unable to read random source");
        }
    }
}
