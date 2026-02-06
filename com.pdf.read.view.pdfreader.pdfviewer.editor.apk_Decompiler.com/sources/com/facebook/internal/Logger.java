package com.facebook.internal;

import android.util.Log;
import com.artifex.mupdf.fitz.Document;
import com.facebook.FacebookSdk;
import com.facebook.LoggingBehavior;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;

public final class Logger {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String LOG_TAG_BASE = "FacebookSDK.";
    /* access modifiers changed from: private */
    @NotNull
    public static final HashMap<String, String> stringsToReplace = new HashMap<>();
    @NotNull
    private final LoggingBehavior behavior;
    @NotNull
    private StringBuilder contents;
    private int priority = 3;
    @NotNull
    private final String tag;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public final synchronized String HISPj7KHQ7(String str) {
            for (Map.Entry entry : Logger.stringsToReplace.entrySet()) {
                str = C8337OooOOo0.o00oO0o(str, (String) entry.getKey(), (String) entry.getValue(), false);
            }
            return str;
        }

        public final void log(@NotNull LoggingBehavior loggingBehavior, @NotNull String str, @NotNull String str2) {
            C8255OooO0o0.OooOOO0(loggingBehavior, "behavior");
            C8255OooO0o0.OooOOO0(str, "tag");
            C8255OooO0o0.OooOOO0(str2, "string");
            log(loggingBehavior, 3, str, str2);
        }

        public final synchronized void registerAccessToken(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, SDKConstants.PARAM_ACCESS_TOKEN);
            if (!FacebookSdk.isLoggingBehaviorEnabled(LoggingBehavior.INCLUDE_ACCESS_TOKENS)) {
                registerStringToReplace(str, "ACCESS_TOKEN_REMOVED");
            }
        }

        public final synchronized void registerStringToReplace(@NotNull String str, @NotNull String str2) {
            C8255OooO0o0.OooOOO0(str, "original");
            C8255OooO0o0.OooOOO0(str2, "replace");
            Logger.stringsToReplace.put(str, str2);
        }

        public final void log(@NotNull LoggingBehavior loggingBehavior, @NotNull String str, @NotNull String str2, @NotNull Object... objArr) {
            C8255OooO0o0.OooOOO0(loggingBehavior, "behavior");
            C8255OooO0o0.OooOOO0(str, "tag");
            C8255OooO0o0.OooOOO0(str2, Document.META_FORMAT);
            C8255OooO0o0.OooOOO0(objArr, "args");
            if (FacebookSdk.isLoggingBehaviorEnabled(loggingBehavior)) {
                Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
                log(loggingBehavior, 3, str, String.format(str2, Arrays.copyOf(copyOf, copyOf.length)));
            }
        }

        public final void log(@NotNull LoggingBehavior loggingBehavior, int i, @NotNull String str, @NotNull String str2, @NotNull Object... objArr) {
            C8255OooO0o0.OooOOO0(loggingBehavior, "behavior");
            C8255OooO0o0.OooOOO0(str, "tag");
            C8255OooO0o0.OooOOO0(str2, Document.META_FORMAT);
            C8255OooO0o0.OooOOO0(objArr, "args");
            if (FacebookSdk.isLoggingBehaviorEnabled(loggingBehavior)) {
                Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
                log(loggingBehavior, i, str, String.format(str2, Arrays.copyOf(copyOf, copyOf.length)));
            }
        }

        public final void log(@NotNull LoggingBehavior loggingBehavior, int i, @NotNull String str, @NotNull String str2) {
            C8255OooO0o0.OooOOO0(loggingBehavior, "behavior");
            C8255OooO0o0.OooOOO0(str, "tag");
            C8255OooO0o0.OooOOO0(str2, "string");
            if (FacebookSdk.isLoggingBehaviorEnabled(loggingBehavior)) {
                String HISPj7KHQ7 = HISPj7KHQ7(str2);
                if (!C8337OooOOo0.o0ooOOo(str, Logger.LOG_TAG_BASE, false)) {
                    str = Logger.LOG_TAG_BASE.concat(str);
                }
                Log.println(i, str, HISPj7KHQ7);
                if (loggingBehavior == LoggingBehavior.DEVELOPER_ERRORS) {
                    new Exception().printStackTrace();
                }
            }
        }
    }

    public Logger(@NotNull LoggingBehavior loggingBehavior, @NotNull String str) {
        C8255OooO0o0.OooOOO0(loggingBehavior, "behavior");
        C8255OooO0o0.OooOOO0(str, "tag");
        this.behavior = loggingBehavior;
        this.tag = LOG_TAG_BASE + Validate.notNullOrEmpty(str, "tag");
        this.contents = new StringBuilder();
    }

    public static final void log(@NotNull LoggingBehavior loggingBehavior, int i, @NotNull String str, @NotNull String str2) {
        Companion.log(loggingBehavior, i, str, str2);
    }

    public static final synchronized void registerAccessToken(@NotNull String str) {
        synchronized (Logger.class) {
            Companion.registerAccessToken(str);
        }
    }

    public static final synchronized void registerStringToReplace(@NotNull String str, @NotNull String str2) {
        synchronized (Logger.class) {
            Companion.registerStringToReplace(str, str2);
        }
    }

    public final void append(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "string");
        if (FacebookSdk.isLoggingBehaviorEnabled(this.behavior)) {
            this.contents.append(str);
        }
    }

    public final void appendKeyValue(@NotNull String str, @NotNull Object obj) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(obj, "value");
        append("  %s:\t%s\n", str, obj);
    }

    @NotNull
    public final String getContents() {
        Companion companion = Companion;
        String sb = this.contents.toString();
        C8255OooO0o0.OooOO0o(sb, "contents.toString()");
        return companion.HISPj7KHQ7(sb);
    }

    public final int getPriority() {
        return this.priority;
    }

    public final void logString(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "string");
        Companion.log(this.behavior, this.priority, this.tag, str);
    }

    public final void setPriority(int i) {
        Validate.oneOf(Integer.valueOf(i), "value", 7, 3, 6, 4, 2, 5);
        setPriority(i);
    }

    public static final void log(@NotNull LoggingBehavior loggingBehavior, int i, @NotNull String str, @NotNull String str2, @NotNull Object... objArr) {
        Companion.log(loggingBehavior, i, str, str2, objArr);
    }

    public static final void log(@NotNull LoggingBehavior loggingBehavior, @NotNull String str, @NotNull String str2) {
        Companion.log(loggingBehavior, str, str2);
    }

    public final void append(@NotNull String str, @NotNull Object... objArr) {
        C8255OooO0o0.OooOOO0(str, Document.META_FORMAT);
        C8255OooO0o0.OooOOO0(objArr, "args");
        if (FacebookSdk.isLoggingBehaviorEnabled(this.behavior)) {
            StringBuilder sb = this.contents;
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            sb.append(String.format(str, Arrays.copyOf(copyOf, copyOf.length)));
        }
    }

    public static final void log(@NotNull LoggingBehavior loggingBehavior, @NotNull String str, @NotNull String str2, @NotNull Object... objArr) {
        Companion.log(loggingBehavior, str, str2, objArr);
    }

    public final void append(@NotNull StringBuilder sb) {
        C8255OooO0o0.OooOOO0(sb, "stringBuilder");
        if (FacebookSdk.isLoggingBehaviorEnabled(this.behavior)) {
            this.contents.append(sb);
        }
    }

    public final void log() {
        String sb = this.contents.toString();
        C8255OooO0o0.OooOO0o(sb, "contents.toString()");
        logString(sb);
        this.contents = new StringBuilder();
    }
}
