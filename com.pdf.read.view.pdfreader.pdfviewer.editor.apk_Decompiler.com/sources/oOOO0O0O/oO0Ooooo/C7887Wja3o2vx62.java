package oOOO0O0O.oO0OOoOo;

import com.ironsource.dc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0OOoOo.Wja3o2vx62  reason: case insensitive filesystem */
public class C7887Wja3o2vx62 extends C7886HISPj7KHQ7 {
    public C7887Wja3o2vx62() {
    }

    public C9574Wja3o2vx62 OooO0o(String str) {
        return DxDJysLV5r().OoooO00(str);
    }

    public List<String> OooO0o0() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry key : DxDJysLV5r().o0000OO0.entrySet()) {
            C9559OooO00o oooO00o = (C9559OooO00o) key.getKey();
            if (!C9559OooO00o.o00O00.equals(oooO00o)) {
                arrayList.add(oooO00o.OooOOOo());
            }
        }
        return arrayList;
    }

    public C9574Wja3o2vx62 OooO0oO(String str, C9574Wja3o2vx62 wja3o2vx62) {
        C9574Wja3o2vx62 OoooO00 = DxDJysLV5r().OoooO00(str);
        return OoooO00 == null ? wja3o2vx62 : OoooO00;
    }

    public void OooO0oo(String str, C9574Wja3o2vx62 wja3o2vx62) {
        C9574Wja3o2vx62 OooO0o = OooO0o(str);
        DxDJysLV5r().o000OO(C9559OooO00o.OooOo0o(str), wja3o2vx62);
        OooO0O0(OooO0o, wja3o2vx62);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", attributes={");
        Iterator<String> it2 = OooO0o0().iterator();
        while (it2.hasNext()) {
            String next = it2.next();
            sb.append(next);
            sb.append(dc.T);
            sb.append(OooO0o(next));
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public C7887Wja3o2vx62(C9556DxDJysLV5r dxDJysLV5r) {
        super(dxDJysLV5r);
    }
}
