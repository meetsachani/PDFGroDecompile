package oOOO0O0O.oO00ooOo;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.o0Ooo0oO.C5372OooOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.oO00ooOo.OooOoO  reason: case insensitive filesystem */
public final class C7576OooOoO {
    private static final C7576OooOoO DEFAULT_INSTANCE = new C7576OooOoO(C7563OooOO0o.Wja3o2vx62, false, new C7576OooOoO(new C7563OooOO0o(1), true, new C7576OooOoO()));
    public static final C5372OooOO0 HISPj7KHQ7 = C5372OooOO0.eyd3OXAZgV(',');
    private final byte[] advertisedDecompressors;
    private final Map<String, C7577OooOoO0> decompressors;

    public C7576OooOoO(C7563OooOO0o oooOO0o, boolean z, C7576OooOoO oooOoO) {
        String HISPj7KHQ72 = oooOO0o.HISPj7KHQ7();
        C5505OooOOO0.Oooo0oO(!HISPj7KHQ72.contains(","), "Comma is currently not allowed in message encoding");
        int size = oooOoO.decompressors.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap(!oooOoO.decompressors.containsKey(oooOO0o.HISPj7KHQ7()) ? size + 1 : size);
        for (C7577OooOoO0 next : oooOoO.decompressors.values()) {
            String HISPj7KHQ73 = next.HISPj7KHQ7.HISPj7KHQ7();
            if (!HISPj7KHQ73.equals(HISPj7KHQ72)) {
                linkedHashMap.put(HISPj7KHQ73, new C7577OooOoO0((C7563OooOO0o) next.HISPj7KHQ7, next.Wja3o2vx62));
            }
        }
        linkedHashMap.put(HISPj7KHQ72, new C7577OooOoO0(oooOO0o, z));
        Map<String, C7577OooOoO0> unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        this.decompressors = unmodifiableMap;
        HashSet hashSet = new HashSet(unmodifiableMap.size());
        for (Map.Entry next2 : unmodifiableMap.entrySet()) {
            if (((C7577OooOoO0) next2.getValue()).Wja3o2vx62) {
                hashSet.add((String) next2.getKey());
            }
        }
        this.advertisedDecompressors = HISPj7KHQ7.Wja3o2vx62(Collections.unmodifiableSet(hashSet)).getBytes(Charset.forName(C.ASCII_NAME));
    }

    public static C7576OooOoO HISPj7KHQ7() {
        return DEFAULT_INSTANCE;
    }

    public final byte[] Wja3o2vx62() {
        return this.advertisedDecompressors;
    }

    public final C7571OooOo eyd3OXAZgV(String str) {
        C7577OooOoO0 oooOoO0 = this.decompressors.get(str);
        if (oooOoO0 != null) {
            return oooOoO0.HISPj7KHQ7;
        }
        return null;
    }

    public C7576OooOoO() {
        this.decompressors = new LinkedHashMap(0);
        this.advertisedDecompressors = new byte[0];
    }
}
