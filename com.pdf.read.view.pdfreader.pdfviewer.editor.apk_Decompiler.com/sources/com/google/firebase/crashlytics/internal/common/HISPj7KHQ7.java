package com.google.firebase.crashlytics.internal.common;

import java.io.File;
import java.io.FilenameFilter;

public final /* synthetic */ class HISPj7KHQ7 implements FilenameFilter {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ HISPj7KHQ7(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final boolean accept(File file, String str) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return str.startsWith(CrashlyticsAppQualitySessionsStore.AQS_SESSION_ID_FILENAME_PREFIX);
            default:
                return str.startsWith(CrashlyticsController.APP_EXCEPTION_MARKER_PREFIX);
        }
    }
}
