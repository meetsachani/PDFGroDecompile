package com.bytedance.sdk.component.Da;

import android.os.Looper;
import android.text.TextUtils;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

class Is extends ThreadPoolExecutor {
    private String Is;

    /* renamed from: com.bytedance.sdk.component.Da.Is$Is  reason: collision with other inner class name */
    public static class C0044Is {
        private RejectedExecutionHandler Da;
        private TimeUnit EM = TimeUnit.SECONDS;
        private long Eq = 30;
        private String Is = "io";
        private int VH = 5;
        private ThreadFactory bTR = null;
        private int eV = Integer.MAX_VALUE;
        private BlockingQueue<Runnable> rJU = null;
        private int vDE = 1;

        public C0044Is Is(String str) {
            this.Is = str;
            return this;
        }

        public C0044Is vDE(int i) {
            this.VH = i;
            return this;
        }

        public C0044Is Is(int i) {
            this.vDE = i;
            return this;
        }

        public C0044Is Is(long j) {
            this.Eq = j;
            return this;
        }

        public C0044Is Is(TimeUnit timeUnit) {
            this.EM = timeUnit;
            return this;
        }

        public C0044Is Is(BlockingQueue<Runnable> blockingQueue) {
            this.rJU = blockingQueue;
            return this;
        }

        public C0044Is Is(ThreadFactory threadFactory) {
            this.bTR = threadFactory;
            return this;
        }

        public C0044Is Is(RejectedExecutionHandler rejectedExecutionHandler) {
            this.Da = rejectedExecutionHandler;
            return this;
        }

        public Is Is() {
            if (this.bTR == null) {
                this.bTR = eV.Is().createThreadFactory(this.VH, this.Is);
            }
            if (this.Da == null) {
                this.Da = rJU.Da();
            }
            if (this.rJU == null) {
                this.rJU = new LinkedBlockingQueue();
            }
            return new Is(this.Is, this.vDE, this.eV, this.Eq, this.EM, this.rJU, this.bTR, this.Da);
        }
    }

    public Is(String str, int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, i2, j, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
        this.Is = str;
    }

    private void Is(Runnable runnable) {
        try {
            super.execute(runnable);
        } catch (OutOfMemoryError e) {
            Is(runnable, e);
        } catch (Throwable th) {
            Is(runnable, th);
        }
    }

    public void afterExecute(Runnable runnable, Throwable th) {
        BlockingQueue<Runnable> queue;
        super.afterExecute(runnable, th);
        if (rJU.bTR() && !TextUtils.isEmpty(this.Is) && (queue = getQueue()) != null) {
            String str = this.Is;
            str.getClass();
            char c = 65535;
            switch (str.hashCode()) {
                case 3366:
                    if (str.equals("io")) {
                        c = 0;
                        break;
                    }
                    break;
                case 107332:
                    if (str.equals("log")) {
                        c = 1;
                        break;
                    }
                    break;
                case 2993840:
                    if (str.equals("aidl")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    Is(queue, 2);
                    return;
                case 1:
                    Is(queue, 4);
                    return;
                case 2:
                    Is(queue, 2);
                    return;
                default:
                    return;
            }
        }
    }

    public void execute(final Runnable runnable) {
        BlockingQueue<Runnable> queue;
        if (runnable instanceof Da) {
            Is(new vDE((Da) runnable, this));
        } else {
            Is(new vDE(new Da("unknown") {
                public void run() {
                    runnable.run();
                }
            }, this));
        }
        if (rJU.bTR() && !TextUtils.isEmpty(this.Is) && (queue = getQueue()) != null) {
            String str = this.Is;
            str.getClass();
            char c = 65535;
            switch (str.hashCode()) {
                case 3366:
                    if (str.equals("io")) {
                        c = 0;
                        break;
                    }
                    break;
                case 107332:
                    if (str.equals("log")) {
                        c = 1;
                        break;
                    }
                    break;
                case 2993840:
                    if (str.equals("aidl")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    Is(queue, rJU.Is + 2, getCorePoolSize() * 2);
                    return;
                case 1:
                    Is(queue, 8, 8);
                    return;
                case 2:
                    Is(queue, 5, 5);
                    return;
                default:
                    return;
            }
        }
    }

    public void shutdown() {
        if (!"io".equals(this.Is) && !"aidl".equals(this.Is)) {
            super.shutdown();
        }
    }

    public List<Runnable> shutdownNow() {
        return ("io".equals(this.Is) || "aidl".equals(this.Is)) ? Collections.emptyList() : super.shutdownNow();
    }

    private void Is(Runnable runnable, OutOfMemoryError outOfMemoryError) {
        Is(runnable, (Throwable) outOfMemoryError);
    }

    private void Is(Runnable runnable, Throwable th) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            try {
                runnable.run();
            } catch (Throwable unused) {
            }
        }
    }

    private void Is(BlockingQueue<Runnable> blockingQueue, int i) {
        if (getCorePoolSize() != i && blockingQueue != null && blockingQueue.size() <= 0) {
            try {
                setCorePoolSize(i);
                getCorePoolSize();
                getMaximumPoolSize();
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    private void Is(BlockingQueue<Runnable> blockingQueue, int i, int i2) {
        if (getCorePoolSize() != i && blockingQueue != null && blockingQueue.size() >= i2) {
            try {
                setCorePoolSize(i);
                getCorePoolSize();
                getMaximumPoolSize();
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    public String Is() {
        return this.Is;
    }
}
