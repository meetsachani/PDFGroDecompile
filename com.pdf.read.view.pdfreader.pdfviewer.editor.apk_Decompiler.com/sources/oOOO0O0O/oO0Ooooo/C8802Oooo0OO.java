package oOOO0O0O.oO0oooOO;

import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.oO0O00o.C7678HISPj7KHQ7;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00oo0.C9912cWbN6pumKk;
import oOOO0O0O.oOo00oo0.C9913eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oooOO.Oooo0OO  reason: case insensitive filesystem */
public final class C8802Oooo0OO extends C8768OooO {
    @NotNull
    private static final C8801Oooo0O0 Companion = new Object();
    @NotNull
    @Deprecated
    private static final C8787OooOo ROOT = C7678HISPj7KHQ7.eyd3OXAZgV(RemoteSettings.FORWARD_SLASH_STRING, false);
    @Nullable
    private final String comment;
    @NotNull
    private final Map<C8787OooOo, C9912cWbN6pumKk> entries;
    @NotNull
    private final C8768OooO fileSystem;
    @NotNull
    private final C8787OooOo zipPath;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0oooOO.Oooo0O0, java.lang.Object] */
    static {
        String str = C8787OooOo.o0000OO0;
    }

    public C8802Oooo0OO(C8787OooOo oooOo, C8786OooOOoo oooOOoo, LinkedHashMap linkedHashMap, String str) {
        C8255OooO0o0.OooOOO0(oooOOoo, "fileSystem");
        this.zipPath = oooOo;
        this.fileSystem = oooOOoo;
        this.entries = linkedHashMap;
        this.comment = str;
    }

    public final void BsUTWEAMAI(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "path");
        throw new IOException("zip file systems are read-only");
    }

    public final void DxDJysLV5r(C8787OooOo oooOo) {
        throw new IOException("zip file systems are read-only");
    }

    public final C8797OooOooO HISPj7KHQ7(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "file");
        throw new IOException("zip file systems are read-only");
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0083  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oO0oooOO.C8776OooO0oo OooO0O0(oOOO0O0O.oO0oooOO.C8787OooOo r13) {
        /*
            r12 = this;
            java.lang.String r0 = "path"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r0)
            oOOO0O0O.oO0oooOO.OooOo r0 = ROOT
            r0.getClass()
            r1 = 1
            oOOO0O0O.oO0oooOO.OooOo r13 = oOOO0O0O.oOo00oo0.C9913eyd3OXAZgV.SJowARcXwM(r0, r13, r1)
            java.util.Map<oOOO0O0O.oO0oooOO.OooOo, oOOO0O0O.oOo00oo0.cWbN6pumKk> r0 = r12.entries
            java.lang.Object r13 = r0.get(r13)
            oOOO0O0O.oOo00oo0.cWbN6pumKk r13 = (oOOO0O0O.oOo00oo0.C9912cWbN6pumKk) r13
            r0 = 0
            if (r13 != 0) goto L_0x001b
            return r0
        L_0x001b:
            oOOO0O0O.oO0oooOO.OooO0oo r10 = new oOOO0O0O.oO0oooOO.OooO0oo
            boolean r2 = r13.SJowARcXwM()
            r3 = r2 ^ 1
            boolean r4 = r13.SJowARcXwM()
            boolean r1 = r13.SJowARcXwM()
            if (r1 == 0) goto L_0x002f
            r6 = r0
            goto L_0x0038
        L_0x002f:
            long r1 = r13.cWbN6pumKk()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r6 = r1
        L_0x0038:
            java.lang.Long r8 = r13.BsUTWEAMAI()
            r7 = 0
            r9 = 0
            r5 = 0
            r2 = r10
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            long r1 = r13.R7N8DF4OVS()
            r3 = -1
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L_0x004e
            return r10
        L_0x004e:
            oOOO0O0O.oO0oooOO.OooO r1 = r12.fileSystem
            oOOO0O0O.oO0oooOO.OooOo r2 = r12.zipPath
            oOOO0O0O.oO0oooOO.OooO0oO r1 = r1.OooO0OO(r2)
            long r2 = r13.R7N8DF4OVS()     // Catch:{ all -> 0x0068 }
            oOOO0O0O.oO0oooOO.OooO0o r13 = r1.Oooo000(r2)     // Catch:{ all -> 0x0068 }
            oOOO0O0O.oO0oooOO.OooOoOO r13 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0Oo(r13)     // Catch:{ all -> 0x0068 }
            r1.close()     // Catch:{ all -> 0x0066 }
            goto L_0x0076
        L_0x0066:
            r0 = move-exception
            goto L_0x0076
        L_0x0068:
            r13 = move-exception
            if (r1 == 0) goto L_0x0073
            r1.close()     // Catch:{ all -> 0x006f }
            goto L_0x0073
        L_0x006f:
            r1 = move-exception
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0O0(r13, r1)
        L_0x0073:
            r11 = r0
            r0 = r13
            r13 = r11
        L_0x0076:
            if (r0 != 0) goto L_0x0083
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r13)
            oOOO0O0O.oO0oooOO.OooO0oo r13 = okio.internal.eyd3OXAZgV.BsUTWEAMAI(r13, r10)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r13)
            return r13
        L_0x0083:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oooOO.C8802Oooo0OO.OooO0O0(oOOO0O0O.oO0oooOO.OooOo):oOOO0O0O.oO0oooOO.OooO0oo");
    }

    public final C8775OooO0oO OooO0OO(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "file");
        throw new UnsupportedOperationException("not implemented yet!");
    }

    public final C8775OooO0oO OooO0Oo(C8787OooOo oooOo) {
        throw new IOException("zip entries are not writable");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x007d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oO0oooOO.Oooo000 OooO0o(oOOO0O0O.oO0oooOO.C8787OooOo r7) {
        /*
            r6 = this;
            java.lang.String r0 = "file"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            oOOO0O0O.oO0oooOO.OooOo r0 = ROOT
            r0.getClass()
            r1 = 1
            oOOO0O0O.oO0oooOO.OooOo r0 = oOOO0O0O.oOo00oo0.C9913eyd3OXAZgV.SJowARcXwM(r0, r7, r1)
            java.util.Map<oOOO0O0O.oO0oooOO.OooOo, oOOO0O0O.oOo00oo0.cWbN6pumKk> r2 = r6.entries
            java.lang.Object r0 = r2.get(r0)
            oOOO0O0O.oOo00oo0.cWbN6pumKk r0 = (oOOO0O0O.oOo00oo0.C9912cWbN6pumKk) r0
            if (r0 == 0) goto L_0x007e
            oOOO0O0O.oO0oooOO.OooO r7 = r6.fileSystem
            oOOO0O0O.oO0oooOO.OooOo r2 = r6.zipPath
            oOOO0O0O.oO0oooOO.OooO0oO r7 = r7.OooO0OO(r2)
            r2 = 0
            long r3 = r0.R7N8DF4OVS()     // Catch:{ all -> 0x0035 }
            oOOO0O0O.oO0oooOO.OooO0o r3 = r7.Oooo000(r3)     // Catch:{ all -> 0x0035 }
            oOOO0O0O.oO0oooOO.OooOoOO r3 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0Oo(r3)     // Catch:{ all -> 0x0035 }
            r7.close()     // Catch:{ all -> 0x0033 }
            r7 = r2
            goto L_0x0042
        L_0x0033:
            r7 = move-exception
            goto L_0x0042
        L_0x0035:
            r3 = move-exception
            if (r7 == 0) goto L_0x0040
            r7.close()     // Catch:{ all -> 0x003c }
            goto L_0x0040
        L_0x003c:
            r7 = move-exception
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0O0(r3, r7)
        L_0x0040:
            r7 = r3
            r3 = r2
        L_0x0042:
            if (r7 != 0) goto L_0x007d
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r3)
            okio.internal.eyd3OXAZgV.BsUTWEAMAI(r3, r2)
            int r7 = r0.DxDJysLV5r()
            if (r7 != 0) goto L_0x005a
            oOOO0O0O.oOo00oo0.BsUTWEAMAI r7 = new oOOO0O0O.oOo00oo0.BsUTWEAMAI
            long r4 = r0.cWbN6pumKk()
            r7.<init>(r3, r4, r1)
            goto L_0x007c
        L_0x005a:
            oOOO0O0O.oO0oooOO.OooOOOo r7 = new oOOO0O0O.oO0oooOO.OooOOOo
            oOOO0O0O.oOo00oo0.BsUTWEAMAI r2 = new oOOO0O0O.oOo00oo0.BsUTWEAMAI
            long r4 = r0.eyd3OXAZgV()
            r2.<init>(r3, r4, r1)
            java.util.zip.Inflater r3 = new java.util.zip.Inflater
            r3.<init>(r1)
            oOOO0O0O.oO0oooOO.OooOoOO r1 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0Oo(r2)
            r7.<init>(r1, r3)
            oOOO0O0O.oOo00oo0.BsUTWEAMAI r1 = new oOOO0O0O.oOo00oo0.BsUTWEAMAI
            long r2 = r0.cWbN6pumKk()
            r0 = 0
            r1.<init>(r7, r2, r0)
            r7 = r1
        L_0x007c:
            return r7
        L_0x007d:
            throw r7
        L_0x007e:
            java.io.FileNotFoundException r0 = new java.io.FileNotFoundException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "no such file: "
            r1.<init>(r2)
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r0.<init>(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oooOO.C8802Oooo0OO.OooO0o(oOOO0O0O.oO0oooOO.OooOo):oOOO0O0O.oO0oooOO.Oooo000");
    }

    public final C8797OooOooO OooO0o0(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "file");
        throw new IOException("zip file systems are read-only");
    }

    public final List OooO0oO(C8787OooOo oooOo, boolean z) {
        C8787OooOo oooOo2 = ROOT;
        oooOo2.getClass();
        C8255OooO0o0.OooOOO0(oooOo, "child");
        C9912cWbN6pumKk cwbn6pumkk = this.entries.get(C9913eyd3OXAZgV.SJowARcXwM(oooOo2, oooOo, true));
        if (cwbn6pumkk != null) {
            return OooOO0.o0000oo0(cwbn6pumkk.Wja3o2vx62());
        }
        if (!z) {
            return null;
        }
        throw new IOException("not a directory: " + oooOo);
    }

    public final List OyIbF7L6XB(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "dir");
        return OooO0oO(oooOo, false);
    }

    public final List SJowARcXwM(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "dir");
        List OooO0oO = OooO0oO(oooOo, true);
        C8255OooO0o0.OooOO0(OooO0oO);
        return OooO0oO;
    }

    public final void Wja3o2vx62(C8787OooOo oooOo, C8787OooOo oooOo2) {
        C8255OooO0o0.OooOOO0(oooOo, "source");
        C8255OooO0o0.OooOOO0(oooOo2, "target");
        throw new IOException("zip file systems are read-only");
    }
}
