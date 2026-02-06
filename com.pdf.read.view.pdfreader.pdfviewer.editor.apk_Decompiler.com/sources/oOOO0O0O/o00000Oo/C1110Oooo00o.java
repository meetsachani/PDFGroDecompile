package oOOO0O0O.o00000Oo;

import android.content.ClipData;
import android.media.metrics.NetworkEvent;
import android.os.OutcomeReceiver;
import android.view.ContentInfo;

/* renamed from: oOOO0O0O.o00000Oo.Oooo00o  reason: case insensitive filesystem */
public abstract /* synthetic */ class C1110Oooo00o {
    public static /* synthetic */ NetworkEvent.Builder OooO00o() {
        return new NetworkEvent.Builder();
    }

    public static /* bridge */ /* synthetic */ OutcomeReceiver OooO0OO(Object obj) {
        return (OutcomeReceiver) obj;
    }

    public static /* synthetic */ ContentInfo.Builder OooO0Oo(ClipData clipData, int i) {
        return new ContentInfo.Builder(clipData, i);
    }

    public static /* bridge */ /* synthetic */ ContentInfo OooO0o(Object obj) {
        return (ContentInfo) obj;
    }
}
