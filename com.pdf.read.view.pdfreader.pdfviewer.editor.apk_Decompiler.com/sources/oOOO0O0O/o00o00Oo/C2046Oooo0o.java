package oOOO0O0O.o00O00oO;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import android.os.Handler;
import android.os.Looper;
import java.util.Objects;

/* renamed from: oOOO0O0O.o00O00oO.Oooo0o  reason: case insensitive filesystem */
public final class C2046Oooo0o {
    public final /* synthetic */ C2048Oooo0oO HISPj7KHQ7;
    private final AudioTrack$StreamEventCallback callback = new C2047Oooo0o0(this, 0);
    private final Handler handler = new Handler(Looper.myLooper());

    public C2046Oooo0o(C2048Oooo0oO oooo0oO) {
        this.HISPj7KHQ7 = oooo0oO;
    }

    public void HISPj7KHQ7(AudioTrack audioTrack) {
        Handler handler2 = this.handler;
        Objects.requireNonNull(handler2);
        audioTrack.registerStreamEventCallback(new C2045Oooo0OO(handler2, 0), this.callback);
    }

    public void Wja3o2vx62(AudioTrack audioTrack) {
        audioTrack.unregisterStreamEventCallback(this.callback);
        this.handler.removeCallbacksAndMessages((Object) null);
    }
}
