package com.grow.commondata.utils;

import android.view.View;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0oOoOO.C6374HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class HISPj7KHQ7 {
    public static final void BsUTWEAMAI(View view, boolean z) {
        if (z) {
            DxDJysLV5r(view);
        } else {
            HISPj7KHQ7(view);
        }
    }

    public static final void DxDJysLV5r(View view) {
        C8255OooO0o0.OooOOO0(view, "<this>");
        view.setVisibility(0);
    }

    public static final void HISPj7KHQ7(View view) {
        C8255OooO0o0.OooOOO0(view, "<this>");
        view.setVisibility(8);
    }

    public static final void Wja3o2vx62(View view) {
        view.setVisibility(4);
    }

    public static final void eyd3OXAZgV(View view, Function1 function1) {
        C8255OooO0o0.OooOOO0(view, "<this>");
        view.setOnClickListener(new C6374HISPj7KHQ7(new ViewKt$setOnSafeClickListener$1(function1)));
    }
}
