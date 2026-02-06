package oOOO0O0O.o0ooO0Oo;

import java.io.ByteArrayOutputStream;

/* renamed from: oOOO0O0O.o0ooO0Oo.SJowARcXwM  reason: case insensitive filesystem */
public abstract class C6779SJowARcXwM {
    public byte[] HISPj7KHQ7;
    private int count;
    private int fieldType;
    private int offset;
    private int tag;

    public C6779SJowARcXwM(int i, int i2, int i3) {
        this.tag = i;
        this.fieldType = i2;
        this.count = i3;
    }

    public final int HISPj7KHQ7() {
        return this.tag;
    }

    public final void Wja3o2vx62(int i) {
        this.offset = i;
    }

    public final void eyd3OXAZgV(ByteArrayOutputStream byteArrayOutputStream) {
        C6777OyIbF7L6XB.DxDJysLV5r(this.tag, byteArrayOutputStream);
        C6777OyIbF7L6XB.DxDJysLV5r(this.fieldType, byteArrayOutputStream);
        C6777OyIbF7L6XB.eyd3OXAZgV(this.count, byteArrayOutputStream);
        byte[] bArr = this.HISPj7KHQ7;
        if (bArr.length <= 4) {
            byteArrayOutputStream.write(bArr);
            for (int length = this.HISPj7KHQ7.length; length < 4; length++) {
                byteArrayOutputStream.write(0);
            }
            return;
        }
        C6777OyIbF7L6XB.eyd3OXAZgV(this.offset, byteArrayOutputStream);
    }
}
