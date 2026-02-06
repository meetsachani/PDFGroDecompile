package oOOO0O0O.OooOO0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.supportv1.v4.app.FragmentActivity;
import android.util.Pair;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.google.android.exoplayer2.drm.HISPj7KHQ7;
import com.google.android.exoplayer2.drm.Wja3o2vx62;
import oOOO0O0O.o00O0O00.R7N8DF4OVS;
import oOOO0O0O.o0OOoo0O.C4474DxDJysLV5r;
import oOOO0O0O.oo00o.OooO0OO;

public final class SJowARcXwM extends Handler {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public SJowARcXwM(FragmentActivity fragmentActivity) {
        this.HISPj7KHQ7 = 0;
        this.Wja3o2vx62 = fragmentActivity;
    }

    public final void handleMessage(Message message) {
        switch (this.HISPj7KHQ7) {
            case 0:
                if (message.what != 2) {
                    super.handleMessage(message);
                    return;
                }
                FragmentActivity fragmentActivity = (FragmentActivity) this.Wja3o2vx62;
                fragmentActivity.o0000OO.OooO0o();
                fragmentActivity.o0000OO.OooO();
                return;
            case 1:
                R7N8DF4OVS.DxDJysLV5r((R7N8DF4OVS) this.Wja3o2vx62, message);
                return;
            case 2:
                if (message.what != 1) {
                    super.handleMessage(message);
                    return;
                } else {
                    ((LocalBroadcastManager) this.Wja3o2vx62).executePendingBroadcasts();
                    return;
                }
            case 3:
                Pair pair = (Pair) message.obj;
                Object obj = pair.first;
                Object obj2 = pair.second;
                int i = message.what;
                HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) this.Wja3o2vx62;
                if (i == 0) {
                    HISPj7KHQ7.cWbN6pumKk(hISPj7KHQ7, obj, obj2);
                    return;
                } else if (i == 1) {
                    HISPj7KHQ7.SJowARcXwM(hISPj7KHQ7, obj, obj2);
                    return;
                } else {
                    return;
                }
            case 4:
                byte[] bArr = (byte[]) message.obj;
                if (bArr != null) {
                    for (HISPj7KHQ7 hISPj7KHQ72 : ((Wja3o2vx62) this.Wja3o2vx62).sessions) {
                        if (hISPj7KHQ72.OooO0O0(bArr)) {
                            hISPj7KHQ72.OooO0o(message.what);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                C4474DxDJysLV5r.HISPj7KHQ7((C4474DxDJysLV5r) this.Wja3o2vx62, message);
                return;
            default:
                byte[] bArr2 = (byte[]) message.obj;
                if (bArr2 != null) {
                    for (oOOO0O0O.oo00o.R7N8DF4OVS r7n8df4ovs : ((OooO0OO) this.Wja3o2vx62).sessions) {
                        if (r7n8df4ovs.OooO0o0(bArr2)) {
                            r7n8df4ovs.OooO(message.what);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SJowARcXwM(Object obj, Looper looper, int i) {
        super(looper);
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }
}
