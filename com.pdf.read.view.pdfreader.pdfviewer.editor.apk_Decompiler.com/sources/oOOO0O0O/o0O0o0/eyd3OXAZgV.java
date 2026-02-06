package oOOO0O0O.o0O0o0;

import com.inmobi.commons.core.configs.AdConfig;

public final class eyd3OXAZgV {
    private final byte[] a = new byte[32];

    public final int HISPj7KHQ7(Object obj) {
        int hashCode = obj.hashCode();
        byte[] bArr = this.a;
        return (bArr[hashCode & (bArr.length - 1)] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) - 1;
    }

    public final void Wja3o2vx62(int i) {
        int i2 = 0;
        while (true) {
            byte[] bArr = this.a;
            if (i2 < bArr.length) {
                byte b2 = bArr[i2];
                int i3 = i + 1;
                if (b2 == i3) {
                    bArr[i2] = (byte) ((byte) ((byte) ((byte) 0)));
                } else if (b2 > i3) {
                    bArr[i2] = (byte) ((byte) ((byte) ((byte) ((byte) (b2 - 1)))));
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final void eyd3OXAZgV(String str, int i) {
        int hashCode = str.hashCode();
        byte[] bArr = this.a;
        int length = hashCode & (bArr.length - 1);
        if (i < 255) {
            bArr[length] = (byte) ((byte) ((byte) ((byte) ((byte) (i + 1)))));
        } else {
            bArr[length] = (byte) ((byte) ((byte) ((byte) 0)));
        }
    }
}
