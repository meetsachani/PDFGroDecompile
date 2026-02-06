package oOOO0O0O.o00O0ooo;

import androidx.media3.common.Metadata;
import androidx.media3.extractor.metadata.icy.IcyInfo;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import oOOO0O0O.o00O0oOO.C2240Wja3o2vx62;
import oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.o00O0ooo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2244HISPj7KHQ7 extends Wja3o2vx62 {
    private static final Pattern METADATA_ELEMENT = Pattern.compile("(.+?)='(.*?)';", 32);
    private static final String STREAM_KEY_NAME = "streamtitle";
    private static final String STREAM_KEY_URL = "streamurl";
    private final CharsetDecoder iso88591Decoder = C5391OyIbF7L6XB.Wja3o2vx62.newDecoder();
    private final CharsetDecoder utf8Decoder = C5391OyIbF7L6XB.eyd3OXAZgV.newDecoder();

    /* JADX INFO: finally extract failed */
    public final Metadata OooOOOo(C2240Wja3o2vx62 wja3o2vx62, ByteBuffer byteBuffer) {
        String str;
        String str2 = null;
        try {
            str = this.utf8Decoder.decode(byteBuffer).toString();
        } catch (CharacterCodingException unused) {
            try {
                str = this.iso88591Decoder.decode(byteBuffer).toString();
                this.iso88591Decoder.reset();
                byteBuffer.rewind();
            } catch (CharacterCodingException unused2) {
                this.iso88591Decoder.reset();
                byteBuffer.rewind();
                str = null;
            } catch (Throwable th) {
                this.iso88591Decoder.reset();
                byteBuffer.rewind();
                throw th;
            }
        } finally {
            this.utf8Decoder.reset();
            byteBuffer.rewind();
        }
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        if (str == null) {
            return new Metadata(new IcyInfo(bArr, (String) null, (String) null));
        }
        Matcher matcher = METADATA_ELEMENT.matcher(str);
        String str3 = null;
        for (int i = 0; matcher.find(i); i = matcher.end()) {
            String group = matcher.group(1);
            String group2 = matcher.group(2);
            if (group != null) {
                String eyd3OXAZgV = C5362HISPj7KHQ7.eyd3OXAZgV(group);
                eyd3OXAZgV.getClass();
                if (eyd3OXAZgV.equals(STREAM_KEY_URL)) {
                    str3 = group2;
                } else if (eyd3OXAZgV.equals(STREAM_KEY_NAME)) {
                    str2 = group2;
                }
            }
        }
        return new Metadata(new IcyInfo(bArr, str2, str3));
    }
}
