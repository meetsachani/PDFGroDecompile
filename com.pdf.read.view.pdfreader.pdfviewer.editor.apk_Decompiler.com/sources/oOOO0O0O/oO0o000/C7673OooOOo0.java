package oOOO0O0O.oO0O000;

import io.grpc.ChannelLogger$ChannelLogLevel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7555OooO0OO;

/* renamed from: oOOO0O0O.oO0O000.OooOOo0  reason: case insensitive filesystem */
public final class C7673OooOOo0 implements C7671OooOOOo {
    private final OooO config;
    private final C7555OooO0OO logger;

    public C7673OooOOo0(OooO oooO, C7555OooO0OO oooO0OO) {
        C5505OooOOO0.Oooo0oO(oooO.BsUTWEAMAI != null, "success rate ejection config is null");
        this.config = oooO;
        this.logger = oooO0OO;
    }

    public final void HISPj7KHQ7(OooO0o oooO0o, long j) {
        ArrayList OooO0OO = C7672OooOOo.OooO0OO(oooO0o, this.config.BsUTWEAMAI.DxDJysLV5r.intValue());
        if (OooO0OO.size() >= this.config.BsUTWEAMAI.eyd3OXAZgV.intValue() && OooO0OO.size() != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = OooO0OO.iterator();
            while (it2.hasNext()) {
                arrayList.add(Double.valueOf(((C7667OooO0o0) it2.next()).OooO0o0()));
            }
            Iterator it3 = arrayList.iterator();
            double d = 0.0d;
            double d2 = 0.0d;
            while (it3.hasNext()) {
                d2 += ((Double) it3.next()).doubleValue();
            }
            double size = d2 / ((double) arrayList.size());
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                double doubleValue = ((Double) it4.next()).doubleValue() - size;
                d += doubleValue * doubleValue;
            }
            double sqrt = Math.sqrt(d / ((double) arrayList.size()));
            double intValue = size - (((double) (((float) this.config.BsUTWEAMAI.HISPj7KHQ7.intValue()) / 1000.0f)) * sqrt);
            Iterator it5 = OooO0OO.iterator();
            while (it5.hasNext()) {
                C7667OooO0o0 oooO0o0 = (C7667OooO0o0) it5.next();
                if (oooO0o.DxDJysLV5r() < ((double) this.config.DxDJysLV5r.intValue())) {
                    if (oooO0o0.OooO0o0() < intValue) {
                        this.logger.Wja3o2vx62(ChannelLogger$ChannelLogLevel.DEBUG, "SuccessRate algorithm detected outlier: {0}. Parameters: successRate={1}, mean={2}, stdev={3}, requiredSuccessRate={4}", oooO0o0, Double.valueOf(oooO0o0.OooO0o0()), Double.valueOf(size), Double.valueOf(sqrt), Double.valueOf(intValue));
                        if (new Random().nextInt(100) < this.config.BsUTWEAMAI.Wja3o2vx62.intValue()) {
                            oooO0o0.DxDJysLV5r(j);
                        }
                    }
                    long j2 = j;
                } else {
                    return;
                }
            }
        }
    }
}
