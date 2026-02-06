package oOOO0O0O.oO00Ooo;

import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO00OoOo.C7373R7N8DF4OVS;
import oOOO0O0O.oO00Ooo0.C7390Wja3o2vx62;
import oOOO0O0O.oO00o00o.BsUTWEAMAI;
import oOOO0O0O.oO0OOOOo.HISPj7KHQ7;
import oOOO0O0O.oO0OOOOo.Wja3o2vx62;
import oOOO0O0O.oO0OoOo0.C7968HISPj7KHQ7;
import oOOO0O0O.oO0OoOo0.C7978eyd3OXAZgV;
import oOOO0O0O.oO0oOOOo.C8280BsUTWEAMAI;
import oOOO0O0O.oO0oOOOo.C8282HISPj7KHQ7;
import oOOO0O0O.oO0oOOOo.C8286cWbN6pumKk;
import oOOO0O0O.oOOoOOO0.C9555BsUTWEAMAI;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9561OooO0OO;
import oOOO0O0O.oOOoOOO0.C9571OyIbF7L6XB;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;
import okhttp3.internal.http2.Http2Connection;

/* renamed from: oOOO0O0O.oO00Ooo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7386Wja3o2vx62 implements Closeable {
    private static final int[] RESERVE_BYTE_RANGE = {0, Http2Connection.DEGRADED_PONG_TIMEOUT_NS, Http2Connection.DEGRADED_PONG_TIMEOUT_NS, Http2Connection.DEGRADED_PONG_TIMEOUT_NS};
    private C7968HISPj7KHQ7 accessPermission;
    private boolean allSecurityToBeRemoved;
    private final C9555BsUTWEAMAI document;
    private C7388eyd3OXAZgV documentCatalog;
    private Long documentId;
    private C7379DxDJysLV5r documentInformation;
    private C7978eyd3OXAZgV encryption;
    private final Set<Object> fontsToClose = new HashSet();
    private final Set<Object> fontsToSubset = new HashSet();
    private final C8280BsUTWEAMAI pdfSource;
    private C7382OooO0O0 resourceCache = new C7380HISPj7KHQ7();
    private HISPj7KHQ7 signInterface;
    private boolean signatureAdded = false;
    private Wja3o2vx62 signingSupport;

    static {
        BsUTWEAMAI.o0000OO0.eyd3OXAZgV(new float[]{1.0f, 1.0f, 1.0f, 1.0f});
        try {
            C9561OooO0OO.OooOo0o("0");
            C9561OooO0OO.OooOo0o("1");
        } catch (IOException unused) {
        }
    }

    public C7386Wja3o2vx62() {
        C8286cWbN6pumKk cwbn6pumkk;
        C8282HISPj7KHQ7 hISPj7KHQ7 = new C8282HISPj7KHQ7();
        try {
            cwbn6pumkk = new C8286cWbN6pumKk(hISPj7KHQ7);
        } catch (IOException e) {
            Log.w("PdfBox-Android", "Error initializing scratch file: " + e.getMessage() + ". Fall back to main memory usage only.");
            try {
                cwbn6pumkk = new C8286cWbN6pumKk(new C8282HISPj7KHQ7());
            } catch (IOException unused) {
                cwbn6pumkk = null;
            }
        }
        C9555BsUTWEAMAI bsUTWEAMAI = new C9555BsUTWEAMAI(cwbn6pumkk);
        this.document = bsUTWEAMAI;
        this.pdfSource = null;
        C9556DxDJysLV5r dxDJysLV5r = new C9556DxDJysLV5r();
        bsUTWEAMAI.o0000O0O(dxDJysLV5r);
        C9556DxDJysLV5r dxDJysLV5r2 = new C9556DxDJysLV5r();
        dxDJysLV5r.o000OO(C9559OooO00o.o00O0o00, dxDJysLV5r2);
        C9559OooO00o oooO00o = C9559OooO00o.o00OO0;
        dxDJysLV5r2.o000OO(oooO00o, C9559OooO00o.o000OoO);
        dxDJysLV5r2.o000OO(C9559OooO00o.o00OO0o, C9559OooO00o.OooOo0o("1.4"));
        C9556DxDJysLV5r dxDJysLV5r3 = new C9556DxDJysLV5r();
        C9559OooO00o oooO00o2 = C9559OooO00o.o00O0O00;
        dxDJysLV5r2.o000OO(oooO00o2, dxDJysLV5r3);
        dxDJysLV5r3.o000OO(oooO00o, oooO00o2);
        dxDJysLV5r3.o000OO(C9559OooO00o.o000ooO, new C9557HISPj7KHQ7());
        dxDJysLV5r3.o000OO(C9559OooO00o.o000OO0O, C9571OyIbF7L6XB.o0000OO0);
    }

    public static C7386Wja3o2vx62 OooOOO(File file, String str) {
        C8286cWbN6pumKk cwbn6pumkk;
        C8282HISPj7KHQ7 hISPj7KHQ7 = new C8282HISPj7KHQ7();
        com.tom_roush.pdfbox.io.HISPj7KHQ7 hISPj7KHQ72 = new com.tom_roush.pdfbox.io.HISPj7KHQ7(file);
        try {
            cwbn6pumkk = new C8286cWbN6pumKk(hISPj7KHQ7);
            C7373R7N8DF4OVS r7n8df4ovs = new C7373R7N8DF4OVS(hISPj7KHQ72, str, cwbn6pumkk);
            r7n8df4ovs.OoooOO0();
            C9555BsUTWEAMAI bsUTWEAMAI = r7n8df4ovs.Wja3o2vx62;
            if (bsUTWEAMAI != null) {
                C7386Wja3o2vx62 wja3o2vx62 = new C7386Wja3o2vx62(bsUTWEAMAI, (com.tom_roush.pdfbox.io.HISPj7KHQ7) r7n8df4ovs.DxDJysLV5r, r7n8df4ovs.OooOo00());
                wja3o2vx62.encryption = r7n8df4ovs.OooOo0();
                return wja3o2vx62;
            }
            throw new IOException("You must parse the document first before calling getDocument()");
        } catch (IOException e) {
            C4651Wja3o2vx62.OooOOO0(cwbn6pumkk);
            throw e;
        } catch (IOException e2) {
            C4651Wja3o2vx62.OooOOO0(hISPj7KHQ72);
            throw e2;
        }
    }

    public final Long DxDJysLV5r() {
        return this.documentId;
    }

    public final C7382OooO0O0 OooO0O0() {
        return this.resourceCache;
    }

    public final boolean OooO0oo() {
        return this.allSecurityToBeRemoved;
    }

    public final void OooOOOo(File file) {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
        if (!this.document.isClosed()) {
            Iterator<Object> it2 = this.fontsToSubset.iterator();
            if (!it2.hasNext()) {
                this.fontsToSubset.clear();
                C7390Wja3o2vx62 wja3o2vx62 = new C7390Wja3o2vx62(bufferedOutputStream);
                try {
                    wja3o2vx62.OoooO00(this);
                } finally {
                    wja3o2vx62.close();
                }
            } else {
                C2371HISPj7KHQ7.OooOo00(it2.next());
                throw null;
            }
        } else {
            throw new IOException("Cannot save a document which has been closed");
        }
    }

    public final void OooOOoo() {
        this.allSecurityToBeRemoved = true;
    }

    public final C7978eyd3OXAZgV OyIbF7L6XB() {
        if (this.encryption == null && this.document.o0Oo0oo()) {
            this.encryption = new C7978eyd3OXAZgV(this.document.Oooo00O());
        }
        return this.encryption;
    }

    public final void Wja3o2vx62(C7378BsUTWEAMAI bsUTWEAMAI) {
        if (this.documentCatalog == null) {
            C9574Wja3o2vx62 o000oOoO = this.document.OoooOoO().o000oOoO(C9559OooO00o.o00O0o00);
            if (o000oOoO instanceof C9556DxDJysLV5r) {
                this.documentCatalog = new C7388eyd3OXAZgV(this, (C9556DxDJysLV5r) o000oOoO);
            } else {
                this.documentCatalog = new C7388eyd3OXAZgV(this);
            }
        }
        this.documentCatalog.HISPj7KHQ7().Wja3o2vx62(bsUTWEAMAI);
    }

    public final void close() {
        if (!this.document.isClosed()) {
            IOException OooOO0o = C4651Wja3o2vx62.OooOO0o(this.document, "COSDocument", (IOException) null);
            C8280BsUTWEAMAI bsUTWEAMAI = this.pdfSource;
            if (bsUTWEAMAI != null) {
                OooOO0o = C4651Wja3o2vx62.OooOO0o(bsUTWEAMAI, "RandomAccessRead pdfSource", OooOO0o);
            }
            for (Object OooOo00 : this.fontsToClose) {
                C2371HISPj7KHQ7.OooOo00(OooOo00);
                OooOO0o = C4651Wja3o2vx62.OooOO0o((Closeable) null, "TrueTypeFont", OooOO0o);
            }
            if (OooOO0o != null) {
                throw OooOO0o;
            }
        }
    }

    public final C9555BsUTWEAMAI eyd3OXAZgV() {
        return this.document;
    }

    public C7386Wja3o2vx62(C9555BsUTWEAMAI bsUTWEAMAI, com.tom_roush.pdfbox.io.HISPj7KHQ7 hISPj7KHQ7, C7968HISPj7KHQ7 hISPj7KHQ72) {
        this.document = bsUTWEAMAI;
        this.pdfSource = hISPj7KHQ7;
        this.accessPermission = hISPj7KHQ72;
    }
}
