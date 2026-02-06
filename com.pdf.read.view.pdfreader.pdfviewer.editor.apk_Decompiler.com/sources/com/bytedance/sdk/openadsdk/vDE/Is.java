package com.bytedance.sdk.openadsdk.vDE;

import com.bytedance.sdk.component.utils.bTR;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public abstract class Is {
    protected boolean Is = false;
    private final ExecutorService vDE = Executors.newSingleThreadExecutor();

    /* renamed from: com.bytedance.sdk.openadsdk.vDE.Is$Is  reason: collision with other inner class name */
    public class C0092Is implements Callable<Void> {
        private final File vDE;

        /* renamed from: Is */
        public Void call() throws Exception {
            Is.this.vDE(this.vDE);
            return null;
        }

        private C0092Is(File file) {
            this.vDE = file;
        }
    }

    /* access modifiers changed from: private */
    public void vDE(File file) throws IOException {
        if (this.Is) {
            List<File> Is2 = bTR.Is(file);
            Is2.toString();
            Is(Is2);
            return;
        }
        try {
            bTR.vDE(file);
        } catch (Throwable unused) {
        }
        Is(bTR.Is(file.getParentFile()));
    }

    public abstract void Is(List<File> list);

    public abstract boolean Is(long j, int i);

    public abstract boolean Is(File file, long j, int i);

    public void Is(File file) throws IOException {
        this.vDE.submit(new C0092Is(file));
    }

    public long vDE(List<File> list) {
        long j = 0;
        for (File length : list) {
            j += length.length();
        }
        return j;
    }
}
