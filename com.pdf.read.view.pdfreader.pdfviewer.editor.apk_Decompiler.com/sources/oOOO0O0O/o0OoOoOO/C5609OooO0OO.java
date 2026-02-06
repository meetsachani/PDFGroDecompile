package oOOO0O0O.o0oOOOoo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.HashSet;
import java.util.Iterator;
import oOOO0O0O.o0Ooo0O.C5344R7N8DF4OVS;
import oOOO0O0O.o0OoooO0.C5475HISPj7KHQ7;
import oOOO0O0O.o0OoooO0.C5476Wja3o2vx62;

/* renamed from: oOOO0O0O.o0oOOOoo.OooO0OO  reason: case insensitive filesystem */
public final class C5609OooO0OO extends BroadcastReceiver {
    public final /* synthetic */ C5610OooO0Oo HISPj7KHQ7;

    public /* synthetic */ C5609OooO0OO(C5610OooO0Oo oooO0Oo) {
        this.HISPj7KHQ7 = oooO0Oo;
    }

    public final void onReceive(Context context, Intent intent) {
        Intent intent2 = intent;
        C5344R7N8DF4OVS r7n8df4ovs = (C5344R7N8DF4OVS) this.HISPj7KHQ7;
        r7n8df4ovs.getClass();
        if (!context.getPackageName().equals(intent2.getStringExtra("package.name"))) {
            r7n8df4ovs.HISPj7KHQ7.HISPj7KHQ7("ListenerRegistryBroadcastReceiver received broadcast for third party app: %s", intent2.getStringExtra("package.name"));
            return;
        }
        r7n8df4ovs.HISPj7KHQ7.HISPj7KHQ7("List of extras in received intent:", new Object[0]);
        for (String next : intent.getExtras().keySet()) {
            r7n8df4ovs.HISPj7KHQ7.HISPj7KHQ7("Key: %s; value: %s", next, intent.getExtras().get(next));
        }
        C5612OooO0o0 oooO0o0 = r7n8df4ovs.HISPj7KHQ7;
        oooO0o0.HISPj7KHQ7("List of extras in received intent needed by fromUpdateIntent:", new Object[0]);
        oooO0o0.HISPj7KHQ7("Key: %s; value: %s", "install.status", Integer.valueOf(intent2.getIntExtra("install.status", 0)));
        oooO0o0.HISPj7KHQ7("Key: %s; value: %s", "error.code", Integer.valueOf(intent2.getIntExtra("error.code", 0)));
        C5476Wja3o2vx62 wja3o2vx62 = new C5476Wja3o2vx62(intent2.getIntExtra("install.status", 0), intent2.getLongExtra("bytes.downloaded", 0), intent2.getLongExtra("total.bytes.to.download", 0), intent2.getIntExtra("error.code", 0), intent2.getStringExtra("package.name"));
        r7n8df4ovs.HISPj7KHQ7.HISPj7KHQ7("ListenerRegistryBroadcastReceiver.onReceive: %s", wja3o2vx62);
        synchronized (r7n8df4ovs) {
            Iterator it2 = new HashSet(r7n8df4ovs.Wja3o2vx62).iterator();
            while (it2.hasNext()) {
                ((C5475HISPj7KHQ7) it2.next()).HISPj7KHQ7(wja3o2vx62);
            }
        }
    }
}
