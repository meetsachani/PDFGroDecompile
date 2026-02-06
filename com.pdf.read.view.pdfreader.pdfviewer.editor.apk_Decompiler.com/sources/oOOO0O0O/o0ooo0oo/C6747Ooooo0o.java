package oOOO0O0O.o0ooO0OO;

import com.inmobi.commons.core.configs.AdConfig;

/* renamed from: oOOO0O0O.o0ooO0OO.Ooooo0o  reason: case insensitive filesystem */
public final class C6747Ooooo0o implements C6710OooOOo {
    private static C6724OooOooo c2b = new C6724OooOooo();
    private static final char[] table = {199, 252, 233, 226, 228, 224, 229, 231, 234, 235, 232, 239, 238, 236, 196, 197, 201, 230, 198, 244, 246, 242, 251, 249, 255, 214, 220, 162, 163, 165, 8359, 402, 225, 237, 243, 250, 241, 209, 170, 186, 191, 8976, 172, 189, 188, 161, 171, 187, 9617, 9618, 9619, 9474, 9508, 9569, 9570, 9558, 9557, 9571, 9553, 9559, 9565, 9564, 9563, 9488, 9492, 9524, 9516, 9500, 9472, 9532, 9566, 9567, 9562, 9556, 9577, 9574, 9568, 9552, 9580, 9575, 9576, 9572, 9573, 9561, 9560, 9554, 9555, 9579, 9578, 9496, 9484, 9608, 9604, 9612, 9616, 9600, 945, 223, 915, 960, 931, 963, 181, 964, 934, 920, 937, 948, 8734, 966, 949, 8745, 8801, 177, 8805, 8804, 8992, 8993, 247, 8776, 176, 8729, 183, 8730, 8319, 178, 9632, 160};

    static {
        int i = 0;
        while (true) {
            char[] cArr = table;
            if (i < cArr.length) {
                c2b.BsUTWEAMAI(cArr[i], i + 128);
                i++;
            } else {
                return;
            }
        }
    }

    public final String HISPj7KHQ7(byte[] bArr) {
        int i;
        char[] cArr = new char[r0];
        int i2 = 0;
        for (byte b2 : bArr) {
            byte b3 = b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (b3 >= 32) {
                if (b3 < 128) {
                    i = i2 + 1;
                    cArr[i2] = (char) b3;
                } else {
                    i = i2 + 1;
                    cArr[i2] = table[b3 - 128];
                }
                i2 = i;
            }
        }
        return new String(cArr, 0, i2);
    }

    public final byte[] Wja3o2vx62(String str) {
        int i;
        char[] charArray = str.toCharArray();
        byte[] bArr = new byte[charArray.length];
        int i2 = 0;
        for (char c : charArray) {
            if (c < 128) {
                i = i2 + 1;
                bArr[i2] = (byte) c;
            } else {
                byte eyd3OXAZgV = (byte) c2b.eyd3OXAZgV(c);
                if (eyd3OXAZgV != 0) {
                    i = i2 + 1;
                    bArr[i2] = eyd3OXAZgV;
                }
            }
            i2 = i;
        }
        if (i2 == r1) {
            return bArr;
        }
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, 0, bArr2, 0, i2);
        return bArr2;
    }

    public final byte[] eyd3OXAZgV(char c) {
        if (c < 128) {
            return new byte[]{(byte) c};
        }
        byte eyd3OXAZgV = (byte) c2b.eyd3OXAZgV(c);
        if (eyd3OXAZgV == 0) {
            return new byte[0];
        }
        return new byte[]{eyd3OXAZgV};
    }
}
