package oOOO0O0O.o0OOOOo;

import android.graphics.Bitmap;
import android.util.Log;
import android.view.TextureView;
import android.widget.ImageView;
import java.util.Iterator;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0OO0o00.HISPj7KHQ7;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;
import oOOO0O0O.o0OOOO00.SJowARcXwM;

/* renamed from: oOOO0O0O.o0OOOOo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4026HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ SJowARcXwM o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4026HISPj7KHQ7(SJowARcXwM sJowARcXwM, int i) {
        this.o0000OO0 = i;
        this.o0000OO = sJowARcXwM;
    }

    public final void run() {
        Bitmap bitmap;
        switch (this.o0000OO0) {
            case 0:
                ((C4030OooO0oo) this.o0000OO.Wja3o2vx62).setKeepScreenOn(false);
                return;
            case 1:
                SJowARcXwM sJowARcXwM = this.o0000OO;
                ((C4030OooO0oo) sJowARcXwM.Wja3o2vx62).setKeepScreenOn(false);
                sJowARcXwM.getClass();
                C4017HISPj7KHQ7 hISPj7KHQ7 = (C4017HISPj7KHQ7) sJowARcXwM.cWbN6pumKk;
                TextureView textureView = sJowARcXwM.HISPj7KHQ7;
                try {
                    bitmap = textureView.getBitmap(Bitmap.createBitmap(textureView.getWidth(), textureView.getHeight(), Bitmap.Config.RGB_565));
                } catch (Exception e) {
                    String str = e.getMessage() + "\n" + Log.getStackTraceString(e);
                    Iterator it2 = hISPj7KHQ7.OooO0O0.OooOOOo().iterator();
                    while (it2.hasNext()) {
                        HISPj7KHQ7 hISPj7KHQ72 = (HISPj7KHQ7) it2.next();
                        C3968OooO0oO.Wja3o2vx62(4, hISPj7KHQ72.Wja3o2vx62, str, hISPj7KHQ72.HISPj7KHQ7);
                    }
                    bitmap = null;
                }
                if (bitmap == null) {
                    Iterator it3 = hISPj7KHQ7.OooO0O0.OooOOOo().iterator();
                    while (it3.hasNext()) {
                        HISPj7KHQ7 hISPj7KHQ73 = (HISPj7KHQ7) it3.next();
                        C3968OooO0oO.Wja3o2vx62(4, hISPj7KHQ73.Wja3o2vx62, "getBitmap returns null, ignored", hISPj7KHQ73.HISPj7KHQ7);
                    }
                    return;
                }
                ImageView imageView = (ImageView) sJowARcXwM.R7N8DF4OVS;
                imageView.setImageBitmap(bitmap);
                imageView.setVisibility(0);
                return;
            case 2:
                SJowARcXwM sJowARcXwM2 = this.o0000OO;
                ((C4030OooO0oo) sJowARcXwM2.Wja3o2vx62).setKeepScreenOn(false);
                ((C4027OooO0Oo) sJowARcXwM2.BsUTWEAMAI).setVisibility(0);
                return;
            case 3:
                SJowARcXwM sJowARcXwM3 = this.o0000OO;
                ((C4030OooO0oo) sJowARcXwM3.Wja3o2vx62).setKeepScreenOn(true);
                ((C4027OooO0Oo) sJowARcXwM3.BsUTWEAMAI).setVisibility(8);
                return;
            case 4:
                ((C4027OooO0Oo) this.o0000OO.BsUTWEAMAI).setVisibility(0);
                return;
            case 5:
                SJowARcXwM sJowARcXwM4 = this.o0000OO;
                ((C4030OooO0oo) sJowARcXwM4.Wja3o2vx62).setKeepScreenOn(false);
                ((C4027OooO0Oo) sJowARcXwM4.BsUTWEAMAI).setVisibility(8);
                return;
            default:
                SJowARcXwM sJowARcXwM5 = this.o0000OO;
                ((C4030OooO0oo) sJowARcXwM5.Wja3o2vx62).setKeepScreenOn(true);
                ((C4027OooO0Oo) sJowARcXwM5.BsUTWEAMAI).setVisibility(8);
                ((ImageView) sJowARcXwM5.R7N8DF4OVS).setVisibility(8);
                return;
        }
    }
}
