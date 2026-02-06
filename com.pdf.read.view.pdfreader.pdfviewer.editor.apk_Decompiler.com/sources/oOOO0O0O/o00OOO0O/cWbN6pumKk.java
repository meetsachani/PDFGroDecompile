package oOOO0O0O.o00OoO0o;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Objects;

public final class cWbN6pumKk {
    private static final int SCHEMA = 1;
    public final long DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final int Wja3o2vx62;
    public final long eyd3OXAZgV;

    public cWbN6pumKk(int i, int i2, long j, long j2) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = i2;
        this.eyd3OXAZgV = j;
        this.DxDJysLV5r = j2;
    }

    public static cWbN6pumKk HISPj7KHQ7(File file) {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return cwbn6pumkk;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void Wja3o2vx62(File file) {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.HISPj7KHQ7);
            dataOutputStream.writeInt(this.Wja3o2vx62);
            dataOutputStream.writeLong(this.eyd3OXAZgV);
            dataOutputStream.writeLong(this.DxDJysLV5r);
            dataOutputStream.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof cWbN6pumKk)) {
            return false;
        }
        cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) obj;
        return this.Wja3o2vx62 == cwbn6pumkk.Wja3o2vx62 && this.eyd3OXAZgV == cwbn6pumkk.eyd3OXAZgV && this.HISPj7KHQ7 == cwbn6pumkk.HISPj7KHQ7 && this.DxDJysLV5r == cwbn6pumkk.DxDJysLV5r;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Integer.valueOf(this.Wja3o2vx62), Long.valueOf(this.eyd3OXAZgV), Integer.valueOf(this.HISPj7KHQ7), Long.valueOf(this.DxDJysLV5r)});
    }
}
