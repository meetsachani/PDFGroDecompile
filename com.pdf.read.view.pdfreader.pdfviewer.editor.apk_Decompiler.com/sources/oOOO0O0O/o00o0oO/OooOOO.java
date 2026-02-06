package oOOO0O0O.o00o0Oo;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.appevents.UserDataStore;
import oOOO0O0O.o00OoOo0.C2530Wja3o2vx62;
import oOOO0O0O.o00Ooo0o.C2628Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOOO extends C2530Wja3o2vx62 {
    private final Context context;

    public OooOOO(Context context2) {
        super(9, 10);
        this.context = context2;
    }

    public final void HISPj7KHQ7(C2628Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, UserDataStore.DATE_OF_BIRTH);
        wja3o2vx62.OooO0Oo("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        SharedPreferences sharedPreferences = this.context.getSharedPreferences("androidx.work.util.preferences", 0);
        if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
            long j = 0;
            long j2 = sharedPreferences.getLong("last_cancel_all_time_ms", 0);
            if (sharedPreferences.getBoolean("reschedule_needed", false)) {
                j = 1;
            }
            wja3o2vx62.cWbN6pumKk();
            try {
                wja3o2vx62.o00O0O(new Object[]{"last_cancel_all_time_ms", Long.valueOf(j2)});
                wja3o2vx62.o00O0O(new Object[]{"reschedule_needed", Long.valueOf(j)});
                sharedPreferences.edit().clear().apply();
                wja3o2vx62.OooOo0O();
            } finally {
                wja3o2vx62.OooOooo();
            }
        }
        Context context2 = this.context;
        C8255OooO0o0.OooOOO0(context2, "context");
        SharedPreferences sharedPreferences2 = context2.getSharedPreferences("androidx.work.util.id", 0);
        if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
            int i = sharedPreferences2.getInt("next_job_scheduler_id", 0);
            int i2 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
            wja3o2vx62.cWbN6pumKk();
            try {
                wja3o2vx62.o00O0O(new Object[]{"next_job_scheduler_id", Integer.valueOf(i)});
                wja3o2vx62.o00O0O(new Object[]{"next_alarm_manager_id", Integer.valueOf(i2)});
                sharedPreferences2.edit().clear().apply();
                wja3o2vx62.OooOo0O();
            } finally {
                wja3o2vx62.OooOooo();
            }
        }
    }
}
