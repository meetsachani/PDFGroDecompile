package oOOO0O0O.o0O0o0OO;

import com.dropbox.core.d.a$c;
import com.dropbox.core.d.a$e;
import java.io.IOException;
import oOOO0O0O.o0oOo0O0.C4826BsUTWEAMAI;
import oOOO0O0O.o0oOo0O0.C4827DxDJysLV5r;
import oOOO0O0O.o0oOo0O0.C4830Wja3o2vx62;

/* renamed from: oOOO0O0O.o0O0o0OO.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C3843eyd3OXAZgV {
    public abstract C3841Wja3o2vx62 BsUTWEAMAI();

    public abstract void DxDJysLV5r();

    public abstract C4826BsUTWEAMAI HISPj7KHQ7();

    public abstract void Wja3o2vx62();

    public final void eyd3OXAZgV(C4830Wja3o2vx62 wja3o2vx62) {
        C4826BsUTWEAMAI HISPj7KHQ7 = HISPj7KHQ7();
        try {
            int i = C4827DxDJysLV5r.HISPj7KHQ7;
            byte[] bArr = new byte[16384];
            while (true) {
                int read = wja3o2vx62.read(bArr);
                if (read == -1) {
                    HISPj7KHQ7.close();
                    return;
                }
                HISPj7KHQ7.write(bArr, 0, read);
            }
        } catch (IOException e) {
            throw new a$c(e);
        } catch (IOException e2) {
            throw new a$e(e2);
        } catch (Throwable th) {
            HISPj7KHQ7.close();
            throw th;
        }
    }
}
