package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import androidx.compose.runtime.C0346OooO0Oo;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class HISPj7KHQ7 implements C6914OooO0oO {
    public final String HISPj7KHQ7;

    public HISPj7KHQ7(String str) {
        this.HISPj7KHQ7 = str;
    }

    public final void HISPj7KHQ7(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        Bitmap eyd3OXAZgV = C8275HISPj7KHQ7.eyd3OXAZgV(this.HISPj7KHQ7);
        if (eyd3OXAZgV != null) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable(DxDJysLV5r.eyd3OXAZgV((Context) null).getResources(), eyd3OXAZgV);
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            bitmapDrawable.setTileModeXY(tileMode, tileMode);
            bitmapDrawable.setTargetDensity(DxDJysLV5r.eyd3OXAZgV((Context) null).getResources().getDisplayMetrics());
            view.setForeground(bitmapDrawable);
            view.setClickable(false);
            view.setFocusable(false);
        }
    }

    public final void Wja3o2vx62(Function2 function2, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(function2, "content");
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(1557485728);
        C8275HISPj7KHQ7.SJowARcXwM(this.HISPj7KHQ7, oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(dxDJysLV5r, 652818811, new a0$a(function2, i)), dxDJysLV5r, 48);
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new a0$b(this, function2, i));
        }
    }
}
