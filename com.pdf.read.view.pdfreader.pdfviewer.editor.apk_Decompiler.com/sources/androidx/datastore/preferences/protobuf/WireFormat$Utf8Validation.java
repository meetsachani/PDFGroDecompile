package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import oOOO0O0O.o000oOoo.C1681OooO0oo;

enum WireFormat$Utf8Validation {
    LOOSE {
        public Object readString(C1681OooO0oo oooO0oo) throws IOException {
            return oooO0oo.OooOOO0();
        }
    },
    STRICT {
        public Object readString(C1681OooO0oo oooO0oo) throws IOException {
            return oooO0oo.OooOOO();
        }
    },
    LAZY {
        public Object readString(C1681OooO0oo oooO0oo) throws IOException {
            return oooO0oo.OooO00o();
        }
    };

    public abstract Object readString(C1681OooO0oo oooO0oo) throws IOException;
}
