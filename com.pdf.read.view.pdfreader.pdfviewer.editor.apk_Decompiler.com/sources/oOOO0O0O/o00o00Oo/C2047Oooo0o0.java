package oOOO0O0O.o00O00oO;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import oOOO0O0O.o00O00o0.C1976OooOoo0;
import oOOO0O0O.o00O00o0.C2006Ooooooo;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OOo0O.OooOo;
import oOOO0O0O.o0OOo0Oo.C4248OooOoo;
import oOOO0O0O.o0OOo0Oo.C4255Oooo0O0;
import oOOO0O0O.o0Oo0Oo.Oooo0;

/* renamed from: oOOO0O0O.o00O00oO.Oooo0o0  reason: case insensitive filesystem */
public final class C2047Oooo0o0 extends AudioTrack$StreamEventCallback {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ C2047Oooo0o0(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i) {
        C2006Ooooooo o00Oo0;
        switch (this.HISPj7KHQ7) {
            case 0:
                if (audioTrack.equals(((C2046Oooo0o) this.Wja3o2vx62).HISPj7KHQ7.audioTrack) && ((C2046Oooo0o) this.Wja3o2vx62).HISPj7KHQ7.listener != null && ((C2046Oooo0o) this.Wja3o2vx62).HISPj7KHQ7.playing && (o00Oo0 = ((C2051OoooO0) ((eyd3OXAZgV) ((C2046Oooo0o) this.Wja3o2vx62).HISPj7KHQ7.listener).o0000OO).o00Oo0()) != null) {
                    ((C1976OooOoo0) o00Oo0).HISPj7KHQ7();
                    return;
                }
                return;
            default:
                if (audioTrack.equals(((C4248OooOoo) this.Wja3o2vx62).HISPj7KHQ7.audioTrack) && ((C4248OooOoo) this.Wja3o2vx62).HISPj7KHQ7.listener != null && ((C4248OooOoo) this.Wja3o2vx62).HISPj7KHQ7.playing) {
                    C4255Oooo0O0 oooo0O0 = (C4255Oooo0O0) ((SJowARcXwM) ((C4248OooOoo) this.Wja3o2vx62).HISPj7KHQ7.listener).o0000OO;
                    if (oooo0O0.wakeupListener != null) {
                        ((Oooo0) ((OooOo) oooo0O0.wakeupListener).HISPj7KHQ7.handler).OooO00o(2);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public void onPresentationEnded(AudioTrack audioTrack) {
        switch (this.HISPj7KHQ7) {
            case 0:
                if (audioTrack.equals(((C2046Oooo0o) this.Wja3o2vx62).HISPj7KHQ7.audioTrack)) {
                    ((C2046Oooo0o) this.Wja3o2vx62).HISPj7KHQ7.handledOffloadOnPresentationEnded = true;
                    return;
                }
                return;
            default:
                super.onPresentationEnded(audioTrack);
                return;
        }
    }

    public final void onTearDown(AudioTrack audioTrack) {
        C2006Ooooooo o00Oo0;
        switch (this.HISPj7KHQ7) {
            case 0:
                if (audioTrack.equals(((C2046Oooo0o) this.Wja3o2vx62).HISPj7KHQ7.audioTrack) && ((C2046Oooo0o) this.Wja3o2vx62).HISPj7KHQ7.listener != null && ((C2046Oooo0o) this.Wja3o2vx62).HISPj7KHQ7.playing && (o00Oo0 = ((C2051OoooO0) ((eyd3OXAZgV) ((C2046Oooo0o) this.Wja3o2vx62).HISPj7KHQ7.listener).o0000OO).o00Oo0()) != null) {
                    ((C1976OooOoo0) o00Oo0).HISPj7KHQ7();
                    return;
                }
                return;
            default:
                if (audioTrack.equals(((C4248OooOoo) this.Wja3o2vx62).HISPj7KHQ7.audioTrack) && ((C4248OooOoo) this.Wja3o2vx62).HISPj7KHQ7.listener != null && ((C4248OooOoo) this.Wja3o2vx62).HISPj7KHQ7.playing) {
                    C4255Oooo0O0 oooo0O0 = (C4255Oooo0O0) ((SJowARcXwM) ((C4248OooOoo) this.Wja3o2vx62).HISPj7KHQ7.listener).o0000OO;
                    if (oooo0O0.wakeupListener != null) {
                        ((Oooo0) ((OooOo) oooo0O0.wakeupListener).HISPj7KHQ7.handler).OooO00o(2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
