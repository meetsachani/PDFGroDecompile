package androidx.room;

import android.app.ActivityManager;
import android.content.Context;
import kotlin.enums.HISPj7KHQ7;
import oOOO0O0O.oO0oO0o0.C8242HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public enum RoomDatabase$JournalMode {
    AUTOMATIC,
    TRUNCATE,
    WRITE_AHEAD_LOGGING;

    static {
        RoomDatabase$JournalMode[] $values;
        $ENTRIES = HISPj7KHQ7.HISPj7KHQ7($values);
    }

    public static C8242HISPj7KHQ7 getEntries() {
        return $ENTRIES;
    }

    public final RoomDatabase$JournalMode resolve$room_runtime_release(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        if (this != AUTOMATIC) {
            return this;
        }
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        return (activityManager == null || activityManager.isLowRamDevice()) ? TRUNCATE : WRITE_AHEAD_LOGGING;
    }
}
