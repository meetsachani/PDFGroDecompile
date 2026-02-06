package oOOO0O0O.o0o00oo0;

import com.google.protobuf.C5706OooOooo;
import com.google.protobuf.ProtoSyntax;

/* renamed from: oOOO0O0O.o0o00oo0.o0000OoO  reason: case insensitive filesystem */
public final class C6172o0000OoO implements o0Oo0oo {
    private final int[] checkInitialized;
    private final o0O0O00 defaultInstance;
    private final C6131OooOooo[] fields;
    private final boolean messageSetWireFormat;
    private final ProtoSyntax syntax;

    public C6172o0000OoO(ProtoSyntax protoSyntax, boolean z, int[] iArr, C6131OooOooo[] oooOoooArr, Object obj) {
        this.syntax = protoSyntax;
        this.messageSetWireFormat = z;
        this.checkInitialized = iArr;
        this.fields = oooOoooArr;
        this.defaultInstance = (o0O0O00) C5706OooOooo.checkNotNull(obj, "defaultInstance");
    }

    public static C6170o0000Oo newBuilder() {
        return new C6170o0000Oo();
    }

    public int[] getCheckInitialized() {
        return this.checkInitialized;
    }

    public o0O0O00 getDefaultInstance() {
        return this.defaultInstance;
    }

    public C6131OooOooo[] getFields() {
        return this.fields;
    }

    public ProtoSyntax getSyntax() {
        return this.syntax;
    }

    public boolean isMessageSetWireFormat() {
        return this.messageSetWireFormat;
    }

    public static C6170o0000Oo newBuilder(int i) {
        return new C6170o0000Oo(i);
    }
}
