package oOOO0O0O.o00OOooo;

import android.adservices.adselection.AdSelectionConfig;
import android.adservices.common.AdTechIdentifier;
import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo000.Wja3o2vx62;
import oOOO0O0O.o00Oo000.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00OOooo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2345HISPj7KHQ7 {
    private static final C2345HISPj7KHQ7 EMPTY;
    private final Wja3o2vx62 adSelectionSignals;
    private final List<eyd3OXAZgV> customAudienceBuyers;
    private final Uri decisionLogicUri;
    private final Map<eyd3OXAZgV, Wja3o2vx62> perBuyerSignals;
    private final eyd3OXAZgV seller;
    private final Wja3o2vx62 sellerSignals;
    private final Uri trustedScoringSignalsUri;

    static {
        eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV();
        Uri uri = Uri.EMPTY;
        C8255OooO0o0.OooOO0o(uri, "EMPTY");
        EMPTY = new C2345HISPj7KHQ7(eyd3oxazgv, uri, EmptyList.INSTANCE, new Wja3o2vx62(), new Wja3o2vx62(), HISPj7KHQ7.BsUTWEAMAI(), uri);
    }

    public C2345HISPj7KHQ7(eyd3OXAZgV eyd3oxazgv, Uri uri, List list, Wja3o2vx62 wja3o2vx62, Wja3o2vx62 wja3o2vx622, Map map, Uri uri2) {
        C8255OooO0o0.OooOOO0(list, "customAudienceBuyers");
        this.seller = eyd3oxazgv;
        this.decisionLogicUri = uri;
        this.customAudienceBuyers = list;
        this.adSelectionSignals = wja3o2vx62;
        this.sellerSignals = wja3o2vx622;
        this.perBuyerSignals = map;
        this.trustedScoringSignalsUri = uri2;
    }

    public final AdSelectionConfig HISPj7KHQ7() {
        AdSelectionConfig.Builder BsUTWEAMAI = oOOO0O0O.o.Wja3o2vx62.DxDJysLV5r().setAdSelectionSignals(this.adSelectionSignals.HISPj7KHQ7());
        List<eyd3OXAZgV> list = this.customAudienceBuyers;
        ArrayList arrayList = new ArrayList();
        for (eyd3OXAZgV HISPj7KHQ7 : list) {
            arrayList.add(HISPj7KHQ7.HISPj7KHQ7());
        }
        AdSelectionConfig.Builder R7N8DF4OVS = BsUTWEAMAI.setCustomAudienceBuyers(arrayList).setDecisionLogicUri(this.decisionLogicUri).setSeller(this.seller.HISPj7KHQ7());
        Map<eyd3OXAZgV, Wja3o2vx62> map = this.perBuyerSignals;
        HashMap hashMap = new HashMap();
        for (eyd3OXAZgV next : map.keySet()) {
            AdTechIdentifier HISPj7KHQ72 = next.HISPj7KHQ7();
            Wja3o2vx62 wja3o2vx62 = map.get(next);
            hashMap.put(HISPj7KHQ72, wja3o2vx62 != null ? wja3o2vx62.HISPj7KHQ7() : null);
        }
        AdSelectionConfig OooO00o = R7N8DF4OVS.setPerBuyerSignals(hashMap).setSellerSignals(this.sellerSignals.HISPj7KHQ7()).setTrustedScoringSignalsUri(this.trustedScoringSignalsUri).build();
        C8255OooO0o0.OooOO0o(OooO00o, "Builder()\n            .s…Uri)\n            .build()");
        return OooO00o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2345HISPj7KHQ7)) {
            return false;
        }
        C2345HISPj7KHQ7 hISPj7KHQ7 = (C2345HISPj7KHQ7) obj;
        return C8255OooO0o0.OooO0o(this.seller, hISPj7KHQ7.seller) && C8255OooO0o0.OooO0o(this.decisionLogicUri, hISPj7KHQ7.decisionLogicUri) && C8255OooO0o0.OooO0o(this.customAudienceBuyers, hISPj7KHQ7.customAudienceBuyers) && C8255OooO0o0.OooO0o(this.adSelectionSignals, hISPj7KHQ7.adSelectionSignals) && C8255OooO0o0.OooO0o(this.sellerSignals, hISPj7KHQ7.sellerSignals) && C8255OooO0o0.OooO0o(this.perBuyerSignals, hISPj7KHQ7.perBuyerSignals) && C8255OooO0o0.OooO0o(this.trustedScoringSignalsUri, hISPj7KHQ7.trustedScoringSignalsUri);
    }

    public final int hashCode() {
        int BsUTWEAMAI = C0810OooO0o.BsUTWEAMAI((this.decisionLogicUri.hashCode() + (this.seller.hashCode() * 31)) * 31, 31, this.customAudienceBuyers);
        int hashCode = this.sellerSignals.hashCode();
        int hashCode2 = this.perBuyerSignals.hashCode();
        return this.trustedScoringSignalsUri.hashCode() + ((hashCode2 + ((hashCode + ((this.adSelectionSignals.hashCode() + BsUTWEAMAI) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AdSelectionConfig: seller=" + this.seller + ", decisionLogicUri='" + this.decisionLogicUri + "', customAudienceBuyers=" + this.customAudienceBuyers + ", adSelectionSignals=" + this.adSelectionSignals + ", sellerSignals=" + this.sellerSignals + ", perBuyerSignals=" + this.perBuyerSignals + ", trustedScoringSignalsUri=" + this.trustedScoringSignalsUri;
    }
}
