package oOOO0O0O.oO0O00o0;

import com.ironsource.ne;
import io.ktor.client.HISPj7KHQ7;
import oOOO0O0O.oO0O0o0O.BsUTWEAMAI;
import oOOO0O0O.oO0O0o0O.C7721HISPj7KHQ7;
import oOOO0O0O.oO0O0o0O.C7724Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0O00o0.OooO0Oo  reason: case insensitive filesystem */
public abstract class C7679OooO0Oo {
    @NotNull
    private static final C7721HISPj7KHQ7 PLUGIN_INSTALLED_LIST = new C7721HISPj7KHQ7("ApplicationPluginRegistry");

    public static final C7721HISPj7KHQ7 HISPj7KHQ7() {
        return PLUGIN_INSTALLED_LIST;
    }

    public static final Object Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7, OooO0OO oooO0OO) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "<this>");
        Object eyd3OXAZgV = eyd3OXAZgV(hISPj7KHQ7, oooO0OO);
        if (eyd3OXAZgV != null) {
            return eyd3OXAZgV;
        }
        throw new IllegalStateException("Plugin " + oooO0OO + " is not installed. Consider using `install(" + oooO0OO.getKey() + ")` in client config first.");
    }

    public static final Object eyd3OXAZgV(HISPj7KHQ7 hISPj7KHQ7, OooO0OO oooO0OO) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "<this>");
        C8255OooO0o0.OooOOO0(oooO0OO, ne.K);
        C7724Wja3o2vx62 wja3o2vx62 = (C7724Wja3o2vx62) ((BsUTWEAMAI) hISPj7KHQ7.eyd3OXAZgV()).DxDJysLV5r(PLUGIN_INSTALLED_LIST);
        if (wja3o2vx62 == null) {
            return null;
        }
        return ((BsUTWEAMAI) wja3o2vx62).DxDJysLV5r(oooO0OO.getKey());
    }
}
