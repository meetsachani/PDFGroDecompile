package oOOO0O0O.o0o00oo0;

import com.google.protobuf.C5706OooOooo;
import com.google.protobuf.C5709Oooo00o;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: oOOO0O0O.o0o00oo0.o00000Oo  reason: case insensitive filesystem */
public final class C6165o00000Oo {
    private static final C6165o00000Oo INSTANCE = new C6165o00000Oo();
    private final ConcurrentMap<Class<?>, o0000> schemaCache = new ConcurrentHashMap();
    private final o0000O00 schemaFactory = new oo000o();

    private C6165o00000Oo() {
    }

    public static C6165o00000Oo getInstance() {
        return INSTANCE;
    }

    public int getTotalSchemaSize() {
        int i = 0;
        for (o0000 next : this.schemaCache.values()) {
            if (next instanceof C5709Oooo00o) {
                i = ((C5709Oooo00o) next).getSchemaSize() + i;
            }
        }
        return i;
    }

    public <T> boolean isInitialized(T t) {
        return schemaFor(t).isInitialized(t);
    }

    public <T> void makeImmutable(T t) {
        schemaFor(t).makeImmutable(t);
    }

    public <T> void mergeFrom(T t, C6168o00000oo o00000oo) throws IOException {
        mergeFrom(t, o00000oo, OooOo.getEmptyRegistry());
    }

    public o0000 registerSchema(Class<?> cls, o0000 o0000) {
        C5706OooOooo.checkNotNull(cls, "messageType");
        C5706OooOooo.checkNotNull(o0000, "schema");
        return this.schemaCache.putIfAbsent(cls, o0000);
    }

    public o0000 registerSchemaOverride(Class<?> cls, o0000 o0000) {
        C5706OooOooo.checkNotNull(cls, "messageType");
        C5706OooOooo.checkNotNull(o0000, "schema");
        return this.schemaCache.put(cls, o0000);
    }

    public <T> o0000 schemaFor(Class<T> cls) {
        C5706OooOooo.checkNotNull(cls, "messageType");
        o0000 o0000 = this.schemaCache.get(cls);
        if (o0000 != null) {
            return o0000;
        }
        o0000 createSchema = ((oo000o) this.schemaFactory).createSchema(cls);
        o0000 registerSchema = registerSchema(cls, createSchema);
        return registerSchema != null ? registerSchema : createSchema;
    }

    public <T> void writeTo(T t, o000O000 o000o000) throws IOException {
        schemaFor(t).writeTo(t, o000o000);
    }

    public <T> void mergeFrom(T t, C6168o00000oo o00000oo, OooOo oooOo) throws IOException {
        schemaFor(t).mergeFrom(t, o00000oo, oooOo);
    }

    public <T> o0000 schemaFor(T t) {
        return schemaFor(t.getClass());
    }
}
