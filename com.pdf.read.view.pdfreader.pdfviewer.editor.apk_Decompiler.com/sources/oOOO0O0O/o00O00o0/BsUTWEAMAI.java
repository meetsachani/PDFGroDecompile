package oOOO0O0O.o00O00o0;

import android.media.AudioManager;
import android.os.Handler;
import oOOO0O0O.o000OOoO.OooO0OO;

public final class BsUTWEAMAI implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ cWbN6pumKk HISPj7KHQ7;
    private final Handler eventHandler;

    public BsUTWEAMAI(cWbN6pumKk cwbn6pumkk, Handler handler) {
        this.HISPj7KHQ7 = cwbn6pumkk;
        this.eventHandler = handler;
    }

    public final void onAudioFocusChange(int i) {
        this.eventHandler.post(new OooO0OO(this, i, 1));
    }
}
