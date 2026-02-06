package oOOO0O0O.o0O0O0oo;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;

/* renamed from: oOOO0O0O.o0O0O0oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C3776Wja3o2vx62 extends C3770DxDJysLV5r {
    public final /* synthetic */ int o0000OO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3776Wja3o2vx62(int i, View view) {
        super(view);
        this.o0000OO = i;
    }

    public final void HISPj7KHQ7(Object obj) {
        switch (this.o0000OO) {
            case 0:
                ((ImageView) this.o0000OO0).setImageBitmap((Bitmap) obj);
                return;
            default:
                ((ImageView) this.o0000OO0).setImageDrawable((Drawable) obj);
                return;
        }
    }
}
