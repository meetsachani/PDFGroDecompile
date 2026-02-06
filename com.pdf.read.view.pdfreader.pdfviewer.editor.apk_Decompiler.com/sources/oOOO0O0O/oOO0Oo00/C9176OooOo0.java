package oOOO0O0O.oOO0oo00;

import java.io.ByteArrayInputStream;
import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.util.HashSet;
import java.util.Set;

/* renamed from: oOOO0O0O.oOO0oo00.OooOo0  reason: case insensitive filesystem */
public final class C9176OooOo0 extends ObjectInputStream {
    private static final Set components;
    private boolean found = false;
    private final Class mainClass;

    static {
        HashSet hashSet = new HashSet();
        components = hashSet;
        hashSet.add("java.util.TreeMap");
        hashSet.add("java.lang.Integer");
        hashSet.add("java.lang.Number");
        hashSet.add("org.bouncycastle.pqc.crypto.xmss.BDS");
        hashSet.add("java.util.ArrayList");
        hashSet.add("org.bouncycastle.pqc.crypto.xmss.XMSSNode");
        hashSet.add("[B");
        hashSet.add("java.util.LinkedList");
        hashSet.add("java.util.Stack");
        hashSet.add("java.util.Vector");
        hashSet.add("[Ljava.lang.Object;");
        hashSet.add("org.bouncycastle.pqc.crypto.xmss.BDSTreeHash");
    }

    public C9176OooOo0(Class cls, ByteArrayInputStream byteArrayInputStream) {
        super(byteArrayInputStream);
        this.mainClass = cls;
    }

    public final Class resolveClass(ObjectStreamClass objectStreamClass) {
        if (!this.found) {
            if (objectStreamClass.getName().equals(this.mainClass.getName())) {
                this.found = true;
            } else {
                throw new InvalidClassException("unexpected class: ", objectStreamClass.getName());
            }
        } else if (!components.contains(objectStreamClass.getName())) {
            throw new InvalidClassException("unexpected class: ", objectStreamClass.getName());
        }
        return super.resolveClass(objectStreamClass);
    }
}
