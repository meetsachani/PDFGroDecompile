package com.facebook.internal.instrument.crashreport;

import android.util.Log;
import com.facebook.FacebookSdk;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.ExceptionAnalyzer;
import com.facebook.internal.instrument.InstrumentData;
import com.facebook.internal.instrument.InstrumentUtility;
import java.io.File;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o0OO000o.HISPj7KHQ7;
import oOOO0O0O.o0oOo0o0.C4839R7N8DF4OVS;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOoO.C8304cWbN6pumKk;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

public final class CrashHandler implements Thread.UncaughtExceptionHandler {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private static final int MAX_CRASH_REPORT_NUM = 5;
    /* access modifiers changed from: private */
    public static final String TAG = CrashHandler.class.getCanonicalName();
    /* access modifiers changed from: private */
    @Nullable
    public static CrashHandler instance;
    @Nullable
    private final Thread.UncaughtExceptionHandler previousHandler;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public static void HISPj7KHQ7() {
            if (!Utility.isDataProcessingRestricted()) {
                File[] listExceptionReportFiles = InstrumentUtility.listExceptionReportFiles();
                ArrayList arrayList = new ArrayList(listExceptionReportFiles.length);
                for (File load : listExceptionReportFiles) {
                    arrayList.add(InstrumentData.Builder.load(load));
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (((InstrumentData) next).isValid()) {
                        arrayList2.add(next);
                    }
                }
                List o0000o0o = OooOO0.o0000o0o(arrayList2, new C4839R7N8DF4OVS(11));
                JSONArray jSONArray = new JSONArray();
                C8304cWbN6pumKk R7N8DF4OVS = C6676OooO0o.o0000oo(0, Math.min(o0000o0o.size(), 5)).iterator();
                while (R7N8DF4OVS.hasNext()) {
                    jSONArray.put(o0000o0o.get(R7N8DF4OVS.HISPj7KHQ7()));
                }
                InstrumentUtility.sendReports("crash_reports", jSONArray, new HISPj7KHQ7(o0000o0o, 1));
            }
        }

        public final synchronized void enable() {
            try {
                if (FacebookSdk.getAutoLogAppEventsEnabled()) {
                    HISPj7KHQ7();
                }
                if (CrashHandler.instance != null) {
                    Log.w(CrashHandler.TAG, "Already enabled!");
                    return;
                }
                CrashHandler.instance = new CrashHandler(Thread.getDefaultUncaughtExceptionHandler(), (C8263OyIbF7L6XB) null);
                Thread.setDefaultUncaughtExceptionHandler(CrashHandler.instance);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public CrashHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, C8263OyIbF7L6XB oyIbF7L6XB) {
        this.previousHandler = uncaughtExceptionHandler;
    }

    public static final synchronized void enable() {
        synchronized (CrashHandler.class) {
            Companion.enable();
        }
    }

    public void uncaughtException(@NotNull Thread thread, @NotNull Throwable th) {
        C8255OooO0o0.OooOOO0(thread, "t");
        C8255OooO0o0.OooOOO0(th, "e");
        if (InstrumentUtility.isSDKRelatedException(th)) {
            ExceptionAnalyzer.execute(th);
            InstrumentData.Builder.build(th, InstrumentData.Type.CrashReport).save();
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.previousHandler;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
