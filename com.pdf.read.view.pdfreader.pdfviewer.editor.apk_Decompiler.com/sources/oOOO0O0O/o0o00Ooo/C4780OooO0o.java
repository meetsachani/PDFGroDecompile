package oOOO0O0O.o0o00OOO;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.inappmessaging.internal.MetricsLoggerClient;
import com.google.firebase.inappmessaging.model.InAppMessage;

/* renamed from: oOOO0O0O.o0o00OOO.OooO0o  reason: case insensitive filesystem */
public final /* synthetic */ class C4780OooO0o implements OnSuccessListener {
    public final /* synthetic */ MetricsLoggerClient o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ InAppMessage o0000OOO;

    public /* synthetic */ C4780OooO0o(MetricsLoggerClient metricsLoggerClient, InAppMessage inAppMessage, int i) {
        this.o0000OO0 = i;
        this.o0000OO = metricsLoggerClient;
        this.o0000OOO = inAppMessage;
    }

    public final void onSuccess(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.lambda$logImpression$0(this.o0000OOO, (String) obj);
                return;
            default:
                this.o0000OO.lambda$logMessageClick$1(this.o0000OOO, (String) obj);
                return;
        }
    }
}
