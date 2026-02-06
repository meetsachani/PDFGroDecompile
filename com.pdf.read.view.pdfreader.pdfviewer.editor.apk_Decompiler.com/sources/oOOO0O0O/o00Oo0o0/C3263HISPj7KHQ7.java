package oOOO0O0O.o00oo0O0;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o00oOoo0.C3175HISPj7KHQ7;
import oOOO0O0O.o00oo0O.C3257OyIbF7L6XB;
import oOOO0O0O.o00oo0O.C3262eyd3OXAZgV;
import oOOO0O0O.o00ooO00.C3316DxDJysLV5r;

/* renamed from: oOOO0O0O.o00oo0O0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3263HISPj7KHQ7 {
    private final AssetManager assetManager;
    private String defaultFontFileExtension = ".ttf";
    private C3175HISPj7KHQ7 delegate;
    private final Map<String, Typeface> fontFamilies = new HashMap();
    private final Map<C3257OyIbF7L6XB, Typeface> fontMap = new HashMap();
    private final C3257OyIbF7L6XB tempPair = new Object();

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o00oo0O.OyIbF7L6XB, java.lang.Object] */
    public C3263HISPj7KHQ7(Drawable.Callback callback) {
        if (!(callback instanceof View)) {
            C3316DxDJysLV5r.eyd3OXAZgV("LottieDrawable must be inside of a view for images to work.");
            this.assetManager = null;
            return;
        }
        this.assetManager = ((View) callback).getContext().getAssets();
    }

    public final Typeface HISPj7KHQ7(C3262eyd3OXAZgV eyd3oxazgv) {
        C3257OyIbF7L6XB oyIbF7L6XB = this.tempPair;
        String HISPj7KHQ7 = eyd3oxazgv.HISPj7KHQ7();
        String eyd3OXAZgV = eyd3oxazgv.eyd3OXAZgV();
        oyIbF7L6XB.HISPj7KHQ7 = HISPj7KHQ7;
        oyIbF7L6XB.Wja3o2vx62 = eyd3OXAZgV;
        Typeface typeface = this.fontMap.get(this.tempPair);
        if (typeface != null) {
            return typeface;
        }
        String HISPj7KHQ72 = eyd3oxazgv.HISPj7KHQ7();
        Typeface typeface2 = this.fontFamilies.get(HISPj7KHQ72);
        if (typeface2 == null) {
            if (eyd3oxazgv.DxDJysLV5r() != null) {
                typeface2 = eyd3oxazgv.DxDJysLV5r();
            } else {
                typeface2 = Typeface.createFromAsset(this.assetManager, "fonts/" + HISPj7KHQ72 + this.defaultFontFileExtension);
                this.fontFamilies.put(HISPj7KHQ72, typeface2);
            }
        }
        String eyd3OXAZgV2 = eyd3oxazgv.eyd3OXAZgV();
        boolean contains = eyd3OXAZgV2.contains("Italic");
        boolean contains2 = eyd3OXAZgV2.contains("Bold");
        int i = (!contains || !contains2) ? contains ? 2 : contains2 ? 1 : 0 : 3;
        if (typeface2.getStyle() != i) {
            typeface2 = Typeface.create(typeface2, i);
        }
        this.fontMap.put(this.tempPair, typeface2);
        return typeface2;
    }

    public final void Wja3o2vx62(String str) {
        this.defaultFontFileExtension = str;
    }
}
