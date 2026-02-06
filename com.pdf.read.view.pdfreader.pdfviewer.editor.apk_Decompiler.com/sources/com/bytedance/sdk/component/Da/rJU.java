package com.bytedance.sdk.component.Da;

import com.artifex.sonui.editor.R;
import com.bytedance.sdk.component.Da.Is;
import com.ironsource.d9;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class rJU extends eV {
    private static volatile ThreadPoolExecutor Da;
    public static boolean EM = true;
    public static int Eq = R.styleable.AppCompatTheme_windowNoTitle;
    public static final int Is = Runtime.getRuntime().availableProcessors();
    private static volatile ScheduledExecutorService PLq;
    private static volatile ThreadPoolExecutor VH;
    private static volatile ThreadPoolExecutor bTR;
    private static volatile ThreadPoolExecutor eV;
    private static volatile ThreadPoolExecutor nO;
    private static volatile ThreadPoolExecutor rJU;
    public static Eq vDE;

    public static RejectedExecutionHandler Da() {
        return new RejectedExecutionHandler() {
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            }
        };
    }

    public static ExecutorService EM() {
        if (Da == null) {
            synchronized (rJU.class) {
                try {
                    if (Da == null) {
                        Is Is2 = new Is.C0044Is().Is("log").vDE(10).Is(4).Is(20).Is(TimeUnit.SECONDS).Is((BlockingQueue<Runnable>) new PriorityBlockingQueue()).Is(Da()).Is((ThreadFactory) eV.Is().createThreadFactory(10, "log")).Is();
                        Da = Is2;
                        Is2.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Da;
    }

    public static ExecutorService Eq() {
        return Is(10);
    }

    public static void Is(Da da) {
        if (eV == null) {
            vDE();
        }
        if (da != null && eV != null) {
            eV.execute(da);
        }
    }

    public static Eq VH() {
        return vDE;
    }

    public static boolean bTR() {
        return EM;
    }

    public static ExecutorService eV() {
        if (nO == null) {
            synchronized (rJU.class) {
                try {
                    if (nO == null) {
                        Is Is2 = new Is.C0044Is().Is("aidl").vDE(10).Is(2).Is(30).Is(TimeUnit.SECONDS).Is((BlockingQueue<Runnable>) new PriorityBlockingQueue()).Is(Da()).Is((ThreadFactory) eV.Is().createThreadFactory(10, "aidl")).Is();
                        nO = Is2;
                        Is2.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return nO;
    }

    public static ExecutorService nO() {
        if (VH == null) {
            synchronized (rJU.class) {
                try {
                    if (VH == null) {
                        Is Is2 = new Is.C0044Is().Is("computation").Is(3).vDE(10).Is(20).Is(TimeUnit.SECONDS).Is((BlockingQueue<Runnable>) new PriorityBlockingQueue()).Is(Da()).Is((ThreadFactory) eV.Is().createThreadFactory(10, "computation")).Is();
                        VH = Is2;
                        Is2.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return VH;
    }

    public static ScheduledExecutorService rJU() {
        if (PLq == null) {
            synchronized (rJU.class) {
                try {
                    if (PLq == null) {
                        PLq = Executors.newSingleThreadScheduledExecutor(eV.Is().createThreadFactory(5, "scheduled"));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return PLq;
    }

    public static ExecutorService vDE() {
        if (eV == null) {
            synchronized (rJU.class) {
                try {
                    if (eV == null) {
                        eV = new Is.C0044Is().Is(d9.a.f).Is(0).vDE(10).Is(5).Is(TimeUnit.SECONDS).Is((BlockingQueue<Runnable>) new SynchronousQueue()).Is(Da()).Is((ThreadFactory) eV.Is().createThreadFactory(10, d9.a.f)).Is();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return eV;
    }

    public static void Eq(Da da) {
        if (Da == null) {
            EM();
        }
        if (da != null && Da != null) {
            Da.execute(da);
        }
    }

    public static ExecutorService Is(int i) {
        if (rJU == null) {
            synchronized (rJU.class) {
                try {
                    if (rJU == null) {
                        Is Is2 = new Is.C0044Is().Is("io").Is(2).vDE(i).Is(20).Is(TimeUnit.SECONDS).Is((BlockingQueue<Runnable>) new LinkedBlockingQueue()).Is(Da()).Is((ThreadFactory) eV.Is().createThreadFactory(i, "io")).Is();
                        rJU = Is2;
                        Is2.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return rJU;
    }

    public static void Eq(Da da, int i) {
        if (da != null) {
            da.setPriority(i);
        }
        EM(da);
    }

    public static void Eq(int i) {
        Eq = i;
    }

    public static void vDE(Da da) {
        if (rJU == null) {
            Eq();
        }
        if (rJU != null) {
            rJU.execute(da);
        }
    }

    public static void EM(Da da) {
        if (nO == null) {
            eV();
        }
        if (da != null && nO != null) {
            nO.execute(da);
        }
    }

    public static void eV(Da da) {
        if (bTR == null) {
            vDE(5);
        }
        if (da != null && bTR != null) {
            bTR.execute(da);
        }
    }

    public static void vDE(Da da, int i) {
        if (da != null) {
            da.setPriority(i);
        }
        Eq(da);
    }

    public static void Is(Da da, int i) {
        vDE(da);
    }

    public static void Is(Da da, int i, int i2) {
        if (rJU == null) {
            Is(i2);
        }
        if (da != null && rJU != null) {
            da.setPriority(i);
            rJU.execute(da);
        }
    }

    public static ExecutorService vDE(int i) {
        if (bTR == null) {
            synchronized (rJU.class) {
                try {
                    if (bTR == null) {
                        Is Is2 = new Is.C0044Is().Is("ad").Is(2).vDE(i).Is(20).Is(TimeUnit.SECONDS).Is((BlockingQueue<Runnable>) new LinkedBlockingQueue()).Is(Da()).Is((ThreadFactory) eV.Is().createThreadFactory(i, "ad")).Is();
                        bTR = Is2;
                        Is2.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bTR;
    }

    public static void Is(boolean z) {
        EM = z;
    }

    public static void Is(Eq eq) {
        vDE = eq;
    }
}
