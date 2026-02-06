package com.facebook.internal.instrument.anrreport;

import com.facebook.FacebookSdk;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.InstrumentData;
import com.facebook.internal.instrument.InstrumentUtility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6937OooO0Oo;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0OO000o.HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oO0.C8186OooOo0;
import oOOO0O0O.oO0oO0.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;

public final class ANRHandler {
    @NotNull
    public static final ANRHandler INSTANCE = new Object();
    private static final int MAX_ANR_REPORT_NUM = 5;
    @NotNull
    private static final AtomicBoolean enabled = new AtomicBoolean(false);

    public static final synchronized void enable() {
        synchronized (ANRHandler.class) {
            if (!CrashShieldHandler.isObjectCrashing(ANRHandler.class)) {
                try {
                    if (!enabled.getAndSet(true)) {
                        if (FacebookSdk.getAutoLogAppEventsEnabled()) {
                            sendANRReports();
                        }
                        ANRDetector.start();
                    }
                } catch (Throwable th) {
                    CrashShieldHandler.handleThrowable(th, ANRHandler.class);
                }
            }
        }
    }

    public static final void sendANRReports() {
        Class<ANRHandler> cls = ANRHandler.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                if (!Utility.isDataProcessingRestricted()) {
                    File[] listAnrReportFiles = InstrumentUtility.listAnrReportFiles();
                    ArrayList arrayList = new ArrayList(listAnrReportFiles.length);
                    for (File load : listAnrReportFiles) {
                        arrayList.add(InstrumentData.Builder.load(load));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object next : arrayList) {
                        if (((InstrumentData) next).isValid()) {
                            arrayList2.add(next);
                        }
                    }
                    List o0000o0o = OooOO0.o0000o0o(arrayList2, new C6937OooO0Oo(18));
                    JSONArray jSONArray = new JSONArray();
                    Iterator it2 = C6676OooO0o.o0000oo(0, Math.min(o0000o0o.size(), 5)).iterator();
                    while (it2.hasNext()) {
                        jSONArray.put(o0000o0o.get(((C8186OooOo0) it2).HISPj7KHQ7()));
                    }
                    InstrumentUtility.sendReports("anr_reports", jSONArray, new HISPj7KHQ7(o0000o0o, 0));
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }
}
