package com.facebook.internal.instrument.errorreport;

import com.facebook.FacebookSdk;
import com.facebook.eyd3OXAZgV;
import com.facebook.internal.SJowARcXwM;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.InstrumentUtility;
import java.io.File;
import java.util.ArrayList;
import oOOO0O0O.o0oOo0o0.C4839R7N8DF4OVS;
import oOOO0O0O.oO0oO0.OooOOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

public final class ErrorReportHandler {
    @NotNull
    public static final ErrorReportHandler INSTANCE = new Object();
    private static final int MAX_ERROR_REPORT_NUM = 1000;

    public static final void enable() {
        if (FacebookSdk.getAutoLogAppEventsEnabled()) {
            sendErrorReports();
        }
    }

    @NotNull
    public static final File[] listErrorReportFiles() {
        File instrumentReportDir = InstrumentUtility.getInstrumentReportDir();
        if (instrumentReportDir == null) {
            return new File[0];
        }
        File[] listFiles = instrumentReportDir.listFiles(new SJowARcXwM(8));
        C8255OooO0o0.OooOO0o(listFiles, "reportDir.listFiles { di…OR_REPORT_PREFIX)))\n    }");
        return listFiles;
    }

    public static final void save(@Nullable String str) {
        try {
            new ErrorReportData(str).save();
        } catch (Exception unused) {
        }
    }

    public static final void sendErrorReports() {
        if (!Utility.isDataProcessingRestricted()) {
            File[] listErrorReportFiles = listErrorReportFiles();
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (File errorReportData : listErrorReportFiles) {
                ErrorReportData errorReportData2 = new ErrorReportData(errorReportData);
                if (errorReportData2.isValid()) {
                    arrayList.add(errorReportData2);
                }
            }
            OooOOOO.o0ooOoO(arrayList, new C4839R7N8DF4OVS(12));
            JSONArray jSONArray = new JSONArray();
            while (i < arrayList.size() && i < 1000) {
                jSONArray.put(arrayList.get(i));
                i++;
            }
            InstrumentUtility.sendReports("error_reports", jSONArray, new eyd3OXAZgV(arrayList, 5));
        }
    }
}
