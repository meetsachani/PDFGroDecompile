package oOOO0O0O.o00O00oO;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import oOOO0O0O.o00O000o.eyd3OXAZgV;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00Oo.C1930R7N8DF4OVS;
import oOOO0O0O.o00O0OoO.C2200Oooo00O;
import oOOO0O0O.o0OoooOO.C5481OooO0O0;

/* renamed from: oOOO0O0O.o00O00oO.OoooO0O  reason: case insensitive filesystem */
public final class C2053OoooO0O {
    private static final int CHECKSUM_INDEX = 22;
    private static final int FIRST_AUDIO_SAMPLE_PAGE_SEQUENCE_NUMBER = 2;
    private static final byte[] OGG_DEFAULT_COMMENT_HEADER_PAGE = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};
    private static final byte[] OGG_DEFAULT_ID_HEADER_PAGE = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, Byte.MIN_VALUE, -69, 0, 0, 0, 0, 0};
    private static final int OGG_PACKET_HEADER_LENGTH = 28;
    private static final int SERIAL_NUMBER = 0;
    private int granulePosition = 0;
    private ByteBuffer outputBuffer = eyd3OXAZgV.HISPj7KHQ7;
    private int pageSequenceNumber = 2;

    public static void eyd3OXAZgV(ByteBuffer byteBuffer, long j, int i, int i2, boolean z) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        byteBuffer.put(z ? (byte) 2 : 0);
        byteBuffer.putLong(j);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i);
        byteBuffer.putInt(0);
        byteBuffer.put(C5481OooO0O0.HISPj7KHQ7((long) i2));
    }

    public final void HISPj7KHQ7(C1930R7N8DF4OVS r7n8df4ovs, List list) {
        int i;
        C1930R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovs;
        r7n8df4ovs2.o0000OOO.getClass();
        if (r7n8df4ovs2.o0000OOO.limit() - r7n8df4ovs2.o0000OOO.position() != 0) {
            byte[] bArr = (this.pageSequenceNumber == 2 && (list.size() == 1 || list.size() == 3)) ? (byte[]) list.get(0) : null;
            ByteBuffer byteBuffer = r7n8df4ovs2.o0000OOO;
            int position = byteBuffer.position();
            int limit = byteBuffer.limit();
            int i2 = limit - position;
            int i3 = (i2 + 255) / 255;
            int i4 = i3 + 27 + i2;
            if (this.pageSequenceNumber == 2) {
                int length = bArr != null ? bArr.length + 28 : OGG_DEFAULT_ID_HEADER_PAGE.length;
                i4 += OGG_DEFAULT_COMMENT_HEADER_PAGE.length + length;
                i = length;
            } else {
                i = 0;
            }
            if (this.outputBuffer.capacity() < i4) {
                this.outputBuffer = ByteBuffer.allocate(i4).order(ByteOrder.LITTLE_ENDIAN);
            } else {
                this.outputBuffer.clear();
            }
            ByteBuffer byteBuffer2 = this.outputBuffer;
            if (this.pageSequenceNumber == 2) {
                if (bArr != null) {
                    eyd3OXAZgV(byteBuffer2, 0, 0, 1, true);
                    byteBuffer2.put(C5481OooO0O0.HISPj7KHQ7((long) bArr.length));
                    byteBuffer2.put(bArr);
                    byteBuffer2.putInt(22, C1919OooOo0o.OooO0O0(byteBuffer2.arrayOffset(), bArr.length + 28, 0, byteBuffer2.array()));
                    byteBuffer2.position(bArr.length + 28);
                } else {
                    byteBuffer2.put(OGG_DEFAULT_ID_HEADER_PAGE);
                }
                byteBuffer2.put(OGG_DEFAULT_COMMENT_HEADER_PAGE);
            }
            int Wja3o2vx62 = this.granulePosition + ((int) ((C2200Oooo00O.Wja3o2vx62(byteBuffer.get(0), byteBuffer.limit() > 1 ? byteBuffer.get(1) : 0) * 48000) / 1000000));
            this.granulePosition = Wja3o2vx62;
            ByteBuffer byteBuffer3 = byteBuffer2;
            eyd3OXAZgV(byteBuffer2, (long) Wja3o2vx62, this.pageSequenceNumber, i3, false);
            for (int i5 = 0; i5 < i3; i5++) {
                if (i2 >= 255) {
                    byteBuffer3.put((byte) -1);
                    i2 -= 255;
                } else {
                    byteBuffer3.put((byte) i2);
                    i2 = 0;
                }
            }
            while (position < limit) {
                byteBuffer3.put(byteBuffer.get(position));
                position++;
            }
            byteBuffer.position(byteBuffer.limit());
            byteBuffer3.flip();
            if (this.pageSequenceNumber == 2) {
                byte[] array = byteBuffer3.array();
                byte[] bArr2 = OGG_DEFAULT_COMMENT_HEADER_PAGE;
                byteBuffer3.putInt(i + bArr2.length + 22, C1919OooOo0o.OooO0O0(byteBuffer3.arrayOffset() + i + bArr2.length, byteBuffer3.limit() - byteBuffer3.position(), 0, array));
            } else {
                byteBuffer3.putInt(22, C1919OooOo0o.OooO0O0(byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
            }
            this.pageSequenceNumber++;
            this.outputBuffer = byteBuffer3;
            r7n8df4ovs.Wja3o2vx62();
            r7n8df4ovs2.R7N8DF4OVS(this.outputBuffer.remaining());
            r7n8df4ovs2.o0000OOO.put(this.outputBuffer);
            r7n8df4ovs.cWbN6pumKk();
        }
    }

    public final void Wja3o2vx62() {
        this.outputBuffer = eyd3OXAZgV.HISPj7KHQ7;
        this.granulePosition = 0;
        this.pageSequenceNumber = 2;
    }
}
