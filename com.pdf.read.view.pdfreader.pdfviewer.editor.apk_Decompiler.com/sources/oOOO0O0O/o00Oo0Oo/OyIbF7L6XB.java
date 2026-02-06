package oOOO0O0O.o00OO0OO;

import androidx.media3.common.Metadata;
import androidx.media3.common.Wja3o2vx62;
import com.google.common.collect.ImmutableList;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O0OoO.C2200Oooo00O;
import oOOO0O0O.o00O0OoO.C2213OoooOOO;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class OyIbF7L6XB extends OooO0O0 {
    private static final byte[] OPUS_COMMENT_HEADER_SIGNATURE = {79, 112, 117, 115, 84, 97, 103, 115};
    private static final byte[] OPUS_ID_HEADER_SIGNATURE = {79, 112, 117, 115, 72, 101, 97, 100};
    private boolean firstCommentHeaderSeen;

    public static boolean OooO00o(C1913OooOOOo oooOOOo, byte[] bArr) {
        if (oooOOOo.HISPj7KHQ7() < bArr.length) {
            return false;
        }
        int BsUTWEAMAI = oooOOOo.BsUTWEAMAI();
        byte[] bArr2 = new byte[bArr.length];
        oooOOOo.OooO00o(bArr2, 0, bArr.length);
        oooOOOo.OooOooO(BsUTWEAMAI);
        return Arrays.equals(bArr2, bArr);
    }

    public static boolean OooO0O0(C1913OooOOOo oooOOOo) {
        return OooO00o(oooOOOo, OPUS_ID_HEADER_SIGNATURE);
    }

    public final long BsUTWEAMAI(C1913OooOOOo oooOOOo) {
        byte[] DxDJysLV5r = oooOOOo.DxDJysLV5r();
        byte b2 = 0;
        byte b3 = DxDJysLV5r[0];
        if (DxDJysLV5r.length > 1) {
            b2 = DxDJysLV5r[1];
        }
        return Wja3o2vx62(C2200Oooo00O.Wja3o2vx62(b3, b2));
    }

    public final void SJowARcXwM(boolean z) {
        super.SJowARcXwM(z);
        if (z) {
            this.firstCommentHeaderSeen = false;
        }
    }

    public final boolean cWbN6pumKk(C1913OooOOOo oooOOOo, long j, OooO00o oooO00o) {
        if (OooO00o(oooOOOo, OPUS_ID_HEADER_SIGNATURE)) {
            byte[] copyOf = Arrays.copyOf(oooOOOo.DxDJysLV5r(), oooOOOo.R7N8DF4OVS());
            byte b2 = copyOf[9] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            ArrayList HISPj7KHQ7 = C2200Oooo00O.HISPj7KHQ7(copyOf);
            if (oooO00o.HISPj7KHQ7 != null) {
                return true;
            }
            OooOO0O oooOO0O = new OooOO0O();
            oooOO0O.OooooOo(MimeTypes.AUDIO_OPUS);
            oooOO0O.OooOooo(b2);
            oooOO0O.Oooooo0(48000);
            oooOO0O.OoooO0O(HISPj7KHQ7);
            oooO00o.HISPj7KHQ7 = new Wja3o2vx62(oooOO0O);
            return true;
        }
        byte[] bArr = OPUS_COMMENT_HEADER_SIGNATURE;
        if (OooO00o(oooOOOo, bArr)) {
            C8253OooO0Oo.OooOOOO(oooO00o.HISPj7KHQ7);
            if (this.firstCommentHeaderSeen) {
                return true;
            }
            this.firstCommentHeaderSeen = true;
            oooOOOo.OooOooo(bArr.length);
            Metadata Wja3o2vx62 = C2213OoooOOO.Wja3o2vx62(ImmutableList.copyOf((E[]) C2213OoooOOO.eyd3OXAZgV(oooOOOo, false, false).HISPj7KHQ7));
            if (Wja3o2vx62 == null) {
                return true;
            }
            Wja3o2vx62 wja3o2vx62 = oooO00o.HISPj7KHQ7;
            wja3o2vx62.getClass();
            OooOO0O oooOO0O2 = new OooOO0O(wja3o2vx62);
            oooOO0O2.OoooOo0(Wja3o2vx62.eyd3OXAZgV(oooO00o.HISPj7KHQ7.OooO0O0));
            oooO00o.HISPj7KHQ7 = new Wja3o2vx62(oooOO0O2);
            return true;
        }
        C8253OooO0Oo.OooOOOO(oooO00o.HISPj7KHQ7);
        return false;
    }
}
