package oOOO0O0O.oOO0oO0O;

import java.io.ByteArrayOutputStream;
import oOOO0O0O.oOOO00oO.C9191DxDJysLV5r;

/* renamed from: oOOO0O0O.oOO0oO0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9101HISPj7KHQ7 {
    private final ByteArrayOutputStream bos = new ByteArrayOutputStream();

    public final void BsUTWEAMAI(byte[][] bArr) {
        try {
            for (byte[] write : bArr) {
                this.bos.write(write);
            }
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    public final void DxDJysLV5r(byte[] bArr) {
        try {
            this.bos.write(bArr);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    public final void HISPj7KHQ7(boolean z) {
        this.bos.write(z ? 1 : 0);
    }

    public final void R7N8DF4OVS(int i) {
        while (this.bos.size() < i) {
            this.bos.write(0);
        }
    }

    public final void SJowARcXwM(int i) {
        this.bos.write((byte) (i >>> 24));
        this.bos.write((byte) (i >>> 16));
        this.bos.write((byte) (i >>> 8));
        this.bos.write((byte) i);
    }

    public final byte[] Wja3o2vx62() {
        return this.bos.toByteArray();
    }

    public final void cWbN6pumKk() {
        this.bos.write((byte) 128);
        this.bos.write((byte) 32896);
    }

    public final void eyd3OXAZgV(C9191DxDJysLV5r dxDJysLV5r) {
        try {
            this.bos.write(dxDJysLV5r.getEncoded());
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }
}
