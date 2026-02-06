package oOOO0O0O.oO0O000;

import io.grpc.ChannelLogger$ChannelLogLevel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import oOOO0O0O.oO00ooOo.C7555OooO0OO;

/* renamed from: oOOO0O0O.oO0O000.OooO0oo  reason: case insensitive filesystem */
public final class C7669OooO0oo implements C7671OooOOOo {
    private final OooO config;
    private final C7555OooO0OO logger;

    public C7669OooO0oo(OooO oooO, C7555OooO0OO oooO0OO) {
        this.config = oooO;
        this.logger = oooO0OO;
    }

    public final void HISPj7KHQ7(OooO0o oooO0o, long j) {
        ArrayList OooO0OO = C7672OooOOo.OooO0OO(oooO0o, this.config.R7N8DF4OVS.DxDJysLV5r.intValue());
        if (OooO0OO.size() >= this.config.R7N8DF4OVS.eyd3OXAZgV.intValue() && OooO0OO.size() != 0) {
            Iterator it2 = OooO0OO.iterator();
            while (it2.hasNext()) {
                C7667OooO0o0 oooO0o0 = (C7667OooO0o0) it2.next();
                if (oooO0o.DxDJysLV5r() < ((double) this.config.DxDJysLV5r.intValue())) {
                    if (oooO0o0.R7N8DF4OVS() >= ((long) this.config.R7N8DF4OVS.DxDJysLV5r.intValue())) {
                        if (oooO0o0.BsUTWEAMAI() > ((double) this.config.R7N8DF4OVS.HISPj7KHQ7.intValue()) / 100.0d) {
                            this.logger.Wja3o2vx62(ChannelLogger$ChannelLogLevel.DEBUG, "FailurePercentage algorithm detected outlier: {0}, failureRate={1}", oooO0o0, Double.valueOf(oooO0o0.BsUTWEAMAI()));
                            if (new Random().nextInt(100) < this.config.R7N8DF4OVS.Wja3o2vx62.intValue()) {
                                oooO0o0.DxDJysLV5r(j);
                            }
                        }
                    }
                } else {
                    return;
                }
            }
        }
    }
}
