package oOOO0O0O.o0OOoO0O;

import com.google.android.exoplayer2.extractor.flv.TagPayloadReader$UnsupportedFormatException;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import oOOO0O0O.OooOooO.C0501eyd3OXAZgV;
import oOOO0O0O.o00O0OoO.C2169HISPj7KHQ7;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0Oo.C4228HISPj7KHQ7;
import oOOO0O0O.o0OOo0oO.C4330OooOo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4641OooOoOO;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoO0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4368HISPj7KHQ7 extends C0501eyd3OXAZgV {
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

    public final boolean OooOOoo(C4643OooOoo0 oooOoo0) {
        if (!this.hasParsedAudioDataHeader) {
            int OooOOOo = oooOoo0.OooOOOo();
            int i = (OooOOOo >> 4) & 15;
            this.audioFormat = i;
            C4336OooOoO0 oooOoO0 = (C4336OooOoO0) this.o0000OO;
            if (i == 2) {
                int i2 = AUDIO_SAMPLING_RATE_TABLE[(OooOOOo >> 2) & 3];
                C4166OooOooo oooOooo = new C4166OooOooo();
                oooOooo.OoooOO0(MimeTypes.AUDIO_MPEG);
                oooOooo.OooOo(1);
                oooOooo.o000oOoO(i2);
                oooOoO0.Wja3o2vx62(new Oooo000(oooOooo));
                this.hasOutputFormat = true;
            } else if (i == 7 || i == 8) {
                String str = i == 7 ? MimeTypes.AUDIO_ALAW : MimeTypes.AUDIO_MLAW;
                C4166OooOooo oooOooo2 = new C4166OooOooo();
                oooOooo2.OoooOO0(str);
                oooOooo2.OooOo(1);
                oooOooo2.o000oOoO(8000);
                oooOoO0.Wja3o2vx62(new Oooo000(oooOooo2));
                this.hasOutputFormat = true;
            } else if (i != 10) {
                throw new TagPayloadReader$UnsupportedFormatException("Audio format not supported: " + this.audioFormat);
            }
            this.hasParsedAudioDataHeader = true;
        } else {
            oooOoo0.OooOoo0(1);
        }
        return true;
    }

    public final boolean OooOo00(long j, C4643OooOoo0 oooOoo0) {
        C4643OooOoo0 oooOoo02 = oooOoo0;
        int i = this.audioFormat;
        C4336OooOoO0 oooOoO0 = (C4336OooOoO0) this.o0000OO;
        if (i == 2) {
            int HISPj7KHQ7 = oooOoo0.HISPj7KHQ7();
            oooOoO0.DxDJysLV5r(HISPj7KHQ7, oooOoo02);
            ((C4336OooOoO0) this.o0000OO).HISPj7KHQ7(j, 1, HISPj7KHQ7, 0, (C4330OooOo) null);
            return true;
        }
        int OooOOOo = oooOoo0.OooOOOo();
        if (OooOOOo == 0 && !this.hasOutputFormat) {
            int HISPj7KHQ72 = oooOoo0.HISPj7KHQ7();
            byte[] bArr = new byte[HISPj7KHQ72];
            oooOoo02.OyIbF7L6XB(bArr, 0, HISPj7KHQ72);
            C2169HISPj7KHQ7 Wja3o2vx62 = C4228HISPj7KHQ7.Wja3o2vx62(new C4641OooOoOO(bArr, HISPj7KHQ72), false);
            C4166OooOooo oooOooo = new C4166OooOooo();
            oooOooo.OoooOO0(MimeTypes.AUDIO_AAC);
            oooOooo.OooOoO0(Wja3o2vx62.eyd3OXAZgV);
            oooOooo.OooOo(Wja3o2vx62.Wja3o2vx62);
            oooOooo.o000oOoO(Wja3o2vx62.HISPj7KHQ7);
            oooOooo.Oooo0O0(Collections.singletonList(bArr));
            oooOoO0.Wja3o2vx62(new Oooo000(oooOooo));
            this.hasOutputFormat = true;
            return false;
        } else if (this.audioFormat == 10 && OooOOOo != 1) {
            return false;
        } else {
            int HISPj7KHQ73 = oooOoo0.HISPj7KHQ7();
            oooOoO0.DxDJysLV5r(HISPj7KHQ73, oooOoo02);
            ((C4336OooOoO0) this.o0000OO).HISPj7KHQ7(j, 1, HISPj7KHQ73, 0, (C4330OooOo) null);
            return true;
        }
    }
}
