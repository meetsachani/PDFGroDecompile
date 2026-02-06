package oOOO0O0O.o0OOoo0O;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0Oo.C4258Oooo0o0;
import oOOO0O0O.o0OOo0o0.C4306cWbN6pumKk;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;

public final class cWbN6pumKk {
    private static final long DECODER_DELAY_FRAMES = 529;
    private static final String TAG = "C2Mp3TimestampTracker";
    private long anchorTimestampUs;
    private long processedFrames;
    private boolean seenInvalidMpegAudioHeader;

    public final long HISPj7KHQ7(long j) {
        return Math.max(0, ((this.processedFrames - DECODER_DELAY_FRAMES) * 1000000) / j) + this.anchorTimestampUs;
    }

    public final void Wja3o2vx62() {
        this.anchorTimestampUs = 0;
        this.processedFrames = 0;
        this.seenInvalidMpegAudioHeader = false;
    }

    public final long eyd3OXAZgV(Oooo000 oooo000, C4306cWbN6pumKk cwbn6pumkk) {
        if (this.processedFrames == 0) {
            this.anchorTimestampUs = cwbn6pumkk.o0000OOo;
        }
        if (this.seenInvalidMpegAudioHeader) {
            return cwbn6pumkk.o0000OOo;
        }
        ByteBuffer byteBuffer = cwbn6pumkk.o0000OO;
        byteBuffer.getClass();
        byte b2 = 0;
        for (int i = 0; i < 4; i++) {
            b2 = (b2 << 8) | (byteBuffer.get(i) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        }
        int OyIbF7L6XB = C4258Oooo0o0.OyIbF7L6XB(b2);
        if (OyIbF7L6XB == -1) {
            this.seenInvalidMpegAudioHeader = true;
            this.processedFrames = 0;
            this.anchorTimestampUs = cwbn6pumkk.o0000OOo;
            C4632OooOOOo.R7N8DF4OVS(TAG, "MPEG audio header is invalid.");
            return cwbn6pumkk.o0000OOo;
        }
        long HISPj7KHQ7 = HISPj7KHQ7((long) oooo000.o000O0);
        this.processedFrames += (long) OyIbF7L6XB;
        return HISPj7KHQ7;
    }
}
