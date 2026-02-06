package oOOO0O0O.oO00oO0;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
public final class OooO0o {
    @NotNull
    public static final C7441OooO0o0 Companion = new C7441OooO0o0((C8263OyIbF7L6XB) null);
    @Nullable
    private final SJowARcXwM adMarkup;
    @Nullable
    private final String placementReferenceId;

    public OooO0o() {
        this((String) null, (SJowARcXwM) null, 3, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ OooO0o copy$default(OooO0o oooO0o, String str, SJowARcXwM sJowARcXwM, int i, Object obj) {
        if ((i & 1) != 0) {
            str = oooO0o.placementReferenceId;
        }
        if ((i & 2) != 0) {
            sJowARcXwM = oooO0o.adMarkup;
        }
        return oooO0o.copy(str, sJowARcXwM);
    }

    public static /* synthetic */ void getAdMarkup$annotations() {
    }

    public static /* synthetic */ void getPlacementReferenceId$annotations() {
    }

    public static final void write$Self(@NotNull OooO0o oooO0o, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(oooO0o, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || oooO0o.placementReferenceId != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, o00O0O.HISPj7KHQ7, oooO0o.placementReferenceId);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || oooO0o.adMarkup != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, R7N8DF4OVS.INSTANCE, oooO0o.adMarkup);
        }
    }

    @Nullable
    public final String component1() {
        return this.placementReferenceId;
    }

    @Nullable
    public final SJowARcXwM component2() {
        return this.adMarkup;
    }

    @NotNull
    public final OooO0o copy(@Nullable String str, @Nullable SJowARcXwM sJowARcXwM) {
        return new OooO0o(str, sJowARcXwM);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO0o)) {
            return false;
        }
        OooO0o oooO0o = (OooO0o) obj;
        return C8255OooO0o0.OooO0o(this.placementReferenceId, oooO0o.placementReferenceId) && C8255OooO0o0.OooO0o(this.adMarkup, oooO0o.adMarkup);
    }

    @Nullable
    public final SJowARcXwM getAdMarkup() {
        return this.adMarkup;
    }

    @Nullable
    public final String getPlacementReferenceId() {
        return this.placementReferenceId;
    }

    public int hashCode() {
        String str = this.placementReferenceId;
        int i = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        SJowARcXwM sJowARcXwM = this.adMarkup;
        if (sJowARcXwM != null) {
            i = sJowARcXwM.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        return "PlacementAdUnit(placementReferenceId=" + this.placementReferenceId + ", adMarkup=" + this.adMarkup + ')';
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ OooO0o(int i, String str, SJowARcXwM sJowARcXwM, C8698Oooooo oooooo) {
        if ((i & 1) == 0) {
            this.placementReferenceId = null;
        } else {
            this.placementReferenceId = str;
        }
        if ((i & 2) == 0) {
            this.adMarkup = null;
        } else {
            this.adMarkup = sJowARcXwM;
        }
    }

    public OooO0o(@Nullable String str, @Nullable SJowARcXwM sJowARcXwM) {
        this.placementReferenceId = str;
        this.adMarkup = sJowARcXwM;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OooO0o(String str, SJowARcXwM sJowARcXwM, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : sJowARcXwM);
    }
}
