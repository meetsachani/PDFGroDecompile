package cat.ereza.customactivityoncrash.config;

import android.app.Activity;
import cat.ereza.customactivityoncrash.CustomActivityOnCrash$CustomCrashDataCollector;
import cat.ereza.customactivityoncrash.CustomActivityOnCrash$EventListener;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.Serializable;
import oOOO0O0O.o00oOo.C3120HISPj7KHQ7;

public final class CaocConfig implements Serializable {
    public static final int BACKGROUND_MODE_CRASH = 2;
    public static final int BACKGROUND_MODE_SHOW_CUSTOM = 1;
    public static final int BACKGROUND_MODE_SILENT = 0;
    public static final C3120HISPj7KHQ7 Companion = new Object();
    /* access modifiers changed from: private */
    public int backgroundMode = 1;
    /* access modifiers changed from: private */
    public CustomActivityOnCrash$CustomCrashDataCollector customCrashDataCollector;
    /* access modifiers changed from: private */
    public boolean enabled = true;
    /* access modifiers changed from: private */
    public Class<? extends Activity> errorActivityClass;
    /* access modifiers changed from: private */
    public Integer errorDrawable;
    /* access modifiers changed from: private */
    public CustomActivityOnCrash$EventListener eventListener;
    /* access modifiers changed from: private */
    public boolean logErrorOnRestart = true;
    /* access modifiers changed from: private */
    public int minTimeBetweenCrashesMs = IronSourceError.ERROR_CAPPING_VALIDATION_FAILED;
    /* access modifiers changed from: private */
    public Class<? extends Activity> restartActivityClass;
    /* access modifiers changed from: private */
    public boolean showErrorDetails = true;
    /* access modifiers changed from: private */
    public boolean showRestartButton = true;
    /* access modifiers changed from: private */
    public boolean trackActivities;

    public final int getBackgroundMode() {
        return this.backgroundMode;
    }

    public final CustomActivityOnCrash$CustomCrashDataCollector getCustomCrashDataCollector() {
        return this.customCrashDataCollector;
    }

    public final Class<? extends Activity> getErrorActivityClass() {
        return this.errorActivityClass;
    }

    public final CustomActivityOnCrash$EventListener getEventListener() {
        return this.eventListener;
    }

    public final int getMinTimeBetweenCrashesMs() {
        return this.minTimeBetweenCrashesMs;
    }

    public final Class<? extends Activity> getRestartActivityClass() {
        return this.restartActivityClass;
    }

    public final boolean isEnabled() {
        return this.enabled;
    }

    public final boolean isLogErrorOnRestart() {
        return this.logErrorOnRestart;
    }

    public final boolean isShowErrorDetails() {
        return this.showErrorDetails;
    }

    public final boolean isShowRestartButton() {
        return this.showRestartButton;
    }

    public final boolean isTrackActivities() {
        return this.trackActivities;
    }

    public final void setRestartActivityClass(Class<? extends Activity> cls) {
        this.restartActivityClass = cls;
    }
}
