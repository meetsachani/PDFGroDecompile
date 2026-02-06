package com.ironsource.sdk.controller;

import android.content.Context;
import android.content.Intent;
import com.ironsource.g;
import com.ironsource.h;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public interface k {

    public static final class a implements g {
        @NotNull
        public Intent a() {
            return new Intent("android.intent.action.VIEW");
        }
    }

    public static final class b implements h {
        @NotNull
        public Intent a(@NotNull Context context) {
            C8255OooO0o0.OooOOO0(context, "context");
            return new Intent(context, OpenUrlActivity.class);
        }
    }
}
