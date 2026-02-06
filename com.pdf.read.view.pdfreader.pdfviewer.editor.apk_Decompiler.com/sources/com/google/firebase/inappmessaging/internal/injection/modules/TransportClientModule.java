package com.google.firebase.inappmessaging.internal.injection.modules;

import com.google.android.datatransport.Priority;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.inappmessaging.dagger.Module;
import com.google.firebase.inappmessaging.dagger.Provides;
import com.google.firebase.inappmessaging.internal.DeveloperListenerManager;
import com.google.firebase.inappmessaging.internal.MetricsLoggerClient;
import com.google.firebase.inappmessaging.internal.injection.scopes.FirebaseAppScope;
import com.google.firebase.inappmessaging.internal.time.Clock;
import com.google.firebase.installations.FirebaseInstallationsApi;
import java.util.concurrent.Executor;
import oOOO0O0O.o0OO00oo.C3962HISPj7KHQ7;
import oOOO0O0O.o0OOOo.C4042HISPj7KHQ7;
import oOOO0O0O.o0OOOo.C4044OyIbF7L6XB;
import oOOO0O0O.o0OOOo.C4046SJowARcXwM;
import oOOO0O0O.o0OOOo.C4047Wja3o2vx62;
import oOOO0O0O.o0OOOo.C4049eyd3OXAZgV;
import oOOO0O0O.o0OOOoOo.C4100OooOOo;
import oOOO0O0O.o0OOOoOo.C4101OooOOo0;
import oOOO0O0O.o0o000OO.C4762BsUTWEAMAI;
import oOOO0O0O.o0o00OOO.C4776OooO00o;

@Module
public class TransportClientModule {
    private static final String TRANSPORT_NAME = "FIREBASE_INAPPMESSAGING";

    /* access modifiers changed from: private */
    public static /* synthetic */ byte[] lambda$providesMetricsLoggerClient$0(byte[] bArr) {
        return bArr;
    }

    /* access modifiers changed from: private */
    public static void lambda$providesMetricsLoggerClient$1(C4046SJowARcXwM sJowARcXwM, byte[] bArr) {
        ((C4100OooOOo) sJowARcXwM).Wja3o2vx62(new C4042HISPj7KHQ7(bArr, Priority.DEFAULT, (C4047Wja3o2vx62) null), new C3962HISPj7KHQ7(4));
    }

    @Provides
    @FirebaseAppScope
    public static MetricsLoggerClient providesMetricsLoggerClient(FirebaseApp firebaseApp, C4044OyIbF7L6XB oyIbF7L6XB, AnalyticsConnector analyticsConnector, FirebaseInstallationsApi firebaseInstallationsApi, Clock clock, DeveloperListenerManager developerListenerManager, @Blocking Executor executor) {
        C4776OooO00o oooO00o = new C4776OooO00o(11);
        C4101OooOOo0 oooOOo0 = (C4101OooOOo0) oyIbF7L6XB;
        oooOOo0.getClass();
        return new MetricsLoggerClient(new C4762BsUTWEAMAI(oooOOo0.HISPj7KHQ7(TRANSPORT_NAME, new C4049eyd3OXAZgV("proto"), oooO00o), 8), analyticsConnector, firebaseApp, firebaseInstallationsApi, clock, developerListenerManager, executor);
    }
}
