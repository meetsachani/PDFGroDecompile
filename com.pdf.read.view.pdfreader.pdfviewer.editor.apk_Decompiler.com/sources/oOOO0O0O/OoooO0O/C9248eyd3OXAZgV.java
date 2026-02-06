package oOOO0O0O.oOOOO0o;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOOO0O.C9244HISPj7KHQ7;
import oOOO0O0O.oOOOO0O0.Wja3o2vx62;
import oOOO0O0O.oOOOO0OO.HISPj7KHQ7;
import oOOO0O0O.oOOOO0o0.C9249HISPj7KHQ7;
import oOOO0O0O.oOOOO0o0.C9250Wja3o2vx62;
import oOOO0O0O.oOOOO0o0.C9251eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.koin.core.error.ScopeAlreadyCreatedException;

/* renamed from: oOOO0O0O.oOOOO0o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C9248eyd3OXAZgV {
    @NotNull
    private static final String ROOT_SCOPE_ID = "_root_";
    /* access modifiers changed from: private */
    @NotNull
    public static final C9250Wja3o2vx62 rootScopeQualifier = new C9250Wja3o2vx62(ROOT_SCOPE_ID);
    @NotNull
    private final HISPj7KHQ7 _koin;
    @NotNull
    private final HashSet<C9249HISPj7KHQ7> _scopeDefinitions;
    @NotNull
    private final Map<String, org.koin.core.scope.HISPj7KHQ7> _scopes;
    @NotNull
    private final org.koin.core.scope.HISPj7KHQ7 rootScope;

    public C9248eyd3OXAZgV(HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "_koin");
        this._koin = hISPj7KHQ7;
        HashSet<C9249HISPj7KHQ7> hashSet = new HashSet<>();
        this._scopeDefinitions = hashSet;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this._scopes = concurrentHashMap;
        org.koin.core.scope.HISPj7KHQ7 hISPj7KHQ72 = new org.koin.core.scope.HISPj7KHQ7(rootScopeQualifier, ROOT_SCOPE_ID, true, hISPj7KHQ7);
        this.rootScope = hISPj7KHQ72;
        hashSet.add(hISPj7KHQ72.SJowARcXwM());
        concurrentHashMap.put(hISPj7KHQ72.BsUTWEAMAI(), hISPj7KHQ72);
    }

    public final org.koin.core.scope.HISPj7KHQ7 BsUTWEAMAI(String str) {
        C8255OooO0o0.OooOOO0(str, "scopeId");
        return this._scopes.get(str);
    }

    public final org.koin.core.scope.HISPj7KHQ7 DxDJysLV5r() {
        return this.rootScope;
    }

    public final void R7N8DF4OVS(LinkedHashSet linkedHashSet) {
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            this._scopeDefinitions.addAll(((C9244HISPj7KHQ7) it2.next()).DxDJysLV5r());
        }
    }

    public final org.koin.core.scope.HISPj7KHQ7 Wja3o2vx62(String str, C9251eyd3OXAZgV eyd3oxazgv, Object obj) {
        C8255OooO0o0.OooOOO0(str, "scopeId");
        Wja3o2vx62 BsUTWEAMAI = this._koin.BsUTWEAMAI();
        BsUTWEAMAI.HISPj7KHQ7("| (+) Scope - id:'" + str + "' q:'" + eyd3oxazgv + '\'');
        if (!this._scopeDefinitions.contains(eyd3oxazgv)) {
            Wja3o2vx62 BsUTWEAMAI2 = this._koin.BsUTWEAMAI();
            BsUTWEAMAI2.HISPj7KHQ7("| Scope '" + eyd3oxazgv + "' not defined. Creating it ...");
            this._scopeDefinitions.add(eyd3oxazgv);
        }
        if (!this._scopes.containsKey(str)) {
            org.koin.core.scope.HISPj7KHQ7 hISPj7KHQ7 = new org.koin.core.scope.HISPj7KHQ7(eyd3oxazgv, str, false, this._koin);
            if (obj != null) {
                Wja3o2vx62 BsUTWEAMAI3 = this._koin.BsUTWEAMAI();
                BsUTWEAMAI3.HISPj7KHQ7("|- Scope source set id:'" + str + "' -> " + obj);
                hISPj7KHQ7.OooO0o0(obj);
            }
            hISPj7KHQ7.OooO0O0(this.rootScope);
            this._scopes.put(str, hISPj7KHQ7);
            return hISPj7KHQ7;
        }
        throw new ScopeAlreadyCreatedException(OooOOO0.OooO00o("Scope with id '", str, "' is already created"));
    }

    public final void eyd3OXAZgV(org.koin.core.scope.HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "scope");
        this._koin.DxDJysLV5r().Wja3o2vx62(hISPj7KHQ7);
        this._scopes.remove(hISPj7KHQ7.BsUTWEAMAI());
    }
}
