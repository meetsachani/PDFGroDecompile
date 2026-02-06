package com.vungle.ads.internal.load;

import com.vungle.ads.internal.model.BidPayload;
import java.io.Serializable;
import oOOO0O0O.oO00oO0.o0000O00;
import oOOO0O0O.oO0OOOo0.C7848OoooOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AdRequest implements Serializable {
    @Nullable
    private final BidPayload adMarkup;
    @NotNull
    private final o0000O00 placement;
    @Nullable
    private final C7848OoooOOO requestAdSize;

    public AdRequest(@NotNull o0000O00 o0000o00, @Nullable BidPayload bidPayload, @Nullable C7848OoooOOO ooooOOO) {
        C8255OooO0o0.OooOOO0(o0000o00, "placement");
        this.placement = o0000o00;
        this.adMarkup = bidPayload;
        this.requestAdSize = ooooOOO;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (AdRequest.class.equals(obj.getClass())) {
                AdRequest adRequest = (AdRequest) obj;
                if (!C8255OooO0o0.OooO0o(this.placement.getReferenceId(), adRequest.placement.getReferenceId()) || !C8255OooO0o0.OooO0o(this.requestAdSize, adRequest.requestAdSize)) {
                    return false;
                }
                BidPayload bidPayload = this.adMarkup;
                BidPayload bidPayload2 = adRequest.adMarkup;
                return bidPayload != null ? C8255OooO0o0.OooO0o(bidPayload, bidPayload2) : bidPayload2 == null;
            }
        }
        return false;
    }

    @Nullable
    public final BidPayload getAdMarkup() {
        return this.adMarkup;
    }

    @NotNull
    public final o0000O00 getPlacement() {
        return this.placement;
    }

    @Nullable
    public final C7848OoooOOO getRequestAdSize() {
        return this.requestAdSize;
    }

    public int hashCode() {
        int hashCode = this.placement.getReferenceId().hashCode() * 31;
        C7848OoooOOO ooooOOO = this.requestAdSize;
        int i = 0;
        int hashCode2 = (hashCode + (ooooOOO != null ? ooooOOO.hashCode() : 0)) * 31;
        BidPayload bidPayload = this.adMarkup;
        if (bidPayload != null) {
            i = bidPayload.hashCode();
        }
        return hashCode2 + i;
    }

    @NotNull
    public String toString() {
        return "AdRequest{placementId='" + this.placement.getReferenceId() + "', adMarkup=" + this.adMarkup + ", requestAdSize=" + this.requestAdSize + '}';
    }
}
