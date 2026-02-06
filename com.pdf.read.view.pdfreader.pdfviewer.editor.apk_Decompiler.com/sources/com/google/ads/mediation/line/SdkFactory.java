package com.google.ads.mediation.line;

import android.content.Context;
import oOOO0O0O.o0OO0Ooo.C3966OooO0Oo;
import oOOO0O0O.o0OO0Ooo.OooO00o;
import oOOO0O0O.o0OO0Ooo.OooO0OO;
import oOOO0O0O.o0OO0Ooo.OyIbF7L6XB;
import oOOO0O0O.o0OO0Ooo.SJowARcXwM;
import org.jetbrains.annotations.NotNull;

public interface SdkFactory {
    @NotNull
    SJowARcXwM createFiveAdConfig(@NotNull String str);

    @NotNull
    OyIbF7L6XB createFiveAdCustomLayout(@NotNull Context context, @NotNull String str, int i);

    @NotNull
    OooO00o createFiveAdInterstitial(@NotNull Context context, @NotNull String str);

    @NotNull
    OooO0OO createFiveAdNative(@NotNull Context context, @NotNull String str);

    @NotNull
    C3966OooO0Oo createFiveVideoRewarded(@NotNull Context context, @NotNull String str);
}
