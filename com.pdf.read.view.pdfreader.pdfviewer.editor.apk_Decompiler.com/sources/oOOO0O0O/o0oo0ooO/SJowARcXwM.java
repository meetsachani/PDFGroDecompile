package oOOO0O0O.o0OO0Ooo;

import com.five_corp.ad.FiveAdAgeRating;
import com.five_corp.ad.FiveAdFormat;
import com.five_corp.ad.NeedChildDirectedTreatment;
import com.five_corp.ad.NeedGdprNonPersonalizedAdsTreatment;
import java.util.EnumSet;
import java.util.Objects;

public final class SJowARcXwM {
    public FiveAdAgeRating BsUTWEAMAI;
    public NeedChildDirectedTreatment DxDJysLV5r;
    public final String HISPj7KHQ7;
    public int R7N8DF4OVS;
    public boolean Wja3o2vx62 = false;
    public NeedGdprNonPersonalizedAdsTreatment eyd3OXAZgV;

    public SJowARcXwM(String str) {
        EnumSet.noneOf(FiveAdFormat.class);
        this.HISPj7KHQ7 = str;
        this.R7N8DF4OVS = 1;
    }

    public final FiveAdAgeRating HISPj7KHQ7() {
        FiveAdAgeRating fiveAdAgeRating = this.BsUTWEAMAI;
        return fiveAdAgeRating == null ? FiveAdAgeRating.UNSPECIFIED : fiveAdAgeRating;
    }

    public final NeedChildDirectedTreatment Wja3o2vx62() {
        NeedChildDirectedTreatment needChildDirectedTreatment = this.DxDJysLV5r;
        return needChildDirectedTreatment == null ? NeedChildDirectedTreatment.UNSPECIFIED : needChildDirectedTreatment;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SJowARcXwM.class != obj.getClass()) {
            return false;
        }
        SJowARcXwM sJowARcXwM = (SJowARcXwM) obj;
        if (this.Wja3o2vx62 != sJowARcXwM.Wja3o2vx62) {
            return false;
        }
        return Objects.equals(this.HISPj7KHQ7, sJowARcXwM.HISPj7KHQ7);
    }

    public final int hashCode() {
        String str = this.HISPj7KHQ7;
        return ((str != null ? str.hashCode() : 0) * 31) + (this.Wja3o2vx62 ? 1 : 0);
    }
}
