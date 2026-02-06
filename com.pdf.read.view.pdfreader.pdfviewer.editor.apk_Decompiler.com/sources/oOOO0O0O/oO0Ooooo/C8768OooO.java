package oOOO0O0O.oO0oooOO;

import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.oO0oO0.OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0oooOO.OooO  reason: case insensitive filesystem */
public abstract class C8768OooO {
    public static final C8786OooOOoo HISPj7KHQ7;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: oOOO0O0O.oO0oooOO.OooOOoo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: oOOO0O0O.oO0oooOO.OooOOoo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: oOOO0O0O.oO0oooOO.OooOOoo} */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            java.lang.String r0 = "java.nio.file.Files"
            java.lang.Class.forName(r0)     // Catch:{ ClassNotFoundException -> 0x000b }
            oOOO0O0O.oO0oooOO.OooOo00 r0 = new oOOO0O0O.oO0oooOO.OooOo00     // Catch:{ ClassNotFoundException -> 0x000b }
            r0.<init>()     // Catch:{ ClassNotFoundException -> 0x000b }
            goto L_0x0010
        L_0x000b:
            oOOO0O0O.oO0oooOO.OooOOoo r0 = new oOOO0O0O.oO0oooOO.OooOOoo
            r0.<init>()
        L_0x0010:
            HISPj7KHQ7 = r0
            java.lang.String r0 = oOOO0O0O.oO0oooOO.C8787OooOo.o0000OO0
            java.lang.String r0 = "java.io.tmpdir"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            java.lang.String r1 = "getProperty(\"java.io.tmpdir\")"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            r1 = 0
            oOOO0O0O.oO0O00o.C7678HISPj7KHQ7.eyd3OXAZgV(r0, r1)
            okio.internal.Wja3o2vx62 r0 = new okio.internal.Wja3o2vx62
            java.lang.Class<okio.internal.Wja3o2vx62> r1 = okio.internal.Wja3o2vx62.class
            java.lang.ClassLoader r1 = r1.getClassLoader()
            java.lang.String r2 = "ResourceFileSystem::class.java.classLoader"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)
            r0.<init>(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oooOO.C8768OooO.<clinit>():void");
    }

    public abstract void BsUTWEAMAI(C8787OooOo oooOo);

    public abstract void DxDJysLV5r(C8787OooOo oooOo);

    public abstract C8797OooOooO HISPj7KHQ7(C8787OooOo oooOo);

    public final C8776OooO0oo OooO00o(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "path");
        C8776OooO0oo OooO0O0 = OooO0O0(oooOo);
        if (OooO0O0 != null) {
            return OooO0O0;
        }
        throw new FileNotFoundException("no such file: " + oooOo);
    }

    public abstract C8776OooO0oo OooO0O0(C8787OooOo oooOo);

    public abstract C8775OooO0oO OooO0OO(C8787OooOo oooOo);

    public abstract C8775OooO0oO OooO0Oo(C8787OooOo oooOo);

    public abstract Oooo000 OooO0o(C8787OooOo oooOo);

    public abstract C8797OooOooO OooO0o0(C8787OooOo oooOo);

    public abstract List OyIbF7L6XB(C8787OooOo oooOo);

    public final void R7N8DF4OVS(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "path");
        BsUTWEAMAI(oooOo);
    }

    public abstract List SJowARcXwM(C8787OooOo oooOo);

    public abstract void Wja3o2vx62(C8787OooOo oooOo, C8787OooOo oooOo2);

    public final boolean cWbN6pumKk(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "path");
        return OooO0O0(oooOo) != null;
    }

    public final void eyd3OXAZgV(C8787OooOo oooOo) {
        OooO0o oooO0o = new OooO0o();
        while (oooOo != null && !cWbN6pumKk(oooOo)) {
            oooO0o.addFirst(oooOo);
            oooOo = oooOo.BsUTWEAMAI();
        }
        Iterator it2 = oooO0o.iterator();
        while (it2.hasNext()) {
            C8787OooOo oooOo2 = (C8787OooOo) it2.next();
            C8255OooO0o0.OooOOO0(oooOo2, "dir");
            DxDJysLV5r(oooOo2);
        }
    }
}
