package oOOO0O0O.o0o00oo0;

import com.google.protobuf.ByteString;
import com.google.protobuf.C5699OooOo0o;
import com.google.protobuf.C5718OoooO00;
import java.io.IOException;
import java.util.Map;

/* renamed from: oOOO0O0O.o0o00oo0.OooOoO0  reason: case insensitive filesystem */
public abstract class C6126OooOoO0 {
    public abstract int extensionNumber(Map.Entry<?, ?> entry);

    public abstract Object findExtensionByNumber(OooOo oooOo, o0O0O00 o0o0o00, int i);

    public abstract C5699OooOo0o getExtensions(Object obj);

    public abstract C5699OooOo0o getMutableExtensions(Object obj);

    public abstract boolean hasExtensions(o0O0O00 o0o0o00);

    public abstract void makeImmutable(Object obj);

    public abstract <UT, UB> UB parseExtension(Object obj, C6168o00000oo o00000oo, Object obj2, OooOo oooOo, C5699OooOo0o oooOo0o, UB ub, C5718OoooO00 ooooO00) throws IOException;

    public abstract void parseLengthPrefixedMessageSetItem(C6168o00000oo o00000oo, Object obj, OooOo oooOo, C5699OooOo0o oooOo0o) throws IOException;

    public abstract void parseMessageSetItem(ByteString byteString, Object obj, OooOo oooOo, C5699OooOo0o oooOo0o) throws IOException;

    public abstract void serializeExtension(o000O000 o000o000, Map.Entry<?, ?> entry) throws IOException;

    public abstract void setExtensions(Object obj, C5699OooOo0o oooOo0o);
}
