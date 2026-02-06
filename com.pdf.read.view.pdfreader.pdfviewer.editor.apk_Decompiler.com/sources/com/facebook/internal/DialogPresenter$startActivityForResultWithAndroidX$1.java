package com.facebook.internal;

import android.content.Context;
import android.content.Intent;
import android.util.Pair;
import oOOO0O0O.Oooo0O0.C0613Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DialogPresenter$startActivityForResultWithAndroidX$1 extends C0613Wja3o2vx62 {
    @NotNull
    public Intent createIntent(@NotNull Context context, @NotNull Intent intent) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(intent, "input");
        return intent;
    }

    @NotNull
    public Pair<Integer, Intent> parseResult(int i, @Nullable Intent intent) {
        Pair<Integer, Intent> create = Pair.create(Integer.valueOf(i), intent);
        C8255OooO0o0.OooOO0o(create, "create(resultCode, intent)");
        return create;
    }
}
