package oOOO0O0O.Oooo000;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.Pair;
import com.applovin.impl.l2;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinPostbackListener;
import com.inmobi.media.K1;
import com.inmobi.media.Ya;
import com.ironsource.id;
import com.ironsource.z;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import oOOO0O0O.Oooo0O0.C0612HISPj7KHQ7;
import oOOO0O0O.o000oOoO.C1663OooOOO0;
import oOOO0O0O.o00O00O.C1908OooO0Oo;
import oOOO0O0O.o00O00O.OooO0o;
import oOOO0O0O.o00O00o.C1937HISPj7KHQ7;
import oOOO0O0O.o00O00o.C1942OooO0Oo;
import oOOO0O0O.o00O00o0.C1995OoooOo0;
import oOOO0O0O.o00O0OO0.C2091OooOoO0;
import oOOO0O0O.o00OoO0o.C2462HISPj7KHQ7;
import oOOO0O0O.o0OOo0o.C4277OooO0o;
import oOOO0O0O.o0OOo0o.C4279OooO0oO;
import oOOO0O0O.o0Oo0Oo.OooOO0O;
import oOOO0O0O.o0Oo0Oo.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oo00o.C3523OooO0oo;
import oOOO0O0O.oo00o.OooO;

/* renamed from: oOOO0O0O.Oooo000.OooO0o0  reason: case insensitive filesystem */
public final /* synthetic */ class C0588OooO0o0 implements Runnable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ int o0000OOO;
    public final /* synthetic */ Object o0000OOo;

    public /* synthetic */ C0588OooO0o0(Object obj, int i, Object obj2, int i2) {
        this.o0000OO0 = i2;
        this.o0000OO = obj;
        this.o0000OOO = i;
        this.o0000OOo = obj2;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                ((OooO0o) this.o0000OO).DxDJysLV5r(this.o0000OOO, ((C0612HISPj7KHQ7) this.o0000OOo).HISPj7KHQ7());
                return;
            case 1:
                ((OooO0o) this.o0000OO).BsUTWEAMAI(this.o0000OOO, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.o0000OOo));
                return;
            case 2:
                ((C1663OooOOO0) this.o0000OO).onGreatestScrollPercentageIncreased(this.o0000OOO, (Bundle) this.o0000OOo);
                return;
            case 3:
                Iterator it2 = ((CopyOnWriteArraySet) this.o0000OO).iterator();
                while (it2.hasNext()) {
                    ((OooO0o) it2.next()).HISPj7KHQ7(this.o0000OOO, (C1908OooO0Oo) this.o0000OOo);
                }
                return;
            case 4:
                C1937HISPj7KHQ7 eyd3OXAZgV = ((C1995OoooOo0) this.o0000OO).HISPj7KHQ7.eventListener;
                Pair pair = (Pair) this.o0000OOo;
                ((C1942OooO0Oo) eyd3OXAZgV).OooOOO(((Integer) pair.first).intValue(), (C2091OooOoO0) pair.second, this.o0000OOO);
                return;
            case 5:
                ((C2462HISPj7KHQ7) this.o0000OO).mDiagnostics.SJowARcXwM(this.o0000OOO, (Serializable) this.o0000OOo);
                return;
            case 6:
                int i = this.o0000OOO;
                l2.b((AppLovinAdRewardListener) this.o0000OO, (AppLovinAd) this.o0000OOo, i);
                return;
            case 7:
                int i2 = this.o0000OOO;
                l2.b((AppLovinPostbackListener) this.o0000OO, (String) this.o0000OOo, i2);
                return;
            case 8:
                ((MaxAdPlacer) this.o0000OO).a(this.o0000OOO, (Collection) this.o0000OOo);
                return;
            case 9:
                C4277OooO0o oooO0o = (C4277OooO0o) this.o0000OO;
                oooO0o.getClass();
                C4279OooO0oO oooO0oO = (C4279OooO0oO) this.o0000OOo;
                oooO0oO.getClass();
                oooO0oO.OooO0OO(oooO0o.HISPj7KHQ7, oooO0o.Wja3o2vx62, this.o0000OOO);
                return;
            case 10:
                Iterator it3 = ((CopyOnWriteArraySet) this.o0000OO).iterator();
                while (it3.hasNext()) {
                    ((OooOOO0) it3.next()).HISPj7KHQ7(this.o0000OOO, (OooOO0O) this.o0000OOo);
                }
                return;
            case 11:
                int i3 = this.o0000OOO;
                K1.a((K1) this.o0000OO, (Ya) this.o0000OOo, i3);
                return;
            case 12:
                id.a((id) this.o0000OO, this.o0000OOO, (String) this.o0000OOo);
                return;
            case 13:
                z.a((z) this.o0000OO, this.o0000OOO, (String) this.o0000OOo);
                return;
            case 14:
                C8255OooO0o0.OooOo0o((Context) this.o0000OO, this.o0000OOO, (String) this.o0000OOo);
                return;
            default:
                C3523OooO0oo oooO0oo = (C3523OooO0oo) this.o0000OO;
                oooO0oo.getClass();
                OooO oooO = (OooO) this.o0000OOo;
                oooO.getClass();
                oooO.OooOOO(oooO0oo.HISPj7KHQ7, oooO0oo.Wja3o2vx62, this.o0000OOO);
                return;
        }
    }

    public /* synthetic */ C0588OooO0o0(Object obj, Object obj2, int i, int i2) {
        this.o0000OO0 = i2;
        this.o0000OO = obj;
        this.o0000OOo = obj2;
        this.o0000OOO = i;
    }
}
