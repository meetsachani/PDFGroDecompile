package com.google.firebase.inappmessaging.internal;

import android.app.Application;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.google.firebase.FirebaseApp;
import com.google.firebase.inappmessaging.internal.injection.scopes.FirebaseAppScope;
import com.google.firebase.inappmessaging.internal.time.Clock;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0OooooO.C5551Wja3o2vx62;
import oOOO0O0O.o0OooooO.C5552eyd3OXAZgV;
import oOOO0O0O.o0o00oOO.C5564OooO0O0;
import oOOO0O0O.o0o00oOO.C5565OooO0OO;
import oOOO0O0O.o0o00oOO.C5567OooO0o;
import oOOO0O0O.o0o00oOO.C5568OooO0o0;
import oOOO0O0O.o0o00oOO.C5571OyIbF7L6XB;
import oOOO0O0O.o0o00oOO.C5572R7N8DF4OVS;
import oOOO0O0O.o0o00oOO.C5573SJowARcXwM;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

@FirebaseAppScope
public class ApiClient {
    private static final String FETCHING_CAMPAIGN_MESSAGE = "Fetching campaigns from service.";
    private final Application application;
    private final Clock clock;
    private final FirebaseApp firebaseApp;
    private final C8196HISPj7KHQ7 grpcClient;
    private final ProviderInstaller providerInstaller;

    public ApiClient(C8196HISPj7KHQ7 hISPj7KHQ7, FirebaseApp firebaseApp2, Application application2, Clock clock2, ProviderInstaller providerInstaller2) {
        this.grpcClient = hISPj7KHQ7;
        this.firebaseApp = firebaseApp2;
        this.application = application2;
        this.clock = clock2;
        this.providerInstaller = providerInstaller2;
    }

    private C5571OyIbF7L6XB getClientAppInfo(InstallationIdResult installationIdResult) {
        C5573SJowARcXwM BsUTWEAMAI = C5571OyIbF7L6XB.BsUTWEAMAI();
        BsUTWEAMAI.eyd3OXAZgV(this.firebaseApp.getOptions().getApplicationId());
        BsUTWEAMAI.HISPj7KHQ7(installationIdResult.installationId());
        BsUTWEAMAI.Wja3o2vx62(installationIdResult.installationTokenResult().getToken());
        return (C5571OyIbF7L6XB) BsUTWEAMAI.build();
    }

    private C5552eyd3OXAZgV getClientSignals() {
        C5551Wja3o2vx62 R7N8DF4OVS = C5552eyd3OXAZgV.R7N8DF4OVS();
        R7N8DF4OVS.eyd3OXAZgV(String.valueOf(Build.VERSION.SDK_INT));
        R7N8DF4OVS.Wja3o2vx62(Locale.getDefault().toString());
        R7N8DF4OVS.DxDJysLV5r(TimeZone.getDefault().getID());
        String versionName = getVersionName();
        if (!TextUtils.isEmpty(versionName)) {
            R7N8DF4OVS.HISPj7KHQ7(versionName);
        }
        return (C5552eyd3OXAZgV) R7N8DF4OVS.build();
    }

    private String getVersionName() {
        try {
            return this.application.getPackageManager().getPackageInfo(this.application.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            Logging.loge("Error finding versionName : " + e.getMessage());
            return null;
        }
    }

    private C5567OooO0o withCacheExpirationSafeguards(C5567OooO0o oooO0o) {
        if (oooO0o.DxDJysLV5r() >= TimeUnit.MINUTES.toMillis(1) + this.clock.now()) {
            if (oooO0o.DxDJysLV5r() <= TimeUnit.DAYS.toMillis(3) + this.clock.now()) {
                return oooO0o;
            }
        }
        C5568OooO0o0 oooO0o0 = (C5568OooO0o0) oooO0o.toBuilder();
        oooO0o0.HISPj7KHQ7(TimeUnit.DAYS.toMillis(1) + this.clock.now());
        return (C5567OooO0o) oooO0o0.build();
    }

    public C5567OooO0o getFiams(InstallationIdResult installationIdResult, C5572R7N8DF4OVS r7n8df4ovs) {
        Logging.logi(FETCHING_CAMPAIGN_MESSAGE);
        this.providerInstaller.install();
        C5564OooO0O0 cWbN6pumKk = C5565OooO0OO.cWbN6pumKk();
        cWbN6pumKk.eyd3OXAZgV(this.firebaseApp.getOptions().getGcmSenderId());
        cWbN6pumKk.HISPj7KHQ7(r7n8df4ovs.eyd3OXAZgV());
        cWbN6pumKk.Wja3o2vx62(getClientSignals());
        cWbN6pumKk.DxDJysLV5r(getClientAppInfo(installationIdResult));
        return withCacheExpirationSafeguards(((GrpcClient) this.grpcClient.get()).fetchEligibleCampaigns((C5565OooO0OO) cWbN6pumKk.build()));
    }
}
