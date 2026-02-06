package com.google.ads.mediation.line;

import android.os.Bundle;
import kotlin.Pair;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LineExtras {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String KEY_ENABLE_AD_SOUND = "enableAdSound";
    private final boolean enableAdSound;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public LineExtras() {
        this(false, 1, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ LineExtras copy$default(LineExtras lineExtras, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = lineExtras.enableAdSound;
        }
        return lineExtras.copy(z);
    }

    @NotNull
    public final Bundle build() {
        return C8258OooOO0.OooO00o(new Pair(KEY_ENABLE_AD_SOUND, Boolean.valueOf(this.enableAdSound)));
    }

    public final boolean component1() {
        return this.enableAdSound;
    }

    @NotNull
    public final LineExtras copy(boolean z) {
        return new LineExtras(z);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LineExtras) && this.enableAdSound == ((LineExtras) obj).enableAdSound;
    }

    public final boolean getEnableAdSound() {
        return this.enableAdSound;
    }

    public int hashCode() {
        return Boolean.hashCode(this.enableAdSound);
    }

    @NotNull
    public String toString() {
        boolean z = this.enableAdSound;
        return "LineExtras(enableAdSound=" + z + ")";
    }

    public LineExtras(boolean z) {
        this.enableAdSound = z;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LineExtras(boolean z, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? false : z);
    }
}
