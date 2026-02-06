package okhttp3.internal.cache2;

import java.io.IOException;
import java.nio.channels.FileChannel;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class FileOperator {
    @NotNull
    private final FileChannel fileChannel;

    public FileOperator(@NotNull FileChannel fileChannel2) {
        C8255OooO0o0.OooOOO0(fileChannel2, "fileChannel");
        this.fileChannel = fileChannel2;
    }

    public final void read(long j, @NotNull C8803OyIbF7L6XB oyIbF7L6XB, long j2) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "sink");
        if (j2 >= 0) {
            while (j2 > 0) {
                long transferTo = this.fileChannel.transferTo(j, j2, oyIbF7L6XB);
                j += transferTo;
                j2 -= transferTo;
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    public final void write(long j, @NotNull C8803OyIbF7L6XB oyIbF7L6XB, long j2) throws IOException {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "source");
        if (j2 < 0 || j2 > oyIbF7L6XB.o000oOoO()) {
            throw new IndexOutOfBoundsException();
        }
        while (j2 > 0) {
            long transferFrom = this.fileChannel.transferFrom(oyIbF7L6XB, j, j2);
            j += transferFrom;
            j2 -= transferFrom;
        }
    }
}
