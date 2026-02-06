package oOOO0O0O.o00O0o0o;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.OooOooO.C0501eyd3OXAZgV;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O0OoO.C2181OooOO0o;

/* renamed from: oOOO0O0O.o00O0o0o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C2235eyd3OXAZgV extends C0501eyd3OXAZgV {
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

    public C2235eyd3OXAZgV() {
        super((Object) new C2181OooOO0o(), 3);
    }

    public static HashMap OooOo(C1913OooOOOo oooOOOo) {
        int OooOo0O = oooOOOo.OooOo0O();
        HashMap hashMap = new HashMap(OooOo0O);
        for (int i = 0; i < OooOo0O; i++) {
            String OooOoO0 = OooOoO0(oooOOOo);
            Serializable OooOo0o = OooOo0o(oooOOOo.OooOOo(), oooOOOo);
            if (OooOo0o != null) {
                hashMap.put(OooOoO0, OooOo0o);
            }
        }
        return hashMap;
    }

    public static Serializable OooOo0o(int i, C1913OooOOOo oooOOOo) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(oooOOOo.OooOO0o()));
        }
        boolean z = true;
        if (i == 1) {
            if (oooOOOo.OooOOo() != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        } else if (i == 2) {
            return OooOoO0(oooOOOo);
        } else {
            if (i == 3) {
                HashMap hashMap = new HashMap();
                while (true) {
                    String OooOoO0 = OooOoO0(oooOOOo);
                    int OooOOo = oooOOOo.OooOOo();
                    if (OooOOo == 9) {
                        return hashMap;
                    }
                    Serializable OooOo0o = OooOo0o(OooOOo, oooOOOo);
                    if (OooOo0o != null) {
                        hashMap.put(OooOoO0, OooOo0o);
                    }
                }
            } else if (i == 8) {
                return OooOo(oooOOOo);
            } else {
                if (i == 10) {
                    int OooOo0O = oooOOOo.OooOo0O();
                    ArrayList arrayList = new ArrayList(OooOo0O);
                    for (int i2 = 0; i2 < OooOo0O; i2++) {
                        Serializable OooOo0o2 = OooOo0o(oooOOOo.OooOOo(), oooOOOo);
                        if (OooOo0o2 != null) {
                            arrayList.add(OooOo0o2);
                        }
                    }
                    return arrayList;
                } else if (i != 11) {
                    return null;
                } else {
                    Date date = new Date((long) Double.longBitsToDouble(oooOOOo.OooOO0o()));
                    oooOOOo.OooOooo(2);
                    return date;
                }
            }
        }
    }

    public static String OooOoO0(C1913OooOOOo oooOOOo) {
        int OooOo = oooOOOo.OooOo();
        int BsUTWEAMAI = oooOOOo.BsUTWEAMAI();
        oooOOOo.OooOooo(OooOo);
        return new String(oooOOOo.DxDJysLV5r(), BsUTWEAMAI, OooOo);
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

    public final boolean OooOo0O(long j, C1913OooOOOo oooOOOo) {
        if (oooOOOo.OooOOo() != 2 || !NAME_METADATA.equals(OooOoO0(oooOOOo)) || oooOOOo.HISPj7KHQ7() == 0 || oooOOOo.OooOOo() != 8) {
            return false;
        }
        HashMap OooOo = OooOo(oooOOOo);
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
