package oOOO0O0O.o0OOooO;

import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* renamed from: oOOO0O0O.o0OOooO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4491Wja3o2vx62 {
    private final ByteArrayOutputStream byteArrayOutputStream;
    private final DataOutputStream dataOutputStream;

    public C4491Wja3o2vx62() {
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(512);
        this.byteArrayOutputStream = byteArrayOutputStream2;
        this.dataOutputStream = new DataOutputStream(byteArrayOutputStream2);
    }

    public final byte[] HISPj7KHQ7(EventMessage eventMessage) {
        this.byteArrayOutputStream.reset();
        try {
            DataOutputStream dataOutputStream2 = this.dataOutputStream;
            dataOutputStream2.writeBytes(eventMessage.o0000OO0);
            dataOutputStream2.writeByte(0);
            String str = eventMessage.o0000OO;
            if (str == null) {
                str = "";
            }
            DataOutputStream dataOutputStream3 = this.dataOutputStream;
            dataOutputStream3.writeBytes(str);
            dataOutputStream3.writeByte(0);
            this.dataOutputStream.writeLong(eventMessage.o0000OOO);
            this.dataOutputStream.writeLong(eventMessage.o0000OOo);
            this.dataOutputStream.write(eventMessage.o0000Oo0);
            this.dataOutputStream.flush();
            return this.byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
