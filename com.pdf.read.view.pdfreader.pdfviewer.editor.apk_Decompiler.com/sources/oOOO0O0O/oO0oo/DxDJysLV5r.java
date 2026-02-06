package oOOO0O0O.oO0oO;

import java.io.File;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

public final class DxDJysLV5r extends C8173HISPj7KHQ7 {
    public final /* synthetic */ R7N8DF4OVS HISPj7KHQ7;
    private int fileIndex;
    @Nullable
    private File[] fileList;
    private boolean rootVisited;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DxDJysLV5r(R7N8DF4OVS r7n8df4ovs, File file) {
        super(file);
        C8255OooO0o0.OooOOO0(file, "rootDir");
        this.HISPj7KHQ7 = r7n8df4ovs;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x007b, code lost:
        if (r0.length == 0) goto L_0x007d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.io.File Wja3o2vx62() {
        /*
            r11 = this;
            boolean r0 = r11.rootVisited
            r1 = 0
            oOOO0O0O.oO0oO.R7N8DF4OVS r2 = r11.HISPj7KHQ7
            if (r0 != 0) goto L_0x0028
            oOOO0O0O.oO0oO.SJowARcXwM r0 = r2.o0000OO0
            kotlin.jvm.functions.Function1 r0 = r0.onEnter
            if (r0 == 0) goto L_0x0020
            java.io.File r2 = r11.HISPj7KHQ7()
            java.lang.Object r0 = r0.invoke(r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x0020
            return r1
        L_0x0020:
            r0 = 1
            r11.rootVisited = r0
            java.io.File r0 = r11.HISPj7KHQ7()
            return r0
        L_0x0028:
            java.io.File[] r0 = r11.fileList
            if (r0 == 0) goto L_0x0045
            int r3 = r11.fileIndex
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)
            int r0 = r0.length
            if (r3 >= r0) goto L_0x0035
            goto L_0x0045
        L_0x0035:
            oOOO0O0O.oO0oO.SJowARcXwM r0 = r2.o0000OO0
            kotlin.jvm.functions.Function1 r0 = r0.onLeave
            if (r0 == 0) goto L_0x0044
            java.io.File r2 = r11.HISPj7KHQ7()
            r0.invoke(r2)
        L_0x0044:
            return r1
        L_0x0045:
            java.io.File[] r0 = r11.fileList
            if (r0 != 0) goto L_0x008d
            java.io.File r0 = r11.HISPj7KHQ7()
            java.io.File[] r0 = r0.listFiles()
            r11.fileList = r0
            if (r0 != 0) goto L_0x0073
            oOOO0O0O.oO0oO.SJowARcXwM r0 = r2.o0000OO0
            kotlin.jvm.functions.Function2 r0 = r0.onFail
            if (r0 == 0) goto L_0x0073
            java.io.File r3 = r11.HISPj7KHQ7()
            kotlin.io.AccessDeniedException r10 = new kotlin.io.AccessDeniedException
            java.io.File r5 = r11.HISPj7KHQ7()
            r8 = 2
            r9 = 0
            r6 = 0
            java.lang.String r7 = "Cannot list files in a directory"
            r4 = r10
            r4.<init>(r5, r6, r7, r8, r9)
            r0.invoke(r3, r10)
        L_0x0073:
            java.io.File[] r0 = r11.fileList
            if (r0 == 0) goto L_0x007d
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)
            int r0 = r0.length
            if (r0 != 0) goto L_0x008d
        L_0x007d:
            oOOO0O0O.oO0oO.SJowARcXwM r0 = r2.o0000OO0
            kotlin.jvm.functions.Function1 r0 = r0.onLeave
            if (r0 == 0) goto L_0x008c
            java.io.File r2 = r11.HISPj7KHQ7()
            r0.invoke(r2)
        L_0x008c:
            return r1
        L_0x008d:
            java.io.File[] r0 = r11.fileList
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)
            int r1 = r11.fileIndex
            int r2 = r1 + 1
            r11.fileIndex = r2
            r0 = r0[r1]
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oO.DxDJysLV5r.Wja3o2vx62():java.io.File");
    }
}
