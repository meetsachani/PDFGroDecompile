package oOOO0O0O.oO00oO0;

import java.util.Map;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.Oooo0;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
public final class OooO {
    @NotNull
    public static final C7443OooO0oo Companion = new C7443OooO0oo((C8263OyIbF7L6XB) null);
    @Nullable
    private final Map<String, OooO0O0> cacheableReplacements;
    @Nullable
    private final Map<String, String> normalReplacements;

    public OooO() {
        this((Map) null, (Map) null, 3, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ OooO copy$default(OooO oooO, Map<String, String> map, Map<String, OooO0O0> map2, int i, Object obj) {
        if ((i & 1) != 0) {
            map = oooO.normalReplacements;
        }
        if ((i & 2) != 0) {
            map2 = oooO.cacheableReplacements;
        }
        return oooO.copy(map, map2);
    }

    public static /* synthetic */ void getCacheableReplacements$annotations() {
    }

    public static /* synthetic */ void getNormalReplacements$annotations() {
    }

    public static final void write$Self(@NotNull OooO oooO, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(oooO, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || oooO.normalReplacements != null) {
            o00O0O o00o0o = o00O0O.HISPj7KHQ7;
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, new Oooo0(o00o0o, o00o0o), oooO.normalReplacements);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || oooO.cacheableReplacements != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, new Oooo0(o00O0O.HISPj7KHQ7, OyIbF7L6XB.INSTANCE), oooO.cacheableReplacements);
        }
    }

    @Nullable
    public final Map<String, String> component1() {
        return this.normalReplacements;
    }

    @Nullable
    public final Map<String, OooO0O0> component2() {
        return this.cacheableReplacements;
    }

    @NotNull
    public final OooO copy(@Nullable Map<String, String> map, @Nullable Map<String, OooO0O0> map2) {
        return new OooO(map, map2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO)) {
            return false;
        }
        OooO oooO = (OooO) obj;
        return C8255OooO0o0.OooO0o(this.normalReplacements, oooO.normalReplacements) && C8255OooO0o0.OooO0o(this.cacheableReplacements, oooO.cacheableReplacements);
    }

    @Nullable
    public final Map<String, OooO0O0> getCacheableReplacements() {
        return this.cacheableReplacements;
    }

    @Nullable
    public final Map<String, String> getNormalReplacements() {
        return this.normalReplacements;
    }

    public int hashCode() {
        Map<String, String> map = this.normalReplacements;
        int i = 0;
        int hashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, OooO0O0> map2 = this.cacheableReplacements;
        if (map2 != null) {
            i = map2.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("TemplateSettings(normalReplacements=");
        sb.append(this.normalReplacements);
        sb.append(", cacheableReplacements=");
        return C3038OoooO.OooO0oO(sb, this.cacheableReplacements, ')');
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ OooO(int i, Map map, Map map2, C8698Oooooo oooooo) {
        if ((i & 1) == 0) {
            this.normalReplacements = null;
        } else {
            this.normalReplacements = map;
        }
        if ((i & 2) == 0) {
            this.cacheableReplacements = null;
        } else {
            this.cacheableReplacements = map2;
        }
    }

    public OooO(@Nullable Map<String, String> map, @Nullable Map<String, OooO0O0> map2) {
        this.normalReplacements = map;
        this.cacheableReplacements = map2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OooO(Map map, Map map2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : map, (i & 2) != 0 ? null : map2);
    }
}
