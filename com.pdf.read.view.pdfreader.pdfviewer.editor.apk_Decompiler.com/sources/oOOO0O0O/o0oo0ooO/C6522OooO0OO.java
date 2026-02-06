package oOOO0O0O.o0oo0OOO;

import android.media.MediaPlayer;
import android.view.View;
import com.inmobi.media.L8;
import com.inmobi.media.V6;

/* renamed from: oOOO0O0O.o0oo0OOO.OooO0OO  reason: case insensitive filesystem */
public final /* synthetic */ class C6522OooO0OO implements MediaPlayer.OnVideoSizeChangedListener {
    public final /* synthetic */ View o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6522OooO0OO(int i, View view) {
        this.o0000OO0 = i;
        this.o0000OO = view;
    }

    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        switch (this.o0000OO0) {
            case 0:
                L8.c((L8) this.o0000OO, mediaPlayer, i, i2);
                return;
            default:
                V6.a((V6) this.o0000OO, mediaPlayer, i, i2);
                return;
        }
    }
}
