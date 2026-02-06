package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class I8 extends Handler {
    public final WeakReference a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public I8(L8 l8) {
        super(Looper.getMainLooper());
        C8255OooO0o0.OooOOO0(l8, "videoView");
        this.a = new WeakReference(l8);
    }

    public final void handleMessage(Message message) {
        G8 playbackEventListener;
        C8255OooO0o0.OooOOO0(message, "msg");
        L8 l8 = (L8) this.a.get();
        if (l8 != null && message.what == 1) {
            int duration = l8.getDuration();
            int currentPosition = l8.getCurrentPosition();
            if (!(duration == -1 || currentPosition == 0)) {
                Object tag = l8.getTag();
                C8 c8 = tag instanceof C8 ? (C8) tag : null;
                if (c8 != null) {
                    Object obj = c8.t.get("didCompleteQ1");
                    C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    if (!((Boolean) obj).booleanValue() && (currentPosition * 4) - duration >= 0) {
                        c8.t.put("didCompleteQ1", Boolean.TRUE);
                        H8 quartileCompletedListener = l8.getQuartileCompletedListener();
                        C8255OooO0o0.OooOO0(quartileCompletedListener);
                        ((Z7) quartileCompletedListener).a((byte) 0);
                    }
                    Object obj2 = c8.t.get("didCompleteQ2");
                    C8255OooO0o0.OooOO0O(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                    if (!((Boolean) obj2).booleanValue() && (currentPosition * 2) - duration >= 0) {
                        c8.t.put("didCompleteQ2", Boolean.TRUE);
                        H8 quartileCompletedListener2 = l8.getQuartileCompletedListener();
                        if (quartileCompletedListener2 != null) {
                            ((Z7) quartileCompletedListener2).a((byte) 1);
                        }
                    }
                    Object obj3 = c8.t.get("didCompleteQ3");
                    C8255OooO0o0.OooOO0O(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                    if (!((Boolean) obj3).booleanValue() && (currentPosition * 4) - (duration * 3) >= 0) {
                        c8.t.put("didCompleteQ3", Boolean.TRUE);
                        H8 quartileCompletedListener3 = l8.getQuartileCompletedListener();
                        if (quartileCompletedListener3 != null) {
                            ((Z7) quartileCompletedListener3).a((byte) 2);
                        }
                    }
                    if ((((float) currentPosition) / ((float) duration)) * ((float) 100) > ((float) c8.D)) {
                        Object obj4 = c8.t.get("didQ4Fire");
                        C8255OooO0o0.OooOO0O(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                        if (!((Boolean) obj4).booleanValue() && (playbackEventListener = l8.getPlaybackEventListener()) != null) {
                            ((C5738a8) playbackEventListener).a((byte) 5);
                        }
                    }
                }
            }
            sendEmptyMessageDelayed(1, 1000);
        }
        super.handleMessage(message);
    }
}
