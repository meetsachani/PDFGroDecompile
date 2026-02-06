package kotlin.collections.builders;

import java.io.Externalizable;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Map;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0O0.C8229OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class SerializedMap implements Externalizable {
    @NotNull
    public static final C8229OooO0Oo Companion = new Object();
    private static final long serialVersionUID = 0;
    @NotNull
    private Map<?, ?> map;

    public SerializedMap(@NotNull Map<?, ?> map2) {
        C8255OooO0o0.OooOOO0(map2, "map");
        this.map = map2;
    }

    private final Object readResolve() {
        return this.map;
    }

    public void readExternal(@NotNull ObjectInput objectInput) {
        C8255OooO0o0.OooOOO0(objectInput, "input");
        byte readByte = objectInput.readByte();
        if (readByte == 0) {
            int readInt = objectInput.readInt();
            if (readInt >= 0) {
                MapBuilder mapBuilder = new MapBuilder(readInt);
                for (int i = 0; i < readInt; i++) {
                    mapBuilder.put(objectInput.readObject(), objectInput.readObject());
                }
                this.map = mapBuilder.build();
                return;
            }
            throw new InvalidObjectException(C0810OooO0o.OooO0Oo("Illegal size value: ", readInt, '.'));
        }
        throw new InvalidObjectException(C2371HISPj7KHQ7.cWbN6pumKk(readByte, "Unsupported flags value: "));
    }

    public void writeExternal(@NotNull ObjectOutput objectOutput) {
        C8255OooO0o0.OooOOO0(objectOutput, "output");
        objectOutput.writeByte(0);
        objectOutput.writeInt(this.map.size());
        for (Map.Entry next : this.map.entrySet()) {
            objectOutput.writeObject(next.getKey());
            objectOutput.writeObject(next.getValue());
        }
    }

    public SerializedMap() {
        this(HISPj7KHQ7.BsUTWEAMAI());
    }
}
