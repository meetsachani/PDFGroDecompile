package oOOO0O0O.oo00o;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;

public final class BsUTWEAMAI extends Handler {
    public final /* synthetic */ R7N8DF4OVS HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BsUTWEAMAI(R7N8DF4OVS r7n8df4ovs, Looper looper) {
        super(looper);
        this.HISPj7KHQ7 = r7n8df4ovs;
    }

    public final void handleMessage(Message message) {
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        R7N8DF4OVS r7n8df4ovs = this.HISPj7KHQ7;
        if (i == 1) {
            R7N8DF4OVS.cWbN6pumKk(r7n8df4ovs, obj, obj2);
        } else if (i == 2) {
            R7N8DF4OVS.SJowARcXwM(r7n8df4ovs, obj, obj2);
        }
    }
}
