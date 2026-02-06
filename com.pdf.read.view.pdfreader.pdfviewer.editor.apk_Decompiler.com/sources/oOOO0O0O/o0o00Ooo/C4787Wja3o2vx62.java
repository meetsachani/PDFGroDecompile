package oOOO0O0O.o0o00OOO;

import com.google.firebase.inappmessaging.internal.CampaignCacheClient;
import oOOO0O0O.o0o00oOO.C5567OooO0o;
import oOOO0O0O.oO0OOo0.C7865OyIbF7L6XB;
import oOOO0O0O.oO0OOo0.C7869cWbN6pumKk;

/* renamed from: oOOO0O0O.o0o00OOO.Wja3o2vx62  reason: case insensitive filesystem */
public final /* synthetic */ class C4787Wja3o2vx62 implements C7869cWbN6pumKk, C7865OyIbF7L6XB {
    public final /* synthetic */ CampaignCacheClient o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4787Wja3o2vx62(CampaignCacheClient campaignCacheClient, int i) {
        this.o0000OO0 = i;
        this.o0000OO = campaignCacheClient;
    }

    public void accept(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.lambda$get$2((C5567OooO0o) obj);
                return;
            default:
                this.o0000OO.lambda$get$3((Throwable) obj);
                return;
        }
    }

    public boolean test(Object obj) {
        return this.o0000OO.isResponseValid((C5567OooO0o) obj);
    }
}
