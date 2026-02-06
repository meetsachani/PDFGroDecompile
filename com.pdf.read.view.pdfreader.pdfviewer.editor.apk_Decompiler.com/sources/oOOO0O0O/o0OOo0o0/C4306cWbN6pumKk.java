package oOOO0O0O.o0OOo0o0;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer$InsufficientCapacityException;
import java.nio.ByteBuffer;
import oOOO0O0O.o0OOo0O.C4165OooOooO;

/* renamed from: oOOO0O0O.o0OOo0o0.cWbN6pumKk  reason: case insensitive filesystem */
public class C4306cWbN6pumKk extends C4303HISPj7KHQ7 {
    private final int bufferReplacementMode;
    public ByteBuffer o0000OO;
    public final C4302DxDJysLV5r o0000OO0 = new C4302DxDJysLV5r();
    public boolean o0000OOO;
    public long o0000OOo;
    public ByteBuffer o0000Oo0;
    private final int paddingSize;

    static {
        C4165OooOooO.HISPj7KHQ7("goog.exo.decoder");
    }

    public C4306cWbN6pumKk(int i) {
        this.bufferReplacementMode = i;
        this.paddingSize = 0;
    }

    public final ByteBuffer R7N8DF4OVS(int i) {
        int i2 = this.bufferReplacementMode;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.o0000OO;
        throw new DecoderInputBuffer$InsufficientCapacityException(byteBuffer == null ? 0 : byteBuffer.capacity(), i);
    }

    public final void SJowARcXwM() {
        ByteBuffer byteBuffer = this.o0000OO;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.o0000Oo0;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    public void Wja3o2vx62() {
        super.Wja3o2vx62();
        ByteBuffer byteBuffer = this.o0000OO;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.o0000Oo0;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.o0000OOO = false;
    }

    public final void cWbN6pumKk(int i) {
        int i2 = i + this.paddingSize;
        ByteBuffer byteBuffer = this.o0000OO;
        if (byteBuffer == null) {
            this.o0000OO = R7N8DF4OVS(i2);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = byteBuffer.position();
        int i3 = i2 + position;
        if (capacity >= i3) {
            this.o0000OO = byteBuffer;
            return;
        }
        ByteBuffer R7N8DF4OVS = R7N8DF4OVS(i3);
        R7N8DF4OVS.order(byteBuffer.order());
        if (position > 0) {
            byteBuffer.flip();
            R7N8DF4OVS.put(byteBuffer);
        }
        this.o0000OO = R7N8DF4OVS;
    }
}
