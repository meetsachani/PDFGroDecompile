package oOOO0O0O.o0OOoOo0;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.collect.ImmutableList;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0Oo.C4257Oooo0o;
import oOOO0O0O.o0OOo0oO.C4340OooOooO;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoOo0.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C4460OyIbF7L6XB extends C4457OooO0OO {
    private static final byte[] OPUS_COMMENT_HEADER_SIGNATURE = {79, 112, 117, 115, 84, 97, 103, 115};
    private static final byte[] OPUS_ID_HEADER_SIGNATURE = {79, 112, 117, 115, 72, 101, 97, 100};
    private boolean firstCommentHeaderSeen;

    public static boolean OooO00o(C4643OooOoo0 oooOoo0, byte[] bArr) {
        if (oooOoo0.HISPj7KHQ7() < bArr.length) {
            return false;
        }
        int BsUTWEAMAI = oooOoo0.BsUTWEAMAI();
        byte[] bArr2 = new byte[bArr.length];
        oooOoo0.OyIbF7L6XB(bArr2, 0, bArr.length);
        oooOoo0.OooOoOO(BsUTWEAMAI);
        return Arrays.equals(bArr2, bArr);
    }

    public static boolean OooO0O0(C4643OooOoo0 oooOoo0) {
        return OooO00o(oooOoo0, OPUS_ID_HEADER_SIGNATURE);
    }

    public final long BsUTWEAMAI(C4643OooOoo0 oooOoo0) {
        byte b2;
        byte[] DxDJysLV5r = oooOoo0.DxDJysLV5r();
        byte b3 = DxDJysLV5r[0];
        byte b4 = b3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        byte b5 = b3 & 3;
        if (b5 != 0) {
            b2 = 2;
            if (!(b5 == 1 || b5 == 2)) {
                b2 = DxDJysLV5r[1] & 63;
            }
        } else {
            b2 = 1;
        }
        int i = b4 >> 3;
        int i2 = i & 3;
        return Wja3o2vx62(((long) b2) * ((long) (i >= 16 ? DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS << i2 : i >= 12 ? 10000 << (i & 1) : i2 == 3 ? 60000 : 10000 << i2)));
    }

    public final void SJowARcXwM(boolean z) {
        super.SJowARcXwM(z);
        if (z) {
            this.firstCommentHeaderSeen = false;
        }
    }

    public final boolean cWbN6pumKk(C4643OooOoo0 oooOoo0, long j, C4455OooO00o oooO00o) {
        if (OooO00o(oooOoo0, OPUS_ID_HEADER_SIGNATURE)) {
            byte[] copyOf = Arrays.copyOf(oooOoo0.DxDJysLV5r(), oooOoo0.R7N8DF4OVS());
            byte b2 = copyOf[9] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            ArrayList HISPj7KHQ7 = C4257Oooo0o.HISPj7KHQ7(copyOf);
            if (oooO00o.HISPj7KHQ7 != null) {
                return true;
            }
            C4166OooOooo oooOooo = new C4166OooOooo();
            oooOooo.OoooOO0(MimeTypes.AUDIO_OPUS);
            oooOooo.OooOo(b2);
            oooOooo.o000oOoO(48000);
            oooOooo.Oooo0O0(HISPj7KHQ7);
            oooO00o.HISPj7KHQ7 = new Oooo000(oooOooo);
            return true;
        }
        byte[] bArr = OPUS_COMMENT_HEADER_SIGNATURE;
        if (OooO00o(oooOoo0, bArr)) {
            C3607eyd3OXAZgV.OooO0o0(oooO00o.HISPj7KHQ7);
            if (this.firstCommentHeaderSeen) {
                return true;
            }
            this.firstCommentHeaderSeen = true;
            oooOoo0.OooOoo0(bArr.length);
            Metadata Wja3o2vx62 = C4340OooOooO.Wja3o2vx62(ImmutableList.copyOf((E[]) C4340OooOooO.eyd3OXAZgV(oooOoo0, false, false).HISPj7KHQ7));
            if (Wja3o2vx62 == null) {
                return true;
            }
            Oooo000 oooo000 = oooO00o.HISPj7KHQ7;
            oooo000.getClass();
            C4166OooOooo oooOooo2 = new C4166OooOooo(oooo000);
            oooOooo2.Oooo0oO(Wja3o2vx62.eyd3OXAZgV(oooO00o.HISPj7KHQ7.o0000o0o));
            oooO00o.HISPj7KHQ7 = new Oooo000(oooOooo2);
            return true;
        }
        C3607eyd3OXAZgV.OooO0o0(oooO00o.HISPj7KHQ7);
        return false;
    }
}
