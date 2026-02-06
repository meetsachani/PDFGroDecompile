package com.bytedance.sdk.component.vDE.Is.Is.Is;

import com.bytedance.sdk.component.vDE.Is.EM;
import com.bytedance.sdk.component.vDE.Is.vDE;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class rJU extends EM {
    private AtomicInteger EM = new AtomicInteger(64);
    private List<vDE> Eq = new CopyOnWriteArrayList();
    private ExecutorService Is;
    private List<vDE> vDE = new CopyOnWriteArrayList();

    public rJU() {
        if (this.Is == null) {
            this.Is = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 20, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() {
                public Thread newThread(Runnable runnable) {
                    Thread thread = new Thread(runnable, "systemHttp Dispatcher");
                    thread.setDaemon(false);
                    thread.setPriority(10);
                    return thread;
                }
            });
        }
    }

    public List<vDE> EM() {
        return this.Eq;
    }

    public List<vDE> Eq() {
        return this.vDE;
    }

    public void Is(int i) {
        this.EM.set(i);
    }

    public ExecutorService vDE() {
        return this.Is;
    }

    public int Is() {
        return this.EM.get();
    }
}
