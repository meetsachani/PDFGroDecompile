package kotlin.collections.builders;

import java.io.Externalizable;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collection;
import kotlin.collections.EmptyList;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oO0O0.C8228OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class SerializedCollection implements Externalizable {
    @NotNull
    public static final C8228OooO0OO Companion = new Object();
    private static final long serialVersionUID = 0;
    public static final int tagList = 0;
    public static final int tagSet = 1;
    @NotNull
    private Collection<?> collection;
    private final int tag;

    public SerializedCollection() {
        this(EmptyList.INSTANCE, 0);
    }

    private final Object readResolve() {
        return this.collection;
    }

    public void readExternal(@NotNull ObjectInput objectInput) {
        Collection<?> collection2;
        C8255OooO0o0.OooOOO0(objectInput, "input");
        byte readByte = objectInput.readByte();
        byte b2 = readByte & 1;
        if ((readByte & -2) == 0) {
            int readInt = objectInput.readInt();
            if (readInt >= 0) {
                int i = 0;
                if (b2 == 0) {
                    ListBuilder listBuilder = new ListBuilder(readInt);
                    while (i < readInt) {
                        listBuilder.add(objectInput.readObject());
                        i++;
                    }
                    collection2 = listBuilder.build();
                } else if (b2 == 1) {
                    SetBuilder setBuilder = new SetBuilder(readInt);
                    while (i < readInt) {
                        setBuilder.add(objectInput.readObject());
                        i++;
                    }
                    collection2 = setBuilder.build();
                } else {
                    throw new InvalidObjectException(C0810OooO0o.OooO0Oo("Unsupported collection type tag: ", b2, '.'));
                }
                this.collection = collection2;
                return;
            }
            throw new InvalidObjectException(C0810OooO0o.OooO0Oo("Illegal size value: ", readInt, '.'));
        }
        throw new InvalidObjectException(C0810OooO0o.OooO0Oo("Unsupported flags value: ", readByte, '.'));
    }

    public void writeExternal(@NotNull ObjectOutput objectOutput) {
        C8255OooO0o0.OooOOO0(objectOutput, "output");
        objectOutput.writeByte(this.tag);
        objectOutput.writeInt(this.collection.size());
        for (Object writeObject : this.collection) {
            objectOutput.writeObject(writeObject);
        }
    }

    public SerializedCollection(@NotNull Collection<?> collection2, int i) {
        C8255OooO0o0.OooOOO0(collection2, "collection");
        this.collection = collection2;
        this.tag = i;
    }
}
