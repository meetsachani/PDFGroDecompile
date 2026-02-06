package oOOO0O0O.o00O000o;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public abstract class BsUTWEAMAI implements eyd3OXAZgV {
    public Wja3o2vx62 Wja3o2vx62;
    private ByteBuffer buffer;
    public Wja3o2vx62 eyd3OXAZgV;
    private boolean inputEnded;
    private ByteBuffer outputBuffer;
    private Wja3o2vx62 pendingInputAudioFormat;
    private Wja3o2vx62 pendingOutputAudioFormat;

    public BsUTWEAMAI() {
        ByteBuffer byteBuffer = eyd3OXAZgV.HISPj7KHQ7;
        this.buffer = byteBuffer;
        this.outputBuffer = byteBuffer;
        Wja3o2vx62 wja3o2vx62 = Wja3o2vx62.BsUTWEAMAI;
        this.pendingInputAudioFormat = wja3o2vx62;
        this.pendingOutputAudioFormat = wja3o2vx62;
        this.Wja3o2vx62 = wja3o2vx62;
        this.eyd3OXAZgV = wja3o2vx62;
    }

    public void BsUTWEAMAI() {
    }

    public void DxDJysLV5r() {
    }

    public final Wja3o2vx62 HISPj7KHQ7(Wja3o2vx62 wja3o2vx62) {
        this.pendingInputAudioFormat = wja3o2vx62;
        this.pendingOutputAudioFormat = eyd3OXAZgV(wja3o2vx62);
        return isActive() ? this.pendingOutputAudioFormat : Wja3o2vx62.BsUTWEAMAI;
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

    public abstract Wja3o2vx62 eyd3OXAZgV(Wja3o2vx62 wja3o2vx62);

    public final void flush() {
        this.outputBuffer = eyd3OXAZgV.HISPj7KHQ7;
        this.inputEnded = false;
        this.Wja3o2vx62 = this.pendingInputAudioFormat;
        this.eyd3OXAZgV = this.pendingOutputAudioFormat;
        DxDJysLV5r();
    }

    public ByteBuffer getOutput() {
        ByteBuffer byteBuffer = this.outputBuffer;
        this.outputBuffer = eyd3OXAZgV.HISPj7KHQ7;
        return byteBuffer;
    }

    public boolean isActive() {
        return this.pendingOutputAudioFormat != Wja3o2vx62.BsUTWEAMAI;
    }

    public boolean isEnded() {
        return this.inputEnded && this.outputBuffer == eyd3OXAZgV.HISPj7KHQ7;
    }

    public final void queueEndOfStream() {
        this.inputEnded = true;
        BsUTWEAMAI();
    }

    public final void reset() {
        flush();
        this.buffer = eyd3OXAZgV.HISPj7KHQ7;
        Wja3o2vx62 wja3o2vx62 = Wja3o2vx62.BsUTWEAMAI;
        this.pendingInputAudioFormat = wja3o2vx62;
        this.pendingOutputAudioFormat = wja3o2vx62;
        this.Wja3o2vx62 = wja3o2vx62;
        this.eyd3OXAZgV = wja3o2vx62;
        R7N8DF4OVS();
    }
}
