package oOOO0O0O.oO0oooOO;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oO0.OooOOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0oooOO.OooOOoo  reason: case insensitive filesystem */
public class C8786OooOOoo extends C8768OooO {
    public static ArrayList OooO0oO(C8787OooOo oooOo, boolean z) {
        File SJowARcXwM = oooOo.SJowARcXwM();
        String[] list = SJowARcXwM.list();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                C8255OooO0o0.OooOO0o(str, "it");
                arrayList.add(oooOo.cWbN6pumKk(str));
            }
            OooOOOO.o0ooOOo(arrayList);
            return arrayList;
        } else if (!z) {
            return null;
        } else {
            if (!SJowARcXwM.exists()) {
                throw new FileNotFoundException("no such file: " + oooOo);
            }
            throw new IOException("failed to list " + oooOo);
        }
    }

    public final void BsUTWEAMAI(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "path");
        if (!Thread.interrupted()) {
            File SJowARcXwM = oooOo.SJowARcXwM();
            if (!SJowARcXwM.delete() && SJowARcXwM.exists()) {
                throw new IOException("failed to delete " + oooOo);
            }
            return;
        }
        throw new InterruptedIOException("interrupted");
    }

    public final void DxDJysLV5r(C8787OooOo oooOo) {
        if (!oooOo.SJowARcXwM().mkdir()) {
            C8776OooO0oo OooO0O0 = OooO0O0(oooOo);
            if (OooO0O0 == null || !OooO0O0.BsUTWEAMAI()) {
                throw new IOException("failed to create directory: " + oooOo);
            }
        }
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.oO0oooOO.Oooo0, java.lang.Object] */
    public final C8797OooOooO HISPj7KHQ7(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "file");
        File SJowARcXwM = oooOo.SJowARcXwM();
        int i = C8788OooOo0.HISPj7KHQ7;
        return new C8791OooOo0o(new FileOutputStream(SJowARcXwM, true), new Object());
    }

    public C8776OooO0oo OooO0O0(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "path");
        File SJowARcXwM = oooOo.SJowARcXwM();
        boolean isFile = SJowARcXwM.isFile();
        boolean isDirectory = SJowARcXwM.isDirectory();
        long lastModified = SJowARcXwM.lastModified();
        long length = SJowARcXwM.length();
        if (!isFile && !isDirectory && lastModified == 0 && length == 0 && !SJowARcXwM.exists()) {
            return null;
        }
        return new C8776OooO0oo(isFile, isDirectory, (C8787OooOo) null, Long.valueOf(length), (Long) null, Long.valueOf(lastModified), (Long) null);
    }

    public final C8775OooO0oO OooO0OO(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "file");
        return new C8784OooOOo(false, new RandomAccessFile(oooOo.SJowARcXwM(), CampaignEx.JSON_KEY_AD_R));
    }

    public final C8775OooO0oO OooO0Oo(C8787OooOo oooOo) {
        return new C8784OooOOo(true, new RandomAccessFile(oooOo.SJowARcXwM(), "rw"));
    }

    public final Oooo000 OooO0o(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "file");
        return SJowARcXwM.OooOooO(oooOo.SJowARcXwM());
    }

    public final C8797OooOooO OooO0o0(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "file");
        return SJowARcXwM.OooOoo(oooOo.SJowARcXwM());
    }

    public final List OyIbF7L6XB(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "dir");
        return OooO0oO(oooOo, false);
    }

    public final List SJowARcXwM(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "dir");
        ArrayList OooO0oO = OooO0oO(oooOo, true);
        C8255OooO0o0.OooOO0(OooO0oO);
        return OooO0oO;
    }

    public void Wja3o2vx62(C8787OooOo oooOo, C8787OooOo oooOo2) {
        C8255OooO0o0.OooOOO0(oooOo, "source");
        C8255OooO0o0.OooOOO0(oooOo2, "target");
        if (!oooOo.SJowARcXwM().renameTo(oooOo2.SJowARcXwM())) {
            throw new IOException("failed to move " + oooOo + " to " + oooOo2);
        }
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
