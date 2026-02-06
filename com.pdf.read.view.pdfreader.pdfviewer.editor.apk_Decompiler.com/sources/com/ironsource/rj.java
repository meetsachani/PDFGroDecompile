package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.InterstitialAdListener;

public class rj extends o7<h2> implements InterstitialAdListener {
    public rj(vq vqVar, k1 k1Var, BaseAdAdapter<?, AdapterAdInteractionListener> baseAdAdapter, m5 m5Var, h2 h2Var) {
        super(vqVar, k1Var, baseAdAdapter, new a3(k1Var.g(), k1Var.g().getInterstitialSettings(), IronSource.AD_UNIT.INTERSTITIAL), m5Var, h2Var);
    }
}
