package com.bykv.vk.openvk.preload.a;

import com.bykv.vk.openvk.preload.a.b.g;
import java.util.Map;
import java.util.Set;

public final class l extends i {
    private final g<String, i> a = new g<>();

    public final void a(String str, i iVar) {
        g<String, i> gVar = this.a;
        if (iVar == null) {
            iVar = k.a;
        }
        gVar.put(str, iVar);
    }

    public final Set<Map.Entry<String, i>> d() {
        return this.a.entrySet();
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof l) && ((l) obj).a.equals(this.a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
