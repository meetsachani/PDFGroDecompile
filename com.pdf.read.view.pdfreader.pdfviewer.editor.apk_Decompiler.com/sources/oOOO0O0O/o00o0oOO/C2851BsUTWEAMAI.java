package oOOO0O0O.o00o0Ooo;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.work.NetworkType;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.model.WorkSpec;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o00o0Oo0.C2819BsUTWEAMAI;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0o0O.C2881DxDJysLV5r;
import oOOO0O0O.o00o0o0O.C2883Wja3o2vx62;
import oOOO0O0O.o00o0oO.C2901OooO0oo;
import oOOO0O0O.o00o0oO.C2904OyIbF7L6XB;
import oOOO0O0O.o00o0oo0.C2951Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;

/* renamed from: oOOO0O0O.o00o0Ooo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C2851BsUTWEAMAI {
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("ConstraintsCmdHandler");
    private final Context mContext;
    private final C2855OooO0O0 mDispatcher;
    private final int mStartId;
    private final C2881DxDJysLV5r mWorkConstraintsTracker;

    public C2851BsUTWEAMAI(Context context, int i, C2855OooO0O0 oooO0O0) {
        this.mContext = context;
        this.mStartId = i;
        this.mDispatcher = oooO0O0;
        this.mWorkConstraintsTracker = new C2881DxDJysLV5r(oooO0O0.R7N8DF4OVS().o00Oo0(), (C2883Wja3o2vx62) null);
    }

    public final void HISPj7KHQ7() {
        ArrayList cWbN6pumKk = ((C2901OooO0oo) this.mDispatcher.R7N8DF4OVS().o00Ooo().OooOoo0()).cWbN6pumKk();
        Context context = this.mContext;
        int i = C2852DxDJysLV5r.HISPj7KHQ7;
        Iterator it2 = cWbN6pumKk.iterator();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        while (it2.hasNext()) {
            C2819BsUTWEAMAI bsUTWEAMAI = ((WorkSpec) it2.next()).OooO00o;
            z |= bsUTWEAMAI.R7N8DF4OVS();
            z2 |= bsUTWEAMAI.cWbN6pumKk();
            z3 |= bsUTWEAMAI.OyIbF7L6XB();
            z4 |= bsUTWEAMAI.DxDJysLV5r() != NetworkType.NOT_REQUIRED;
            if (z && z2 && z3 && z4) {
                break;
            }
        }
        String str = ConstraintProxyUpdateReceiver.HISPj7KHQ7;
        Intent intent = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
        intent.setComponent(new ComponentName(context, ConstraintProxyUpdateReceiver.class));
        intent.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z2).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z3).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z4);
        context.sendBroadcast(intent);
        this.mWorkConstraintsTracker.DxDJysLV5r(cWbN6pumKk);
        ArrayList arrayList = new ArrayList(cWbN6pumKk.size());
        long currentTimeMillis = System.currentTimeMillis();
        Iterator it3 = cWbN6pumKk.iterator();
        while (it3.hasNext()) {
            WorkSpec workSpec = (WorkSpec) it3.next();
            String str2 = workSpec.HISPj7KHQ7;
            if (currentTimeMillis >= workSpec.HISPj7KHQ7() && (!workSpec.DxDJysLV5r() || this.mWorkConstraintsTracker.HISPj7KHQ7(str2))) {
                arrayList.add(workSpec);
            }
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            WorkSpec workSpec2 = (WorkSpec) it4.next();
            String str3 = workSpec2.HISPj7KHQ7;
            Context context2 = this.mContext;
            C2904OyIbF7L6XB OooOo0O = C8258OooOO0.OooOo0O(workSpec2);
            Intent intent2 = new Intent(context2, SystemAlarmService.class);
            intent2.setAction("ACTION_DELAY_MET");
            C2861eyd3OXAZgV.BsUTWEAMAI(intent2, OooOo0O);
            C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(TAG, "Creating a delay_met command for workSpec with id (" + str3 + ")");
            ((C2951Wja3o2vx62) this.mDispatcher.o0000OO).Wja3o2vx62().execute(new C2858SJowARcXwM(this.mStartId, intent2, this.mDispatcher));
        }
        this.mWorkConstraintsTracker.BsUTWEAMAI();
    }
}
