package oOOO0O0O.o00oOOO0;

import coil.disk.HISPj7KHQ7;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.oO0oooOO.C8768OooO;
import oOOO0O0O.oO0oooOO.C8771OooO0OO;
import oOOO0O0O.oO0oooOO.C8787OooOo;
import okio.ByteString;

/* renamed from: oOOO0O0O.o00oOOO0.OooO00o  reason: case insensitive filesystem */
public final class C3092OooO00o implements C3096Wja3o2vx62 {
    private static final int ENTRY_DATA = 1;
    private static final int ENTRY_METADATA = 0;
    private final HISPj7KHQ7 cache;
    private final C8787OooOo directory;
    private final C8768OooO fileSystem;
    private final long maxSize;

    public C3092OooO00o(long j, eyd3OXAZgV eyd3oxazgv, C8768OooO oooO, C8787OooOo oooOo) {
        this.maxSize = j;
        this.directory = oooOo;
        this.fileSystem = oooO;
        this.cache = new HISPj7KHQ7(j, eyd3oxazgv, oooO, oooOo);
    }

    public final C3095SJowARcXwM HISPj7KHQ7(String str) {
        HISPj7KHQ7 hISPj7KHQ7 = this.cache;
        ByteString.Companion.getClass();
        C3098eyd3OXAZgV Oooo000 = hISPj7KHQ7.Oooo000(C8771OooO0OO.eyd3OXAZgV(str).sha256().hex());
        if (Oooo000 != null) {
            return new C3095SJowARcXwM(Oooo000);
        }
        return null;
    }

    public final C3093OyIbF7L6XB Wja3o2vx62(String str) {
        HISPj7KHQ7 hISPj7KHQ7 = this.cache;
        ByteString.Companion.getClass();
        C3089BsUTWEAMAI Oooo00O = hISPj7KHQ7.Oooo00O(C8771OooO0OO.eyd3OXAZgV(str).sha256().hex());
        if (Oooo00O != null) {
            return new C3093OyIbF7L6XB(Oooo00O);
        }
        return null;
    }

    public final C8768OooO eyd3OXAZgV() {
        return this.fileSystem;
    }
}
