package org.koin.android.ext.koin;

import android.app.Application;
import android.content.Context;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oOOOO0O.C9244HISPj7KHQ7;
import oOOO0O0O.oOOOO0OO.Wja3o2vx62;
import org.koin.core.logger.Level;

public abstract class HISPj7KHQ7 {
    public static final void HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, Context context) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "<this>");
        C8255OooO0o0.OooOOO0(context, "androidContext");
        oOOO0O0O.oOOOO0O0.Wja3o2vx62 BsUTWEAMAI = wja3o2vx62.Wja3o2vx62().BsUTWEAMAI();
        Level level = Level.INFO;
        if (BsUTWEAMAI.eyd3OXAZgV(level)) {
            oOOO0O0O.oOOOO0O0.Wja3o2vx62 BsUTWEAMAI2 = wja3o2vx62.Wja3o2vx62().BsUTWEAMAI();
            BsUTWEAMAI2.getClass();
            BsUTWEAMAI2.DxDJysLV5r(level, "[init] declare Android Context");
        }
        if (context instanceof Application) {
            oOOO0O0O.oOOOO0OO.HISPj7KHQ7 Wja3o2vx62 = wja3o2vx62.Wja3o2vx62();
            KoinExtKt$androidContext$1 koinExtKt$androidContext$1 = new KoinExtKt$androidContext$1(context);
            C9244HISPj7KHQ7 hISPj7KHQ7 = new C9244HISPj7KHQ7(false);
            koinExtKt$androidContext$1.invoke(hISPj7KHQ7);
            Wja3o2vx62.OyIbF7L6XB(C8368OooOo0o.Oooo0o0(hISPj7KHQ7), true, false);
            return;
        }
        oOOO0O0O.oOOOO0OO.HISPj7KHQ7 Wja3o2vx622 = wja3o2vx62.Wja3o2vx62();
        KoinExtKt$androidContext$2 koinExtKt$androidContext$2 = new KoinExtKt$androidContext$2(context);
        C9244HISPj7KHQ7 hISPj7KHQ72 = new C9244HISPj7KHQ7(false);
        koinExtKt$androidContext$2.invoke(hISPj7KHQ72);
        Wja3o2vx622.OyIbF7L6XB(C8368OooOo0o.Oooo0o0(hISPj7KHQ72), true, false);
    }
}
