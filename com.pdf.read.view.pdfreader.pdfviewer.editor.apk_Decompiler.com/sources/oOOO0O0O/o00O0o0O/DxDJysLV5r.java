package oOOO0O0O.o00O0o0o;

import androidx.media3.common.Wja3o2vx62;
import androidx.media3.extractor.flv.TagPayloadReader$UnsupportedFormatException;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import oOOO0O0O.OooOooO.C0501eyd3OXAZgV;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O0OoO.C2199Oooo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.o00O0OoO.C2218cWbN6pumKk;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class DxDJysLV5r extends C0501eyd3OXAZgV {
    private static final int AVC_PACKET_TYPE_AVC_NALU = 1;
    private static final int AVC_PACKET_TYPE_SEQUENCE_HEADER = 0;
    private static final int VIDEO_CODEC_AVC = 7;
    private static final int VIDEO_FRAME_KEYFRAME = 1;
    private static final int VIDEO_FRAME_VIDEO_INFO = 5;
    private int frameType;
    private boolean hasOutputFormat;
    private boolean hasOutputKeyframe;
    private final C1913OooOOOo nalLength = new C1913OooOOOo(4);
    private final C1913OooOOOo nalStartCode = new C1913OooOOOo(oOOO0O0O.oOO00O.DxDJysLV5r.HISPj7KHQ7);
    private int nalUnitLengthFieldLength;

    public DxDJysLV5r(C2210OoooO00 ooooO00) {
        super((Object) ooooO00, 3);
    }

    public final boolean OooOOoo(C1913OooOOOo oooOOOo) {
        int OooOOo = oooOOOo.OooOOo();
        int i = (OooOOo >> 4) & 15;
        int i2 = OooOOo & 15;
        if (i2 == 7) {
            this.frameType = i;
            return i != 5;
        }
        throw new TagPayloadReader$UnsupportedFormatException(C2371HISPj7KHQ7.cWbN6pumKk(i2, "Video format not supported: "));
    }

    public final boolean OooOo00(long j, C1913OooOOOo oooOOOo) {
        int OooOOo = oooOOOo.OooOOo();
        long OooO0Oo = (((long) oooOOOo.OooO0Oo()) * 1000) + j;
        C2210OoooO00 ooooO00 = (C2210OoooO00) this.o0000OO;
        if (OooOOo == 0 && !this.hasOutputFormat) {
            C1913OooOOOo oooOOOo2 = new C1913OooOOOo(new byte[oooOOOo.HISPj7KHQ7()]);
            oooOOOo.OooO00o(oooOOOo2.DxDJysLV5r(), 0, oooOOOo.HISPj7KHQ7());
            C2218cWbN6pumKk HISPj7KHQ7 = C2218cWbN6pumKk.HISPj7KHQ7(oooOOOo2);
            this.nalUnitLengthFieldLength = HISPj7KHQ7.Wja3o2vx62;
            OooOO0O oooOO0O = new OooOO0O();
            oooOO0O.OooooOo(MimeTypes.VIDEO_H264);
            oooOO0O.Oooo000(HISPj7KHQ7.OooO0OO);
            oooOO0O.o00O0O(HISPj7KHQ7.eyd3OXAZgV);
            oooOO0O.Oooo(HISPj7KHQ7.DxDJysLV5r);
            oooOO0O.Ooooo00(HISPj7KHQ7.OooO0O0);
            oooOO0O.OoooO0O(HISPj7KHQ7.HISPj7KHQ7);
            ooooO00.Wja3o2vx62(new Wja3o2vx62(oooOO0O));
            this.hasOutputFormat = true;
            return false;
        } else if (OooOOo != 1 || !this.hasOutputFormat) {
            return false;
        } else {
            int i = this.frameType == 1 ? 1 : 0;
            if (!this.hasOutputKeyframe && i == 0) {
                return false;
            }
            byte[] DxDJysLV5r = this.nalLength.DxDJysLV5r();
            DxDJysLV5r[0] = 0;
            DxDJysLV5r[1] = 0;
            DxDJysLV5r[2] = 0;
            int i2 = 4 - this.nalUnitLengthFieldLength;
            int i3 = 0;
            while (oooOOOo.HISPj7KHQ7() > 0) {
                oooOOOo.OooO00o(this.nalLength.DxDJysLV5r(), i2, this.nalUnitLengthFieldLength);
                this.nalLength.OooOooO(0);
                int OooOo0O = this.nalLength.OooOo0O();
                this.nalStartCode.OooOooO(0);
                ooooO00.eyd3OXAZgV(this.nalStartCode, 4, 0);
                ooooO00.eyd3OXAZgV(oooOOOo, OooOo0O, 0);
                i3 = i3 + 4 + OooOo0O;
            }
            ((C2210OoooO00) this.o0000OO).HISPj7KHQ7(OooO0Oo, i, i3, 0, (C2199Oooo) null);
            this.hasOutputKeyframe = true;
            return true;
        }
    }
}
