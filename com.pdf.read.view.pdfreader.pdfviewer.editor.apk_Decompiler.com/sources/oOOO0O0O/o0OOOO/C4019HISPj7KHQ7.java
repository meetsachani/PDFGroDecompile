package oOOO0O0O.o0OOOO;

import android.os.Handler;
import android.util.Log;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import java.io.FileOutputStream;
import java.io.IOException;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0OO0oo0.C3999Wja3o2vx62;
import oOOO0O0O.o0OOO0O0.BsUTWEAMAI;

/* renamed from: oOOO0O0O.o0OOOO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4019HISPj7KHQ7 {
    public final BsUTWEAMAI BsUTWEAMAI;
    public final Handler DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final SJowARcXwM R7N8DF4OVS;
    public FileOutputStream SJowARcXwM = null;
    public final String Wja3o2vx62;
    public boolean cWbN6pumKk = false;
    public final Wja3o2vx62 eyd3OXAZgV;

    public C4019HISPj7KHQ7(int i, String str, Wja3o2vx62 wja3o2vx62, Handler handler, BsUTWEAMAI bsUTWEAMAI, SJowARcXwM sJowARcXwM) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = str;
        this.eyd3OXAZgV = wja3o2vx62;
        this.DxDJysLV5r = handler;
        this.BsUTWEAMAI = bsUTWEAMAI;
        this.R7N8DF4OVS = sJowARcXwM;
    }

    public final void HISPj7KHQ7() {
        if (!this.cWbN6pumKk) {
            this.cWbN6pumKk = true;
            FileOutputStream fileOutputStream = this.SJowARcXwM;
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException e) {
                    SJowARcXwM sJowARcXwM = this.R7N8DF4OVS;
                    sJowARcXwM.getClass();
                    C3968OooO0oO.Wja3o2vx62(6, (C3999Wja3o2vx62) null, e + " - " + Log.getStackTraceString(e), (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62) sJowARcXwM.o0000OO);
                }
                this.SJowARcXwM = null;
            }
        }
    }
}
