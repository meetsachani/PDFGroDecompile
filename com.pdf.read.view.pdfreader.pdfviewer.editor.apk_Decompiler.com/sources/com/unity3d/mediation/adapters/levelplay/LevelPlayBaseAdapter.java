package com.unity3d.mediation.adapters.levelplay;

import com.ironsource.mediationsdk.adunit.adapter.BaseAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdaptiveInterface;

public abstract class LevelPlayBaseAdapter extends BaseAdapter implements AdapterAdaptiveInterface {
    private boolean mAdapterDebug;

    public int getAdaptiveHeight(int i) {
        return -1;
    }

    public boolean isAdaptersDebugEnabled() {
        return this.mAdapterDebug;
    }

    public void setAdapterDebug(boolean z) {
        this.mAdapterDebug = z;
    }
}
