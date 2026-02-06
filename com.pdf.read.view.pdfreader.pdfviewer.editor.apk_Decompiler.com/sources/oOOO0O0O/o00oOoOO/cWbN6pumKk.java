package oOOO0O0O.o00OOooo;

import android.adservices.adselection.GetAdSelectionDataOutcome;
import com.ironsource.qt;
import java.util.Arrays;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class cWbN6pumKk {
    private final byte[] adSelectionData;
    private final long adSelectionId;

    public cWbN6pumKk(GetAdSelectionDataOutcome getAdSelectionDataOutcome) {
        C8255OooO0o0.OooOOO0(getAdSelectionDataOutcome, qt.n);
        long HISPj7KHQ7 = getAdSelectionDataOutcome.getAdSelectionId();
        byte[] OooO0O0 = getAdSelectionDataOutcome.getAdSelectionData();
        this.adSelectionId = HISPj7KHQ7;
        this.adSelectionData = OooO0O0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cWbN6pumKk)) {
            return false;
        }
        cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) obj;
        return this.adSelectionId == cwbn6pumkk.adSelectionId && Arrays.equals(this.adSelectionData, cwbn6pumkk.adSelectionData);
    }

    public final int hashCode() {
        int hashCode = Long.hashCode(this.adSelectionId) * 31;
        byte[] bArr = this.adSelectionData;
        return hashCode + (bArr != null ? bArr.hashCode() : 0);
    }

    public final String toString() {
        return "GetAdSelectionDataOutcome: adSelectionId=" + this.adSelectionId + ", adSelectionData=" + this.adSelectionData;
    }
}
