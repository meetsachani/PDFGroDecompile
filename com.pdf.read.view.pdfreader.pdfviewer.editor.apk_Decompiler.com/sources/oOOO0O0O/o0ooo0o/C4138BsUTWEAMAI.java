package oOOO0O0O.o0OOo0O;

import android.media.AudioManager;
import android.os.Handler;
import oOOO0O0O.o000OOoO.OooO0OO;

/* renamed from: oOOO0O0O.o0OOo0O.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C4138BsUTWEAMAI implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ C4199cWbN6pumKk HISPj7KHQ7;
    private final Handler eventHandler;

    public C4138BsUTWEAMAI(C4199cWbN6pumKk cwbn6pumkk, Handler handler) {
        this.HISPj7KHQ7 = cwbn6pumkk;
        this.eventHandler = handler;
    }

    public final void onAudioFocusChange(int i) {
        this.eventHandler.post(new OooO0OO(this, i, 7));
    }
}
