package oOOO0O0O.o0o00OOO;

import com.google.firebase.inappmessaging.FirebaseInAppMessagingDisplayCallbacks;
import com.google.firebase.inappmessaging.internal.CampaignCacheClient;
import com.google.firebase.inappmessaging.internal.DisplayCallbacksImpl;
import com.google.firebase.inappmessaging.internal.RateLimitProto;
import com.google.firebase.inappmessaging.internal.RateLimiterClient;
import com.google.firebase.inappmessaging.model.Action;
import oOOO0O0O.o0o00oOO.C5567OooO0o;
import oOOO0O0O.oO0OOo0.C7864HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0o00OOO.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C4775HISPj7KHQ7 implements C7864HISPj7KHQ7 {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;
    public final /* synthetic */ Object eyd3OXAZgV;

    public /* synthetic */ C4775HISPj7KHQ7(int i, Object obj, Object obj2) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
        this.eyd3OXAZgV = obj2;
    }

    public final void run() {
        switch (this.HISPj7KHQ7) {
            case 0:
                ((CampaignCacheClient) this.Wja3o2vx62).lambda$put$0((C5567OooO0o) this.eyd3OXAZgV);
                return;
            case 1:
                ((DisplayCallbacksImpl) this.Wja3o2vx62).lambda$messageDismissed$2((FirebaseInAppMessagingDisplayCallbacks.InAppMessagingDismissType) this.eyd3OXAZgV);
                return;
            case 2:
                ((DisplayCallbacksImpl) this.Wja3o2vx62).lambda$logMessageClick$3((Action) this.eyd3OXAZgV);
                return;
            case 3:
                ((DisplayCallbacksImpl) this.Wja3o2vx62).lambda$displayErrorEncountered$4((FirebaseInAppMessagingDisplayCallbacks.InAppMessagingErrorReason) this.eyd3OXAZgV);
                return;
            default:
                ((RateLimiterClient) this.Wja3o2vx62).lambda$increment$2((RateLimitProto.RateLimit) this.eyd3OXAZgV);
                return;
        }
    }
}
