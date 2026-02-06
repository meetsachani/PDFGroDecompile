package oOOO0O0O.o0o00oo0;

import com.google.protobuf.C5703OooOoo;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class OooOo {
    static final OooOo EMPTY_REGISTRY_LITE = new OooOo(true);
    static final String EXTENSION_CLASS_NAME = "com.google.protobuf.Extension";
    private static boolean doFullRuntimeInheritanceCheck = true;
    private static volatile boolean eagerlyParseMessageSets = false;
    private static volatile OooOo emptyRegistry;
    private final Map<C6124OooOo0o, C5703OooOoo> extensionsByNumber;

    public OooOo() {
        this.extensionsByNumber = new HashMap();
    }

    public static OooOo getEmptyRegistry() {
        if (!doFullRuntimeInheritanceCheck) {
            return EMPTY_REGISTRY_LITE;
        }
        OooOo oooOo = emptyRegistry;
        if (oooOo == null) {
            synchronized (OooOo.class) {
                try {
                    oooOo = emptyRegistry;
                    if (oooOo == null) {
                        oooOo = C6122OooOo0.createEmpty();
                        emptyRegistry = oooOo;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return oooOo;
    }

    public static boolean isEagerlyParseMessageSets() {
        return eagerlyParseMessageSets;
    }

    public static OooOo newInstance() {
        return doFullRuntimeInheritanceCheck ? C6122OooOo0.create() : new OooOo();
    }

    public static void setEagerlyParseMessageSets(boolean z) {
        eagerlyParseMessageSets = z;
    }

    public final void add(C5703OooOoo oooOoo) {
        this.extensionsByNumber.put(new C6124OooOo0o(oooOoo.getContainingTypeDefaultInstance(), oooOoo.getNumber()), oooOoo);
    }

    public <ContainingType extends o0O0O00> C5703OooOoo findLiteExtensionByNumber(ContainingType containingtype, int i) {
        return this.extensionsByNumber.get(new C6124OooOo0o(containingtype, i));
    }

    public OooOo getUnmodifiable() {
        return new OooOo(this);
    }

    public OooOo(OooOo oooOo) {
        if (oooOo == EMPTY_REGISTRY_LITE) {
            this.extensionsByNumber = Collections.emptyMap();
        } else {
            this.extensionsByNumber = Collections.unmodifiableMap(oooOo.extensionsByNumber);
        }
    }

    public final void add(OooOo00 oooOo00) {
        if (C5703OooOoo.class.isAssignableFrom(oooOo00.getClass())) {
            add((C5703OooOoo) oooOo00);
        }
        if (doFullRuntimeInheritanceCheck && C6122OooOo0.isFullRegistry(this)) {
            try {
                OooOo.class.getMethod("add", new Class[]{C6123OooOo0O.INSTANCE}).invoke(this, new Object[]{oooOo00});
            } catch (Exception e) {
                throw new IllegalArgumentException(String.format("Could not invoke ExtensionRegistry#add for %s", new Object[]{oooOo00}), e);
            }
        }
    }

    public OooOo(boolean z) {
        this.extensionsByNumber = Collections.emptyMap();
    }
}
