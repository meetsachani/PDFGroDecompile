package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.pdf.PdfArray;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import javax.crypto.KeyGenerator;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class o0O0O00 {
    private ArrayList<Object> recipients = null;
    private byte[] seed = new byte[20];

    public o0O0O00() {
        try {
            KeyGenerator instance = KeyGenerator.getInstance("AES");
            instance.init(PsExtractor.AUDIO_STREAM, new SecureRandom());
            System.arraycopy(instance.generateKey().getEncoded(), 0, this.seed, 0, 20);
        } catch (NoSuchAlgorithmException unused) {
            this.seed = SecureRandom.getSeed(20);
        }
        this.recipients = new ArrayList<>();
    }

    public final byte[] DxDJysLV5r() {
        return (byte[]) this.seed.clone();
    }

    public final void HISPj7KHQ7(int i) {
        C2371HISPj7KHQ7.OooOo00(this.recipients.get(i));
        throw null;
    }

    public final PdfArray Wja3o2vx62() {
        PdfArray pdfArray = new PdfArray();
        int i = 0;
        while (i < this.recipients.size()) {
            pdfArray = null;
            try {
                HISPj7KHQ7(i);
                throw null;
            } catch (IOException | GeneralSecurityException unused) {
                i++;
            }
        }
        return pdfArray;
    }

    public final int eyd3OXAZgV() {
        return this.recipients.size();
    }
}
