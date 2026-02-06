package com.google.ads.mediation.vungle;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.MobileAds;
import com.vungle.ads.VungleError;
import com.vungle.ads.VungleWrapperFramework;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0OOOo0.C7850OoooOo0;
import oOOO0O0O.oO0OOOo0.C7857OooooOo;
import oOOO0O0O.oO0OOOo0.OooOOOO;

public class VungleInitializer implements OooOOOO {
    private static final VungleInitializer instance = new VungleInitializer();
    private final ArrayList<VungleInitializationListener> initListeners = new ArrayList<>();
    private final AtomicBoolean isInitializing = new AtomicBoolean(false);

    public interface VungleInitializationListener {
        void onInitializeError(AdError adError);

        void onInitializeSuccess();
    }

    private VungleInitializer() {
        C7850OoooOo0.setIntegrationName(VungleWrapperFramework.admob, "7.5.0.0".replace('.', '_'));
    }

    @NonNull
    public static VungleInitializer getInstance() {
        return instance;
    }

    public void initialize(@NonNull String str, @NonNull Context context, @NonNull VungleInitializationListener vungleInitializationListener) {
        if (VungleSdkWrapper.delegate.isInitialized()) {
            vungleInitializationListener.onInitializeSuccess();
        } else if (this.isInitializing.getAndSet(true)) {
            this.initListeners.add(vungleInitializationListener);
        } else {
            updateCoppaStatus(MobileAds.getRequestConfiguration().getTagForChildDirectedTreatment());
            VungleSdkWrapper.delegate.init(context, str, this);
            this.initListeners.add(vungleInitializationListener);
        }
    }

    public void onError(@NonNull VungleError vungleError) {
        AdError adError = VungleMediationAdapter.getAdError(vungleError);
        Iterator<VungleInitializationListener> it2 = this.initListeners.iterator();
        while (it2.hasNext()) {
            it2.next().onInitializeError(adError);
        }
        this.initListeners.clear();
        this.isInitializing.set(false);
    }

    public void onSuccess() {
        Iterator<VungleInitializationListener> it2 = this.initListeners.iterator();
        while (it2.hasNext()) {
            it2.next().onInitializeSuccess();
        }
        this.initListeners.clear();
        this.isInitializing.set(false);
    }

    public void updateCoppaStatus(int i) {
        if (i == 0) {
            C7857OooooOo.setCOPPAStatus(false);
        } else if (i == 1) {
            C7857OooooOo.setCOPPAStatus(true);
        }
    }
}
