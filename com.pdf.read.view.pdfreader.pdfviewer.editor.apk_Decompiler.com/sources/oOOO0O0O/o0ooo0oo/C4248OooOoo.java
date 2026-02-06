package oOOO0O0O.o0OOo0Oo;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import android.os.Handler;
import android.os.Looper;
import java.util.Objects;
import oOOO0O0O.o00O00oO.C2045Oooo0OO;
import oOOO0O0O.o00O00oO.C2047Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0Oo.OooOoo  reason: case insensitive filesystem */
public final class C4248OooOoo {
    public final /* synthetic */ C4250OooOooO HISPj7KHQ7;
    private final AudioTrack$StreamEventCallback callback = new C2047Oooo0o0(this, 1);
    private final Handler handler = new Handler(Looper.myLooper());

    public C4248OooOoo(C4250OooOooO oooOooO) {
        this.HISPj7KHQ7 = oooOooO;
    }

    public final void HISPj7KHQ7(AudioTrack audioTrack) {
        Handler handler2 = this.handler;
        Objects.requireNonNull(handler2);
        audioTrack.registerStreamEventCallback(new C2045Oooo0OO(handler2, 0), this.callback);
    }

    public final void Wja3o2vx62(AudioTrack audioTrack) {
        audioTrack.unregisterStreamEventCallback(this.callback);
        this.handler.removeCallbacksAndMessages((Object) null);
    }
}
