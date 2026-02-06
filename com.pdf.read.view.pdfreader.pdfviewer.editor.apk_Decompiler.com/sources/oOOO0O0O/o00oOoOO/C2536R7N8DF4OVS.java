package oOOO0O0O.o00OoOoo;

import com.ironsource.dc;
import com.mbridge.msdk.foundation.controller.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.HISPj7KHQ7;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.builders.SetBuilder;
import oOOO0O0O.o00OoOOo.C2509HISPj7KHQ7;
import oOOO0O0O.o00OoOOo.C2511SJowARcXwM;
import oOOO0O0O.o00OooO0.C2641eyd3OXAZgV;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0O;

/* renamed from: oOOO0O0O.o00OoOoo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C2536R7N8DF4OVS {
    public final Set DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final Map Wja3o2vx62;
    public final Set eyd3OXAZgV;

    public C2536R7N8DF4OVS(String str, Map map, Set set, Set set2) {
        C8255OooO0o0.OooOOO0(map, "columns");
        C8255OooO0o0.OooOOO0(set, "foreignKeys");
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = map;
        this.eyd3OXAZgV = set;
        this.DxDJysLV5r = set2;
    }

    public static final C2536R7N8DF4OVS HISPj7KHQ7(C2641eyd3OXAZgV eyd3oxazgv, String str) {
        Throwable th;
        Map map;
        Throwable th2;
        Throwable th3;
        Set set;
        String str2 = str;
        C2509HISPj7KHQ7 hISPj7KHQ7 = new C2509HISPj7KHQ7(eyd3oxazgv);
        C2511SJowARcXwM eyd3OXAZgV2 = hISPj7KHQ7.o0000("PRAGMA table_info(`" + str2 + "`)");
        try {
            long j = 0;
            if (!eyd3OXAZgV2.OooO0O0()) {
                map = HISPj7KHQ7.BsUTWEAMAI();
                C3607eyd3OXAZgV.OooO0oo(eyd3OXAZgV2, (Throwable) null);
            } else {
                int OooO0OO = C8252OooO0OO.OooO0OO(eyd3OXAZgV2, "name");
                int OooO0OO2 = C8252OooO0OO.OooO0OO(eyd3OXAZgV2, "type");
                int OooO0OO3 = C8252OooO0OO.OooO0OO(eyd3OXAZgV2, "notnull");
                int OooO0OO4 = C8252OooO0OO.OooO0OO(eyd3OXAZgV2, "pk");
                int OooO0OO5 = C8252OooO0OO.OooO0OO(eyd3OXAZgV2, "dflt_value");
                MapBuilder mapBuilder = new MapBuilder();
                while (true) {
                    String DxDJysLV5r2 = eyd3OXAZgV2.DxDJysLV5r(OooO0OO);
                    mapBuilder.put(DxDJysLV5r2, new C2538eyd3OXAZgV((int) eyd3OXAZgV2.getLong(OooO0OO4), DxDJysLV5r2, eyd3OXAZgV2.DxDJysLV5r(OooO0OO2), eyd3OXAZgV2.isNull(OooO0OO5) ? null : eyd3OXAZgV2.DxDJysLV5r(OooO0OO5), eyd3OXAZgV2.getLong(OooO0OO3) != j, 2));
                    if (!eyd3OXAZgV2.OooO0O0()) {
                        break;
                    }
                    j = 0;
                }
                map = mapBuilder.build();
                C3607eyd3OXAZgV.OooO0oo(eyd3OXAZgV2, (Throwable) null);
            }
            C2511SJowARcXwM eyd3OXAZgV3 = hISPj7KHQ7.o0000("PRAGMA foreign_key_list(`" + str2 + "`)");
            try {
                int OooO0OO6 = C8252OooO0OO.OooO0OO(eyd3OXAZgV3, "id");
                int OooO0OO7 = C8252OooO0OO.OooO0OO(eyd3OXAZgV3, "seq");
                int OooO0OO8 = C8252OooO0OO.OooO0OO(eyd3OXAZgV3, dc.Q);
                int OooO0OO9 = C8252OooO0OO.OooO0OO(eyd3OXAZgV3, "on_delete");
                int OooO0OO10 = C8252OooO0OO.OooO0OO(eyd3OXAZgV3, "on_update");
                List HISPj7KHQ72 = C2537Wja3o2vx62.HISPj7KHQ7(eyd3OXAZgV3);
                eyd3OXAZgV3.reset();
                SetBuilder setBuilder = new SetBuilder();
                while (eyd3OXAZgV3.OooO0O0()) {
                    if (eyd3OXAZgV3.getLong(OooO0OO7) == 0) {
                        int i = (int) eyd3OXAZgV3.getLong(OooO0OO6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int i2 = OooO0OO6;
                        ArrayList arrayList3 = new ArrayList();
                        for (Object next : HISPj7KHQ72) {
                            int i3 = OooO0OO7;
                            List list = HISPj7KHQ72;
                            if (((C2535HISPj7KHQ7) next).Wja3o2vx62() == i) {
                                arrayList3.add(next);
                            }
                            OooO0OO7 = i3;
                            HISPj7KHQ72 = list;
                        }
                        int i4 = OooO0OO7;
                        List list2 = HISPj7KHQ72;
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            C2535HISPj7KHQ7 hISPj7KHQ72 = (C2535HISPj7KHQ7) it2.next();
                            arrayList.add(hISPj7KHQ72.HISPj7KHQ7());
                            arrayList2.add(hISPj7KHQ72.eyd3OXAZgV());
                        }
                        setBuilder.add(new C2534DxDJysLV5r(eyd3OXAZgV3.DxDJysLV5r(OooO0OO8), eyd3OXAZgV3.DxDJysLV5r(OooO0OO9), eyd3OXAZgV3.DxDJysLV5r(OooO0OO10), arrayList, arrayList2));
                        OooO0OO6 = i2;
                        OooO0OO7 = i4;
                        HISPj7KHQ72 = list2;
                    }
                }
                Set build = setBuilder.build();
                C3607eyd3OXAZgV.OooO0oo(eyd3OXAZgV3, (Throwable) null);
                C2511SJowARcXwM eyd3OXAZgV4 = hISPj7KHQ7.o0000("PRAGMA index_list(`" + str2 + "`)");
                try {
                    int OooO0OO11 = C8252OooO0OO.OooO0OO(eyd3OXAZgV4, "name");
                    int OooO0OO12 = C8252OooO0OO.OooO0OO(eyd3OXAZgV4, "origin");
                    int OooO0OO13 = C8252OooO0OO.OooO0OO(eyd3OXAZgV4, "unique");
                    if (OooO0OO11 != -1 && OooO0OO12 != -1 && OooO0OO13 != -1) {
                        SetBuilder setBuilder2 = new SetBuilder();
                        while (true) {
                            if (!eyd3OXAZgV4.OooO0O0()) {
                                Set build2 = setBuilder2.build();
                                C3607eyd3OXAZgV.OooO0oo(eyd3OXAZgV4, (Throwable) null);
                                set = build2;
                                break;
                            } else if (a.q.equals(eyd3OXAZgV4.DxDJysLV5r(OooO0OO12))) {
                                C2533BsUTWEAMAI Wja3o2vx622 = C2537Wja3o2vx62.Wja3o2vx62(hISPj7KHQ7, eyd3OXAZgV4.DxDJysLV5r(OooO0OO11), eyd3OXAZgV4.getLong(OooO0OO13) == 1);
                                if (Wja3o2vx622 == null) {
                                    C3607eyd3OXAZgV.OooO0oo(eyd3OXAZgV4, (Throwable) null);
                                    set = null;
                                    break;
                                }
                                setBuilder2.add(Wja3o2vx622);
                            }
                        }
                    } else {
                        C3607eyd3OXAZgV.OooO0oo(eyd3OXAZgV4, (Throwable) null);
                        set = null;
                    }
                    return new C2536R7N8DF4OVS(str2, map, build, set);
                } catch (Throwable th4) {
                    Throwable th5 = th4;
                    C3607eyd3OXAZgV.OooO0oo(eyd3OXAZgV4, th3);
                    throw th5;
                }
            } catch (Throwable th6) {
                Throwable th7 = th6;
                C3607eyd3OXAZgV.OooO0oo(eyd3OXAZgV3, th2);
                throw th7;
            }
        } catch (Throwable th8) {
            Throwable th9 = th8;
            C3607eyd3OXAZgV.OooO0oo(eyd3OXAZgV2, th);
            throw th9;
        }
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2536R7N8DF4OVS) {
            C2536R7N8DF4OVS r7n8df4ovs = (C2536R7N8DF4OVS) obj;
            if (C8255OooO0o0.OooO0o(this.HISPj7KHQ7, r7n8df4ovs.HISPj7KHQ7) && C8255OooO0o0.OooO0o(this.Wja3o2vx62, r7n8df4ovs.Wja3o2vx62) && C8255OooO0o0.OooO0o(this.eyd3OXAZgV, r7n8df4ovs.eyd3OXAZgV)) {
                Set set2 = this.DxDJysLV5r;
                if (set2 == null || (set = r7n8df4ovs.DxDJysLV5r) == null) {
                    return true;
                }
                return C8255OooO0o0.OooO0o(set2, set);
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.Wja3o2vx62.hashCode();
        return this.eyd3OXAZgV.hashCode() + ((hashCode + (this.HISPj7KHQ7.hashCode() * 31)) * 31);
    }

    public final String toString() {
        Collection collection;
        StringBuilder sb = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb.append(this.HISPj7KHQ7);
        sb.append("',\n            |    columns = {");
        sb.append(C8255OooO0o0.OooOoo0(OooOO0.o0000o0o(this.Wja3o2vx62.values(), new OyIbF7L6XB(10))));
        sb.append("\n            |    foreignKeys = {");
        sb.append(C8255OooO0o0.OooOoo0(this.eyd3OXAZgV));
        sb.append("\n            |    indices = {");
        Set set = this.DxDJysLV5r;
        if (set == null || (collection = OooOO0.o0000o0o(set, new OyIbF7L6XB(11))) == null) {
            collection = EmptyList.INSTANCE;
        }
        sb.append(C8255OooO0o0.OooOoo0(collection));
        sb.append("\n            |}\n        ");
        return OooOO0O.Oooooo(sb.toString());
    }
}
