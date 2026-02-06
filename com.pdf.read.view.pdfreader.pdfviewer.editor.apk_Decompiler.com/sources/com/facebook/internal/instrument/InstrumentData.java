package com.facebook.internal.instrument;

import com.facebook.internal.Utility;
import java.io.File;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

public final class InstrumentData {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String PARAM_APP_VERSION = "app_version";
    @NotNull
    private static final String PARAM_CALLSTACK = "callstack";
    @NotNull
    private static final String PARAM_DEVICE_MODEL = "device_model";
    @NotNull
    private static final String PARAM_DEVICE_OS = "device_os_version";
    @NotNull
    private static final String PARAM_FEATURE_NAMES = "feature_names";
    @NotNull
    private static final String PARAM_REASON = "reason";
    @NotNull
    private static final String PARAM_TIMESTAMP = "timestamp";
    @NotNull
    private static final String PARAM_TYPE = "type";
    @NotNull
    private static final String UNKNOWN = "Unknown";
    @Nullable
    private String appVersion;
    @Nullable
    private String cause;
    @Nullable
    private JSONArray featureNames;
    @NotNull
    private String filename;
    @Nullable
    private String stackTrace;
    @Nullable
    private Long timestamp;
    @Nullable
    private Type type;

    public static final class Builder {
        @NotNull
        public static final Builder INSTANCE = new Object();

        @NotNull
        public static final InstrumentData build(@Nullable Throwable th, @NotNull Type type) {
            C8255OooO0o0.OooOOO0(type, "t");
            return new InstrumentData(th, type, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public static final InstrumentData load(@NotNull File file) {
            C8255OooO0o0.OooOOO0(file, "file");
            return new InstrumentData(file, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public static final InstrumentData build(@NotNull JSONArray jSONArray) {
            C8255OooO0o0.OooOOO0(jSONArray, "features");
            return new InstrumentData(jSONArray, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public static final InstrumentData build(@Nullable String str, @Nullable String str2) {
            return new InstrumentData(str, str2, (C8263OyIbF7L6XB) null);
        }
    }

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public static final Type access$getType(Companion companion, String str) {
            companion.getClass();
            return C8337OooOOo0.o0ooOOo(str, InstrumentUtility.CRASH_REPORT_PREFIX, false) ? Type.CrashReport : C8337OooOOo0.o0ooOOo(str, InstrumentUtility.CRASH_SHIELD_PREFIX, false) ? Type.CrashShield : C8337OooOOo0.o0ooOOo(str, InstrumentUtility.THREAD_CHECK_PREFIX, false) ? Type.ThreadCheck : C8337OooOOo0.o0ooOOo(str, InstrumentUtility.ANALYSIS_REPORT_PREFIX, false) ? Type.Analysis : C8337OooOOo0.o0ooOOo(str, InstrumentUtility.ANR_REPORT_PREFIX, false) ? Type.AnrReport : Type.Unknown;
        }
    }

    public enum Type {
        Unknown,
        Analysis,
        AnrReport,
        CrashReport,
        CrashShield,
        ThreadCheck;

        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

            /* JADX WARNING: Can't wrap try/catch for region: R(13:0|1|2|3|4|5|6|7|8|9|10|11|13) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
            static {
                /*
                    com.facebook.internal.instrument.InstrumentData$Type[] r0 = com.facebook.internal.instrument.InstrumentData.Type.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.facebook.internal.instrument.InstrumentData$Type r1 = com.facebook.internal.instrument.InstrumentData.Type.Analysis     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.facebook.internal.instrument.InstrumentData$Type r1 = com.facebook.internal.instrument.InstrumentData.Type.AnrReport     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    com.facebook.internal.instrument.InstrumentData$Type r1 = com.facebook.internal.instrument.InstrumentData.Type.CrashReport     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    com.facebook.internal.instrument.InstrumentData$Type r1 = com.facebook.internal.instrument.InstrumentData.Type.CrashShield     // Catch:{ NoSuchFieldError -> 0x002b }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                    r2 = 4
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
                L_0x002b:
                    com.facebook.internal.instrument.InstrumentData$Type r1 = com.facebook.internal.instrument.InstrumentData.Type.ThreadCheck     // Catch:{ NoSuchFieldError -> 0x0034 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                    r2 = 5
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
                L_0x0034:
                    $EnumSwitchMapping$0 = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.instrument.InstrumentData.Type.WhenMappings.<clinit>():void");
            }
        }

        @NotNull
        public final String getLogPrefix() {
            int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "Unknown" : InstrumentUtility.THREAD_CHECK_PREFIX : InstrumentUtility.CRASH_SHIELD_PREFIX : InstrumentUtility.CRASH_REPORT_PREFIX : InstrumentUtility.ANR_REPORT_PREFIX : InstrumentUtility.ANALYSIS_REPORT_PREFIX;
        }

        @NotNull
        public String toString() {
            int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "Unknown" : "ThreadCheck" : "CrashShield" : "CrashReport" : "AnrReport" : "Analysis";
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        /* JADX WARNING: Can't wrap try/catch for region: R(13:0|1|2|3|4|5|6|7|8|9|10|11|13) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.facebook.internal.instrument.InstrumentData$Type[] r0 = com.facebook.internal.instrument.InstrumentData.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.facebook.internal.instrument.InstrumentData$Type r1 = com.facebook.internal.instrument.InstrumentData.Type.Analysis     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.facebook.internal.instrument.InstrumentData$Type r1 = com.facebook.internal.instrument.InstrumentData.Type.AnrReport     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.facebook.internal.instrument.InstrumentData$Type r1 = com.facebook.internal.instrument.InstrumentData.Type.CrashReport     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.facebook.internal.instrument.InstrumentData$Type r1 = com.facebook.internal.instrument.InstrumentData.Type.CrashShield     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.facebook.internal.instrument.InstrumentData$Type r1 = com.facebook.internal.instrument.InstrumentData.Type.ThreadCheck     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                $EnumSwitchMapping$0 = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.instrument.InstrumentData.WhenMappings.<clinit>():void");
        }
    }

    public InstrumentData(JSONArray jSONArray, C8263OyIbF7L6XB oyIbF7L6XB) {
        this.type = Type.Analysis;
        this.timestamp = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        this.featureNames = jSONArray;
        StringBuffer stringBuffer = new StringBuffer(InstrumentUtility.ANALYSIS_REPORT_PREFIX);
        stringBuffer.append(String.valueOf(this.timestamp));
        stringBuffer.append(".json");
        String stringBuffer2 = stringBuffer.toString();
        C8255OooO0o0.OooOO0o(stringBuffer2, "StringBuffer()\n         …)\n            .toString()");
        this.filename = stringBuffer2;
    }

    public final void clear() {
        InstrumentUtility.deleteFile(this.filename);
    }

    public final int compareTo(@NotNull InstrumentData instrumentData) {
        C8255OooO0o0.OooOOO0(instrumentData, "data");
        Long l = this.timestamp;
        if (l == null) {
            return -1;
        }
        long longValue = l.longValue();
        Long l2 = instrumentData.timestamp;
        if (l2 != null) {
            return C8255OooO0o0.OooOOoo(l2.longValue(), longValue);
        }
        return 1;
    }

    public final boolean isValid() {
        Type type2 = this.type;
        int i = type2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type2.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (!(i == 3 || i == 4 || i == 5) || this.stackTrace == null || this.timestamp == null) {
                    return false;
                }
            } else if (this.stackTrace == null || this.cause == null || this.timestamp == null) {
                return false;
            }
        } else if (this.featureNames == null || this.timestamp == null) {
            return false;
        }
        return true;
    }

    public final void save() {
        if (isValid()) {
            InstrumentUtility.writeFile(this.filename, toString());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0088  */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String toString() {
        /*
            r5 = this;
            com.facebook.internal.instrument.InstrumentData$Type r0 = r5.type
            if (r0 != 0) goto L_0x0006
            r0 = -1
            goto L_0x000e
        L_0x0006:
            int[] r1 = com.facebook.internal.instrument.InstrumentData.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
        L_0x000e:
            r1 = 1
            java.lang.String r2 = "timestamp"
            r3 = 0
            if (r0 == r1) goto L_0x0061
            r1 = 2
            if (r0 == r1) goto L_0x0021
            r1 = 3
            if (r0 == r1) goto L_0x0021
            r1 = 4
            if (r0 == r1) goto L_0x0021
            r1 = 5
            if (r0 == r1) goto L_0x0021
            goto L_0x0077
        L_0x0021:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = "device_os_version"
            java.lang.String r4 = android.os.Build.VERSION.RELEASE     // Catch:{ JSONException -> 0x0077 }
            r0.put(r1, r4)     // Catch:{ JSONException -> 0x0077 }
            java.lang.String r1 = "device_model"
            java.lang.String r4 = android.os.Build.MODEL     // Catch:{ JSONException -> 0x0077 }
            r0.put(r1, r4)     // Catch:{ JSONException -> 0x0077 }
            java.lang.String r1 = r5.appVersion     // Catch:{ JSONException -> 0x0077 }
            if (r1 == 0) goto L_0x003d
            java.lang.String r4 = "app_version"
            r0.put(r4, r1)     // Catch:{ JSONException -> 0x0077 }
        L_0x003d:
            java.lang.Long r1 = r5.timestamp     // Catch:{ JSONException -> 0x0077 }
            if (r1 == 0) goto L_0x0044
            r0.put(r2, r1)     // Catch:{ JSONException -> 0x0077 }
        L_0x0044:
            java.lang.String r1 = r5.cause     // Catch:{ JSONException -> 0x0077 }
            if (r1 == 0) goto L_0x004d
            java.lang.String r2 = "reason"
            r0.put(r2, r1)     // Catch:{ JSONException -> 0x0077 }
        L_0x004d:
            java.lang.String r1 = r5.stackTrace     // Catch:{ JSONException -> 0x0077 }
            if (r1 == 0) goto L_0x0056
            java.lang.String r2 = "callstack"
            r0.put(r2, r1)     // Catch:{ JSONException -> 0x0077 }
        L_0x0056:
            com.facebook.internal.instrument.InstrumentData$Type r1 = r5.type     // Catch:{ JSONException -> 0x0077 }
            if (r1 == 0) goto L_0x005f
            java.lang.String r2 = "type"
            r0.put(r2, r1)     // Catch:{ JSONException -> 0x0077 }
        L_0x005f:
            r3 = r0
            goto L_0x0077
        L_0x0061:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            org.json.JSONArray r1 = r5.featureNames     // Catch:{ JSONException -> 0x0077 }
            if (r1 == 0) goto L_0x006f
            java.lang.String r4 = "feature_names"
            r0.put(r4, r1)     // Catch:{ JSONException -> 0x0077 }
        L_0x006f:
            java.lang.Long r1 = r5.timestamp     // Catch:{ JSONException -> 0x0077 }
            if (r1 == 0) goto L_0x005f
            r0.put(r2, r1)     // Catch:{ JSONException -> 0x0077 }
            goto L_0x005f
        L_0x0077:
            if (r3 != 0) goto L_0x0088
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "JSONObject().toString()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            return r0
        L_0x0088:
            java.lang.String r0 = r3.toString()
            java.lang.String r1 = "params.toString()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.instrument.InstrumentData.toString():java.lang.String");
    }

    public InstrumentData(Throwable th, Type type2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this.type = type2;
        this.appVersion = Utility.getAppVersion();
        this.cause = InstrumentUtility.getCause(th);
        this.stackTrace = InstrumentUtility.getStackTrace(th);
        this.timestamp = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(type2.getLogPrefix());
        stringBuffer.append(String.valueOf(this.timestamp));
        stringBuffer.append(".json");
        String stringBuffer2 = stringBuffer.toString();
        C8255OooO0o0.OooOO0o(stringBuffer2, "StringBuffer().append(t.…ppend(\".json\").toString()");
        this.filename = stringBuffer2;
    }

    public InstrumentData(String str, String str2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this.type = Type.AnrReport;
        this.appVersion = Utility.getAppVersion();
        this.cause = str;
        this.stackTrace = str2;
        this.timestamp = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        StringBuffer stringBuffer = new StringBuffer(InstrumentUtility.ANR_REPORT_PREFIX);
        stringBuffer.append(String.valueOf(this.timestamp));
        stringBuffer.append(".json");
        String stringBuffer2 = stringBuffer.toString();
        C8255OooO0o0.OooOO0o(stringBuffer2, "StringBuffer()\n         …)\n            .toString()");
        this.filename = stringBuffer2;
    }

    public InstrumentData(File file, C8263OyIbF7L6XB oyIbF7L6XB) {
        String name = file.getName();
        C8255OooO0o0.OooOO0o(name, "file.name");
        this.filename = name;
        this.type = Companion.access$getType(Companion, name);
        JSONObject readFile = InstrumentUtility.readFile(this.filename, true);
        if (readFile != null) {
            this.timestamp = Long.valueOf(readFile.optLong("timestamp", 0));
            this.appVersion = readFile.optString(PARAM_APP_VERSION, (String) null);
            this.cause = readFile.optString("reason", (String) null);
            this.stackTrace = readFile.optString(PARAM_CALLSTACK, (String) null);
            this.featureNames = readFile.optJSONArray(PARAM_FEATURE_NAMES);
        }
    }
}
