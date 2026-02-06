package oOOO0O0O.oO0oooOO;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import oOOO0O0O.oO0O00o.C7678HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0oooOO.OooOo00  reason: case insensitive filesystem */
public final class C8789OooOo00 extends C8786OooOOoo {
    public static Long OooO0oo(FileTime fileTime) {
        long millis = fileTime.toMillis();
        Long valueOf = Long.valueOf(millis);
        if (millis != 0) {
            return valueOf;
        }
        return null;
    }

    public final C8776OooO0oo OooO0O0(C8787OooOo oooOo) {
        C8787OooOo oooOo2;
        C8255OooO0o0.OooOOO0(oooOo, "path");
        Path OyIbF7L6XB = oooOo.OyIbF7L6XB();
        Long l = null;
        try {
            BasicFileAttributes readAttributes = Files.readAttributes(OyIbF7L6XB, BasicFileAttributes.class, new LinkOption[]{LinkOption.NOFOLLOW_LINKS});
            Path readSymbolicLink = readAttributes.isSymbolicLink() ? Files.readSymbolicLink(OyIbF7L6XB) : null;
            boolean isRegularFile = readAttributes.isRegularFile();
            boolean isDirectory = readAttributes.isDirectory();
            if (readSymbolicLink != null) {
                String str = C8787OooOo.o0000OO0;
                oooOo2 = C7678HISPj7KHQ7.eyd3OXAZgV(readSymbolicLink.toString(), false);
            } else {
                oooOo2 = null;
            }
            Long valueOf = Long.valueOf(readAttributes.size());
            FileTime creationTime = readAttributes.creationTime();
            Long OooO0oo = creationTime != null ? OooO0oo(creationTime) : null;
            FileTime lastModifiedTime = readAttributes.lastModifiedTime();
            Long OooO0oo2 = lastModifiedTime != null ? OooO0oo(lastModifiedTime) : null;
            FileTime lastAccessTime = readAttributes.lastAccessTime();
            if (lastAccessTime != null) {
                l = OooO0oo(lastAccessTime);
            }
            return new C8776OooO0oo(isRegularFile, isDirectory, oooOo2, valueOf, OooO0oo, OooO0oo2, l);
        } catch (FileSystemException | NoSuchFileException unused) {
            return null;
        }
    }

    public final void Wja3o2vx62(C8787OooOo oooOo, C8787OooOo oooOo2) {
        C8255OooO0o0.OooOOO0(oooOo, "source");
        C8255OooO0o0.OooOOO0(oooOo2, "target");
        try {
            Files.move(oooOo.OyIbF7L6XB(), oooOo2.OyIbF7L6XB(), new CopyOption[]{StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING});
        } catch (NoSuchFileException e) {
            throw new FileNotFoundException(e.getMessage());
        } catch (UnsupportedOperationException unused) {
            throw new IOException("atomic move not supported");
        }
    }

    public final String toString() {
        return "NioSystemFileSystem";
    }
}
