package com.google.firebase.inappmessaging.internal;

import com.facebook.login.BsUTWEAMAI;
import com.google.firebase.inappmessaging.internal.injection.qualifiers.ImpressionStore;
import com.google.internal.firebase.inappmessaging.v1.CampaignProto$ThickContent$PayloadCase;
import io.reactivex.internal.operators.maybe.DxDJysLV5r;
import io.reactivex.internal.operators.maybe.Wja3o2vx62;
import io.reactivex.internal.operators.mixed.HISPj7KHQ7;
import java.util.HashSet;
import oOOO0O0O.o0OOoOo.C4430OooOo0;
import oOOO0O0O.o0o00OOO.C4786SJowARcXwM;
import oOOO0O0O.o0o00OOO.C4788cWbN6pumKk;
import oOOO0O0O.o0o00oO.C5556R7N8DF4OVS;
import oOOO0O0O.o0o00oOO.C5560BsUTWEAMAI;
import oOOO0O0O.o0o00oOO.C5567OooO0o;
import oOOO0O0O.o0o00oOO.C5572R7N8DF4OVS;
import oOOO0O0O.o0o00oOO.C5576eyd3OXAZgV;
import oOOO0O0O.oO0O00o.C7678HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7780HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7795OooOOOO;
import oOOO0O0O.oO0OOO0.C7798OyIbF7L6XB;
import oOOO0O0O.oO0OOO0.C7803eyd3OXAZgV;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo0o.C7911DxDJysLV5r;
import oOOO0O0O.oO0Oo0o.C7917OooO0o;
import oOOO0O0O.oO0Oo0o.C7920R7N8DF4OVS;
import oOOO0O0O.oO0OoO.eyd3OXAZgV;
import oOOO0O0O.oO0OoO0.C7955SJowARcXwM;
import oOOO0O0O.oOOO0OO.C9206OooO00o;

public class ImpressionStorageClient {
    private static final C5572R7N8DF4OVS EMPTY_IMPRESSIONS = C5572R7N8DF4OVS.DxDJysLV5r();
    private C7798OyIbF7L6XB cachedImpressionsMaybe = C7911DxDJysLV5r.o0000OO0;
    private final ProtoStorageClient storageClient;

    public ImpressionStorageClient(@ImpressionStore ProtoStorageClient protoStorageClient) {
        this.storageClient = protoStorageClient;
    }

    private static C5572R7N8DF4OVS appendImpression(C5572R7N8DF4OVS r7n8df4ovs, C5576eyd3OXAZgV eyd3oxazgv) {
        C5560BsUTWEAMAI R7N8DF4OVS = C5572R7N8DF4OVS.R7N8DF4OVS(r7n8df4ovs);
        R7N8DF4OVS.HISPj7KHQ7(eyd3oxazgv);
        return (C5572R7N8DF4OVS) R7N8DF4OVS.build();
    }

    private void clearInMemCache() {
        this.cachedImpressionsMaybe = C7911DxDJysLV5r.o0000OO0;
    }

    /* access modifiers changed from: private */
    /* renamed from: initInMemCache */
    public void lambda$storeImpression$0(C5572R7N8DF4OVS r7n8df4ovs) {
        this.cachedImpressionsMaybe = C7798OyIbF7L6XB.HISPj7KHQ7(r7n8df4ovs);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ C7803eyd3OXAZgV lambda$clearImpressions$4(HashSet hashSet, C5572R7N8DF4OVS r7n8df4ovs) throws Exception {
        Logging.logd("Existing impressions: " + r7n8df4ovs.toString());
        C5560BsUTWEAMAI BsUTWEAMAI = C5572R7N8DF4OVS.BsUTWEAMAI();
        for (C5576eyd3OXAZgV eyd3oxazgv : r7n8df4ovs.eyd3OXAZgV()) {
            if (!hashSet.contains(eyd3oxazgv.getCampaignId())) {
                BsUTWEAMAI.HISPj7KHQ7(eyd3oxazgv);
            }
        }
        C5572R7N8DF4OVS r7n8df4ovs2 = (C5572R7N8DF4OVS) BsUTWEAMAI.build();
        Logging.logd("New cleared impression list: " + r7n8df4ovs2.toString());
        return this.storageClient.write(r7n8df4ovs2).Wja3o2vx62(new C4788cWbN6pumKk(this, r7n8df4ovs2, 0));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$getAllImpressions$2(Throwable th) throws Exception {
        clearInMemCache();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ C7803eyd3OXAZgV lambda$storeImpression$1(C5576eyd3OXAZgV eyd3oxazgv, C5572R7N8DF4OVS r7n8df4ovs) throws Exception {
        C5572R7N8DF4OVS appendImpression = appendImpression(r7n8df4ovs, eyd3oxazgv);
        return this.storageClient.write(appendImpression).Wja3o2vx62(new C4788cWbN6pumKk(this, appendImpression, 1));
    }

    public C7780HISPj7KHQ7 clearImpressions(C5567OooO0o oooO0o) {
        HashSet hashSet = new HashSet();
        for (C5556R7N8DF4OVS r7n8df4ovs : oooO0o.BsUTWEAMAI()) {
            hashSet.add(r7n8df4ovs.BsUTWEAMAI().equals(CampaignProto$ThickContent$PayloadCase.VANILLA_PAYLOAD) ? r7n8df4ovs.SJowARcXwM().getCampaignId() : r7n8df4ovs.eyd3OXAZgV().getCampaignId());
        }
        Logging.logd("Potential impressions to clear: " + hashSet.toString());
        C7798OyIbF7L6XB allImpressions = getAllImpressions();
        C5572R7N8DF4OVS r7n8df4ovs2 = EMPTY_IMPRESSIONS;
        allImpressions.getClass();
        C7880Wja3o2vx62.Wja3o2vx62(r7n8df4ovs2, "defaultItem is null");
        return new Wja3o2vx62(new DxDJysLV5r(allImpressions, C7798OyIbF7L6XB.HISPj7KHQ7(r7n8df4ovs2), 2), new BsUTWEAMAI(27, this, hashSet));
    }

    public C7798OyIbF7L6XB getAllImpressions() {
        C7798OyIbF7L6XB oyIbF7L6XB = this.cachedImpressionsMaybe;
        C7798OyIbF7L6XB read = this.storageClient.read(C5572R7N8DF4OVS.parser());
        C4786SJowARcXwM sJowARcXwM = new C4786SJowARcXwM(this, 0);
        read.getClass();
        C7678HISPj7KHQ7 hISPj7KHQ7 = C7880Wja3o2vx62.DxDJysLV5r;
        C7917OooO0o oooO0o = new C7917OooO0o(read, sJowARcXwM, hISPj7KHQ7);
        oyIbF7L6XB.getClass();
        return new C7917OooO0o(new DxDJysLV5r(oyIbF7L6XB, oooO0o, 2), hISPj7KHQ7, new C4786SJowARcXwM(this, 1));
    }

    public C7795OooOOOO isImpressed(C5556R7N8DF4OVS r7n8df4ovs) {
        String campaignId = r7n8df4ovs.BsUTWEAMAI().equals(CampaignProto$ThickContent$PayloadCase.VANILLA_PAYLOAD) ? r7n8df4ovs.SJowARcXwM().getCampaignId() : r7n8df4ovs.eyd3OXAZgV().getCampaignId();
        C7798OyIbF7L6XB allImpressions = getAllImpressions();
        C4430OooOo0 oooOo0 = new C4430OooOo0(23);
        allImpressions.getClass();
        C7955SJowARcXwM sJowARcXwM = new C7955SJowARcXwM(new HISPj7KHQ7(new C7920R7N8DF4OVS(allImpressions, oooOo0, 1), new C4430OooOo0(24)), new C4430OooOo0(25), 1);
        C7880Wja3o2vx62.Wja3o2vx62(campaignId, "element is null");
        return new eyd3OXAZgV(2, sJowARcXwM, new C9206OooO00o(campaignId));
    }

    public C7780HISPj7KHQ7 storeImpression(C5576eyd3OXAZgV eyd3oxazgv) {
        C7798OyIbF7L6XB allImpressions = getAllImpressions();
        C5572R7N8DF4OVS r7n8df4ovs = EMPTY_IMPRESSIONS;
        allImpressions.getClass();
        C7880Wja3o2vx62.Wja3o2vx62(r7n8df4ovs, "defaultItem is null");
        return new Wja3o2vx62(new DxDJysLV5r(allImpressions, C7798OyIbF7L6XB.HISPj7KHQ7(r7n8df4ovs), 2), new BsUTWEAMAI(26, this, eyd3oxazgv));
    }
}
