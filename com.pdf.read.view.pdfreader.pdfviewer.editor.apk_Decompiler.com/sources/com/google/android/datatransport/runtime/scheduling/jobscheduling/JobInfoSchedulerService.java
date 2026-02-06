package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import oOOO0O0O.o00ooOoO.C3419BsUTWEAMAI;
import oOOO0O0O.o0OOOoOo.C4094OooO0Oo;
import oOOO0O0O.o0OOOoOo.C4099OooOOOo;
import oOOO0O0O.o0OOOoOo.OooOo00;
import oOOO0O0O.o0OooOo.C4757HISPj7KHQ7;

public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int o0000OO0 = 0;

    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        OooOo00.eyd3OXAZgV(getApplicationContext());
        C4094OooO0Oo HISPj7KHQ7 = C4099OooOOOo.HISPj7KHQ7();
        HISPj7KHQ7.Wja3o2vx62(string);
        HISPj7KHQ7.DxDJysLV5r(C4757HISPj7KHQ7.Wja3o2vx62(i));
        if (string2 != null) {
            HISPj7KHQ7.eyd3OXAZgV(Base64.decode(string2, 0));
        }
        OooOo00.HISPj7KHQ7().Wja3o2vx62().OooO0O0(HISPj7KHQ7.HISPj7KHQ7(), i2, new C3419BsUTWEAMAI(24, this, jobParameters));
        return true;
    }

    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
