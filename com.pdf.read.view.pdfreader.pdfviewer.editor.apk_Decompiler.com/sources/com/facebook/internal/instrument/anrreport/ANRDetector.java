package com.facebook.internal.instrument.anrreport;

import android.app.ActivityManager;
import android.os.Looper;
import android.os.Process;
import com.facebook.appevents.Wja3o2vx62;
import com.facebook.internal.instrument.InstrumentData;
import com.facebook.internal.instrument.InstrumentUtility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ANRDetector {
    private static final int DETECTION_INTERVAL_IN_MS = 500;
    @NotNull
    public static final ANRDetector INSTANCE = new Object();
    @NotNull
    private static final Runnable anrDetectorRunnable = new Wja3o2vx62(19);
    private static final int myUid = Process.myUid();
    @Nullable
    private static String previousStackTrace = "";
    private static final ScheduledExecutorService scheduledExecutorService = Executors.newSingleThreadScheduledExecutor();

    public static final void checkProcessError(@Nullable ActivityManager activityManager) {
        Class<ANRDetector> cls = ANRDetector.class;
        if (!CrashShieldHandler.isObjectCrashing(cls) && activityManager != null) {
            try {
                List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
                if (processesInErrorState != null) {
                    for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                        if (processErrorStateInfo.condition == 2 && processErrorStateInfo.uid == myUid) {
                            Thread thread = Looper.getMainLooper().getThread();
                            C8255OooO0o0.OooOO0o(thread, "getMainLooper().thread");
                            String stackTrace = InstrumentUtility.getStackTrace(thread);
                            if (!C8255OooO0o0.OooO0o(stackTrace, previousStackTrace)) {
                                if (InstrumentUtility.isSDKRelatedThread(thread)) {
                                    previousStackTrace = stackTrace;
                                    InstrumentData.Builder.build(processErrorStateInfo.shortMsg, stackTrace).save();
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final void start() {
        Class<ANRDetector> cls = ANRDetector.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                scheduledExecutorService.scheduleWithFixedDelay(anrDetectorRunnable, 0, 500, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }
}
