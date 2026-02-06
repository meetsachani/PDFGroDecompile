package oOOO0O0O.o00O00Oo;

import androidx.media3.common.Wja3o2vx62;
import androidx.media3.decoder.DecoderInputBuffer$InsufficientCapacityException;
import java.nio.ByteBuffer;
import oOOO0O0O.o00O000.C1883OooOooO;

/* renamed from: oOOO0O0O.o00O00Oo.R7N8DF4OVS  reason: case insensitive filesystem */
public class C1930R7N8DF4OVS extends C1927HISPj7KHQ7 {
    private final int bufferReplacementMode;
    public final C1926DxDJysLV5r o0000OO = new C1926DxDJysLV5r();
    public Wja3o2vx62 o0000OO0;
    public ByteBuffer o0000OOO;
    public boolean o0000OOo;
    public ByteBuffer o0000Oo;
    public long o0000Oo0;
    private final int paddingSize;

    static {
        C1883OooOooO.HISPj7KHQ7("media3.decoder");
    }

    public C1930R7N8DF4OVS(int i) {
        this.bufferReplacementMode = i;
        this.paddingSize = 0;
    }

    public final ByteBuffer BsUTWEAMAI(int i) {
        int i2 = this.bufferReplacementMode;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.o0000OOO;
        throw new DecoderInputBuffer$InsufficientCapacityException(byteBuffer == null ? 0 : byteBuffer.capacity(), i);
    }

    public final void R7N8DF4OVS(int i) {
        int i2 = i + this.paddingSize;
        ByteBuffer byteBuffer = this.o0000OOO;
        if (byteBuffer == null) {
            this.o0000OOO = BsUTWEAMAI(i2);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = byteBuffer.position();
        int i3 = i2 + position;
        if (capacity >= i3) {
            this.o0000OOO = byteBuffer;
            return;
        }
        ByteBuffer BsUTWEAMAI = BsUTWEAMAI(i3);
        BsUTWEAMAI.order(byteBuffer.order());
        if (position > 0) {
            byteBuffer.flip();
            BsUTWEAMAI.put(byteBuffer);
        }
        this.o0000OOO = BsUTWEAMAI;
    }

    public void Wja3o2vx62() {
        super.Wja3o2vx62();
        ByteBuffer byteBuffer = this.o0000OOO;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.o0000Oo;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.o0000OOo = false;
    }

    public final void cWbN6pumKk() {
        ByteBuffer byteBuffer = this.o0000OOO;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.o0000Oo;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}
