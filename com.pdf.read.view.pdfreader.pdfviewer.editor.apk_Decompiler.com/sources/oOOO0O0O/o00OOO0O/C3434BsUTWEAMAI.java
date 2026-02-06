package oOOO0O0O.o00ooo0O;

import android.content.Context;
import android.content.Intent;
import android.view.MotionEvent;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.v4;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.common.collect.ImmutableList;
import com.google.firebase.messaging.FcmBroadcastProcessor;
import com.google.firebase.remoteconfig.internal.ConfigCacheClient;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import oOOO0O0O.OoooOO0.C0761HISPj7KHQ7;
import oOOO0O0O.o00O0OOo.C2139R7N8DF4OVS;
import oOOO0O0O.o0Oo0.C4552Ooooooo;
import oOOO0O0O.o0Ooo.o00O0O;
import oOOO0O0O.o0oOoo00.C4844BsUTWEAMAI;
import oOOO0O0O.o0oOoo00.C4858SJowARcXwM;
import oOOO0O0O.o0oOoo00.OooO0OO;
import oOOO0O0O.o0oOoo00.OooO0o;

/* renamed from: oOOO0O0O.o00ooo0O.BsUTWEAMAI  reason: case insensitive filesystem */
public final /* synthetic */ class C3434BsUTWEAMAI implements C0761HISPj7KHQ7, Continuation, SuccessContinuation, OooO0OO {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ boolean o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ C3434BsUTWEAMAI(ConfigCacheClient configCacheClient, boolean z, ConfigContainer configContainer) {
        this.o0000OO = configCacheClient;
        this.o0000OO0 = z;
        this.o0000OOO = configContainer;
    }

    public ImmutableList Wja3o2vx62(int i, C4552Ooooooo ooooooo, int[] iArr) {
        OooO0o oooO0o = (OooO0o) this.o0000OO;
        oooO0o.getClass();
        C2139R7N8DF4OVS r7n8df4ovs = new C2139R7N8DF4OVS(oooO0o, 1);
        o00O0O builder = ImmutableList.builder();
        for (int i2 = 0; i2 < ooooooo.o0000OO0; i2++) {
            builder.Ooooo0o(new C4844BsUTWEAMAI(i, ooooooo, i2, (C4858SJowARcXwM) this.o0000OOO, iArr[i2], this.o0000OO0, r7n8df4ovs));
        }
        return builder.OoooooO();
    }

    public Object apply(Object obj) {
        return ((b) this.o0000OO).a((MotionEvent) this.o0000OOO, this.o0000OO0, (v4) obj);
    }

    public Task then(Object obj) {
        return ((ConfigCacheClient) this.o0000OO).lambda$put$1(this.o0000OO0, (ConfigContainer) this.o0000OOO, (Void) obj);
    }

    public /* synthetic */ C3434BsUTWEAMAI(Object obj, Object obj2, boolean z) {
        this.o0000OO = obj;
        this.o0000OOO = obj2;
        this.o0000OO0 = z;
    }

    public Object then(Task task) {
        boolean z = this.o0000OO0;
        return FcmBroadcastProcessor.lambda$startMessagingService$2((Context) this.o0000OO, (Intent) this.o0000OOO, z, task);
    }
}
