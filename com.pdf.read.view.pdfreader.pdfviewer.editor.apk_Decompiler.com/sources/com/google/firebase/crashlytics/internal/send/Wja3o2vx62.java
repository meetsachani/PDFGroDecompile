package com.google.firebase.crashlytics.internal.send;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId;
import oOOO0O0O.o0OOOo.C4043OooO00o;

public final /* synthetic */ class Wja3o2vx62 implements C4043OooO00o {
    public final /* synthetic */ TaskCompletionSource o0000OO;
    public final /* synthetic */ ReportQueue o0000OO0;
    public final /* synthetic */ boolean o0000OOO;
    public final /* synthetic */ CrashlyticsReportWithSessionId o0000OOo;

    public /* synthetic */ Wja3o2vx62(ReportQueue reportQueue, TaskCompletionSource taskCompletionSource, boolean z, CrashlyticsReportWithSessionId crashlyticsReportWithSessionId) {
        this.o0000OO0 = reportQueue;
        this.o0000OO = taskCompletionSource;
        this.o0000OOO = z;
        this.o0000OOo = crashlyticsReportWithSessionId;
    }

    public final void Wja3o2vx62(Exception exc) {
        this.o0000OO0.lambda$sendReport$1(this.o0000OO, this.o0000OOO, this.o0000OOo, exc);
    }
}
