package com.facebook;

import com.facebook.AccessToken;
import com.facebook.GraphRequestBatch;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

public final /* synthetic */ class DxDJysLV5r implements GraphRequestBatch.Callback {
    public final /* synthetic */ Set BsUTWEAMAI;
    public final /* synthetic */ AtomicBoolean DxDJysLV5r;
    public final /* synthetic */ BsUTWEAMAI HISPj7KHQ7;
    public final /* synthetic */ Set R7N8DF4OVS;
    public final /* synthetic */ AccessTokenManager SJowARcXwM;
    public final /* synthetic */ AccessToken Wja3o2vx62;
    public final /* synthetic */ Set cWbN6pumKk;
    public final /* synthetic */ AccessToken.AccessTokenRefreshCallback eyd3OXAZgV;

    public /* synthetic */ DxDJysLV5r(BsUTWEAMAI bsUTWEAMAI, AccessToken accessToken, AccessToken.AccessTokenRefreshCallback accessTokenRefreshCallback, AtomicBoolean atomicBoolean, HashSet hashSet, HashSet hashSet2, HashSet hashSet3, AccessTokenManager accessTokenManager) {
        this.HISPj7KHQ7 = bsUTWEAMAI;
        this.Wja3o2vx62 = accessToken;
        this.eyd3OXAZgV = accessTokenRefreshCallback;
        this.DxDJysLV5r = atomicBoolean;
        this.BsUTWEAMAI = hashSet;
        this.R7N8DF4OVS = hashSet2;
        this.cWbN6pumKk = hashSet3;
        this.SJowARcXwM = accessTokenManager;
    }

    public final void onBatchCompleted(GraphRequestBatch graphRequestBatch) {
        AccessTokenManager.HISPj7KHQ7(this.HISPj7KHQ7, this.Wja3o2vx62, this.eyd3OXAZgV, this.DxDJysLV5r, (HashSet) this.BsUTWEAMAI, (HashSet) this.R7N8DF4OVS, (HashSet) this.cWbN6pumKk, this.SJowARcXwM, graphRequestBatch);
    }
}
