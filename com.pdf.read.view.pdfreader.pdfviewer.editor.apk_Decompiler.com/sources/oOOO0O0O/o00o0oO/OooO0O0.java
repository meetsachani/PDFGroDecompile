package oOOO0O0O.o00o0Oo;

import android.content.Context;
import com.facebook.appevents.UserDataStore;
import oOOO0O0O.o00OoOo0.C2530Wja3o2vx62;
import oOOO0O0O.o00Ooo0o.C2628Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0O0 extends C2530Wja3o2vx62 {
    private final Context mContext;

    public OooO0O0(Context context, int i, int i2) {
        super(i, i2);
        this.mContext = context;
    }

    public final void HISPj7KHQ7(C2628Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, UserDataStore.DATE_OF_BIRTH);
        if (this.Wja3o2vx62 >= 10) {
            wja3o2vx62.o00O0O(new Object[]{"reschedule_needed", 1});
        } else {
            this.mContext.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
        }
    }
}
