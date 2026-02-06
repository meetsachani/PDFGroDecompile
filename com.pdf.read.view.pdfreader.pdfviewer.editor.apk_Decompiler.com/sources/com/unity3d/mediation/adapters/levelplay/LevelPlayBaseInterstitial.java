package com.unity3d.mediation.adapters.levelplay;

import com.ironsource.a8;
import com.ironsource.mediationsdk.adunit.adapter.BaseInterstitial;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.unity3d.mediation.adapters.levelplay.LevelPlayBaseAdapter;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class LevelPlayBaseInterstitial<NetworkAdapter extends LevelPlayBaseAdapter> extends BaseInterstitial<NetworkAdapter> implements a8 {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LevelPlayBaseInterstitial(@NotNull NetworkSettings networkSettings) {
        super(networkSettings);
        C8255OooO0o0.OooOOO0(networkSettings, "networkSettings");
    }

    public void collectBiddingData(@Nullable AdData adData, @NotNull BiddingDataCallback biddingDataCallback) {
        C8255OooO0o0.OooOOO0(biddingDataCallback, "biddingDataCallback");
    }
}
