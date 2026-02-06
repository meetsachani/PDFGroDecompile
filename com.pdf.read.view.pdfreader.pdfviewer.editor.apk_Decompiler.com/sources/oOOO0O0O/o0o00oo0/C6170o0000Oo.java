package oOOO0O0O.o0o00oo0;

import com.google.protobuf.C5706OooOooo;
import com.google.protobuf.ProtoSyntax;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: oOOO0O0O.o0o00oo0.o0000Oo  reason: case insensitive filesystem */
public final class C6170o0000Oo {
    private int[] checkInitialized;
    private Object defaultInstance;
    private final List<C6131OooOooo> fields;
    private boolean messageSetWireFormat;
    private ProtoSyntax syntax;
    private boolean wasBuilt;

    public C6170o0000Oo() {
        this.checkInitialized = null;
        this.fields = new ArrayList();
    }

    public C6172o0000OoO build() {
        if (this.wasBuilt) {
            throw new IllegalStateException("Builder can only build once");
        } else if (this.syntax != null) {
            this.wasBuilt = true;
            Collections.sort(this.fields);
            return new C6172o0000OoO(this.syntax, this.messageSetWireFormat, this.checkInitialized, (C6131OooOooo[]) this.fields.toArray(new C6131OooOooo[0]), this.defaultInstance);
        } else {
            throw new IllegalStateException("Must specify a proto syntax");
        }
    }

    public void withCheckInitialized(int[] iArr) {
        this.checkInitialized = iArr;
    }

    public void withDefaultInstance(Object obj) {
        this.defaultInstance = obj;
    }

    public void withField(C6131OooOooo oooOooo) {
        if (!this.wasBuilt) {
            this.fields.add(oooOooo);
            return;
        }
        throw new IllegalStateException("Builder can only build once");
    }

    public void withMessageSetWireFormat(boolean z) {
        this.messageSetWireFormat = z;
    }

    public void withSyntax(ProtoSyntax protoSyntax) {
        this.syntax = (ProtoSyntax) C5706OooOooo.checkNotNull(protoSyntax, "syntax");
    }

    public C6170o0000Oo(int i) {
        this.checkInitialized = null;
        this.fields = new ArrayList(i);
    }
}
