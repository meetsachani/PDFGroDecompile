package oOOO0O0O.Ooooo00;

import androidx.compose.animation.core.SJowARcXwM;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o000Ooo.C1481BsUTWEAMAI;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;

/* renamed from: oOOO0O0O.Ooooo00.OoooOOo  reason: case insensitive filesystem */
public abstract class C0879OoooOOo {
    private static final float DpVisibilityThreshold = 0.1f;
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final float PxVisibilityThreshold = 0.5f;
    private static final DxDJysLV5r rectVisibilityThreshold = new DxDJysLV5r(PxVisibilityThreshold, PxVisibilityThreshold, PxVisibilityThreshold, PxVisibilityThreshold);
    private static final Map<Oooo0, Float> visibilityThresholdMap;

    static {
        Float valueOf = Float.valueOf(PxVisibilityThreshold);
        Oooo0 eyd3OXAZgV = SJowARcXwM.eyd3OXAZgV();
        Float valueOf2 = Float.valueOf(1.0f);
        Pair pair = new Pair(eyd3OXAZgV, valueOf2);
        Pair pair2 = new Pair(SJowARcXwM.OooO00o(), valueOf2);
        int i = C1492cWbN6pumKk.HISPj7KHQ7;
        Pair pair3 = new Pair(SJowARcXwM.OyIbF7L6XB(), valueOf2);
        Pair pair4 = new Pair(SJowARcXwM.Wja3o2vx62(), Float.valueOf(0.01f));
        Pair pair5 = new Pair(SJowARcXwM.DxDJysLV5r(), valueOf);
        int i2 = R7N8DF4OVS.HISPj7KHQ7;
        Pair pair6 = new Pair(SJowARcXwM.cWbN6pumKk(), valueOf);
        int i3 = eyd3OXAZgV.HISPj7KHQ7;
        Pair pair7 = new Pair(SJowARcXwM.SJowARcXwM(), valueOf);
        Pair pair8 = new Pair(SJowARcXwM.BsUTWEAMAI(), Float.valueOf(0.1f));
        int i4 = C1481BsUTWEAMAI.HISPj7KHQ7;
        visibilityThresholdMap = HISPj7KHQ7.SJowARcXwM(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, new Pair(SJowARcXwM.R7N8DF4OVS(), Float.valueOf(0.1f)));
    }

    public static final DxDJysLV5r HISPj7KHQ7() {
        return rectVisibilityThreshold;
    }

    public static final Map Wja3o2vx62() {
        return visibilityThresholdMap;
    }
}
