package oOOO0O0O.oO0OOOo0;

import android.content.Context;
import com.ironsource.d9;
import oOOO0O0O.oO0OOO0O.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0OOOo0.OooOOOo  reason: case insensitive filesystem */
public final class C7820OooOOOo extends OooO {
    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7820OooOOOo(Context context, String str, eyd3OXAZgV eyd3oxazgv, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(context, str, (i & 4) != 0 ? new eyd3OXAZgV() : eyd3oxazgv);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7820OooOOOo(@NotNull Context context, @NotNull String str, @NotNull eyd3OXAZgV eyd3oxazgv) {
        super(context, str, eyd3oxazgv);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, d9.j);
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "adConfig");
    }

    @NotNull
    public OooOO0O constructAdInternal$vungle_ads_release(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return new OooOO0O(context);
    }
}
