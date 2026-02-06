package com.facebook.internal;

import com.facebook.internal.instrument.InstrumentUtility;
import com.google.firebase.crashlytics.internal.persistence.CrashlyticsReportPersistence;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.regex.Pattern;
import kotlin.text.Regex;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;

public final /* synthetic */ class SJowARcXwM implements FilenameFilter {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ SJowARcXwM(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final boolean accept(File file, String str) {
        switch (this.HISPj7KHQ7) {
            case 0:
                C8255OooO0o0.OooOO0o(str, "filename");
                return !C8337OooOOo0.o0ooOOo(str, "buffer", false);
            case 1:
                C8255OooO0o0.OooOO0o(str, "filename");
                return C8337OooOOo0.o0ooOOo(str, "buffer", false);
            case 2:
                return Pattern.matches("cpu[0-9]+", str);
            case 3:
                C8255OooO0o0.OooOO0o(str, "name");
                return new Regex(String.format("^(%s|%s|%s)[0-9]+.json$", Arrays.copyOf(new Object[]{InstrumentUtility.CRASH_REPORT_PREFIX, InstrumentUtility.CRASH_SHIELD_PREFIX, InstrumentUtility.THREAD_CHECK_PREFIX}, 3))).matches(str);
            case 4:
                C8255OooO0o0.OooOO0o(str, "name");
                return new Regex(String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{InstrumentUtility.ANR_REPORT_PREFIX}, 1))).matches(str);
            case 5:
                C8255OooO0o0.OooOO0o(str, "name");
                return new Regex(String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{InstrumentUtility.ANALYSIS_REPORT_PREFIX}, 1))).matches(str);
            case 6:
                return str.startsWith("event");
            case 7:
                return CrashlyticsReportPersistence.isNormalPriorityEventFile(file, str);
            default:
                C8255OooO0o0.OooOO0o(str, "name");
                return new Regex(String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{InstrumentUtility.ERROR_REPORT_PREFIX}, 1))).matches(str);
        }
    }
}
