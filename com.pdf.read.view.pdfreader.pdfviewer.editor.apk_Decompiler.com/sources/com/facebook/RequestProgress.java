package com.facebook;

import android.os.Handler;
import com.facebook.GraphRequest;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RequestProgress {
    @Nullable
    private final Handler callbackHandler;
    private long lastReportedProgress;
    private long maxProgress;
    private long progress;
    @NotNull
    private final GraphRequest request;
    private final long threshold = FacebookSdk.getOnProgressThreshold();

    public RequestProgress(@Nullable Handler handler, @NotNull GraphRequest graphRequest) {
        C8255OooO0o0.OooOOO0(graphRequest, "request");
        this.callbackHandler = handler;
        this.request = graphRequest;
    }

    public final void addProgress(long j) {
        long j2 = this.progress + j;
        this.progress = j2;
        if (j2 >= this.lastReportedProgress + this.threshold || j2 >= this.maxProgress) {
            reportProgress();
        }
    }

    public final void addToMax(long j) {
        this.maxProgress += j;
    }

    public final long getMaxProgress() {
        return this.maxProgress;
    }

    public final long getProgress() {
        return this.progress;
    }

    public final void reportProgress() {
        if (this.progress > this.lastReportedProgress) {
            GraphRequest.Callback callback = this.request.getCallback();
            long j = this.maxProgress;
            if (j > 0 && (callback instanceof GraphRequest.OnProgressCallback)) {
                long j2 = this.progress;
                Handler handler = this.callbackHandler;
                if (handler != null) {
                    handler.post(new C3556OooO0oO((GraphRequest.OnProgressCallback) callback, j2, j));
                } else {
                    ((GraphRequest.OnProgressCallback) callback).onProgress(j2, j);
                }
                this.lastReportedProgress = this.progress;
            }
        }
    }
}
