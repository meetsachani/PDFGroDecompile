package oOOO0O0O.o00o0o00;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.impl.model.WorkSpec;
import oOOO0O0O.o00o0Oo0.C2819BsUTWEAMAI;
import oOOO0O0O.o00o0Oo0.C2820DxDJysLV5r;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;

/* renamed from: oOOO0O0O.o00o0o00.Wja3o2vx62  reason: case insensitive filesystem */
public final class C2878Wja3o2vx62 {
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("SystemJobInfoConverter");
    private final ComponentName mWorkServiceComponent;

    public C2878Wja3o2vx62(Context context) {
        this.mWorkServiceComponent = new ComponentName(context.getApplicationContext(), SystemJobService.class);
    }

    public final JobInfo HISPj7KHQ7(WorkSpec workSpec, int i) {
        int i2;
        C2819BsUTWEAMAI bsUTWEAMAI = workSpec.OooO00o;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", workSpec.HISPj7KHQ7);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", workSpec.Wja3o2vx62());
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", workSpec.BsUTWEAMAI());
        JobInfo.Builder extras = new JobInfo.Builder(i, this.mWorkServiceComponent).setRequiresCharging(bsUTWEAMAI.cWbN6pumKk()).setRequiresDeviceIdle(bsUTWEAMAI.SJowARcXwM()).setExtras(persistableBundle);
        NetworkType DxDJysLV5r = bsUTWEAMAI.DxDJysLV5r();
        int i3 = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i3 < 30 || DxDJysLV5r != NetworkType.TEMPORARILY_UNMETERED) {
            int i4 = C2877HISPj7KHQ7.HISPj7KHQ7[DxDJysLV5r.ordinal()];
            if (i4 != 1) {
                i2 = 2;
                if (i4 != 2) {
                    if (i4 != 3) {
                        i2 = 4;
                        if (i4 == 4) {
                            i2 = 3;
                        } else if (i4 != 5) {
                            C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(TAG, "API version too low. Cannot convert network type value " + DxDJysLV5r);
                        }
                    }
                }
                i2 = 1;
            } else {
                i2 = 0;
            }
            extras.setRequiredNetworkType(i2);
        } else {
            extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
        if (!bsUTWEAMAI.SJowARcXwM()) {
            extras.setBackoffCriteria(workSpec.OooO0Oo, workSpec.OooO0OO == BackoffPolicy.LINEAR ? 0 : 1);
        }
        long max = Math.max(workSpec.HISPj7KHQ7() - System.currentTimeMillis(), 0);
        if (i3 <= 28) {
            extras.setMinimumLatency(max);
        } else if (max > 0) {
            extras.setMinimumLatency(max);
        } else if (!workSpec.OooO0oo) {
            extras.setImportantWhileForeground(true);
        }
        if (bsUTWEAMAI.BsUTWEAMAI()) {
            for (C2820DxDJysLV5r dxDJysLV5r : bsUTWEAMAI.eyd3OXAZgV()) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(dxDJysLV5r.HISPj7KHQ7(), dxDJysLV5r.Wja3o2vx62() ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(bsUTWEAMAI.Wja3o2vx62());
            extras.setTriggerContentMaxDelay(bsUTWEAMAI.HISPj7KHQ7());
        }
        extras.setPersisted(false);
        int i5 = Build.VERSION.SDK_INT;
        extras.setRequiresBatteryNotLow(bsUTWEAMAI.R7N8DF4OVS());
        extras.setRequiresStorageNotLow(bsUTWEAMAI.OyIbF7L6XB());
        boolean z2 = workSpec.OooO0O0 > 0;
        if (max > 0) {
            z = true;
        }
        if (i5 >= 31 && workSpec.OooO0oo && !z2 && !z) {
            extras.setExpedited(true);
        }
        return extras.build();
    }
}
