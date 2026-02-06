package oOOO0O0O.o00OoO0o;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.ironsource.xm;
import java.util.Random;
import oOOO0O0O.Oooo0o0.OooO0OO;

public final /* synthetic */ class BsUTWEAMAI implements Choreographer.FrameCallback {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ BsUTWEAMAI(int i, Object obj, Object obj2) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
    }

    public final void doFrame(long j) {
        switch (this.o0000OO0) {
            case 0:
                ((ProfileInstallerInitializer) this.o0000OO).getClass();
                Handler.createAsync(Looper.getMainLooper()).postDelayed(new OooO0OO((Context) this.o0000OOO, 2), (long) (new Random().nextInt(Math.max(1000, 1)) + 5000));
                return;
            default:
                xm.a((xm) this.o0000OO, (Runnable) this.o0000OOO, j);
                return;
        }
    }
}
