package oOOO0O0O.o0OOo0Oo;

import com.google.android.exoplayer2.ParserException;
import oOOO0O0O.o00O0OoO.C2169HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4641OooOoOO;

/* renamed from: oOOO0O0O.o0OOo0Oo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C4228HISPj7KHQ7 {
    private static final int AUDIO_OBJECT_TYPE_ESCAPE = 31;
    private static final int AUDIO_SPECIFIC_CONFIG_CHANNEL_CONFIGURATION_INVALID = -1;
    private static final int[] AUDIO_SPECIFIC_CONFIG_CHANNEL_COUNT_TABLE = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    private static final int AUDIO_SPECIFIC_CONFIG_FREQUENCY_INDEX_ARBITRARY = 15;
    private static final int[] AUDIO_SPECIFIC_CONFIG_SAMPLING_RATE_TABLE = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    private static final String CODECS_STRING_PREFIX = "mp4a.40.";
    private static final String TAG = "AacUtil";

    public static int HISPj7KHQ7(C4641OooOoOO oooOoOO) {
        int SJowARcXwM = oooOoOO.SJowARcXwM(4);
        if (SJowARcXwM == 15) {
            return oooOoOO.SJowARcXwM(24);
        }
        if (SJowARcXwM < 13) {
            return AUDIO_SPECIFIC_CONFIG_SAMPLING_RATE_TABLE[SJowARcXwM];
        }
        throw ParserException.createForMalformedContainer((String) null, (Throwable) null);
    }

    public static C2169HISPj7KHQ7 Wja3o2vx62(C4641OooOoOO oooOoOO, boolean z) {
        int SJowARcXwM = oooOoOO.SJowARcXwM(5);
        if (SJowARcXwM == 31) {
            SJowARcXwM = oooOoOO.SJowARcXwM(6) + 32;
        }
        int HISPj7KHQ7 = HISPj7KHQ7(oooOoOO);
        int SJowARcXwM2 = oooOoOO.SJowARcXwM(4);
        String cWbN6pumKk = C2371HISPj7KHQ7.cWbN6pumKk(SJowARcXwM, CODECS_STRING_PREFIX);
        if (SJowARcXwM == 5 || SJowARcXwM == 29) {
            HISPj7KHQ7 = HISPj7KHQ7(oooOoOO);
            int SJowARcXwM3 = oooOoOO.SJowARcXwM(5);
            if (SJowARcXwM3 == 31) {
                SJowARcXwM3 = oooOoOO.SJowARcXwM(6) + 32;
            }
            SJowARcXwM = SJowARcXwM3;
            if (SJowARcXwM == 22) {
                SJowARcXwM2 = oooOoOO.SJowARcXwM(4);
            }
        }
        if (z) {
            if (!(SJowARcXwM == 1 || SJowARcXwM == 2 || SJowARcXwM == 3 || SJowARcXwM == 4 || SJowARcXwM == 6 || SJowARcXwM == 7 || SJowARcXwM == 17)) {
                switch (SJowARcXwM) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw ParserException.createForUnsupportedContainerFeature("Unsupported audio object type: " + SJowARcXwM);
                }
            }
            if (oooOoOO.cWbN6pumKk()) {
                C4632OooOOOo.R7N8DF4OVS(TAG, "Unexpected frameLengthFlag = 1");
            }
            if (oooOoOO.cWbN6pumKk()) {
                oooOoOO.OooO0o0(14);
            }
            boolean cWbN6pumKk2 = oooOoOO.cWbN6pumKk();
            if (SJowARcXwM2 != 0) {
                if (SJowARcXwM == 6 || SJowARcXwM == 20) {
                    oooOoOO.OooO0o0(3);
                }
                if (cWbN6pumKk2) {
                    if (SJowARcXwM == 22) {
                        oooOoOO.OooO0o0(16);
                    }
                    if (SJowARcXwM == 17 || SJowARcXwM == 19 || SJowARcXwM == 20 || SJowARcXwM == 23) {
                        oooOoOO.OooO0o0(3);
                    }
                    oooOoOO.OooO0o0(1);
                }
                switch (SJowARcXwM) {
                    case 17:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        int SJowARcXwM4 = oooOoOO.SJowARcXwM(2);
                        if (SJowARcXwM4 == 2 || SJowARcXwM4 == 3) {
                            throw ParserException.createForUnsupportedContainerFeature("Unsupported epConfig: " + SJowARcXwM4);
                        }
                }
            } else {
                throw new UnsupportedOperationException();
            }
        }
        int i = AUDIO_SPECIFIC_CONFIG_CHANNEL_COUNT_TABLE[SJowARcXwM2];
        if (i != -1) {
            return new C2169HISPj7KHQ7(HISPj7KHQ7, i, cWbN6pumKk);
        }
        throw ParserException.createForMalformedContainer((String) null, (Throwable) null);
    }
}
