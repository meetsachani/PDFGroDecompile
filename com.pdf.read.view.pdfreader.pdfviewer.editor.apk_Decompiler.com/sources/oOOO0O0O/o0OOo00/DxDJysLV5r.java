package oOOO0O0O.o0OOo00;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig$Flag;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Set;
import java.util.zip.Adler32;
import oOOO0O0O.o0OOOoOo.C4099OooOOOo;
import oOOO0O0O.o0OOOooo.C4126HISPj7KHQ7;
import oOOO0O0O.o0OOo00O.BsUTWEAMAI;
import oOOO0O0O.o0OOo00O.OooO;
import oOOO0O0O.o0OooOo.C4757HISPj7KHQ7;

public final class DxDJysLV5r implements C4129OooO0o0 {
    private static final String LOG_TAG = "JobInfoScheduler";
    private final R7N8DF4OVS config;
    private final Context context;
    private final BsUTWEAMAI eventStore;

    public DxDJysLV5r(Context context2, BsUTWEAMAI bsUTWEAMAI, R7N8DF4OVS r7n8df4ovs) {
        this.context = context2;
        this.eventStore = bsUTWEAMAI;
        this.config = r7n8df4ovs;
    }

    public final void HISPj7KHQ7(C4099OooOOOo oooOOOo, int i, boolean z) {
        ComponentName componentName = new ComponentName(this.context, JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(this.context.getPackageName().getBytes(Charset.forName(C.UTF8_NAME)));
        adler32.update(oooOOOo.Wja3o2vx62().getBytes(Charset.forName(C.UTF8_NAME)));
        adler32.update(ByteBuffer.allocate(4).putInt(C4757HISPj7KHQ7.HISPj7KHQ7(oooOOOo.DxDJysLV5r())).array());
        if (oooOOOo.eyd3OXAZgV() != null) {
            adler32.update(oooOOOo.eyd3OXAZgV());
        }
        int value = (int) adler32.getValue();
        if (!z) {
            Iterator<JobInfo> it2 = jobScheduler.getAllPendingJobs().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                JobInfo next = it2.next();
                int i2 = next.getExtras().getInt("attemptNumber");
                if (next.getId() == value) {
                    if (i2 >= i) {
                        C4126HISPj7KHQ7.HISPj7KHQ7(LOG_TAG, "Upload for context %s is already scheduled. Returning...", oooOOOo);
                        return;
                    }
                }
            }
        }
        long OooOOO = ((OooO) this.eventStore).OooOOO(oooOOOo);
        R7N8DF4OVS r7n8df4ovs = this.config;
        JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
        Priority DxDJysLV5r = oooOOOo.DxDJysLV5r();
        builder.setMinimumLatency(r7n8df4ovs.Wja3o2vx62(DxDJysLV5r, OooOOO, i));
        Set Wja3o2vx62 = ((eyd3OXAZgV) r7n8df4ovs.eyd3OXAZgV().get(DxDJysLV5r)).Wja3o2vx62();
        if (Wja3o2vx62.contains(SchedulerConfig$Flag.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (Wja3o2vx62.contains(SchedulerConfig$Flag.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (Wja3o2vx62.contains(SchedulerConfig$Flag.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i);
        persistableBundle.putString("backendName", oooOOOo.Wja3o2vx62());
        persistableBundle.putInt("priority", C4757HISPj7KHQ7.HISPj7KHQ7(oooOOOo.DxDJysLV5r()));
        if (oooOOOo.eyd3OXAZgV() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(oooOOOo.eyd3OXAZgV(), 0));
        }
        builder.setExtras(persistableBundle);
        C4126HISPj7KHQ7.Wja3o2vx62(LOG_TAG, "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", oooOOOo, Integer.valueOf(value), Long.valueOf(this.config.Wja3o2vx62(oooOOOo.DxDJysLV5r(), OooOOO, i)), Long.valueOf(OooOOO), Integer.valueOf(i));
        jobScheduler.schedule(builder.build());
    }

    public final void Wja3o2vx62(C4099OooOOOo oooOOOo, int i) {
        HISPj7KHQ7(oooOOOo, i, false);
    }
}
