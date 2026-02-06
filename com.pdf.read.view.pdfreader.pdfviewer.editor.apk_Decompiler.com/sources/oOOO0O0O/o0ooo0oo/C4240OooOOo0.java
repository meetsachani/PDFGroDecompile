package oOOO0O0O.o0OOo0Oo;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: oOOO0O0O.o0OOo0Oo.OooOOo0  reason: case insensitive filesystem */
public abstract class C4240OooOOo0 implements C4232OooO0Oo {
    public C4231OooO0OO Wja3o2vx62;
    private ByteBuffer buffer;
    public C4231OooO0OO eyd3OXAZgV;
    private boolean inputEnded;
    private ByteBuffer outputBuffer;
    private C4231OooO0OO pendingInputAudioFormat;
    private C4231OooO0OO pendingOutputAudioFormat;

    public C4240OooOOo0() {
        ByteBuffer byteBuffer = C4232OooO0Oo.HISPj7KHQ7;
        this.buffer = byteBuffer;
        this.outputBuffer = byteBuffer;
        C4231OooO0OO oooO0OO = C4231OooO0OO.BsUTWEAMAI;
        this.pendingInputAudioFormat = oooO0OO;
        this.pendingOutputAudioFormat = oooO0OO;
        this.Wja3o2vx62 = oooO0OO;
        this.eyd3OXAZgV = oooO0OO;
    }

    public void BsUTWEAMAI() {
    }

    public void DxDJysLV5r() {
    }

    public final C4231OooO0OO HISPj7KHQ7(C4231OooO0OO oooO0OO) {
        this.pendingInputAudioFormat = oooO0OO;
        this.pendingOutputAudioFormat = eyd3OXAZgV(oooO0OO);
        return isActive() ? this.pendingOutputAudioFormat : C4231OooO0OO.BsUTWEAMAI;
    }

    public void R7N8DF4OVS() {
    }

    public final boolean Wja3o2vx62() {
        return this.outputBuffer.hasRemaining();
    }

    public final ByteBuffer cWbN6pumKk(int i) {
        if (this.buffer.capacity() < i) {
            this.buffer = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.buffer.clear();
        }
        ByteBuffer byteBuffer = this.buffer;
        this.outputBuffer = byteBuffer;
        return byteBuffer;
    }

    public abstract C4231OooO0OO eyd3OXAZgV(C4231OooO0OO oooO0OO);

    public final void flush() {
        this.outputBuffer = C4232OooO0Oo.HISPj7KHQ7;
        this.inputEnded = false;
        this.Wja3o2vx62 = this.pendingInputAudioFormat;
        this.eyd3OXAZgV = this.pendingOutputAudioFormat;
        DxDJysLV5r();
    }

    public ByteBuffer getOutput() {
        ByteBuffer byteBuffer = this.outputBuffer;
        this.outputBuffer = C4232OooO0Oo.HISPj7KHQ7;
        return byteBuffer;
    }

    public boolean isActive() {
        return this.pendingOutputAudioFormat != C4231OooO0OO.BsUTWEAMAI;
    }

    public boolean isEnded() {
        return this.inputEnded && this.outputBuffer == C4232OooO0Oo.HISPj7KHQ7;
    }

    public final void queueEndOfStream() {
        this.inputEnded = true;
        BsUTWEAMAI();
    }

    public final void reset() {
        flush();
        this.buffer = C4232OooO0Oo.HISPj7KHQ7;
        C4231OooO0OO oooO0OO = C4231OooO0OO.BsUTWEAMAI;
        this.pendingInputAudioFormat = oooO0OO;
        this.pendingOutputAudioFormat = oooO0OO;
        this.Wja3o2vx62 = oooO0OO;
        this.eyd3OXAZgV = oooO0OO;
        R7N8DF4OVS();
    }
}
