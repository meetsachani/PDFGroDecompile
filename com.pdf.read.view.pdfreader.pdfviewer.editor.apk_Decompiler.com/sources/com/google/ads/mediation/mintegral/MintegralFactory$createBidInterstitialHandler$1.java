package com.google.ads.mediation.mintegral;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.d9;
import com.mbridge.msdk.newinterstitial.out.MBBidNewInterstitialHandler;
import com.mbridge.msdk.newinterstitial.out.NewInterstitialWithCodeListener;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONObject;

public final class MintegralFactory$createBidInterstitialHandler$1 implements MintegralBidNewInterstitialAdWrapper {
    private MBBidNewInterstitialHandler instance;

    public void createAd(Context context, String str, String str2) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, d9.j);
        C8255OooO0o0.OooOOO0(str2, "adUnitId");
        this.instance = new MBBidNewInterstitialHandler(context, str, str2);
    }

    public void loadFromBid(String str) {
        C8255OooO0o0.OooOOO0(str, "bidToken");
        MBBidNewInterstitialHandler mBBidNewInterstitialHandler = this.instance;
        if (mBBidNewInterstitialHandler != null) {
            mBBidNewInterstitialHandler.loadFromBid(str);
        }
    }

    public void playVideoMute(int i) {
        MBBidNewInterstitialHandler mBBidNewInterstitialHandler = this.instance;
        if (mBBidNewInterstitialHandler != null) {
            mBBidNewInterstitialHandler.playVideoMute(i);
        }
    }

    public void setExtraInfo(JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "jsonObject");
        MBBidNewInterstitialHandler mBBidNewInterstitialHandler = this.instance;
        if (mBBidNewInterstitialHandler != null) {
            mBBidNewInterstitialHandler.setExtraInfo(jSONObject);
        }
    }

    public void setInterstitialVideoListener(NewInterstitialWithCodeListener newInterstitialWithCodeListener) {
        C8255OooO0o0.OooOOO0(newInterstitialWithCodeListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        MBBidNewInterstitialHandler mBBidNewInterstitialHandler = this.instance;
        if (mBBidNewInterstitialHandler != null) {
            mBBidNewInterstitialHandler.setInterstitialVideoListener(newInterstitialWithCodeListener);
        }
    }

    public void showFromBid() {
        MBBidNewInterstitialHandler mBBidNewInterstitialHandler = this.instance;
        if (mBBidNewInterstitialHandler != null) {
            mBBidNewInterstitialHandler.showFromBid();
        }
    }
}
