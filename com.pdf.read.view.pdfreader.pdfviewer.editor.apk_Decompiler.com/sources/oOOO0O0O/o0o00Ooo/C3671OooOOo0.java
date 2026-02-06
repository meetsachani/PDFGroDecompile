package oOOO0O0O.o0O00Ooo;

import java.io.File;
import oOOO0O0O.o0O0OO0.DxDJysLV5r;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

/* renamed from: oOOO0O0O.o0O00Ooo.OooOOo0  reason: case insensitive filesystem */
public final class C3671OooOOo0 implements C3681OooOooO {
    private static final String TAG = "FileLoader";
    private final C3669OooOOOo fileOpener;

    public C3671OooOOo0(C3669OooOOOo oooOOOo) {
        this.fileOpener = oooOOOo;
    }

    public final /* bridge */ /* synthetic */ boolean HISPj7KHQ7(Object obj) {
        File file = (File) obj;
        return true;
    }

    public final C3679OooOoo Wja3o2vx62(Object obj, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        File file = (File) obj;
        return new C3679OooOoo(new DxDJysLV5r(file), new OooOOOO(file, this.fileOpener));
    }
}
