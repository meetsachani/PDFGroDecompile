package com.google.firebase.inappmessaging.internal;

import android.app.Application;
import com.facebook.OooO0O0;
import com.google.firebase.inappmessaging.internal.injection.modules.ProtoStorageClientModule;
import com.google.firebase.inappmessaging.internal.injection.qualifiers.CampaignCache;
import com.google.firebase.inappmessaging.internal.time.Clock;
import io.reactivex.internal.operators.maybe.DxDJysLV5r;
import java.io.File;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0o00OOO.C4775HISPj7KHQ7;
import oOOO0O0O.o0o00OOO.C4787Wja3o2vx62;
import oOOO0O0O.o0o00oOO.C5567OooO0o;
import oOOO0O0O.oO0O00o.C7678HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7780HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7798OyIbF7L6XB;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo0o.C7917OooO0o;
import oOOO0O0O.oO0Oo0o.C7920R7N8DF4OVS;
import oOOO0O0O.oO0Oo0o.C7921SJowARcXwM;

public class CampaignCacheClient {
    private final Application application;
    private C5567OooO0o cachedResponse;
    private final Clock clock;
    private final ProtoStorageClient storageClient;

    public CampaignCacheClient(@CampaignCache ProtoStorageClient protoStorageClient, Application application2, Clock clock2) {
        this.storageClient = protoStorageClient;
        this.application = application2;
        this.clock = clock2;
    }

    /* access modifiers changed from: private */
    public boolean isResponseValid(C5567OooO0o oooO0o) {
        long DxDJysLV5r = oooO0o.DxDJysLV5r();
        long now = this.clock.now();
        File file = new File(this.application.getApplicationContext().getFilesDir(), ProtoStorageClientModule.CAMPAIGN_CACHE_FILE);
        if (DxDJysLV5r != 0) {
            return now < DxDJysLV5r;
        }
        if (!file.exists()) {
            return true;
        }
        return now < TimeUnit.DAYS.toMillis(1) + file.lastModified();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ C5567OooO0o lambda$get$1() throws Exception {
        return this.cachedResponse;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$get$2(C5567OooO0o oooO0o) throws Exception {
        this.cachedResponse = oooO0o;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$get$3(Throwable th) throws Exception {
        this.cachedResponse = null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$put$0(C5567OooO0o oooO0o) throws Exception {
        this.cachedResponse = oooO0o;
    }

    public C7798OyIbF7L6XB get() {
        C7921SJowARcXwM sJowARcXwM = new C7921SJowARcXwM(new OooO0O0(this, 3));
        C7798OyIbF7L6XB read = this.storageClient.read(C5567OooO0o.parser());
        C4787Wja3o2vx62 wja3o2vx62 = new C4787Wja3o2vx62(this, 0);
        read.getClass();
        C7678HISPj7KHQ7 hISPj7KHQ7 = C7880Wja3o2vx62.DxDJysLV5r;
        return new C7917OooO0o(new C7920R7N8DF4OVS(new DxDJysLV5r(sJowARcXwM, new C7917OooO0o(read, wja3o2vx62, hISPj7KHQ7), 2), new C4787Wja3o2vx62(this, 1), 0), hISPj7KHQ7, new C4787Wja3o2vx62(this, 2));
    }

    public C7780HISPj7KHQ7 put(C5567OooO0o oooO0o) {
        return this.storageClient.write(oooO0o).Wja3o2vx62(new C4775HISPj7KHQ7(0, this, oooO0o));
    }
}
