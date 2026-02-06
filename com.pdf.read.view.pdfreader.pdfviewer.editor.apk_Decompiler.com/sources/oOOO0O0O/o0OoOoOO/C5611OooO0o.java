package oOOO0O0O.o0oOOOoo;

import androidx.annotation.Nullable;
import com.google.android.gms.tasks.TaskCompletionSource;

/* renamed from: oOOO0O0O.o0oOOOoo.OooO0o  reason: case insensitive filesystem */
public abstract class C5611OooO0o implements Runnable {
    @Nullable
    private final TaskCompletionSource zza;

    public C5611OooO0o() {
        this.zza = null;
    }

    public abstract void HISPj7KHQ7();

    public final TaskCompletionSource Wja3o2vx62() {
        return this.zza;
    }

    public final void eyd3OXAZgV(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.zza;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetException(exc);
        }
    }

    public final void run() {
        try {
            HISPj7KHQ7();
        } catch (Exception e) {
            eyd3OXAZgV(e);
        }
    }

    public C5611OooO0o(TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
    }
}
