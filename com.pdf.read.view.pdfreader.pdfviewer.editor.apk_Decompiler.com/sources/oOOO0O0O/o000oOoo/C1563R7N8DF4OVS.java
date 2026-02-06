package oOOO0O0O.o000Oooo;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

/* renamed from: oOOO0O0O.o000Oooo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C1563R7N8DF4OVS {
    private final C1564SJowARcXwM mBuilderCompat;

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.o000Oooo.SJowARcXwM, java.lang.Object, oOOO0O0O.o000Oooo.OyIbF7L6XB] */
    public C1563R7N8DF4OVS(ClipData clipData, int i) {
        if (Build.VERSION.SDK_INT >= 31) {
            this.mBuilderCompat = new C1566cWbN6pumKk(clipData, i);
            return;
        }
        ? obj = new Object();
        obj.HISPj7KHQ7 = clipData;
        obj.Wja3o2vx62 = i;
        this.mBuilderCompat = obj;
    }

    public final void DxDJysLV5r(Uri uri) {
        this.mBuilderCompat.HISPj7KHQ7(uri);
    }

    public final C1514OooO0Oo HISPj7KHQ7() {
        return this.mBuilderCompat.build();
    }

    public final void Wja3o2vx62(Bundle bundle) {
        this.mBuilderCompat.setExtras(bundle);
    }

    public final void eyd3OXAZgV(int i) {
        this.mBuilderCompat.Wja3o2vx62(i);
    }
}
