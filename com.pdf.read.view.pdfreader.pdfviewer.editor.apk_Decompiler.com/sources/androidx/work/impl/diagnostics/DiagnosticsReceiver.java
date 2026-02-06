package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import oOOO0O0O.o00o0Oo.OooOOO0;
import oOOO0O0O.o00o0Oo0.C2822OooO;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;

public class DiagnosticsReceiver extends BroadcastReceiver {
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("DiagnosticsRcvr");

    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(TAG, "Requesting diagnostics");
            try {
                OooOOO0.Ooooooo(context).OooOo(new C2822OooO(DiagnosticsWorker.class).Wja3o2vx62());
            } catch (IllegalStateException e) {
                C2830OooO0oo.BsUTWEAMAI().DxDJysLV5r(TAG, "WorkManager is not initialized", e);
            }
        }
    }
}
