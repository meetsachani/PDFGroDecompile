package com.google.firebase.crashlytics.internal.send;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId;
import com.google.firebase.crashlytics.internal.common.OnDemandCounter;
import com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform;
import com.google.firebase.crashlytics.internal.settings.SettingsProvider;
import oOOO0O0O.o0OOOo.C4048cWbN6pumKk;
import oOOO0O0O.o0OOOo.C4049eyd3OXAZgV;
import oOOO0O0O.o0OOOoO0.C4091HISPj7KHQ7;
import oOOO0O0O.o0OOOoOo.C4101OooOOo0;
import oOOO0O0O.o0OOOoOo.OooOo00;
import oOOO0O0O.o0OOoOo.C4430OooOo0;

public class DataTransportCrashlyticsReportSender {
    private static final String CRASHLYTICS_API_KEY = mergeStrings("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");
    private static final String CRASHLYTICS_ENDPOINT = mergeStrings("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");
    private static final String CRASHLYTICS_TRANSPORT_NAME = "FIREBASE_CRASHLYTICS_REPORT";
    private static final C4048cWbN6pumKk DEFAULT_TRANSFORM = new C4430OooOo0(13);
    private static final CrashlyticsReportJsonTransform TRANSFORM = new CrashlyticsReportJsonTransform();
    private final ReportQueue reportQueue;
    private final C4048cWbN6pumKk transportTransform;

    public DataTransportCrashlyticsReportSender(ReportQueue reportQueue2, C4048cWbN6pumKk cwbn6pumkk) {
        this.reportQueue = reportQueue2;
        this.transportTransform = cwbn6pumkk;
    }

    public static DataTransportCrashlyticsReportSender create(Context context, SettingsProvider settingsProvider, OnDemandCounter onDemandCounter) {
        OooOo00.eyd3OXAZgV(context);
        C4101OooOOo0 DxDJysLV5r = OooOo00.HISPj7KHQ7().DxDJysLV5r(new C4091HISPj7KHQ7(CRASHLYTICS_ENDPOINT, CRASHLYTICS_API_KEY));
        C4049eyd3OXAZgV eyd3oxazgv = new C4049eyd3OXAZgV("json");
        C4048cWbN6pumKk cwbn6pumkk = DEFAULT_TRANSFORM;
        return new DataTransportCrashlyticsReportSender(new ReportQueue(DxDJysLV5r.HISPj7KHQ7(CRASHLYTICS_TRANSPORT_NAME, eyd3oxazgv, cwbn6pumkk), settingsProvider.getSettingsSync(), onDemandCounter), cwbn6pumkk);
    }

    private static String mergeStrings(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }

    @NonNull
    public Task<CrashlyticsReportWithSessionId> enqueueReport(@NonNull CrashlyticsReportWithSessionId crashlyticsReportWithSessionId, boolean z) {
        return this.reportQueue.enqueueReport(crashlyticsReportWithSessionId, z).getTask();
    }
}
