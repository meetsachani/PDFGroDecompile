package oOOO0O0O.o0OOo0o;

import android.media.MediaDrm;
import android.media.metrics.LogSessionId;
import oOOO0O0O.o0OOo0OO.C4223OooO0oo;
import oOOO0O0O.o0OOo0OO.OooO0O0;

/* renamed from: oOOO0O0O.o0OOo0o.OooOo0  reason: case insensitive filesystem */
public abstract class C4291OooOo0 {
    public static boolean HISPj7KHQ7(MediaDrm mediaDrm, String str) {
        return mediaDrm.requiresSecureDecoder(str);
    }

    public static void Wja3o2vx62(MediaDrm mediaDrm, byte[] bArr, C4223OooO0oo oooO0oo) {
        LogSessionId HISPj7KHQ7 = oooO0oo.HISPj7KHQ7();
        if (!HISPj7KHQ7.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            MediaDrm.PlaybackComponent DxDJysLV5r = mediaDrm.getPlaybackComponent(bArr);
            DxDJysLV5r.getClass();
            OooO0O0.BsUTWEAMAI(DxDJysLV5r).setLogSessionId(HISPj7KHQ7);
        }
    }
}
