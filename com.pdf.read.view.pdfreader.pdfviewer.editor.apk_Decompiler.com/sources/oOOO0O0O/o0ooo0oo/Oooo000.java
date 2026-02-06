package oOOO0O0O.o0OOo0Oo;

import androidx.media3.common.PlaybackException;

public final class Oooo000 implements C4244OooOo0o {
    private static final int AC3_BUFFER_MULTIPLICATION_FACTOR = 2;
    private static final int MAX_PCM_BUFFER_DURATION_US = 750000;
    private static final int MIN_PCM_BUFFER_DURATION_US = 250000;
    private static final int OFFLOAD_BUFFER_DURATION_US = 50000000;
    private static final int PASSTHROUGH_BUFFER_DURATION_US = 250000;
    private static final int PCM_BUFFER_MULTIPLICATION_FACTOR = 4;
    public final int BsUTWEAMAI;
    public final int DxDJysLV5r;
    public final int R7N8DF4OVS;
    public final int Wja3o2vx62;
    public final int cWbN6pumKk;
    public final int eyd3OXAZgV;

    public Oooo000(C4251OooOooo oooOooo) {
        this.Wja3o2vx62 = oooOooo.minPcmBufferDurationUs;
        this.eyd3OXAZgV = oooOooo.maxPcmBufferDurationUs;
        this.DxDJysLV5r = oooOooo.pcmBufferMultiplicationFactor;
        this.BsUTWEAMAI = oooOooo.passthroughBufferDurationUs;
        this.R7N8DF4OVS = oooOooo.offloadBufferDurationUs;
        this.cWbN6pumKk = oooOooo.ac3BufferMultiplicationFactor;
    }

    public static int HISPj7KHQ7(int i) {
        switch (i) {
            case 5:
                return 80000;
            case 6:
            case 18:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return DefaultOggSeeker.MATCH_BYTE_RANGE;
            case 11:
                return 16000;
            case 12:
                return PlaybackException.ERROR_CODE_VIDEO_FRAME_PROCESSOR_INIT_FAILED;
            case 14:
                return 3062500;
            case 15:
                return 8000;
            case 16:
                return 256000;
            case 17:
                return 336000;
            default:
                throw new IllegalArgumentException();
        }
    }
}
