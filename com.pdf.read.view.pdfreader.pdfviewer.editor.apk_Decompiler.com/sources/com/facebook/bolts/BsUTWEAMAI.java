package com.facebook.bolts;

import com.facebook.bolts.Task;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class BsUTWEAMAI implements Continuation {
    public final Object then(Task task) {
        Task.Companion companion = Task.Companion;
        C8255OooO0o0.OooOOO0(task, "task");
        return task.isCancelled() ? Task.Companion.cancelled() : task.isFaulted() ? Task.Companion.forError(task.getError()) : Task.Companion.forResult(null);
    }
}
