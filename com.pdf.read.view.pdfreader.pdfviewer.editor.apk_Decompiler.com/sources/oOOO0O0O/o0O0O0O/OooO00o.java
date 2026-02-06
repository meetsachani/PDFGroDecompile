package oOOO0O0O.o0O0o0O;

import com.dropbox.core.d.a$c;
import com.dropbox.core.e;
import com.dropbox.core.f;
import com.dropbox.core.n;
import com.dropbox.core.q;
import com.fasterxml.jackson.core.JsonProcessingException;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import oOOO0O0O.o0O0o0OO.C3836OooO00o;
import oOOO0O0O.o0O0o0OO.C3841Wja3o2vx62;
import oOOO0O0O.o0O0o0OO.C3843eyd3OXAZgV;
import oOOO0O0O.o0O0o0o.C3856eyd3OXAZgV;
import oOOO0O0O.o0oOo0O0.C4827DxDJysLV5r;
import oOOO0O0O.o0oOo0O0.C4830Wja3o2vx62;

public abstract class OooO00o implements Closeable {
    private final C3843eyd3OXAZgV a;

    /* renamed from: b  reason: collision with root package name */
    private final C3856eyd3OXAZgV f4103b;
    private final C3856eyd3OXAZgV c;
    private boolean d = false;
    private boolean e = false;
    private final String f;

    public OooO00o(C3836OooO00o oooO00o, C3856eyd3OXAZgV eyd3oxazgv, C3856eyd3OXAZgV eyd3oxazgv2, String str) {
        this.a = oooO00o;
        this.f4103b = eyd3oxazgv;
        this.c = eyd3oxazgv2;
        this.f = str;
    }

    public final Object DxDJysLV5r(FileInputStream fileInputStream, long j) {
        int i = C4827DxDJysLV5r.HISPj7KHQ7;
        C4830Wja3o2vx62 wja3o2vx62 = new C4830Wja3o2vx62(fileInputStream, j);
        try {
            this.a.Wja3o2vx62();
            this.a.eyd3OXAZgV(wja3o2vx62);
            Object eyd3OXAZgV = eyd3OXAZgV();
            close();
            return eyd3OXAZgV;
        } catch (a$c e2) {
            throw e2.getCause();
        } catch (IOException e3) {
            throw new q(e3);
        } catch (Throwable th) {
            close();
            throw th;
        }
    }

    public abstract f Wja3o2vx62(n nVar);

    public final void close() {
        if (!this.d) {
            this.a.DxDJysLV5r();
            this.d = true;
        }
    }

    public final Object eyd3OXAZgV() {
        if (this.d) {
            throw new IllegalStateException("This uploader is already closed.");
        } else if (!this.e) {
            C3841Wja3o2vx62 wja3o2vx62 = null;
            try {
                wja3o2vx62 = this.a.BsUTWEAMAI();
                if (wja3o2vx62.HISPj7KHQ7() == 200) {
                    Object HISPj7KHQ7 = this.f4103b.HISPj7KHQ7(wja3o2vx62.Wja3o2vx62());
                    InputStream Wja3o2vx62 = wja3o2vx62.Wja3o2vx62();
                    int i = C4827DxDJysLV5r.HISPj7KHQ7;
                    if (Wja3o2vx62 != null) {
                        try {
                            Wja3o2vx62.close();
                        } catch (IOException unused) {
                        }
                    }
                    this.e = true;
                    return HISPj7KHQ7;
                } else if (wja3o2vx62.HISPj7KHQ7() == 409) {
                    throw Wja3o2vx62(n.a(this.c, wja3o2vx62, this.f));
                } else {
                    throw C3827OyIbF7L6XB.HISPj7KHQ7(wja3o2vx62);
                }
            } catch (JsonProcessingException e2) {
                String R7N8DF4OVS = C3827OyIbF7L6XB.R7N8DF4OVS(wja3o2vx62, "X-Dropbox-Request-Id");
                throw new e(R7N8DF4OVS, "Bad JSON in response: " + e2, e2);
            } catch (IOException e3) {
                throw new q(e3);
            } catch (Throwable th) {
                if (wja3o2vx62 != null) {
                    InputStream Wja3o2vx622 = wja3o2vx62.Wja3o2vx62();
                    int i2 = C4827DxDJysLV5r.HISPj7KHQ7;
                    if (Wja3o2vx622 != null) {
                        try {
                            Wja3o2vx622.close();
                        } catch (IOException unused2) {
                        }
                    }
                }
                this.e = true;
                throw th;
            }
        } else {
            throw new IllegalStateException("This uploader is already finished and cannot be used to upload more data.");
        }
    }
}
