package oOOO0O0O.o00O00o0;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00O000.o000oOoO;
import oOOO0O0O.o00O00O.Wja3o2vx62;
import oOOO0O0O.o00O00o.C1942OooO0Oo;
import oOOO0O0O.o00O0OO0.C2089OooOo0o;
import oOOO0O0O.o00O0OoO.C2185OooOOOo;
import oOOO0O0O.o00OO0O.C2250OooOOOo;
import oOOO0O0O.o00OO0o.C2274eyd3OXAZgV;
import oOOO0O0O.o0OOo0OO.SJowARcXwM;
import oOOO0O0O.o0OOoOOO.C4399OooOOO0;
import oOOO0O0O.o0Oo0Oo.C4652eyd3OXAZgV;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;

/* renamed from: oOOO0O0O.o00O00o0.OooOO0o  reason: case insensitive filesystem */
public final /* synthetic */ class C1964OooOO0o implements C5368OooO0o {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C1964OooOO0o(int i) {
        this.o0000OO0 = i;
    }

    public final Object apply(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return new C1942OooO0Oo((Wja3o2vx62) obj);
            case 1:
                return ((C2185OooOOOo) obj).DxDJysLV5r().getClass().getSimpleName();
            case 2:
                return ((C2089OooOo0o) obj).getTrackGroups().Wja3o2vx62();
            case 3:
                return Integer.valueOf(((o000oOoO) obj).eyd3OXAZgV);
            case 4:
                return Long.valueOf(((C2274eyd3OXAZgV) obj).Wja3o2vx62);
            case 5:
                return Long.valueOf(((C2274eyd3OXAZgV) obj).eyd3OXAZgV);
            case 6:
                return (C2250OooOOOo) obj;
            case 7:
                long j = ((C2274eyd3OXAZgV) obj).Wja3o2vx62;
                if (j == C.TIME_UNSET) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 8:
                return new SJowARcXwM((C4652eyd3OXAZgV) obj);
            case 9:
                return (C4399OooOOO0) obj;
            case 10:
                return ((Map) obj).keySet().iterator();
            case 11:
                return Boolean.valueOf(((List) obj).contains(String.class));
            case 12:
                return Boolean.valueOf(((List) obj).contains(Throwable.class));
            default:
                return Arrays.asList(((Constructor) obj).getParameterTypes());
        }
    }
}
