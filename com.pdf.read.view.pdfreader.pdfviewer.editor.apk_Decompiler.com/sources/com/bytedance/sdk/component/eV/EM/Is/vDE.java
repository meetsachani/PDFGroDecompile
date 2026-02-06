package com.bytedance.sdk.component.eV.EM.Is;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class vDE {
    private static final TimeUnit Is = TimeUnit.SECONDS;

    public static ExecutorService Is() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 2, 30, Is, new LinkedBlockingQueue(), new Is("default"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }
}
