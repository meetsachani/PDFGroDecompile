package com.facebook.internal.instrument;

import com.facebook.AccessToken;
import com.facebook.FacebookSdk;
import com.facebook.GraphRequest;
import com.facebook.internal.SJowARcXwM;
import com.facebook.internal.Utility;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.Iterator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class InstrumentUtility {
    @NotNull
    public static final String ANALYSIS_REPORT_PREFIX = "analysis_log_";
    @NotNull
    public static final String ANR_REPORT_PREFIX = "anr_log_";
    @NotNull
    private static final String CODELESS_PREFIX = "com.facebook.appevents.codeless";
    @NotNull
    public static final String CRASH_REPORT_PREFIX = "crash_log_";
    @NotNull
    public static final String CRASH_SHIELD_PREFIX = "shield_log_";
    @NotNull
    public static final String ERROR_REPORT_PREFIX = "error_log_";
    @NotNull
    private static final String FBSDK_PREFIX = "com.facebook";
    @NotNull
    public static final InstrumentUtility INSTANCE = new Object();
    @NotNull
    private static final String INSTRUMENT_DIR = "instrument";
    @NotNull
    private static final String METASDK_PREFIX = "com.meta";
    @NotNull
    private static final String SUGGESTED_EVENTS_PREFIX = "com.facebook.appevents.suggestedevents";
    @NotNull
    public static final String THREAD_CHECK_PREFIX = "thread_check_log_";

    public static final boolean deleteFile(@Nullable String str) {
        File instrumentReportDir = getInstrumentReportDir();
        if (instrumentReportDir == null || str == null) {
            return false;
        }
        return new File(instrumentReportDir, str).delete();
    }

    @Nullable
    public static final String getCause(@Nullable Throwable th) {
        if (th == null) {
            return null;
        }
        return th.getCause() == null ? th.toString() : String.valueOf(th.getCause());
    }

    @Nullable
    public static final File getInstrumentReportDir() {
        File file = new File(FacebookSdk.getApplicationContext().getCacheDir(), INSTRUMENT_DIR);
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    @Nullable
    public static final String getStackTrace(@Nullable Throwable th) {
        Throwable th2 = null;
        if (th == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        while (th != null && th != th2) {
            StackTraceElement[] stackTrace = th.getStackTrace();
            C8255OooO0o0.OooOO0o(stackTrace, "t.stackTrace");
            for (StackTraceElement stackTraceElement : stackTrace) {
                jSONArray.put(stackTraceElement.toString());
            }
            th2 = th;
            th = th.getCause();
        }
        return jSONArray.toString();
    }

    public static final boolean isFromFbOrMeta(@NotNull StackTraceElement stackTraceElement) {
        C8255OooO0o0.OooOOO0(stackTraceElement, "element");
        String className = stackTraceElement.getClassName();
        C8255OooO0o0.OooOO0o(className, "element.className");
        if (!C8337OooOOo0.o0ooOOo(className, "com.facebook", false)) {
            String className2 = stackTraceElement.getClassName();
            C8255OooO0o0.OooOO0o(className2, "element.className");
            return C8337OooOOo0.o0ooOOo(className2, METASDK_PREFIX, false);
        }
    }

    public static final boolean isSDKRelatedException(@Nullable Throwable th) {
        if (th == null) {
            return false;
        }
        Throwable th2 = null;
        while (th != null && th != th2) {
            StackTraceElement[] stackTrace = th.getStackTrace();
            C8255OooO0o0.OooOO0o(stackTrace, "t.stackTrace");
            for (StackTraceElement stackTraceElement : stackTrace) {
                C8255OooO0o0.OooOO0o(stackTraceElement, "element");
                if (isFromFbOrMeta(stackTraceElement)) {
                    return true;
                }
            }
            th2 = th;
            th = th.getCause();
        }
        return false;
    }

    public static final boolean isSDKRelatedThread(@Nullable Thread thread) {
        StackTraceElement[] stackTrace;
        if (!(thread == null || (stackTrace = thread.getStackTrace()) == null)) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                C8255OooO0o0.OooOO0o(stackTraceElement, "element");
                if (isFromFbOrMeta(stackTraceElement)) {
                    String className = stackTraceElement.getClassName();
                    C8255OooO0o0.OooOO0o(className, "element.className");
                    if (!C8337OooOOo0.o0ooOOo(className, CODELESS_PREFIX, false)) {
                        String className2 = stackTraceElement.getClassName();
                        C8255OooO0o0.OooOO0o(className2, "element.className");
                        if (!C8337OooOOo0.o0ooOOo(className2, SUGGESTED_EVENTS_PREFIX, false)) {
                            return true;
                        }
                    }
                    String methodName = stackTraceElement.getMethodName();
                    C8255OooO0o0.OooOO0o(methodName, "element.methodName");
                    if (!C8337OooOOo0.o0ooOOo(methodName, "onClick", false)) {
                        String methodName2 = stackTraceElement.getMethodName();
                        C8255OooO0o0.OooOO0o(methodName2, "element.methodName");
                        if (!C8337OooOOo0.o0ooOOo(methodName2, "onItemClick", false)) {
                            String methodName3 = stackTraceElement.getMethodName();
                            C8255OooO0o0.OooOO0o(methodName3, "element.methodName");
                            if (!C8337OooOOo0.o0ooOOo(methodName3, "onTouch", false)) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return false;
    }

    @NotNull
    public static final File[] listAnrReportFiles() {
        File instrumentReportDir = getInstrumentReportDir();
        if (instrumentReportDir == null) {
            return new File[0];
        }
        File[] listFiles = instrumentReportDir.listFiles(new SJowARcXwM(4));
        return listFiles == null ? new File[0] : listFiles;
    }

    @NotNull
    public static final File[] listExceptionAnalysisReportFiles() {
        File instrumentReportDir = getInstrumentReportDir();
        if (instrumentReportDir == null) {
            return new File[0];
        }
        File[] listFiles = instrumentReportDir.listFiles(new SJowARcXwM(5));
        return listFiles == null ? new File[0] : listFiles;
    }

    @NotNull
    public static final File[] listExceptionReportFiles() {
        File instrumentReportDir = getInstrumentReportDir();
        if (instrumentReportDir == null) {
            return new File[0];
        }
        File[] listFiles = instrumentReportDir.listFiles(new SJowARcXwM(3));
        return listFiles == null ? new File[0] : listFiles;
    }

    @Nullable
    public static final JSONObject readFile(@Nullable String str, boolean z) {
        File instrumentReportDir = getInstrumentReportDir();
        if (!(instrumentReportDir == null || str == null)) {
            try {
                return new JSONObject(Utility.readStreamToString(new FileInputStream(new File(instrumentReportDir, str))));
            } catch (Exception unused) {
                if (z) {
                    deleteFile(str);
                }
            }
        }
        return null;
    }

    public static final void sendReports(@Nullable String str, @NotNull JSONArray jSONArray, @Nullable GraphRequest.Callback callback) {
        C8255OooO0o0.OooOOO0(jSONArray, "reports");
        if (jSONArray.length() != 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(str, jSONArray.toString());
                JSONObject dataProcessingOptions = Utility.getDataProcessingOptions();
                if (dataProcessingOptions != null) {
                    Iterator<String> keys = dataProcessingOptions.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        jSONObject.put(next, dataProcessingOptions.get(next));
                    }
                }
                GraphRequest.Companion.newPostRequest((AccessToken) null, String.format("%s/instruments", Arrays.copyOf(new Object[]{FacebookSdk.getApplicationId()}, 1)), jSONObject, callback).executeAsync();
            } catch (JSONException unused) {
            }
        }
    }

    public static final void writeFile(@Nullable String str, @Nullable String str2) {
        File instrumentReportDir = getInstrumentReportDir();
        if (instrumentReportDir != null && str != null && str2 != null) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(instrumentReportDir, str));
                byte[] bytes = str2.getBytes(eyd3OXAZgV.HISPj7KHQ7);
                C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
                fileOutputStream.write(bytes);
                fileOutputStream.close();
            } catch (Exception unused) {
            }
        }
    }

    @Nullable
    public static final String getStackTrace(@NotNull Thread thread) {
        C8255OooO0o0.OooOOO0(thread, "thread");
        StackTraceElement[] stackTrace = thread.getStackTrace();
        JSONArray jSONArray = new JSONArray();
        C8255OooO0o0.OooOO0o(stackTrace, "stackTrace");
        for (StackTraceElement stackTraceElement : stackTrace) {
            jSONArray.put(stackTraceElement.toString());
        }
        return jSONArray.toString();
    }
}
