package androidx.work.impl.model;

import androidx.core.app.NotificationCompat;
import oOOO0O0O.o00o0Oo0.C2847cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class WorkProgress {
    private final C2847cWbN6pumKk progress;
    private final String workSpecId;

    public WorkProgress(String str, C2847cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(str, "workSpecId");
        C8255OooO0o0.OooOOO0(cwbn6pumkk, NotificationCompat.CATEGORY_PROGRESS);
        this.workSpecId = str;
        this.progress = cwbn6pumkk;
    }

    public final C2847cWbN6pumKk HISPj7KHQ7() {
        return this.progress;
    }

    public final String Wja3o2vx62() {
        return this.workSpecId;
    }
}
