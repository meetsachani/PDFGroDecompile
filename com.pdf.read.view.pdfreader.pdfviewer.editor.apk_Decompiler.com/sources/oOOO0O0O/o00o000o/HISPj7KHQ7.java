package oOOO0O0O.o00O000o;

import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class HISPj7KHQ7 {
    private final List<eyd3OXAZgV> activeAudioProcessors = new ArrayList();
    private final ImmutableList<eyd3OXAZgV> audioProcessors;
    private boolean inputEnded;
    private Wja3o2vx62 outputAudioFormat;
    private ByteBuffer[] outputBuffers = new ByteBuffer[0];
    private Wja3o2vx62 pendingOutputAudioFormat;

    public HISPj7KHQ7(ImmutableList immutableList) {
        this.audioProcessors = immutableList;
        Wja3o2vx62 wja3o2vx62 = Wja3o2vx62.BsUTWEAMAI;
        this.outputAudioFormat = wja3o2vx62;
        this.pendingOutputAudioFormat = wja3o2vx62;
        this.inputEnded = false;
    }

    public final boolean BsUTWEAMAI() {
        return this.inputEnded && this.activeAudioProcessors.get(eyd3OXAZgV()).isEnded() && !this.outputBuffers[eyd3OXAZgV()].hasRemaining();
    }

    public final ByteBuffer DxDJysLV5r() {
        if (!R7N8DF4OVS()) {
            return eyd3OXAZgV.HISPj7KHQ7;
        }
        ByteBuffer byteBuffer = this.outputBuffers[eyd3OXAZgV()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        cWbN6pumKk(eyd3OXAZgV.HISPj7KHQ7);
        return this.outputBuffers[eyd3OXAZgV()];
    }

    public final Wja3o2vx62 HISPj7KHQ7(Wja3o2vx62 wja3o2vx62) {
        if (!wja3o2vx62.equals(Wja3o2vx62.BsUTWEAMAI)) {
            for (int i = 0; i < this.audioProcessors.size(); i++) {
                eyd3OXAZgV eyd3oxazgv = this.audioProcessors.get(i);
                Wja3o2vx62 HISPj7KHQ7 = eyd3oxazgv.HISPj7KHQ7(wja3o2vx62);
                if (eyd3oxazgv.isActive()) {
                    C8253OooO0Oo.OooOOO0(!HISPj7KHQ7.equals(Wja3o2vx62.BsUTWEAMAI));
                    wja3o2vx62 = HISPj7KHQ7;
                }
            }
            this.pendingOutputAudioFormat = wja3o2vx62;
            return wja3o2vx62;
        }
        throw new AudioProcessor$UnhandledAudioFormatException(wja3o2vx62);
    }

    public final void OooO00o() {
        for (int i = 0; i < this.audioProcessors.size(); i++) {
            eyd3OXAZgV eyd3oxazgv = this.audioProcessors.get(i);
            eyd3oxazgv.flush();
            eyd3oxazgv.reset();
        }
        this.outputBuffers = new ByteBuffer[0];
        Wja3o2vx62 wja3o2vx62 = Wja3o2vx62.BsUTWEAMAI;
        this.outputAudioFormat = wja3o2vx62;
        this.pendingOutputAudioFormat = wja3o2vx62;
        this.inputEnded = false;
    }

    public final void OyIbF7L6XB(ByteBuffer byteBuffer) {
        if (R7N8DF4OVS() && !this.inputEnded) {
            cWbN6pumKk(byteBuffer);
        }
    }

    public final boolean R7N8DF4OVS() {
        return !this.activeAudioProcessors.isEmpty();
    }

    public final void SJowARcXwM() {
        if (R7N8DF4OVS() && !this.inputEnded) {
            this.inputEnded = true;
            this.activeAudioProcessors.get(0).queueEndOfStream();
        }
    }

    public final void Wja3o2vx62() {
        this.activeAudioProcessors.clear();
        this.outputAudioFormat = this.pendingOutputAudioFormat;
        this.inputEnded = false;
        for (int i = 0; i < this.audioProcessors.size(); i++) {
            eyd3OXAZgV eyd3oxazgv = this.audioProcessors.get(i);
            eyd3oxazgv.flush();
            if (eyd3oxazgv.isActive()) {
                this.activeAudioProcessors.add(eyd3oxazgv);
            }
        }
        this.outputBuffers = new ByteBuffer[this.activeAudioProcessors.size()];
        for (int i2 = 0; i2 <= eyd3OXAZgV(); i2++) {
            this.outputBuffers[i2] = this.activeAudioProcessors.get(i2).getOutput();
        }
    }

    public final void cWbN6pumKk(ByteBuffer byteBuffer) {
        boolean z;
        for (boolean z2 = true; z2; z2 = z) {
            z = false;
            int i = 0;
            while (i <= eyd3OXAZgV()) {
                if (!this.outputBuffers[i].hasRemaining()) {
                    eyd3OXAZgV eyd3oxazgv = this.activeAudioProcessors.get(i);
                    if (!eyd3oxazgv.isEnded()) {
                        ByteBuffer byteBuffer2 = i > 0 ? this.outputBuffers[i - 1] : byteBuffer.hasRemaining() ? byteBuffer : eyd3OXAZgV.HISPj7KHQ7;
                        eyd3oxazgv.queueInput(byteBuffer2);
                        this.outputBuffers[i] = eyd3oxazgv.getOutput();
                        z |= ((long) byteBuffer2.remaining()) - ((long) byteBuffer2.remaining()) > 0 || this.outputBuffers[i].hasRemaining();
                    } else if (!this.outputBuffers[i].hasRemaining() && i < eyd3OXAZgV()) {
                        this.activeAudioProcessors.get(i + 1).queueEndOfStream();
                    }
                }
                i++;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HISPj7KHQ7)) {
            return false;
        }
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj;
        if (this.audioProcessors.size() != hISPj7KHQ7.audioProcessors.size()) {
            return false;
        }
        for (int i = 0; i < this.audioProcessors.size(); i++) {
            if (this.audioProcessors.get(i) != hISPj7KHQ7.audioProcessors.get(i)) {
                return false;
            }
        }
        return true;
    }

    public final int eyd3OXAZgV() {
        return this.outputBuffers.length - 1;
    }

    public final int hashCode() {
        return this.audioProcessors.hashCode();
    }
}
