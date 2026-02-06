package oOOO0O0O.o00O0OoO;

import androidx.media3.common.ParserException;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00O.OooOOOO;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00O0OoO.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C2217Wja3o2vx62 {
    private static final int AUDIO_OBJECT_TYPE_ESCAPE = 31;
    private static final int AUDIO_SPECIFIC_CONFIG_CHANNEL_CONFIGURATION_INVALID = -1;
    private static final int[] AUDIO_SPECIFIC_CONFIG_CHANNEL_COUNT_TABLE = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    private static final int AUDIO_SPECIFIC_CONFIG_FREQUENCY_INDEX_ARBITRARY = 15;
    private static final int[] AUDIO_SPECIFIC_CONFIG_SAMPLING_RATE_TABLE = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    private static final String CODECS_STRING_PREFIX = "mp4a.40.";
    private static final String TAG = "AacUtil";

    public static int HISPj7KHQ7(OooOOOO oooOOOO) {
        int SJowARcXwM = oooOOOO.SJowARcXwM(4);
        if (SJowARcXwM == 15) {
            if (oooOOOO.Wja3o2vx62() >= 24) {
                return oooOOOO.SJowARcXwM(24);
            }
            throw ParserException.createForMalformedContainer("AAC header insufficient data", (Throwable) null);
        } else if (SJowARcXwM < 13) {
            return AUDIO_SPECIFIC_CONFIG_SAMPLING_RATE_TABLE[SJowARcXwM];
        } else {
            throw ParserException.createForMalformedContainer("AAC header wrong Sampling Frequency Index", (Throwable) null);
        }
    }

    public static C2169HISPj7KHQ7 Wja3o2vx62(OooOOOO oooOOOO, boolean z) {
        int SJowARcXwM = oooOOOO.SJowARcXwM(5);
        if (SJowARcXwM == 31) {
            SJowARcXwM = oooOOOO.SJowARcXwM(6) + 32;
        }
        int HISPj7KHQ7 = HISPj7KHQ7(oooOOOO);
        int SJowARcXwM2 = oooOOOO.SJowARcXwM(4);
        String cWbN6pumKk = C2371HISPj7KHQ7.cWbN6pumKk(SJowARcXwM, CODECS_STRING_PREFIX);
        if (SJowARcXwM == 5 || SJowARcXwM == 29) {
            HISPj7KHQ7 = HISPj7KHQ7(oooOOOO);
            int SJowARcXwM3 = oooOOOO.SJowARcXwM(5);
            if (SJowARcXwM3 == 31) {
                SJowARcXwM3 = oooOOOO.SJowARcXwM(6) + 32;
            }
            SJowARcXwM = SJowARcXwM3;
            if (SJowARcXwM == 22) {
                SJowARcXwM2 = oooOOOO.SJowARcXwM(4);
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
            if (oooOOOO.cWbN6pumKk()) {
                OooO.R7N8DF4OVS(TAG, "Unexpected frameLengthFlag = 1");
            }
            if (oooOOOO.cWbN6pumKk()) {
                oooOOOO.OooO0oO(14);
            }
            boolean cWbN6pumKk2 = oooOOOO.cWbN6pumKk();
            if (SJowARcXwM2 != 0) {
                if (SJowARcXwM == 6 || SJowARcXwM == 20) {
                    oooOOOO.OooO0oO(3);
                }
                if (cWbN6pumKk2) {
                    if (SJowARcXwM == 22) {
                        oooOOOO.OooO0oO(16);
                    }
                    if (SJowARcXwM == 17 || SJowARcXwM == 19 || SJowARcXwM == 20 || SJowARcXwM == 23) {
                        oooOOOO.OooO0oO(3);
                    }
                    oooOOOO.OooO0oO(1);
                }
                switch (SJowARcXwM) {
                    case 17:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        int SJowARcXwM4 = oooOOOO.SJowARcXwM(2);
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
