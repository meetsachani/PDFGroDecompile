package oOOO0O0O.o00O0o0o;

import androidx.media3.common.Wja3o2vx62;
import androidx.media3.extractor.flv.TagPayloadReader$UnsupportedFormatException;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import oOOO0O0O.OooOooO.C0501eyd3OXAZgV;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.OooOOOO;
import oOOO0O0O.o00O0OoO.C2169HISPj7KHQ7;
import oOOO0O0O.o00O0OoO.C2199Oooo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.o00O0OoO.C2217Wja3o2vx62;

/* renamed from: oOOO0O0O.o00O0o0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2233HISPj7KHQ7 extends C0501eyd3OXAZgV {
    private static final int AAC_PACKET_TYPE_AAC_RAW = 1;
    private static final int AAC_PACKET_TYPE_SEQUENCE_HEADER = 0;
    private static final int AUDIO_FORMAT_AAC = 10;
    private static final int AUDIO_FORMAT_ALAW = 7;
    private static final int AUDIO_FORMAT_MP3 = 2;
    private static final int AUDIO_FORMAT_ULAW = 8;
    private static final int[] AUDIO_SAMPLING_RATE_TABLE = {5512, 11025, 22050, 44100};
    private int audioFormat;
    private boolean hasOutputFormat;
    private boolean hasParsedAudioDataHeader;

    public final boolean OooOOoo(C1913OooOOOo oooOOOo) {
        if (!this.hasParsedAudioDataHeader) {
            int OooOOo = oooOOOo.OooOOo();
            int i = (OooOOo >> 4) & 15;
            this.audioFormat = i;
            C2210OoooO00 ooooO00 = (C2210OoooO00) this.o0000OO;
            if (i == 2) {
                int i2 = AUDIO_SAMPLING_RATE_TABLE[(OooOOo >> 2) & 3];
                OooOO0O oooOO0O = new OooOO0O();
                oooOO0O.OooooOo(MimeTypes.AUDIO_MPEG);
                oooOO0O.OooOooo(1);
                oooOO0O.Oooooo0(i2);
                ooooO00.Wja3o2vx62(new Wja3o2vx62(oooOO0O));
                this.hasOutputFormat = true;
            } else if (i == 7 || i == 8) {
                String str = i == 7 ? MimeTypes.AUDIO_ALAW : MimeTypes.AUDIO_MLAW;
                OooOO0O oooOO0O2 = new OooOO0O();
                oooOO0O2.OooooOo(str);
                oooOO0O2.OooOooo(1);
                oooOO0O2.Oooooo0(8000);
                ooooO00.Wja3o2vx62(new Wja3o2vx62(oooOO0O2));
                this.hasOutputFormat = true;
            } else if (i != 10) {
                throw new TagPayloadReader$UnsupportedFormatException("Audio format not supported: " + this.audioFormat);
            }
            this.hasParsedAudioDataHeader = true;
        } else {
            oooOOOo.OooOooo(1);
        }
        return true;
    }

    public final boolean OooOo00(long j, C1913OooOOOo oooOOOo) {
        C1913OooOOOo oooOOOo2 = oooOOOo;
        int i = this.audioFormat;
        C2210OoooO00 ooooO00 = (C2210OoooO00) this.o0000OO;
        if (i == 2) {
            int HISPj7KHQ7 = oooOOOo.HISPj7KHQ7();
            ooooO00.eyd3OXAZgV(oooOOOo2, HISPj7KHQ7, 0);
            ((C2210OoooO00) this.o0000OO).HISPj7KHQ7(j, 1, HISPj7KHQ7, 0, (C2199Oooo) null);
            return true;
        }
        int OooOOo = oooOOOo.OooOOo();
        if (OooOOo == 0 && !this.hasOutputFormat) {
            int HISPj7KHQ72 = oooOOOo.HISPj7KHQ7();
            byte[] bArr = new byte[HISPj7KHQ72];
            oooOOOo2.OooO00o(bArr, 0, HISPj7KHQ72);
            C2169HISPj7KHQ7 Wja3o2vx62 = C2217Wja3o2vx62.Wja3o2vx62(new OooOOOO(bArr, HISPj7KHQ72), false);
            OooOO0O oooOO0O = new OooOO0O();
            oooOO0O.OooooOo(MimeTypes.AUDIO_AAC);
            oooOO0O.Oooo000(Wja3o2vx62.eyd3OXAZgV);
            oooOO0O.OooOooo(Wja3o2vx62.Wja3o2vx62);
            oooOO0O.Oooooo0(Wja3o2vx62.HISPj7KHQ7);
            oooOO0O.OoooO0O(Collections.singletonList(bArr));
            ooooO00.Wja3o2vx62(new Wja3o2vx62(oooOO0O));
            this.hasOutputFormat = true;
            return false;
        } else if (this.audioFormat == 10 && OooOOo != 1) {
            return false;
        } else {
            int HISPj7KHQ73 = oooOOOo.HISPj7KHQ7();
            ooooO00.eyd3OXAZgV(oooOOOo2, HISPj7KHQ73, 0);
            ((C2210OoooO00) this.o0000OO).HISPj7KHQ7(j, 1, HISPj7KHQ73, 0, (C2199Oooo) null);
            return true;
        }
    }
}
