package com.facebook;

import android.os.Handler;
import com.facebook.GraphRequestBatch;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ProgressOutputStream extends FilterOutputStream implements RequestOutputStream {
    private long batchProgress;
    @Nullable
    private RequestProgress currentRequestProgress;
    private long lastReportedProgress;
    private final long maxProgress;
    @NotNull
    private final Map<GraphRequest, RequestProgress> progressMap;
    @NotNull
    private final GraphRequestBatch requests;
    private final long threshold = FacebookSdk.getOnProgressThreshold();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ProgressOutputStream(@NotNull OutputStream outputStream, @NotNull GraphRequestBatch graphRequestBatch, @NotNull Map<GraphRequest, RequestProgress> map, long j) {
        super(outputStream);
        C8255OooO0o0.OooOOO0(outputStream, "out");
        C8255OooO0o0.OooOOO0(graphRequestBatch, "requests");
        C8255OooO0o0.OooOOO0(map, "progressMap");
        this.requests = graphRequestBatch;
        this.progressMap = map;
        this.maxProgress = j;
    }

    public static void Wja3o2vx62(GraphRequestBatch.OnProgressCallback onProgressCallback, ProgressOutputStream progressOutputStream) {
        C8255OooO0o0.OooOOO0(onProgressCallback, "$callback");
        C8255OooO0o0.OooOOO0(progressOutputStream, "this$0");
        onProgressCallback.onBatchProgress(progressOutputStream.requests, progressOutputStream.batchProgress, progressOutputStream.maxProgress);
    }

    public final void DxDJysLV5r() {
        if (this.batchProgress > this.lastReportedProgress) {
            for (GraphRequestBatch.Callback next : this.requests.getCallbacks()) {
                if (next instanceof GraphRequestBatch.OnProgressCallback) {
                    Handler callbackHandler = this.requests.getCallbackHandler();
                    if (callbackHandler != null) {
                        callbackHandler.post(new HISPj7KHQ7(2, (GraphRequestBatch.OnProgressCallback) next, this));
                    } else {
                        ((GraphRequestBatch.OnProgressCallback) next).onBatchProgress(this.requests, this.batchProgress, this.maxProgress);
                    }
                }
            }
            this.lastReportedProgress = this.batchProgress;
        }
    }

    public void close() throws IOException {
        super.close();
        for (RequestProgress reportProgress : this.progressMap.values()) {
            reportProgress.reportProgress();
        }
        DxDJysLV5r();
    }

    public final void eyd3OXAZgV(long j) {
        RequestProgress requestProgress = this.currentRequestProgress;
        if (requestProgress != null) {
            requestProgress.addProgress(j);
        }
        long j2 = this.batchProgress + j;
        this.batchProgress = j2;
        if (j2 >= this.lastReportedProgress + this.threshold || j2 >= this.maxProgress) {
            DxDJysLV5r();
        }
    }

    public final long getBatchProgress() {
        return this.batchProgress;
    }

    public final long getMaxProgress() {
        return this.maxProgress;
    }

    public void setCurrentRequest(@Nullable GraphRequest graphRequest) {
        this.currentRequestProgress = graphRequest != null ? this.progressMap.get(graphRequest) : null;
    }

    public void write(@NotNull byte[] bArr) throws IOException {
        C8255OooO0o0.OooOOO0(bArr, "buffer");
        this.out.write(bArr);
        eyd3OXAZgV((long) bArr.length);
    }

    public void write(@NotNull byte[] bArr, int i, int i2) throws IOException {
        C8255OooO0o0.OooOOO0(bArr, "buffer");
        this.out.write(bArr, i, i2);
        eyd3OXAZgV((long) i2);
    }

    public void write(int i) throws IOException {
        this.out.write(i);
        eyd3OXAZgV(1);
    }
}
