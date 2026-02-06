package oOOO0O0O.oOo00oO0;

import android.os.Bundle;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oOo00oO0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C9890BsUTWEAMAI implements Cloneable {
    @NotNull
    public static final C9891DxDJysLV5r Companion = new C9891DxDJysLV5r((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String TAG = "JobInfo";
    private long delay;
    @NotNull
    private Bundle extras = new Bundle();
    @NotNull
    private final String jobTag;
    private long nextRescheduleTimeout;
    private int priority = 2;
    private int requiredNetworkType;
    private int reschedulePolicy = 1;
    private long rescheduleTimeout;
    private boolean updateCurrent;

    public C9890BsUTWEAMAI(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "jobTag");
        this.jobTag = str;
    }

    public static /* synthetic */ void getPriority$annotations() {
    }

    public static /* synthetic */ void getRequiredNetworkType$annotations() {
    }

    private static /* synthetic */ void getReschedulePolicy$annotations() {
    }

    @NotNull
    public Object clone() {
        return super.clone();
    }

    @Nullable
    public final C9890BsUTWEAMAI copy() {
        try {
            Object clone = super.clone();
            C8255OooO0o0.OooOO0O(clone, "null cannot be cast to non-null type com.vungle.ads.internal.task.JobInfo");
            return (C9890BsUTWEAMAI) clone;
        } catch (CloneNotSupportedException e) {
            C7754OooO0oo oooO0oo = OooO.Companion;
            oooO0oo.e(TAG, "Cannot copy JobInfo " + this, e);
            return null;
        }
    }

    public final long getDelay() {
        return this.delay;
    }

    @NotNull
    public final Bundle getExtras() {
        return this.extras;
    }

    @NotNull
    public final String getJobTag() {
        return this.jobTag;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final int getRequiredNetworkType() {
        return this.requiredNetworkType;
    }

    public final boolean getUpdateCurrent() {
        return this.updateCurrent;
    }

    public final long makeNextRescedule() {
        long j = this.rescheduleTimeout;
        if (j == 0) {
            return 0;
        }
        long j2 = this.nextRescheduleTimeout;
        if (j2 == 0) {
            this.nextRescheduleTimeout = j;
        } else if (this.reschedulePolicy == 1) {
            this.nextRescheduleTimeout = j2 * ((long) 2);
        }
        return this.nextRescheduleTimeout;
    }

    @NotNull
    public final C9890BsUTWEAMAI setDelay(long j) {
        this.delay = j;
        return this;
    }

    @NotNull
    public final C9890BsUTWEAMAI setExtras(@NotNull Bundle bundle) {
        C8255OooO0o0.OooOOO0(bundle, "extras");
        this.extras = bundle;
        return this;
    }

    @NotNull
    public final C9890BsUTWEAMAI setPriority(int i) {
        this.priority = i;
        return this;
    }

    @NotNull
    public final C9890BsUTWEAMAI setRequiredNetworkType(int i) {
        this.requiredNetworkType = i;
        return this;
    }

    @NotNull
    public final C9890BsUTWEAMAI setReschedulePolicy(long j, int i) {
        this.rescheduleTimeout = j;
        this.reschedulePolicy = i;
        return this;
    }

    @NotNull
    public final C9890BsUTWEAMAI setUpdateCurrent(boolean z) {
        this.updateCurrent = z;
        return this;
    }
}
