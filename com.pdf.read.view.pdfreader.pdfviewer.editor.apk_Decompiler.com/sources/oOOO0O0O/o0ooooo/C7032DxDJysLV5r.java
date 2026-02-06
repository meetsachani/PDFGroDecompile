package oOOO0O0O.o0oooOo;

import android.content.Context;
import android.content.SharedPreferences;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oooOo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C7032DxDJysLV5r {
    /* access modifiers changed from: private */
    @Nullable
    public static C7032DxDJysLV5r instance;
    @NotNull
    private final SharedPreferences.Editor editor;
    @NotNull
    private final SharedPreferences sharedPreferences;

    public C7032DxDJysLV5r(Context context) {
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("SharedPreferenceUtils", 0);
        C8255OooO0o0.OooOO0o(sharedPreferences2, "getSharedPreferences(...)");
        this.sharedPreferences = sharedPreferences2;
        this.editor = sharedPreferences2.edit();
    }

    public final void DxDJysLV5r(String str) {
        this.editor.putBoolean(str, true);
        this.editor.commit();
    }

    public final boolean eyd3OXAZgV(String str) {
        return this.sharedPreferences.getBoolean(str, false);
    }
}
