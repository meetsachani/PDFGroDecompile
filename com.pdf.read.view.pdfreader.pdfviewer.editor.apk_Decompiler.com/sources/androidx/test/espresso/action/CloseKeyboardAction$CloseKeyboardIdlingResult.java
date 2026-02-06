package androidx.test.espresso.action;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import androidx.test.espresso.IdlingResource$ResourceCallback;

class CloseKeyboardAction$CloseKeyboardIdlingResult extends ResultReceiver {
    private final Handler handler;
    /* access modifiers changed from: private */
    public boolean idle;
    private boolean receivedResult;
    private IdlingResource$ResourceCallback resourceCallback;
    private int result;
    private boolean timedOut;

    public final void onReceiveResult(int i, Bundle bundle) {
        this.result = i;
        this.receivedResult = true;
        this.handler.postDelayed(new Runnable() {
            public final void run() {
                CloseKeyboardAction$CloseKeyboardIdlingResult.this.idle = true;
            }
        }, 300);
    }
}
