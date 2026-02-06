package oOOO0O0O.oOOOOooO;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import oOOO0O0O.oO00ooOO.C7546HISPj7KHQ7;
import oOOO0O0O.oOOOOoo.C9322OooO0OO;
import oOOO0O0O.oOo000Oo.C9740Wja3o2vx62;
import oOOO0O0O.oOo000Oo.C9741cWbN6pumKk;
import zendesk.core.AuthenticationType;

public final class o0000O0 implements C9485OooOoo {
    private final C9322OooO0OO authenticationProvider;
    private final C9506OoooOoO blipsProvider;
    private final C9513Oooooo metadata;
    private final o0000O0O requestService;
    private final C9488OooOooo requestSessionCache;
    /* access modifiers changed from: private */
    public final Oooo000 requestStorage;
    private final C9539o0ooOoO settingsProvider;
    private final C9530o0000Oo0 zendeskTracker;

    public o0000O0(C9539o0ooOoO o0ooooo, o0000O0O o0000o0o, C9322OooO0OO oooO0OO, Oooo000 oooo000, C9488OooOooo oooOooo, C9530o0000Oo0 o0000oo0, C9513Oooooo oooooo, C9506OoooOoO ooooOoO) {
        this.settingsProvider = o0ooooo;
        this.requestService = o0000o0o;
        this.authenticationProvider = oooO0OO;
        this.requestStorage = oooo000;
        this.requestSessionCache = oooOooo;
        this.zendeskTracker = o0000oo0;
        this.metadata = oooooo;
        this.blipsProvider = ooooOoO;
    }

    public static C9490Oooo00O DxDJysLV5r(ArrayList arrayList) {
        HashMap hashMap = new HashMap(arrayList.size());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C9482OooOoO oooOoO = (C9482OooOoO) it2.next();
            int Wja3o2vx62 = oooOoO.Wja3o2vx62();
            if (Wja3o2vx62 != 0) {
                hashMap.put(oooOoO.HISPj7KHQ7(), Integer.valueOf(Wja3o2vx62));
            }
        }
        return new C9490Oooo00O(hashMap);
    }

    public static void Wja3o2vx62(o0000O0 o0000o0, AuthenticationType authenticationType, C9741cWbN6pumKk cwbn6pumkk) {
        o0000o0.getClass();
        String str = null;
        if (C7545DxDJysLV5r.eyd3OXAZgV((String) null)) {
            str = "new,open,pending,hold,solved,closed";
        }
        C9533o0000oO o0000oo = new C9533o0000oO(o0000o0, cwbn6pumkk, cwbn6pumkk, 0);
        if (authenticationType == AuthenticationType.ANONYMOUS) {
            ArrayList<C9482OooOoO> HISPj7KHQ7 = ((o0000O) o0000o0.requestStorage).HISPj7KHQ7();
            ArrayList arrayList = new ArrayList(HISPj7KHQ7.size());
            for (C9482OooOoO HISPj7KHQ72 : HISPj7KHQ7) {
                arrayList.add(HISPj7KHQ72.HISPj7KHQ7());
            }
            if (C7546HISPj7KHQ7.DxDJysLV5r(arrayList)) {
                C7543eyd3OXAZgV.OyIbF7L6XB("ZendeskRequestProvider", "getAllRequestsInternal: There are no requests to fetch", new Object[0]);
                cwbn6pumkk.Wja3o2vx62(new ArrayList());
                return;
            }
            o0000O0O o0000o0o = o0000o0.requestService;
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < arrayList.size(); i++) {
                if (C7545DxDJysLV5r.HISPj7KHQ7((String) arrayList.get(i))) {
                    sb.append((String) arrayList.get(i));
                    if (i < arrayList.size() - 1) {
                        sb.append(",");
                    }
                }
            }
            o0000o0o.HISPj7KHQ7(sb.toString(), str, o0000oo);
            return;
        }
        o0000o0.requestService.Wja3o2vx62(str, o0000oo);
    }

    public static void eyd3OXAZgV(C9741cWbN6pumKk cwbn6pumkk) {
        C7543eyd3OXAZgV.Wja3o2vx62("ZendeskRequestProvider", "Conversations disabled, this feature is not available on your plan or was disabled.", new Object[0]);
        if (cwbn6pumkk != null) {
            cwbn6pumkk.HISPj7KHQ7(new C9740Wja3o2vx62("Access Denied"));
        }
    }

    public final void BsUTWEAMAI(C9534o0000oo o0000oo) {
        ((C9528o0000OOo) this.settingsProvider).eyd3OXAZgV(new C9533o0000oO(this, o0000oo, o0000oo, 1));
    }

    public final void R7N8DF4OVS(C9534o0000oo o0000oo) {
        if (!((o0000O) this.requestStorage).Wja3o2vx62()) {
            o0000oo.Wja3o2vx62(DxDJysLV5r(((o0000O) this.requestStorage).HISPj7KHQ7()));
            return;
        }
        ((C9528o0000OOo) this.settingsProvider).eyd3OXAZgV(new C9534o0000oo(0, this, o0000oo));
    }
}
