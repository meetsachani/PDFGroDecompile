package oOOO0O0O.oOO0O0OO;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8815OooO0OO;
import oOOO0O0O.oO0oooOo.C8823OooOO0o;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO0OO.Wja3o2vx62;

public final class BsUTWEAMAI implements Wja3o2vx62 {
    private Hashtable pkcs12Attributes;
    private Vector pkcs12Ordering;

    public BsUTWEAMAI() {
        Hashtable hashtable = new Hashtable();
        Vector vector = new Vector();
        this.pkcs12Attributes = hashtable;
        this.pkcs12Ordering = vector;
    }

    public final void HISPj7KHQ7(ObjectInputStream objectInputStream) {
        Object readObject = objectInputStream.readObject();
        if (readObject instanceof Hashtable) {
            this.pkcs12Attributes = (Hashtable) readObject;
            this.pkcs12Ordering = (Vector) objectInputStream.readObject();
            return;
        }
        C8815OooO0OO oooO0OO = new C8815OooO0OO((byte[]) readObject);
        while (true) {
            C8812OooO oooO = (C8812OooO) oooO0OO.OooO0oo();
            if (oooO != null) {
                setBagAttribute(oooO, oooO0OO.OooO0oo());
            } else {
                return;
            }
        }
    }

    public final void Wja3o2vx62(ObjectOutputStream objectOutputStream) {
        if (this.pkcs12Ordering.size() == 0) {
            objectOutputStream.writeObject(new Hashtable());
            objectOutputStream.writeObject(new Vector());
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C8823OooOO0o oooOO0o = new C8823OooOO0o(byteArrayOutputStream);
        Enumeration elements = this.pkcs12Ordering.elements();
        while (elements.hasMoreElements()) {
            C8812OooO OooOOOO = C8812OooO.OooOOOO(elements.nextElement());
            if (OooOOOO != null) {
                OooOOOO.OooO0O0(oooOO0o, true);
                C8877cWbN6pumKk cwbn6pumkk = (C8877cWbN6pumKk) this.pkcs12Attributes.get(OooOOOO);
                if (cwbn6pumkk != null) {
                    cwbn6pumkk.BsUTWEAMAI().OooO0O0(oooOO0o, true);
                } else {
                    throw new IOException("null object detected");
                }
            } else {
                throw new IOException("null object detected");
            }
        }
        objectOutputStream.writeObject(byteArrayOutputStream.toByteArray());
    }

    public final C8877cWbN6pumKk getBagAttribute(C8812OooO oooO) {
        return (C8877cWbN6pumKk) this.pkcs12Attributes.get(oooO);
    }

    public final Enumeration getBagAttributeKeys() {
        return this.pkcs12Ordering.elements();
    }

    public final void setBagAttribute(C8812OooO oooO, C8877cWbN6pumKk cwbn6pumkk) {
        if (this.pkcs12Attributes.containsKey(oooO)) {
            this.pkcs12Attributes.put(oooO, cwbn6pumkk);
            return;
        }
        this.pkcs12Attributes.put(oooO, cwbn6pumkk);
        this.pkcs12Ordering.addElement(oooO);
    }
}
