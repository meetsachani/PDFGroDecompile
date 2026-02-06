package oOOO0O0O.oO0oOoOO;

import java.nio.file.FileSystem;
import java.nio.file.Path;
import java.nio.file.Paths;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;

/* renamed from: oOOO0O0O.oO0oOoOO.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C8420DxDJysLV5r {
    private static final Path emptyPath = Paths.get("", new String[0]);
    private static final Path parentPath = Paths.get("..", new String[0]);

    public static Path HISPj7KHQ7(Path path, Path path2) {
        C8255OooO0o0.OooOOO0(path, "path");
        C8255OooO0o0.OooOOO0(path2, "base");
        Path normalize = path2.normalize();
        Path normalize2 = path.normalize();
        Path relativize = normalize.relativize(normalize2);
        int min = Math.min(normalize.getNameCount(), normalize2.getNameCount());
        int i = 0;
        while (i < min) {
            Path name = normalize.getName(i);
            Path path3 = parentPath;
            if (!C8255OooO0o0.OooO0o(name, path3)) {
                break;
            } else if (C8255OooO0o0.OooO0o(normalize2.getName(i), path3)) {
                i++;
            } else {
                throw new IllegalArgumentException("Unable to compute relative path");
            }
        }
        if (normalize2.equals(normalize) || !normalize.equals(emptyPath)) {
            String obj = relativize.toString();
            String separator = relativize.getFileSystem().getSeparator();
            C8255OooO0o0.OooOO0o(separator, "getSeparator(...)");
            if (C8337OooOOo0.o00O0O(obj, separator, false)) {
                FileSystem fileSystem = relativize.getFileSystem();
                int length = relativize.getFileSystem().getSeparator().length();
                if (length >= 0) {
                    int length2 = obj.length() - length;
                    if (length2 < 0) {
                        length2 = 0;
                    }
                    normalize2 = fileSystem.getPath(OooOO0.o0000oOo(length2, obj), new String[0]);
                } else {
                    throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Requested character count ", length, " is less than zero.").toString());
                }
            } else {
                normalize2 = relativize;
            }
        }
        C8255OooO0o0.OooOO0(normalize2);
        return normalize2;
    }
}
