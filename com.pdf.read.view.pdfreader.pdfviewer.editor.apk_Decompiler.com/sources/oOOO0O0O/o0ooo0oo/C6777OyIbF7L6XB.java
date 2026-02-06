package oOOO0O0O.o0ooO0Oo;

import java.io.ByteArrayOutputStream;
import java.util.TreeMap;

/* renamed from: oOOO0O0O.o0ooO0Oo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C6777OyIbF7L6XB {
    private TreeMap<Integer, C6779SJowARcXwM> ifd = new TreeMap<>();

    public static void DxDJysLV5r(int i, ByteArrayOutputStream byteArrayOutputStream) {
        byteArrayOutputStream.write((i >> 8) & 255);
        byteArrayOutputStream.write(i & 255);
    }

    public static void eyd3OXAZgV(int i, ByteArrayOutputStream byteArrayOutputStream) {
        byteArrayOutputStream.write((i >> 24) & 255);
        byteArrayOutputStream.write((i >> 16) & 255);
        byteArrayOutputStream.write((i >> 8) & 255);
        byteArrayOutputStream.write(i & 255);
    }

    public final void HISPj7KHQ7(C6779SJowARcXwM sJowARcXwM) {
        this.ifd.put(Integer.valueOf(sJowARcXwM.HISPj7KHQ7()), sJowARcXwM);
    }

    public final void Wja3o2vx62(ByteArrayOutputStream byteArrayOutputStream) {
        byteArrayOutputStream.write(77);
        byteArrayOutputStream.write(77);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(42);
        eyd3OXAZgV(8, byteArrayOutputStream);
        DxDJysLV5r(this.ifd.size(), byteArrayOutputStream);
        int size = (this.ifd.size() * 12) + 14;
        for (C6779SJowARcXwM next : this.ifd.values()) {
            int length = (next.HISPj7KHQ7.length + 1) & -2;
            if (length > 4) {
                next.Wja3o2vx62(size);
                size += length;
            }
            next.eyd3OXAZgV(byteArrayOutputStream);
        }
        eyd3OXAZgV(0, byteArrayOutputStream);
        for (C6779SJowARcXwM next2 : this.ifd.values()) {
            byte[] bArr = next2.HISPj7KHQ7;
            if (bArr.length > 4) {
                byteArrayOutputStream.write(bArr);
                if ((next2.HISPj7KHQ7.length & 1) == 1) {
                    byteArrayOutputStream.write(0);
                }
            }
        }
    }
}
