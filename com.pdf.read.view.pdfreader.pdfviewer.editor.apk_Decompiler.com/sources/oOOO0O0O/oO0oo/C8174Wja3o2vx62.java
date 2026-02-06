package oOOO0O0O.oO0oO;

import java.io.File;
import kotlin.io.AccessDeniedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C8174Wja3o2vx62 extends C8173HISPj7KHQ7 {
    public final /* synthetic */ R7N8DF4OVS HISPj7KHQ7;
    private boolean failed;
    private int fileIndex;
    @Nullable
    private File[] fileList;
    private boolean rootVisited;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C8174Wja3o2vx62(R7N8DF4OVS r7n8df4ovs, File file) {
        super(file);
        C8255OooO0o0.OooOOO0(file, "rootDir");
        this.HISPj7KHQ7 = r7n8df4ovs;
    }

    public final File Wja3o2vx62() {
        boolean z = this.failed;
        R7N8DF4OVS r7n8df4ovs = this.HISPj7KHQ7;
        if (!z && this.fileList == null) {
            Function1 DxDJysLV5r = r7n8df4ovs.o0000OO0.onEnter;
            if (DxDJysLV5r != null && !((Boolean) DxDJysLV5r.invoke(HISPj7KHQ7())).booleanValue()) {
                return null;
            }
            File[] listFiles = HISPj7KHQ7().listFiles();
            this.fileList = listFiles;
            if (listFiles == null) {
                Function2 BsUTWEAMAI = r7n8df4ovs.o0000OO0.onFail;
                if (BsUTWEAMAI != null) {
                    BsUTWEAMAI.invoke(HISPj7KHQ7(), new AccessDeniedException(HISPj7KHQ7(), (File) null, "Cannot list files in a directory", 2, (C8263OyIbF7L6XB) null));
                }
                this.failed = true;
            }
        }
        File[] fileArr = this.fileList;
        if (fileArr != null) {
            int i = this.fileIndex;
            C8255OooO0o0.OooOO0(fileArr);
            if (i < fileArr.length) {
                File[] fileArr2 = this.fileList;
                C8255OooO0o0.OooOO0(fileArr2);
                int i2 = this.fileIndex;
                this.fileIndex = i2 + 1;
                return fileArr2[i2];
            }
        }
        if (!this.rootVisited) {
            this.rootVisited = true;
            return HISPj7KHQ7();
        }
        Function1 R7N8DF4OVS = r7n8df4ovs.o0000OO0.onLeave;
        if (R7N8DF4OVS != null) {
            R7N8DF4OVS.invoke(HISPj7KHQ7());
        }
        return null;
    }
}
