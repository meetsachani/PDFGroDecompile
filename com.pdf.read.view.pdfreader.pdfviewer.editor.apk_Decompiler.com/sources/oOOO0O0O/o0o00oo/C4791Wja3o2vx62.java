package oOOO0O0O.o0o00Oo;

import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.iid.internal.FirebaseInstanceIdInternal;
import com.google.firebase.messaging.FirebaseMessaging;

/* renamed from: oOOO0O0O.o0o00Oo.Wja3o2vx62  reason: case insensitive filesystem */
public final /* synthetic */ class C4791Wja3o2vx62 implements FirebaseInstanceIdInternal.NewTokenListener, OnSuccessListener {
    public final /* synthetic */ FirebaseMessaging o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4791Wja3o2vx62(FirebaseMessaging firebaseMessaging, int i) {
        this.o0000OO0 = i;
        this.o0000OO = firebaseMessaging;
    }

    public void onNewToken(String str) {
        this.o0000OO.lambda$new$1(str);
    }

    public void onSuccess(Object obj) {
        switch (this.o0000OO0) {
            case 1:
                this.o0000OO.lambda$setNotificationDelegationEnabled$6((Void) obj);
                return;
            default:
                this.o0000OO.lambda$handleProxiedNotificationData$5((CloudMessage) obj);
                return;
        }
    }
}
