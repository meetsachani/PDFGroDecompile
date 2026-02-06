package oOOO0O0O.oo00o;

import android.media.MediaDrm;
import android.media.metrics.LogSessionId;
import oOOO0O0O.o00O00o.C1953OooOOOo;
import oOOO0O0O.o0OOo0OO.OooO0O0;

/* renamed from: oOOO0O0O.oo00o.OooOo0o  reason: case insensitive filesystem */
public abstract class C3531OooOo0o {
    public static boolean HISPj7KHQ7(MediaDrm mediaDrm, String str) {
        return mediaDrm.requiresSecureDecoder(str);
    }

    public static void Wja3o2vx62(MediaDrm mediaDrm, byte[] bArr, C1953OooOOOo oooOOOo) {
        LogSessionId HISPj7KHQ7 = oooOOOo.HISPj7KHQ7();
        if (!HISPj7KHQ7.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            MediaDrm.PlaybackComponent DxDJysLV5r = mediaDrm.getPlaybackComponent(bArr);
            DxDJysLV5r.getClass();
            OooO0O0.BsUTWEAMAI(DxDJysLV5r).setLogSessionId(HISPj7KHQ7);
        }
    }
}
