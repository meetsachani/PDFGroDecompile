package oOOO0O0O.o00;

import androidx.lifecycle.ComputableLiveData;

public final /* synthetic */ class HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ ComputableLiveData o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ HISPj7KHQ7(ComputableLiveData computableLiveData, int i) {
        this.o0000OO0 = i;
        this.o0000OO = computableLiveData;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                ComputableLiveData.refreshRunnable$lambda$0(this.o0000OO);
                return;
            default:
                ComputableLiveData.invalidationRunnable$lambda$1(this.o0000OO);
                return;
        }
    }
}
