package oOOO0O0O.o0oo0OOo;

import android.content.Context;
import com.inmobi.sdk.InMobiSdk;
import com.inmobi.sdk.SdkInitializationListener;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import oOOO0O0O.oO0OO00O.C7753OooO0oO;
import oOOO0O0O.oO0OOOo0.SJowARcXwM;

/* renamed from: oOOO0O0O.o0oo0OOo.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C6575HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ long o0000OO;
    public final /* synthetic */ int o0000OO0 = 0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ Object o0000OOo;
    public final /* synthetic */ Object o0000Oo0;

    public /* synthetic */ C6575HISPj7KHQ7(Context context, String str, SdkInitializationListener sdkInitializationListener, long j) {
        this.o0000OOo = context;
        this.o0000OOO = str;
        this.o0000Oo0 = sdkInitializationListener;
        this.o0000OO = j;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                long j = this.o0000OO;
                InMobiSdk.a((Context) this.o0000OOo, this.o0000OOO, (SdkInitializationListener) this.o0000Oo0, j);
                return;
            default:
                String str = this.o0000OOO;
                SJowARcXwM.m4425logMetric$lambda3((Sdk$SDKMetric.SDKMetricType) this.o0000OOo, this.o0000OO, (C7753OooO0oO) this.o0000Oo0, str);
                return;
        }
    }

    public /* synthetic */ C6575HISPj7KHQ7(Sdk$SDKMetric.SDKMetricType sDKMetricType, long j, C7753OooO0oO oooO0oO, String str) {
        this.o0000OOo = sDKMetricType;
        this.o0000OO = j;
        this.o0000Oo0 = oooO0oO;
        this.o0000OOO = str;
    }
}
