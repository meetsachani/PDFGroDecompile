package oOOO0O0O.o0OOoO0O;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.OooOooO.C0501eyd3OXAZgV;
import oOOO0O0O.o0OOo0oO.C4317OooO0o0;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoO0O.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4370eyd3OXAZgV extends C0501eyd3OXAZgV {
    private static final int AMF_TYPE_BOOLEAN = 1;
    private static final int AMF_TYPE_DATE = 11;
    private static final int AMF_TYPE_ECMA_ARRAY = 8;
    private static final int AMF_TYPE_END_MARKER = 9;
    private static final int AMF_TYPE_NUMBER = 0;
    private static final int AMF_TYPE_OBJECT = 3;
    private static final int AMF_TYPE_STRICT_ARRAY = 10;
    private static final int AMF_TYPE_STRING = 2;
    private static final String KEY_DURATION = "duration";
    private static final String KEY_FILE_POSITIONS = "filepositions";
    private static final String KEY_KEY_FRAMES = "keyframes";
    private static final String KEY_TIMES = "times";
    private static final String NAME_METADATA = "onMetaData";
    private long durationUs = C.TIME_UNSET;
    private long[] keyFrameTagPositions = new long[0];
    private long[] keyFrameTimesUs = new long[0];

    public C4370eyd3OXAZgV() {
        super((Object) new C4317OooO0o0(), 6);
    }

    public static HashMap OooOo(C4643OooOoo0 oooOoo0) {
        int OooOo00 = oooOoo0.OooOo00();
        HashMap hashMap = new HashMap(OooOo00);
        for (int i = 0; i < OooOo00; i++) {
            String OooOoO0 = OooOoO0(oooOoo0);
            Serializable OooOo0o = OooOo0o(oooOoo0.OooOOOo(), oooOoo0);
            if (OooOo0o != null) {
                hashMap.put(OooOoO0, OooOo0o);
            }
        }
        return hashMap;
    }

    public static Serializable OooOo0o(int i, C4643OooOoo0 oooOoo0) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(oooOoo0.OooOO0()));
        }
        boolean z = true;
        if (i == 1) {
            if (oooOoo0.OooOOOo() != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        } else if (i == 2) {
            return OooOoO0(oooOoo0);
        } else {
            if (i == 3) {
                HashMap hashMap = new HashMap();
                while (true) {
                    String OooOoO0 = OooOoO0(oooOoo0);
                    int OooOOOo = oooOoo0.OooOOOo();
                    if (OooOOOo == 9) {
                        return hashMap;
                    }
                    Serializable OooOo0o = OooOo0o(OooOOOo, oooOoo0);
                    if (OooOo0o != null) {
                        hashMap.put(OooOoO0, OooOo0o);
                    }
                }
            } else if (i == 8) {
                return OooOo(oooOoo0);
            } else {
                if (i == 10) {
                    int OooOo00 = oooOoo0.OooOo00();
                    ArrayList arrayList = new ArrayList(OooOo00);
                    for (int i2 = 0; i2 < OooOo00; i2++) {
                        Serializable OooOo0o2 = OooOo0o(oooOoo0.OooOOOo(), oooOoo0);
                        if (OooOo0o2 != null) {
                            arrayList.add(OooOo0o2);
                        }
                    }
                    return arrayList;
                } else if (i != 11) {
                    return null;
                } else {
                    Date date = new Date((long) Double.longBitsToDouble(oooOoo0.OooOO0()));
                    oooOoo0.OooOoo0(2);
                    return date;
                }
            }
        }
    }

    public static String OooOoO0(C4643OooOoo0 oooOoo0) {
        int OooOo0O = oooOoo0.OooOo0O();
        int BsUTWEAMAI = oooOoo0.BsUTWEAMAI();
        oooOoo0.OooOoo0(OooOo0O);
        return new String(oooOoo0.DxDJysLV5r(), BsUTWEAMAI, OooOo0O);
    }

    public final long OooOOoo() {
        return this.durationUs;
    }

    public final long[] OooOo0() {
        return this.keyFrameTimesUs;
    }

    public final long[] OooOo00() {
        return this.keyFrameTagPositions;
    }

    public final boolean OooOo0O(long j, C4643OooOoo0 oooOoo0) {
        if (oooOoo0.OooOOOo() != 2 || !NAME_METADATA.equals(OooOoO0(oooOoo0)) || oooOoo0.HISPj7KHQ7() == 0 || oooOoo0.OooOOOo() != 8) {
            return false;
        }
        HashMap OooOo = OooOo(oooOoo0);
        Object obj = OooOo.get("duration");
        if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            if (doubleValue > 0.0d) {
                this.durationUs = (long) (doubleValue * 1000000.0d);
            }
        }
        Object obj2 = OooOo.get(KEY_KEY_FRAMES);
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get(KEY_FILE_POSITIONS);
            Object obj4 = map.get(KEY_TIMES);
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.keyFrameTimesUs = new long[size];
                this.keyFrameTagPositions = new long[size];
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    Object obj5 = list.get(i);
                    Object obj6 = list2.get(i);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.keyFrameTimesUs = new long[0];
                        this.keyFrameTagPositions = new long[0];
                    } else {
                        this.keyFrameTimesUs[i] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                        this.keyFrameTagPositions[i] = ((Double) obj5).longValue();
                        i++;
                    }
                }
                this.keyFrameTimesUs = new long[0];
                this.keyFrameTagPositions = new long[0];
            }
        }
        return false;
    }
}
