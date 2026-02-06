package oOOO0O0O.o0OOoOo;

import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;

/* renamed from: oOOO0O0O.o0OOoOo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C4450cWbN6pumKk implements C4443Oooo00o {
    private static final int DESCRIPTOR_TAG_CAPTION_SERVICE = 134;
    private final List<Oooo000> closedCaptionFormats;
    private final int flags;

    public C4450cWbN6pumKk(int i) {
        ImmutableList of = ImmutableList.of();
        this.flags = i;
        this.closedCaptionFormats = of;
    }

    public final C4444Oooo0O0 HISPj7KHQ7(int i, R7N8DF4OVS r7n8df4ovs) {
        if (i != 2) {
            String str = (String) r7n8df4ovs.o0000OO;
            if (i == 3 || i == 4) {
                return new C4427OooOOo0(new C4422OooOOO(str));
            }
            if (i == 21) {
                return new C4427OooOOo0(new C4421OooOO0o());
            }
            if (i != 27) {
                if (i == 36) {
                    return new C4427OooOOo0(new C4420OooOO0O(new C4434OooOoO(Wja3o2vx62(r7n8df4ovs))));
                }
                if (i == 89) {
                    return new C4427OooOOo0(new C4446OyIbF7L6XB((List) r7n8df4ovs.o0000OOO));
                }
                if (i != 138) {
                    if (i == 172) {
                        return new C4427OooOOo0(new C4408DxDJysLV5r(str));
                    }
                    if (i == 257) {
                        return new C4435OooOoO0(new C4425OooOOOo("application/vnd.dvb.ait"));
                    }
                    if (i != 134) {
                        if (i != 135) {
                            switch (i) {
                                case 15:
                                    if (eyd3OXAZgV(2)) {
                                        return null;
                                    }
                                    return new C4427OooOOo0(new C4447R7N8DF4OVS(false, str));
                                case 16:
                                    return new C4427OooOOo0(new C4415OooO0o(new C4445Oooo0OO(Wja3o2vx62(r7n8df4ovs))));
                                case 17:
                                    if (eyd3OXAZgV(2)) {
                                        return null;
                                    }
                                    return new C4427OooOOo0(new C4423OooOOO0(str));
                                default:
                                    switch (i) {
                                        case 128:
                                            break;
                                        case 129:
                                            break;
                                        case 130:
                                            if (!eyd3OXAZgV(64)) {
                                                return null;
                                            }
                                            break;
                                        default:
                                            return null;
                                    }
                            }
                        }
                        return new C4427OooOOo0(new C4449Wja3o2vx62(str));
                    } else if (eyd3OXAZgV(16)) {
                        return null;
                    } else {
                        return new C4435OooOoO0(new C4425OooOOOo(MimeTypes.APPLICATION_SCTE35));
                    }
                }
                return new C4427OooOOo0(new C4448SJowARcXwM(str));
            } else if (eyd3OXAZgV(4)) {
                return null;
            } else {
                return new C4427OooOOo0(new C4410OooO(new C4434OooOoO(Wja3o2vx62(r7n8df4ovs)), eyd3OXAZgV(1), eyd3OXAZgV(8)));
            }
        }
        return new C4427OooOOo0(new C4413OooO0OO(new C4445Oooo0OO(Wja3o2vx62(r7n8df4ovs))));
    }

    public final List Wja3o2vx62(R7N8DF4OVS r7n8df4ovs) {
        ArrayList arrayList;
        String str;
        int i;
        List list;
        if (eyd3OXAZgV(32)) {
            return this.closedCaptionFormats;
        }
        C4643OooOoo0 oooOoo0 = new C4643OooOoo0((byte[]) r7n8df4ovs.o0000OOo);
        List<Oooo000> list2 = this.closedCaptionFormats;
        while (oooOoo0.HISPj7KHQ7() > 0) {
            int OooOOOo = oooOoo0.OooOOOo();
            int BsUTWEAMAI = oooOoo0.BsUTWEAMAI() + oooOoo0.OooOOOo();
            if (OooOOOo == 134) {
                ArrayList arrayList2 = new ArrayList();
                int OooOOOo2 = oooOoo0.OooOOOo() & 31;
                for (int i2 = 0; i2 < OooOOOo2; i2++) {
                    String OooOOO = oooOoo0.OooOOO(3, C5391OyIbF7L6XB.eyd3OXAZgV);
                    int OooOOOo3 = oooOoo0.OooOOOo();
                    boolean z = (OooOOOo3 & 128) != 0;
                    if (z) {
                        i = OooOOOo3 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i = 1;
                    }
                    byte OooOOOo4 = (byte) oooOoo0.OooOOOo();
                    oooOoo0.OooOoo0(1);
                    if (z) {
                        list = Collections.singletonList((OooOOOo4 & 64) != 0 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    C4166OooOooo oooOooo = new C4166OooOooo();
                    oooOooo.OoooOO0(str);
                    oooOooo.Oooo0o0(OooOOO);
                    oooOooo.OooOo0O(i);
                    oooOooo.Oooo0O0(list);
                    arrayList2.add(new Oooo000(oooOooo));
                }
                arrayList = arrayList2;
            } else {
                arrayList = list2;
            }
            oooOoo0.OooOoOO(BsUTWEAMAI);
            list2 = arrayList;
        }
        return list2;
    }

    public final boolean eyd3OXAZgV(int i) {
        return (i & this.flags) != 0;
    }
}
