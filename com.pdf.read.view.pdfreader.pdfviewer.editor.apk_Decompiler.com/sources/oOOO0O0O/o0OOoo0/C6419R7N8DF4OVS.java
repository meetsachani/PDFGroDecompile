package oOOO0O0O.o0oOoo0;

import android.app.Activity;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Unit;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoo.C6414cWbN6pumKk;
import oOOO0O0O.o0oo00oO.C6474R7N8DF4OVS;
import oOOO0O0O.o0oooooO.C7146HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oOoo0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C6419R7N8DF4OVS {
    @NotNull
    private final Activity activity;
    @NotNull
    private final C6414cWbN6pumKk callback;
    @NotNull
    private final ExecutorService executor;
    private boolean isRunning;
    @Nullable
    private File outputDir;
    @NotNull
    private final ArrayList<C7146HISPj7KHQ7> pages;
    private int totalPages;

    public C6419R7N8DF4OVS(Activity activity2, ArrayList arrayList, C6474R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(activity2, "activity");
        this.activity = activity2;
        this.pages = arrayList;
        this.callback = r7n8df4ovs;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        C8255OooO0o0.OooOO0o(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.executor = newSingleThreadExecutor;
    }

    public static Unit HISPj7KHQ7(C6419R7N8DF4OVS r7n8df4ovs, Long l) {
        if (l != null) {
            C6414cWbN6pumKk cwbn6pumkk = r7n8df4ovs.callback;
            File file = r7n8df4ovs.outputDir;
            if (file == null) {
                file = new File(C6378HISPj7KHQ7.cWbN6pumKk());
            }
            cwbn6pumkk.HISPj7KHQ7(file, -1);
        } else {
            r7n8df4ovs.callback.onFailure(new Exception("Can not scan document"));
        }
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r4v0 */
    /* JADX WARNING: type inference failed for: r4v4, types: [java.io.InputStream] */
    /* JADX WARNING: type inference failed for: r4v8 */
    /* JADX WARNING: type inference failed for: r4v13 */
    /* JADX WARNING: Can't wrap try/catch for region: R(5:42|43|44|45|46) */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x006e, code lost:
        r6 = r5.getPath();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:44:0x00ed */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x010b A[SYNTHETIC, Splitter:B:59:0x010b] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0110 A[SYNTHETIC, Splitter:B:63:0x0110] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x011e A[SYNTHETIC, Splitter:B:69:0x011e] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0123 A[SYNTHETIC, Splitter:B:73:0x0123] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void Wja3o2vx62(oOOO0O0O.o0oOoo0.C6419R7N8DF4OVS r12) {
        /*
            java.util.ArrayList<oOOO0O0O.o0oooooO.HISPj7KHQ7> r0 = r12.pages
            int r0 = r0.size()
            r12.totalPages = r0
            r1 = 0
            if (r0 != 0) goto L_0x0018
            oOOO0O0O.o0oOoo.cWbN6pumKk r0 = r12.callback
            java.lang.Exception r2 = new java.lang.Exception
            java.lang.String r3 = "No pages selected to copy"
            r2.<init>(r3)
            r0.onFailure(r2)
            goto L_0x0040
        L_0x0018:
            java.io.File r0 = new java.io.File
            java.lang.String r2 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.cWbN6pumKk()
            r0.<init>(r2)
            r12.outputDir = r0
            boolean r0 = r0.exists()
            if (r0 != 0) goto L_0x004e
            java.io.File r0 = r12.outputDir
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)
            boolean r0 = r0.mkdirs()
            if (r0 != 0) goto L_0x004e
            oOOO0O0O.o0oOoo.cWbN6pumKk r0 = r12.callback
            java.lang.Exception r2 = new java.lang.Exception
            java.lang.String r3 = "Failed to create output directory"
            r2.<init>(r3)
            r0.onFailure(r2)
        L_0x0040:
            oOOO0O0O.o0oOoo.cWbN6pumKk r0 = r12.callback
            java.lang.Exception r2 = new java.lang.Exception
            java.lang.String r3 = "Failed to prepare for copying"
            r2.<init>(r3)
            r0.onFailure(r2)
            goto L_0x014b
        L_0x004e:
            oOOO0O0O.o0oOoo.cWbN6pumKk r0 = r12.callback
            r0.getClass()
            java.util.ArrayList<oOOO0O0O.o0oooooO.HISPj7KHQ7> r0 = r12.pages
            int r0 = r0.size()
            r2 = r1
            r3 = r2
        L_0x005b:
            r4 = 0
            if (r2 >= r0) goto L_0x0127
            java.util.ArrayList<oOOO0O0O.o0oooooO.HISPj7KHQ7> r5 = r12.pages
            java.lang.Object r5 = r5.get(r2)
            oOOO0O0O.o0oooooO.HISPj7KHQ7 r5 = (oOOO0O0O.o0oooooO.C7146HISPj7KHQ7) r5
            if (r5 != 0) goto L_0x006a
            goto L_0x0118
        L_0x006a:
            android.net.Uri r5 = r5.Wja3o2vx62
            if (r5 == 0) goto L_0x007f
            java.lang.String r6 = r5.getPath()
            if (r6 != 0) goto L_0x0075
            goto L_0x007f
        L_0x0075:
            java.io.File r7 = new java.io.File
            r7.<init>(r6)
            java.lang.String r6 = r7.getName()
            goto L_0x0080
        L_0x007f:
            r6 = r4
        L_0x0080:
            long r7 = java.lang.System.currentTimeMillis()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r6)
            java.lang.String r9 = oOOO0O0O.oO0oOo00.OooOO0.o0000o(r6, r6)
            java.lang.String r10 = "jpg"
            java.lang.String r11 = "."
            java.lang.String r6 = oOOO0O0O.oO0oOo00.OooOO0.o0000o0O(r6, r11, r10)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r9)
            java.lang.String r9 = "_"
            r10.append(r9)
            r10.append(r7)
            r10.append(r11)
            r10.append(r6)
            java.lang.String r6 = r10.toString()
            java.io.File r7 = r12.outputDir
            if (r7 == 0) goto L_0x00b6
            java.lang.String r7 = r7.getAbsolutePath()
            goto L_0x00b7
        L_0x00b6:
            r7 = r4
        L_0x00b7:
            java.lang.String r8 = "/"
            java.lang.String r6 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0oo(r7, r8, r6)
            android.app.Activity r7 = r12.activity
            android.content.ContentResolver r7 = r7.getContentResolver()     // Catch:{ IOException -> 0x0104, SecurityException -> 0x00ff, all -> 0x00fc }
            java.io.InputStream r5 = r7.openInputStream(r5)     // Catch:{ IOException -> 0x0104, SecurityException -> 0x00ff, all -> 0x00fc }
            if (r5 != 0) goto L_0x00cf
            if (r5 == 0) goto L_0x0113
            r5.close()     // Catch:{ IOException -> 0x0113 }
            goto L_0x0113
        L_0x00cf:
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch:{ IOException -> 0x00fa, SecurityException -> 0x00f6, all -> 0x00f3 }
            r7.<init>(r6)     // Catch:{ IOException -> 0x00fa, SecurityException -> 0x00f6, all -> 0x00f3 }
            r4 = 1024(0x400, float:1.435E-42)
            byte[] r4 = new byte[r4]     // Catch:{ IOException -> 0x00e8, SecurityException -> 0x00e6 }
        L_0x00d8:
            int r6 = r5.read(r4)     // Catch:{ IOException -> 0x00e8, SecurityException -> 0x00e6 }
            r8 = -1
            if (r6 == r8) goto L_0x00ea
            r7.write(r4, r1, r6)     // Catch:{ IOException -> 0x00e8, SecurityException -> 0x00e6 }
            goto L_0x00d8
        L_0x00e3:
            r12 = move-exception
        L_0x00e4:
            r4 = r5
            goto L_0x011c
        L_0x00e6:
            r4 = move-exception
            goto L_0x0106
        L_0x00e8:
            r4 = move-exception
            goto L_0x0106
        L_0x00ea:
            r5.close()     // Catch:{ IOException -> 0x00ed }
        L_0x00ed:
            r7.close()     // Catch:{ IOException -> 0x00f0 }
        L_0x00f0:
            int r3 = r3 + 1
            goto L_0x0113
        L_0x00f3:
            r12 = move-exception
            r7 = r4
            goto L_0x00e4
        L_0x00f6:
            r6 = move-exception
        L_0x00f7:
            r7 = r4
            r4 = r6
            goto L_0x0106
        L_0x00fa:
            r6 = move-exception
            goto L_0x00f7
        L_0x00fc:
            r12 = move-exception
            r7 = r4
            goto L_0x011c
        L_0x00ff:
            r5 = move-exception
        L_0x0100:
            r7 = r4
            r4 = r5
            r5 = r7
            goto L_0x0106
        L_0x0104:
            r5 = move-exception
            goto L_0x0100
        L_0x0106:
            r4.printStackTrace()     // Catch:{ all -> 0x00e3 }
            if (r5 == 0) goto L_0x010e
            r5.close()     // Catch:{ IOException -> 0x010e }
        L_0x010e:
            if (r7 == 0) goto L_0x0113
            r7.close()     // Catch:{ IOException -> 0x0113 }
        L_0x0113:
            oOOO0O0O.o0oOoo.cWbN6pumKk r4 = r12.callback
            r4.getClass()
        L_0x0118:
            int r2 = r2 + 1
            goto L_0x005b
        L_0x011c:
            if (r4 == 0) goto L_0x0121
            r4.close()     // Catch:{ IOException -> 0x0121 }
        L_0x0121:
            if (r7 == 0) goto L_0x0126
            r7.close()     // Catch:{ IOException -> 0x0126 }
        L_0x0126:
            throw r12
        L_0x0127:
            if (r3 <= 0) goto L_0x014b
            java.io.File r0 = r12.outputDir
            if (r0 == 0) goto L_0x0131
            java.lang.String r4 = r0.getAbsolutePath()
        L_0x0131:
            java.io.File r0 = com.moloco.sdk.internal.publisher.C6887OooO0oo.OoooOOO(r4)
            if (r0 == 0) goto L_0x014b
            android.app.Activity r2 = r12.activity
            java.util.List r0 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.Oooo0o0(r0)
            java.util.List r3 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.OooO00o()
            com.moloco.sdk.acm.db.eyd3OXAZgV r4 = new com.moloco.sdk.acm.db.eyd3OXAZgV
            r5 = 9
            r4.<init>(r12, r5)
            oOOO0O0O.oO0oOO0O.C8259OooOO0O.o00Oo0(r2, r0, r3, r4)
        L_0x014b:
            r12.isRunning = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOoo0.C6419R7N8DF4OVS.Wja3o2vx62(oOOO0O0O.o0oOoo0.R7N8DF4OVS):void");
    }

    public final void DxDJysLV5r() {
        this.executor.shutdownNow();
        this.isRunning = false;
    }

    public final void eyd3OXAZgV() {
        if (!this.isRunning) {
            this.isRunning = true;
            this.executor.execute(new C4299cWbN6pumKk(this, 22));
        }
    }
}
