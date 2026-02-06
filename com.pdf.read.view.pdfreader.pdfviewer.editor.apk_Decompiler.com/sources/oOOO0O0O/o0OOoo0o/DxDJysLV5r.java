package oOOO0O0O.o0OOoO0O;

import com.google.android.exoplayer2.extractor.flv.TagPayloadReader$UnsupportedFormatException;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import oOOO0O0O.OooOooO.C0501eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0oO.C4330OooOo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.OooOo;
import oOOO0O0O.o0Oo0OoO.C4682HISPj7KHQ7;

public final class DxDJysLV5r extends C0501eyd3OXAZgV {
    private static final int AVC_PACKET_TYPE_AVC_NALU = 1;
    private static final int AVC_PACKET_TYPE_SEQUENCE_HEADER = 0;
    private static final int VIDEO_CODEC_AVC = 7;
    private static final int VIDEO_FRAME_KEYFRAME = 1;
    private static final int VIDEO_FRAME_VIDEO_INFO = 5;
    private int frameType;
    private boolean hasOutputFormat;
    private boolean hasOutputKeyframe;
    private final C4643OooOoo0 nalLength = new C4643OooOoo0(4);
    private final C4643OooOoo0 nalStartCode = new C4643OooOoo0(OooOo.HISPj7KHQ7);
    private int nalUnitLengthFieldLength;

    public DxDJysLV5r(C4336OooOoO0 oooOoO0) {
        super((Object) oooOoO0, 6);
    }

    public final boolean OooOOoo(C4643OooOoo0 oooOoo0) {
        int OooOOOo = oooOoo0.OooOOOo();
        int i = (OooOOOo >> 4) & 15;
        int i2 = OooOOOo & 15;
        if (i2 == 7) {
            this.frameType = i;
            return i != 5;
        }
        throw new TagPayloadReader$UnsupportedFormatException(C2371HISPj7KHQ7.cWbN6pumKk(i2, "Video format not supported: "));
    }

    public final boolean OooOo00(long j, C4643OooOoo0 oooOoo0) {
        int OooOOOo = oooOoo0.OooOOOo();
        long OooO0O0 = (((long) oooOoo0.OooO0O0()) * 1000) + j;
        C4336OooOoO0 oooOoO0 = (C4336OooOoO0) this.o0000OO;
        if (OooOOOo == 0 && !this.hasOutputFormat) {
            C4643OooOoo0 oooOoo02 = new C4643OooOoo0(new byte[oooOoo0.HISPj7KHQ7()]);
            oooOoo0.OyIbF7L6XB(oooOoo02.DxDJysLV5r(), 0, oooOoo0.HISPj7KHQ7());
            C4682HISPj7KHQ7 HISPj7KHQ7 = C4682HISPj7KHQ7.HISPj7KHQ7(oooOoo02);
            this.nalUnitLengthFieldLength = HISPj7KHQ7.Wja3o2vx62;
            C4166OooOooo oooOooo = new C4166OooOooo();
            oooOooo.OoooOO0(MimeTypes.VIDEO_H264);
            oooOooo.OooOoO0(HISPj7KHQ7.R7N8DF4OVS);
            oooOooo.OoooOoO(HISPj7KHQ7.eyd3OXAZgV);
            oooOooo.Oooo00O(HISPj7KHQ7.DxDJysLV5r);
            oooOooo.OoooO00(HISPj7KHQ7.BsUTWEAMAI);
            oooOooo.Oooo0O0(HISPj7KHQ7.HISPj7KHQ7);
            oooOoO0.Wja3o2vx62(new Oooo000(oooOooo));
            this.hasOutputFormat = true;
            return false;
        } else if (OooOOOo != 1 || !this.hasOutputFormat) {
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
            while (oooOoo0.HISPj7KHQ7() > 0) {
                oooOoo0.OyIbF7L6XB(this.nalLength.DxDJysLV5r(), i2, this.nalUnitLengthFieldLength);
                this.nalLength.OooOoOO(0);
                int OooOo00 = this.nalLength.OooOo00();
                this.nalStartCode.OooOoOO(0);
                oooOoO0.DxDJysLV5r(4, this.nalStartCode);
                oooOoO0.DxDJysLV5r(OooOo00, oooOoo0);
                i3 = i3 + 4 + OooOo00;
            }
            ((C4336OooOoO0) this.o0000OO).HISPj7KHQ7(OooO0O0, i, i3, 0, (C4330OooOo) null);
            this.hasOutputKeyframe = true;
            return true;
        }
    }
}
