package okio.internal;

import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.HISPj7KHQ7;
import kotlin.Pair;
import oOOO0O0O.oO0O00o.C7678HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8768OooO;
import oOOO0O0O.oO0oooOO.C8775OooO0oO;
import oOOO0O0O.oO0oooOO.C8776OooO0oo;
import oOOO0O0O.oO0oooOO.C8787OooOo;
import oOOO0O0O.oO0oooOO.C8797OooOooO;
import oOOO0O0O.oO0oooOO.Oooo000;
import oOOO0O0O.oOo00oo0.C9910R7N8DF4OVS;
import oOOO0O0O.oOo00oo0.C9913eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class Wja3o2vx62 extends C8768OooO {
    /* access modifiers changed from: private */
    @NotNull
    public static final C9910R7N8DF4OVS Companion = new Object();
    /* access modifiers changed from: private */
    @NotNull
    @Deprecated
    public static final C8787OooOo ROOT = C7678HISPj7KHQ7.eyd3OXAZgV(RemoteSettings.FORWARD_SLASH_STRING, false);
    @NotNull
    private final C8218SJowARcXwM roots$delegate;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.oOo00oo0.R7N8DF4OVS] */
    static {
        String str = C8787OooOo.o0000OO0;
    }

    public Wja3o2vx62(ClassLoader classLoader) {
        this.roots$delegate = HISPj7KHQ7.Wja3o2vx62(new ResourceFileSystem$roots$2(classLoader));
    }

    public static String OooOO0(C8787OooOo oooOo) {
        C8787OooOo oooOo2 = ROOT;
        oooOo2.getClass();
        C8255OooO0o0.OooOOO0(oooOo, "child");
        return C9913eyd3OXAZgV.SJowARcXwM(oooOo2, oooOo, true).R7N8DF4OVS(oooOo2).toString();
    }

    public final void BsUTWEAMAI(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "path");
        throw new IOException(this + " is read-only");
    }

    public final void DxDJysLV5r(C8787OooOo oooOo) {
        throw new IOException(this + " is read-only");
    }

    public final C8797OooOooO HISPj7KHQ7(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "file");
        throw new IOException(this + " is read-only");
    }

    public final List OooO() {
        return (List) this.roots$delegate.getValue();
    }

    public final C8776OooO0oo OooO0O0(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "path");
        if (!C9910R7N8DF4OVS.HISPj7KHQ7(Companion, oooOo)) {
            return null;
        }
        String OooOO0 = OooOO0(oooOo);
        for (Pair pair : OooO()) {
            C8776OooO0oo OooO0O0 = ((C8768OooO) pair.component1()).OooO0O0(((C8787OooOo) pair.component2()).cWbN6pumKk(OooOO0));
            if (OooO0O0 != null) {
                return OooO0O0;
            }
        }
        return null;
    }

    public final C8775OooO0oO OooO0OO(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "file");
        if (C9910R7N8DF4OVS.HISPj7KHQ7(Companion, oooOo)) {
            String OooOO0 = OooOO0(oooOo);
            for (Pair pair : OooO()) {
                try {
                    return ((C8768OooO) pair.component1()).OooO0OO(((C8787OooOo) pair.component2()).cWbN6pumKk(OooOO0));
                } catch (FileNotFoundException unused) {
                }
            }
            throw new FileNotFoundException("file not found: " + oooOo);
        }
        throw new FileNotFoundException("file not found: " + oooOo);
    }

    public final C8775OooO0oO OooO0Oo(C8787OooOo oooOo) {
        throw new IOException("resources are not writable");
    }

    public final Oooo000 OooO0o(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "file");
        if (C9910R7N8DF4OVS.HISPj7KHQ7(Companion, oooOo)) {
            String OooOO0 = OooOO0(oooOo);
            for (Pair pair : OooO()) {
                try {
                    return ((C8768OooO) pair.component1()).OooO0o(((C8787OooOo) pair.component2()).cWbN6pumKk(OooOO0));
                } catch (FileNotFoundException unused) {
                }
            }
            throw new FileNotFoundException("file not found: " + oooOo);
        }
        throw new FileNotFoundException("file not found: " + oooOo);
    }

    public final C8797OooOooO OooO0o0(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "file");
        throw new IOException(this + " is read-only");
    }

    public final List OyIbF7L6XB(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "dir");
        String OooOO0 = OooOO0(oooOo);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = OooO().iterator();
        boolean z = false;
        while (true) {
            ArrayList arrayList = null;
            if (!it2.hasNext()) {
                break;
            }
            Pair pair = (Pair) it2.next();
            C8787OooOo oooOo2 = (C8787OooOo) pair.component2();
            List OyIbF7L6XB = ((C8768OooO) pair.component1()).OyIbF7L6XB(oooOo2.cWbN6pumKk(OooOO0));
            if (OyIbF7L6XB != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object next : OyIbF7L6XB) {
                    if (C9910R7N8DF4OVS.HISPj7KHQ7(Companion, (C8787OooOo) next)) {
                        arrayList2.add(next);
                    }
                }
                ArrayList arrayList3 = new ArrayList(C8181OooOO0o.o0ooOO0(arrayList2, 10));
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    Companion.getClass();
                    arrayList3.add(C9910R7N8DF4OVS.Wja3o2vx62((C8787OooOo) it3.next(), oooOo2));
                }
                arrayList = arrayList3;
            }
            if (arrayList != null) {
                C8182OooOOOo.o0OOO0o(arrayList, linkedHashSet);
                z = true;
            }
        }
        if (z) {
            return OooOO0.o0000oo0(linkedHashSet);
        }
        return null;
    }

    public final List SJowARcXwM(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "dir");
        String OooOO0 = OooOO0(oooOo);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z = false;
        for (Pair pair : OooO()) {
            C8768OooO oooO = (C8768OooO) pair.component1();
            C8787OooOo oooOo2 = (C8787OooOo) pair.component2();
            try {
                ArrayList arrayList = new ArrayList();
                for (Object next : oooO.SJowARcXwM(oooOo2.cWbN6pumKk(OooOO0))) {
                    if (C9910R7N8DF4OVS.HISPj7KHQ7(Companion, (C8787OooOo) next)) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Companion.getClass();
                    arrayList2.add(C9910R7N8DF4OVS.Wja3o2vx62((C8787OooOo) it2.next(), oooOo2));
                }
                C8182OooOOOo.o0OOO0o(arrayList2, linkedHashSet);
                z = true;
            } catch (IOException unused) {
            }
        }
        if (z) {
            return OooOO0.o0000oo0(linkedHashSet);
        }
        throw new FileNotFoundException("file not found: " + oooOo);
    }

    public final void Wja3o2vx62(C8787OooOo oooOo, C8787OooOo oooOo2) {
        C8255OooO0o0.OooOOO0(oooOo, "source");
        C8255OooO0o0.OooOOO0(oooOo2, "target");
        throw new IOException(this + " is read-only");
    }
}
