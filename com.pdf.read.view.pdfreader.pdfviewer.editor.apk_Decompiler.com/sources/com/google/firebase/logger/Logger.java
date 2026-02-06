package com.google.firebase.logger;

import android.util.Log;
import com.artifex.mupdf.fitz.Document;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class Logger {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final ConcurrentHashMap<String, Logger> loggers = new ConcurrentHashMap<>();
    private boolean enabled;
    @NotNull
    private Level minLevel;
    @NotNull
    private final String tag;

    public static final class AndroidLogger extends Logger {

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
                    com.google.firebase.logger.Logger$Level[] r0 = com.google.firebase.logger.Logger.Level.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.google.firebase.logger.Logger$Level r1 = com.google.firebase.logger.Logger.Level.VERBOSE     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.google.firebase.logger.Logger$Level r1 = com.google.firebase.logger.Logger.Level.DEBUG     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    com.google.firebase.logger.Logger$Level r1 = com.google.firebase.logger.Logger.Level.INFO     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    com.google.firebase.logger.Logger$Level r1 = com.google.firebase.logger.Logger.Level.WARN     // Catch:{ NoSuchFieldError -> 0x002b }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                    r2 = 4
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
                L_0x002b:
                    com.google.firebase.logger.Logger$Level r1 = com.google.firebase.logger.Logger.Level.ERROR     // Catch:{ NoSuchFieldError -> 0x0034 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                    r2 = 5
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
                L_0x0034:
                    $EnumSwitchMapping$0 = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.logger.Logger.AndroidLogger.WhenMappings.<clinit>():void");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public AndroidLogger(@NotNull String str, boolean z, @NotNull Level level) {
            super(str, z, level, (C8263OyIbF7L6XB) null);
            C8255OooO0o0.OooOOO0(str, "tag");
            C8255OooO0o0.OooOOO0(level, "minLevel");
        }

        public int log(@NotNull Level level, @NotNull String str, @NotNull Object[] objArr, @Nullable Throwable th) {
            C8255OooO0o0.OooOOO0(level, "level");
            C8255OooO0o0.OooOOO0(str, Document.META_FORMAT);
            C8255OooO0o0.OooOOO0(objArr, "args");
            if (objArr.length != 0) {
                Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
                str = String.format(str, Arrays.copyOf(copyOf, copyOf.length));
            }
            int i = WhenMappings.$EnumSwitchMapping$0[level.ordinal()];
            if (i == 1) {
                String tag = getTag();
                return th != null ? Log.v(tag, str, th) : Log.v(tag, str);
            } else if (i == 2) {
                String tag2 = getTag();
                return th != null ? Log.d(tag2, str, th) : Log.d(tag2, str);
            } else if (i == 3) {
                String tag3 = getTag();
                return th != null ? Log.i(tag3, str, th) : Log.i(tag3, str);
            } else if (i == 4) {
                String tag4 = getTag();
                return th != null ? Log.w(tag4, str, th) : Log.w(tag4, str);
            } else if (i == 5) {
                String tag5 = getTag();
                return th != null ? Log.e(tag5, str, th) : Log.e(tag5, str);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ Logger getLogger$default(Companion companion, String str, boolean z, Level level, int i, Object obj) {
            if ((i & 2) != 0) {
                z = true;
            }
            if ((i & 4) != 0) {
                level = Level.INFO;
            }
            return companion.getLogger(str, z, level);
        }

        public static /* synthetic */ FakeLogger setupFakeLogger$default(Companion companion, String str, boolean z, Level level, int i, Object obj) {
            if ((i & 2) != 0) {
                z = true;
            }
            if ((i & 4) != 0) {
                level = Level.DEBUG;
            }
            return companion.setupFakeLogger(str, z, level);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0014, code lost:
            r1 = new com.google.firebase.logger.Logger.AndroidLogger(r3, r4, r5);
         */
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.google.firebase.logger.Logger getLogger(@org.jetbrains.annotations.NotNull java.lang.String r3, boolean r4, @org.jetbrains.annotations.NotNull com.google.firebase.logger.Logger.Level r5) {
            /*
                r2 = this;
                java.lang.String r0 = "tag"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
                java.lang.String r0 = "minLevel"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
                java.util.concurrent.ConcurrentHashMap r0 = com.google.firebase.logger.Logger.loggers
                java.lang.Object r1 = r0.get(r3)
                if (r1 != 0) goto L_0x0021
                com.google.firebase.logger.Logger$AndroidLogger r1 = new com.google.firebase.logger.Logger$AndroidLogger
                r1.<init>(r3, r4, r5)
                java.lang.Object r3 = r0.putIfAbsent(r3, r1)
                if (r3 != 0) goto L_0x0020
                goto L_0x0021
            L_0x0020:
                r1 = r3
            L_0x0021:
                com.google.firebase.logger.Logger r1 = (com.google.firebase.logger.Logger) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.logger.Logger.Companion.getLogger(java.lang.String, boolean, com.google.firebase.logger.Logger$Level):com.google.firebase.logger.Logger");
        }

        @NotNull
        public final FakeLogger setupFakeLogger(@NotNull String str, boolean z, @NotNull Level level) {
            C8255OooO0o0.OooOOO0(str, "tag");
            C8255OooO0o0.OooOOO0(level, "minLevel");
            FakeLogger fakeLogger = new FakeLogger(str, z, level);
            Logger.loggers.put(str, fakeLogger);
            return fakeLogger;
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public static final class FakeLogger extends Logger {
        @NotNull
        private final List<String> record = new ArrayList();

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public FakeLogger(@NotNull String str, boolean z, @NotNull Level level) {
            super(str, z, level, (C8263OyIbF7L6XB) null);
            C8255OooO0o0.OooOOO0(str, "tag");
            C8255OooO0o0.OooOOO0(level, "minLevel");
        }

        private final String toLogMessage(Level level, String str, Object[] objArr, Throwable th) {
            if (objArr.length != 0) {
                Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
                str = String.format(str, Arrays.copyOf(copyOf, copyOf.length));
            }
            if (th != null) {
                String str2 = level + ' ' + str + ' ' + Log.getStackTraceString(th);
                if (str2 != null) {
                    return str2;
                }
            }
            return level + ' ' + str;
        }

        public final void clearLogMessages() {
            this.record.clear();
        }

        public final boolean hasLogMessage(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "message");
            Iterable<String> iterable = this.record;
            if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                return false;
            }
            for (String o0Oo0oo : iterable) {
                if (OooOO0.o0Oo0oo(o0Oo0oo, str, false)) {
                    return true;
                }
            }
            return false;
        }

        public final boolean hasLogMessageThat(@NotNull Function1<? super String, Boolean> function1) {
            C8255OooO0o0.OooOOO0(function1, "predicate");
            Iterable<Object> iterable = this.record;
            if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                return false;
            }
            for (Object invoke : iterable) {
                if (function1.invoke(invoke).booleanValue()) {
                    return true;
                }
            }
            return false;
        }

        public int log(@NotNull Level level, @NotNull String str, @NotNull Object[] objArr, @Nullable Throwable th) {
            C8255OooO0o0.OooOOO0(level, "level");
            C8255OooO0o0.OooOOO0(str, Document.META_FORMAT);
            C8255OooO0o0.OooOOO0(objArr, "args");
            String logMessage = toLogMessage(level, str, objArr, th);
            System.out.println(C0810OooO0o.OooO0o("Log: ", logMessage));
            this.record.add(logMessage);
            return logMessage.length();
        }
    }

    public enum Level {
        VERBOSE(2),
        DEBUG(3),
        INFO(4),
        WARN(5),
        ERROR(6);
        
        private final int priority;

        private Level(int i) {
            this.priority = i;
        }

        public final int getPriority$com_google_firebase_firebase_common() {
            return this.priority;
        }
    }

    public /* synthetic */ Logger(String str, boolean z, Level level, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, z, level);
    }

    public static /* synthetic */ int debug$default(Logger logger, String str, Object[] objArr, Throwable th, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                th = null;
            }
            return logger.debug(str, objArr, th);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: debug");
    }

    public static /* synthetic */ int error$default(Logger logger, String str, Object[] objArr, Throwable th, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                th = null;
            }
            return logger.error(str, objArr, th);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: error");
    }

    @NotNull
    public static final Logger getLogger(@NotNull String str, boolean z, @NotNull Level level) {
        return Companion.getLogger(str, z, level);
    }

    public static /* synthetic */ int info$default(Logger logger, String str, Object[] objArr, Throwable th, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                th = null;
            }
            return logger.info(str, objArr, th);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: info");
    }

    private final int logIfAble(Level level, String str, Object[] objArr, Throwable th) {
        if (!this.enabled || (this.minLevel.getPriority$com_google_firebase_firebase_common() > level.getPriority$com_google_firebase_firebase_common() && !Log.isLoggable(this.tag, level.getPriority$com_google_firebase_firebase_common()))) {
            return 0;
        }
        return log(level, str, objArr, th);
    }

    public static /* synthetic */ int logIfAble$default(Logger logger, Level level, String str, Object[] objArr, Throwable th, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                objArr = new Object[0];
            }
            return logger.logIfAble(level, str, objArr, th);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logIfAble");
    }

    @NotNull
    public static final FakeLogger setupFakeLogger(@NotNull String str, boolean z, @NotNull Level level) {
        return Companion.setupFakeLogger(str, z, level);
    }

    public static /* synthetic */ int verbose$default(Logger logger, String str, Object[] objArr, Throwable th, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                th = null;
            }
            return logger.verbose(str, objArr, th);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: verbose");
    }

    public static /* synthetic */ int warn$default(Logger logger, String str, Object[] objArr, Throwable th, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                th = null;
            }
            return logger.warn(str, objArr, th);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: warn");
    }

    public final int debug(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "msg");
        return debug$default(this, str, (Throwable) null, 2, (Object) null);
    }

    public final int error(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "msg");
        return error$default(this, str, (Throwable) null, 2, (Object) null);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final Level getMinLevel() {
        return this.minLevel;
    }

    @NotNull
    public final String getTag() {
        return this.tag;
    }

    public final int info(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "msg");
        return info$default(this, str, (Throwable) null, 2, (Object) null);
    }

    public abstract int log(@NotNull Level level, @NotNull String str, @NotNull Object[] objArr, @Nullable Throwable th);

    public final void setEnabled(boolean z) {
        this.enabled = z;
    }

    public final void setMinLevel(@NotNull Level level) {
        C8255OooO0o0.OooOOO0(level, "<set-?>");
        this.minLevel = level;
    }

    public final int verbose(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "msg");
        return verbose$default(this, str, (Throwable) null, 2, (Object) null);
    }

    public final int warn(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "msg");
        return warn$default(this, str, (Throwable) null, 2, (Object) null);
    }

    private Logger(String str, boolean z, Level level) {
        this.tag = str;
        this.enabled = z;
        this.minLevel = level;
    }

    public static /* synthetic */ int debug$default(Logger logger, String str, Throwable th, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                th = null;
            }
            return logger.debug(str, th);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: debug");
    }

    public static /* synthetic */ int error$default(Logger logger, String str, Throwable th, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                th = null;
            }
            return logger.error(str, th);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: error");
    }

    public static /* synthetic */ int info$default(Logger logger, String str, Throwable th, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                th = null;
            }
            return logger.info(str, th);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: info");
    }

    public static /* synthetic */ int verbose$default(Logger logger, String str, Throwable th, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                th = null;
            }
            return logger.verbose(str, th);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: verbose");
    }

    public static /* synthetic */ int warn$default(Logger logger, String str, Throwable th, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                th = null;
            }
            return logger.warn(str, th);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: warn");
    }

    public final int debug(@NotNull String str, @NotNull Object... objArr) {
        C8255OooO0o0.OooOOO0(str, Document.META_FORMAT);
        C8255OooO0o0.OooOOO0(objArr, "args");
        return debug$default(this, str, objArr, (Throwable) null, 4, (Object) null);
    }

    public final int error(@NotNull String str, @NotNull Object... objArr) {
        C8255OooO0o0.OooOOO0(str, Document.META_FORMAT);
        C8255OooO0o0.OooOOO0(objArr, "args");
        return error$default(this, str, objArr, (Throwable) null, 4, (Object) null);
    }

    public final int info(@NotNull String str, @NotNull Object... objArr) {
        C8255OooO0o0.OooOOO0(str, Document.META_FORMAT);
        C8255OooO0o0.OooOOO0(objArr, "args");
        return info$default(this, str, objArr, (Throwable) null, 4, (Object) null);
    }

    public final int verbose(@NotNull String str, @NotNull Object... objArr) {
        C8255OooO0o0.OooOOO0(str, Document.META_FORMAT);
        C8255OooO0o0.OooOOO0(objArr, "args");
        return verbose$default(this, str, objArr, (Throwable) null, 4, (Object) null);
    }

    public final int warn(@NotNull String str, @NotNull Object... objArr) {
        C8255OooO0o0.OooOOO0(str, Document.META_FORMAT);
        C8255OooO0o0.OooOOO0(objArr, "args");
        return warn$default(this, str, objArr, (Throwable) null, 4, (Object) null);
    }

    public final int debug(@NotNull String str, @NotNull Object[] objArr, @Nullable Throwable th) {
        C8255OooO0o0.OooOOO0(str, Document.META_FORMAT);
        C8255OooO0o0.OooOOO0(objArr, "args");
        return logIfAble(Level.DEBUG, str, objArr, th);
    }

    public final int error(@NotNull String str, @NotNull Object[] objArr, @Nullable Throwable th) {
        C8255OooO0o0.OooOOO0(str, Document.META_FORMAT);
        C8255OooO0o0.OooOOO0(objArr, "args");
        return logIfAble(Level.ERROR, str, objArr, th);
    }

    public final int info(@NotNull String str, @NotNull Object[] objArr, @Nullable Throwable th) {
        C8255OooO0o0.OooOOO0(str, Document.META_FORMAT);
        C8255OooO0o0.OooOOO0(objArr, "args");
        return logIfAble(Level.INFO, str, objArr, th);
    }

    public final int verbose(@NotNull String str, @NotNull Object[] objArr, @Nullable Throwable th) {
        C8255OooO0o0.OooOOO0(str, Document.META_FORMAT);
        C8255OooO0o0.OooOOO0(objArr, "args");
        return logIfAble(Level.VERBOSE, str, objArr, th);
    }

    public final int warn(@NotNull String str, @NotNull Object[] objArr, @Nullable Throwable th) {
        C8255OooO0o0.OooOOO0(str, Document.META_FORMAT);
        C8255OooO0o0.OooOOO0(objArr, "args");
        return logIfAble(Level.WARN, str, objArr, th);
    }

    public final int debug(@NotNull String str, @Nullable Throwable th) {
        C8255OooO0o0.OooOOO0(str, "msg");
        return logIfAble$default(this, Level.DEBUG, str, (Object[]) null, th, 4, (Object) null);
    }

    public final int error(@NotNull String str, @Nullable Throwable th) {
        C8255OooO0o0.OooOOO0(str, "msg");
        return logIfAble$default(this, Level.ERROR, str, (Object[]) null, th, 4, (Object) null);
    }

    public final int info(@NotNull String str, @Nullable Throwable th) {
        C8255OooO0o0.OooOOO0(str, "msg");
        return logIfAble$default(this, Level.INFO, str, (Object[]) null, th, 4, (Object) null);
    }

    public final int verbose(@NotNull String str, @Nullable Throwable th) {
        C8255OooO0o0.OooOOO0(str, "msg");
        return logIfAble$default(this, Level.VERBOSE, str, (Object[]) null, th, 4, (Object) null);
    }

    public final int warn(@NotNull String str, @Nullable Throwable th) {
        C8255OooO0o0.OooOOO0(str, "msg");
        return logIfAble$default(this, Level.WARN, str, (Object[]) null, th, 4, (Object) null);
    }
}
