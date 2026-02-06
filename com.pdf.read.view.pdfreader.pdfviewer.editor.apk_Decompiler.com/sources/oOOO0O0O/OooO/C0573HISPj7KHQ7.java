package oOOO0O0O.Oooo;

import android.content.Context;
import android.content.res.Configuration;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;

/* renamed from: oOOO0O0O.Oooo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C0573HISPj7KHQ7 {
    private Context mContext;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.Oooo.HISPj7KHQ7] */
    public static C0573HISPj7KHQ7 Wja3o2vx62(Context context) {
        ? obj = new Object();
        obj.mContext = context;
        return obj;
    }

    public final boolean BsUTWEAMAI() {
        return this.mContext.getResources().getBoolean(R.bool.abc_action_bar_embed_tabs);
    }

    public final int DxDJysLV5r() {
        Configuration configuration = this.mContext.getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i > 600) {
            return 5;
        }
        if (i > 960 && i2 > 720) {
            return 5;
        }
        if (i > 720 && i2 > 960) {
            return 5;
        }
        if (i >= 500) {
            return 4;
        }
        if (i > 640 && i2 > 480) {
            return 4;
        }
        if (i <= 480 || i2 <= 640) {
            return i >= 360 ? 3 : 2;
        }
        return 4;
    }

    public final boolean HISPj7KHQ7() {
        return this.mContext.getApplicationInfo().targetSdkVersion < 14;
    }

    public final int eyd3OXAZgV() {
        return this.mContext.getResources().getDisplayMetrics().widthPixels / 2;
    }
}
