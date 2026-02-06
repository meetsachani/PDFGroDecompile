package com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport;

import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import com.moloco.sdk.internal.MolocoLogger;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import oOOO0O0O.o00o0Oo0.C2822OooO;
import oOOO0O0O.o00o0Oo0.C2844R7N8DF4OVS;
import oOOO0O0O.o00o0Oo0.C2847cWbN6pumKk;
import oOOO0O0O.o00o0Oo0.C2848eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0O0O.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class cWbN6pumKk implements R7N8DF4OVS {
    public final SJowARcXwM Wja3o2vx62;

    public cWbN6pumKk(SJowARcXwM sJowARcXwM) {
        this.Wja3o2vx62 = sJowARcXwM;
    }

    public final void HISPj7KHQ7(String str, byte[] bArr, DxDJysLV5r dxDJysLV5r, String str2) {
        C8255OooO0o0.OooOOO0(str, "url");
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "contentType");
        if (C4651Wja3o2vx62.cWbN6pumKk(str)) {
            try {
                Pair[] pairArr = {new Pair("url", str), new Pair("body", bArr), new Pair("contentType", dxDJysLV5r.toString()), new Pair("contentEncoding", str2)};
                C2844R7N8DF4OVS r7n8df4ovs = new C2844R7N8DF4OVS();
                for (int i = 0; i < 4; i++) {
                    Pair pair = pairArr[i];
                    r7n8df4ovs.Wja3o2vx62(pair.getSecond(), (String) pair.getFirst());
                }
                C2847cWbN6pumKk HISPj7KHQ7 = r7n8df4ovs.HISPj7KHQ7();
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "PersistentHttpRequest", "Enqueuing request to ".concat(str), (Throwable) null, false, 12, (Object) null);
                C2822OooO oooO = new C2822OooO(UrlPostRequestWorker.class);
                C2848eyd3OXAZgV eyd3oxazgv = new C2848eyd3OXAZgV();
                eyd3oxazgv.Wja3o2vx62(NetworkType.CONNECTED);
                C8255OooO0o0.OooOO0o(this.Wja3o2vx62.HISPj7KHQ7.OooOo(oooO.BsUTWEAMAI(eyd3oxazgv.HISPj7KHQ7()).DxDJysLV5r(BackoffPolicy.LINEAR, TimeUnit.MILLISECONDS).R7N8DF4OVS(HISPj7KHQ7).Wja3o2vx62()), "_workManager.enqueue(workRequest)");
            } catch (Exception e) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "PersistentHttpRequest", "Failed to enqueue persistent request for url: ".concat(str), e, false, 8, (Object) null);
            }
        }
    }

    public final void a(String str) {
        C2847cWbN6pumKk cwbn6pumkk;
        C8255OooO0o0.OooOOO0(str, "url");
        if (C4651Wja3o2vx62.cWbN6pumKk(str)) {
            try {
                Pair[] pairArr = {new Pair("url", str)};
                C2844R7N8DF4OVS r7n8df4ovs = new C2844R7N8DF4OVS();
                Pair pair = pairArr[0];
                r7n8df4ovs.Wja3o2vx62(pair.getSecond(), (String) pair.getFirst());
                cwbn6pumkk = r7n8df4ovs.HISPj7KHQ7();
            } catch (Exception e) {
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                MolocoLogger.error$default(molocoLogger, "PersistentHttpRequest", e.getMessage() + ". Url: " + str, (Throwable) null, false, 12, (Object) null);
                cwbn6pumkk = null;
            }
            if (cwbn6pumkk != null) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "PersistentHttpRequest", "Enqueuing request to ".concat(str), (Throwable) null, false, 12, (Object) null);
                C2822OooO oooO = new C2822OooO(UrlGetRequestWorker.class);
                C2848eyd3OXAZgV eyd3oxazgv = new C2848eyd3OXAZgV();
                eyd3oxazgv.Wja3o2vx62(NetworkType.CONNECTED);
                C8255OooO0o0.OooOO0o(this.Wja3o2vx62.HISPj7KHQ7.OooOo(oooO.BsUTWEAMAI(eyd3oxazgv.HISPj7KHQ7()).DxDJysLV5r(BackoffPolicy.LINEAR, TimeUnit.MILLISECONDS).R7N8DF4OVS(cwbn6pumkk).Wja3o2vx62()), "_workManager.enqueue(workRequest)");
            }
        }
    }
}
