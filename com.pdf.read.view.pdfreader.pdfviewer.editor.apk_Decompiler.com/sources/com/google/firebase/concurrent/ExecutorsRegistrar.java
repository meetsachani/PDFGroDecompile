package com.google.firebase.concurrent;

import android.os.StrictMode;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.annotations.concurrent.Lightweight;
import com.google.firebase.annotations.concurrent.UiThread;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Lazy;
import com.google.firebase.components.Qualified;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import oOOO0O0O.o0o000.C4758HISPj7KHQ7;
import oOOO0O0O.o0o000.C4759Wja3o2vx62;

public class ExecutorsRegistrar implements ComponentRegistrar {
    static final Lazy<ScheduledExecutorService> BG_EXECUTOR = new Lazy<>(new C4758HISPj7KHQ7(0));
    static final Lazy<ScheduledExecutorService> BLOCKING_EXECUTOR = new Lazy<>(new C4758HISPj7KHQ7(2));
    static final Lazy<ScheduledExecutorService> LITE_EXECUTOR = new Lazy<>(new C4758HISPj7KHQ7(1));
    static final Lazy<ScheduledExecutorService> SCHEDULER = new Lazy<>(new C4758HISPj7KHQ7(3));

    private static StrictMode.ThreadPolicy bgPolicy() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        detectNetwork.detectResourceMismatches();
        detectNetwork.detectUnbufferedIo();
        return detectNetwork.penaltyLog().build();
    }

    private static ThreadFactory factory(String str, int i) {
        return new CustomThreadFactory(str, i, (StrictMode.ThreadPolicy) null);
    }

    private static StrictMode.ThreadPolicy litePolicy() {
        return new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build();
    }

    /* access modifiers changed from: private */
    public static ScheduledExecutorService scheduled(ExecutorService executorService) {
        return new DelegatingScheduledExecutorService(executorService, SCHEDULER.get());
    }

    public List<Component<?>> getComponents() {
        Class<Background> cls = Background.class;
        Class<ScheduledExecutorService> cls2 = ScheduledExecutorService.class;
        Class<ExecutorService> cls3 = ExecutorService.class;
        Class<Executor> cls4 = Executor.class;
        Class<Blocking> cls5 = Blocking.class;
        Class<Lightweight> cls6 = Lightweight.class;
        return Arrays.asList(new Component[]{Component.builder(Qualified.qualified(cls, cls2), (Qualified<? super T>[]) new Qualified[]{Qualified.qualified(cls, cls3), Qualified.qualified(cls, cls4)}).factory(new C4759Wja3o2vx62(0)).build(), Component.builder(Qualified.qualified(cls5, cls2), (Qualified<? super T>[]) new Qualified[]{Qualified.qualified(cls5, cls3), Qualified.qualified(cls5, cls4)}).factory(new C4759Wja3o2vx62(1)).build(), Component.builder(Qualified.qualified(cls6, cls2), (Qualified<? super T>[]) new Qualified[]{Qualified.qualified(cls6, cls3), Qualified.qualified(cls6, cls4)}).factory(new C4759Wja3o2vx62(2)).build(), Component.builder(Qualified.qualified(UiThread.class, cls4)).factory(new C4759Wja3o2vx62(3)).build()});
    }

    private static ThreadFactory factory(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        return new CustomThreadFactory(str, i, threadPolicy);
    }
}
