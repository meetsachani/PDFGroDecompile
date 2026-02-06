package com.google.ads.mediation.mintegral;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.d9;
import com.mbridge.msdk.newinterstitial.out.MBNewInterstitialHandler;
import com.mbridge.msdk.newinterstitial.out.NewInterstitialWithCodeListener;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class MintegralFactory$createInterstitialHandler$1 implements MintegralNewInterstitialAdWrapper {
    private MBNewInterstitialHandler instance;

    public void createAd(Context context, String str, String str2) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, d9.j);
        C8255OooO0o0.OooOOO0(str2, "adUnitId");
        this.instance = new MBNewInterstitialHandler(context, str, str2);
    }

    public void load() {
        MBNewInterstitialHandler mBNewInterstitialHandler = this.instance;
        if (mBNewInterstitialHandler != null) {
            mBNewInterstitialHandler.load();
        }
    }

    public void playVideoMute(int i) {
        MBNewInterstitialHandler mBNewInterstitialHandler = this.instance;
        if (mBNewInterstitialHandler != null) {
            mBNewInterstitialHandler.playVideoMute(i);
        }
    }

    public void setInterstitialVideoListener(NewInterstitialWithCodeListener newInterstitialWithCodeListener) {
        C8255OooO0o0.OooOOO0(newInterstitialWithCodeListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        MBNewInterstitialHandler mBNewInterstitialHandler = this.instance;
        if (mBNewInterstitialHandler != null) {
            mBNewInterstitialHandler.setInterstitialVideoListener(newInterstitialWithCodeListener);
        }
    }

    public void show() {
        MBNewInterstitialHandler mBNewInterstitialHandler = this.instance;
        if (mBNewInterstitialHandler != null) {
            mBNewInterstitialHandler.show();
        }
    }
}
