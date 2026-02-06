package oOOO0O0O.o0oOoOOo;

import android.content.Context;
import android.content.SharedPreferences;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oOoOOo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C6377DxDJysLV5r {
    /* access modifiers changed from: private */
    @Nullable
    public static C6377DxDJysLV5r instance;
    @NotNull
    private final SharedPreferences.Editor editor;
    @NotNull
    private final SharedPreferences sharedPreferences;

    public C6377DxDJysLV5r(Context context) {
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("SharedPreferenceUtils", 0);
        this.sharedPreferences = sharedPreferences2;
        this.editor = sharedPreferences2.edit();
    }

    public final void BsUTWEAMAI(String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        this.editor.putBoolean(str, true);
        this.editor.commit();
    }

    public final int DxDJysLV5r(String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        return this.sharedPreferences.getInt(str, 0);
    }

    public final void R7N8DF4OVS(int i, String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        this.editor.putInt(str, i);
        this.editor.commit();
    }

    public final boolean eyd3OXAZgV(String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        return this.sharedPreferences.getBoolean(str, false);
    }
}
