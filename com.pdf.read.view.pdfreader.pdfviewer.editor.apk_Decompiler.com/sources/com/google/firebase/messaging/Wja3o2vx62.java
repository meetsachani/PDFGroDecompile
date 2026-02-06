package com.google.firebase.messaging;

import android.content.Intent;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.WithinAppServiceConnection;
import java.util.concurrent.ScheduledFuture;

public final /* synthetic */ class Wja3o2vx62 implements OnSuccessListener, Continuation, OnCompleteListener {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ Wja3o2vx62(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public void onComplete(Task task) {
        switch (this.o0000OO0) {
            case 2:
                WakeLockHolder.completeWakefulIntent((Intent) this.o0000OO);
                return;
            case 3:
                ((WithinAppServiceConnection.BindRequest) this.o0000OO).finish();
                return;
            default:
                ((ScheduledFuture) this.o0000OO).cancel(false);
                return;
        }
    }

    public void onSuccess(Object obj) {
        ((FirebaseMessaging) this.o0000OO).lambda$new$3((TopicsSubscriber) obj);
    }

    public Object then(Task task) {
        return ((GmsRpc) this.o0000OO).lambda$extractResponseWhenComplete$0(task);
    }
}
