package oOOO0O0O.o00oOOO0;

import coil.disk.HISPj7KHQ7;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oooOO.C8769OooO00o;
import oOOO0O0O.oO0oooOO.C8787OooOo;

/* renamed from: oOOO0O0O.o00oOOO0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C3090DxDJysLV5r {
    public final /* synthetic */ HISPj7KHQ7 HISPj7KHQ7;
    private final ArrayList<C8787OooOo> cleanFiles;
    private C3098eyd3OXAZgV currentEditor;
    private final ArrayList<C8787OooOo> dirtyFiles;
    private final String key;
    private final long[] lengths;
    private int lockingSnapshotCount;
    private boolean readable;
    private boolean zombie;

    public C3090DxDJysLV5r(HISPj7KHQ7 hISPj7KHQ7, String str) {
        this.HISPj7KHQ7 = hISPj7KHQ7;
        this.key = str;
        this.lengths = new long[hISPj7KHQ7.valueCount];
        this.cleanFiles = new ArrayList<>(hISPj7KHQ7.valueCount);
        this.dirtyFiles = new ArrayList<>(hISPj7KHQ7.valueCount);
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        int OooO0oo = hISPj7KHQ7.valueCount;
        for (int i = 0; i < OooO0oo; i++) {
            sb.append(i);
            this.cleanFiles.add(this.HISPj7KHQ7.directory.cWbN6pumKk(sb.toString()));
            sb.append(".tmp");
            this.dirtyFiles.add(this.HISPj7KHQ7.directory.cWbN6pumKk(sb.toString()));
            sb.setLength(length);
        }
    }

    public final long[] BsUTWEAMAI() {
        return this.lengths;
    }

    public final String DxDJysLV5r() {
        return this.key;
    }

    public final ArrayList HISPj7KHQ7() {
        return this.cleanFiles;
    }

    public final void OooO00o(List list) {
        if (list.size() == this.HISPj7KHQ7.valueCount) {
            try {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    this.lengths[i] = Long.parseLong((String) list.get(i));
                }
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + list);
            }
        } else {
            throw new IOException("unexpected journal line: " + list);
        }
    }

    public final void OooO0O0(int i) {
        this.lockingSnapshotCount = i;
    }

    public final void OooO0OO() {
        this.readable = true;
    }

    public final void OooO0Oo() {
        this.zombie = true;
    }

    public final void OooO0o(C8769OooO00o oooO00o) {
        for (long OoooO : this.lengths) {
            oooO00o.writeByte(32).OoooO(OoooO);
        }
    }

    public final C3089BsUTWEAMAI OooO0o0() {
        if (!this.readable || this.currentEditor != null || this.zombie) {
            return null;
        }
        ArrayList<C8787OooOo> arrayList = this.cleanFiles;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
            if (i < size) {
                if (!hISPj7KHQ7.fileSystem.cWbN6pumKk(arrayList.get(i))) {
                    try {
                        hISPj7KHQ7.o0Oo0oo(this);
                    } catch (IOException unused) {
                    }
                    return null;
                }
                i++;
            } else {
                this.lockingSnapshotCount++;
                return new C3089BsUTWEAMAI(hISPj7KHQ7, this);
            }
        }
    }

    public final void OyIbF7L6XB(C3098eyd3OXAZgV eyd3oxazgv) {
        this.currentEditor = eyd3oxazgv;
    }

    public final int R7N8DF4OVS() {
        return this.lockingSnapshotCount;
    }

    public final boolean SJowARcXwM() {
        return this.zombie;
    }

    public final C3098eyd3OXAZgV Wja3o2vx62() {
        return this.currentEditor;
    }

    public final boolean cWbN6pumKk() {
        return this.readable;
    }

    public final ArrayList eyd3OXAZgV() {
        return this.dirtyFiles;
    }
}
