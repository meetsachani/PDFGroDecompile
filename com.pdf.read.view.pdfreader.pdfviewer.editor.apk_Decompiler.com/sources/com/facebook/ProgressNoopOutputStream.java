package com.facebook;

import android.os.Handler;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ProgressNoopOutputStream extends OutputStream implements RequestOutputStream {
    @Nullable
    private final Handler callbackHandler;
    @Nullable
    private GraphRequest currentRequest;
    @Nullable
    private RequestProgress currentRequestProgress;
    private int maxProgress;
    @NotNull
    private final Map<GraphRequest, RequestProgress> progressMap = new HashMap();

    public ProgressNoopOutputStream(@Nullable Handler handler) {
        this.callbackHandler = handler;
    }

    public final void addProgress(long j) {
        GraphRequest graphRequest = this.currentRequest;
        if (graphRequest != null) {
            if (this.currentRequestProgress == null) {
                RequestProgress requestProgress = new RequestProgress(this.callbackHandler, graphRequest);
                this.currentRequestProgress = requestProgress;
                this.progressMap.put(graphRequest, requestProgress);
            }
            RequestProgress requestProgress2 = this.currentRequestProgress;
            if (requestProgress2 != null) {
                requestProgress2.addToMax(j);
            }
            this.maxProgress += (int) j;
        }
    }

    public final int getMaxProgress() {
        return this.maxProgress;
    }

    @NotNull
    public final Map<GraphRequest, RequestProgress> getProgressMap() {
        return this.progressMap;
    }

    public void setCurrentRequest(@Nullable GraphRequest graphRequest) {
        this.currentRequest = graphRequest;
        this.currentRequestProgress = graphRequest != null ? this.progressMap.get(graphRequest) : null;
    }

    public void write(@NotNull byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "buffer");
        addProgress((long) bArr.length);
    }

    public void write(@NotNull byte[] bArr, int i, int i2) {
        C8255OooO0o0.OooOOO0(bArr, "buffer");
        addProgress((long) i2);
    }

    public void write(int i) {
        addProgress(1);
    }
}
