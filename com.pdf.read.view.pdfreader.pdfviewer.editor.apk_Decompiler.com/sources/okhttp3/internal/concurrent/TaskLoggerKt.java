package okhttp3.internal.concurrent;

import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import okhttp3.internal.http2.Http2Connection;
import org.jetbrains.annotations.NotNull;

public final class TaskLoggerKt {
    @NotNull
    public static final String formatDuration(long j) {
        return String.format("%6s", Arrays.copyOf(new Object[]{j <= -999500000 ? C2371HISPj7KHQ7.OooO0o(new StringBuilder(), (j - ((long) 500000000)) / ((long) Http2Connection.DEGRADED_PONG_TIMEOUT_NS), " s ") : j <= -999500 ? C2371HISPj7KHQ7.OooO0o(new StringBuilder(), (j - ((long) 500000)) / ((long) 1000000), " ms") : j <= 0 ? C2371HISPj7KHQ7.OooO0o(new StringBuilder(), (j - ((long) 500)) / ((long) 1000), " µs") : j < 999500 ? C2371HISPj7KHQ7.OooO0o(new StringBuilder(), (j + ((long) 500)) / ((long) 1000), " µs") : j < 999500000 ? C2371HISPj7KHQ7.OooO0o(new StringBuilder(), (j + ((long) 500000)) / ((long) 1000000), " ms") : C2371HISPj7KHQ7.OooO0o(new StringBuilder(), (j + ((long) 500000000)) / ((long) Http2Connection.DEGRADED_PONG_TIMEOUT_NS), " s ")}, 1));
    }

    /* access modifiers changed from: private */
    public static final void log(Task task, TaskQueue taskQueue, String str) {
        Logger logger = TaskRunner.Companion.getLogger();
        logger.fine(taskQueue.getName$okhttp() + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + task.getName());
    }

    public static final <T> T logElapsed(@NotNull Task task, @NotNull TaskQueue taskQueue, @NotNull Function0<? extends T> function0) {
        long j;
        C8255OooO0o0.OooOOO0(task, "task");
        C8255OooO0o0.OooOOO0(taskQueue, "queue");
        C8255OooO0o0.OooOOO0(function0, "block");
        boolean isLoggable = TaskRunner.Companion.getLogger().isLoggable(Level.FINE);
        if (isLoggable) {
            j = taskQueue.getTaskRunner$okhttp().getBackend().nanoTime();
            log(task, taskQueue, "starting");
        } else {
            j = -1;
        }
        try {
            T invoke = function0.invoke();
            if (isLoggable) {
                log(task, taskQueue, C8255OooO0o0.OoooOoO(formatDuration(taskQueue.getTaskRunner$okhttp().getBackend().nanoTime() - j), "finished run in "));
            }
            return invoke;
        } catch (Throwable th) {
            if (isLoggable) {
                log(task, taskQueue, C8255OooO0o0.OoooOoO(formatDuration(taskQueue.getTaskRunner$okhttp().getBackend().nanoTime() - j), "failed a run in "));
            }
            throw th;
        }
    }

    public static final void taskLog(@NotNull Task task, @NotNull TaskQueue taskQueue, @NotNull Function0<String> function0) {
        C8255OooO0o0.OooOOO0(task, "task");
        C8255OooO0o0.OooOOO0(taskQueue, "queue");
        C8255OooO0o0.OooOOO0(function0, "messageBlock");
        if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
            log(task, taskQueue, function0.invoke());
        }
    }
}
