package oOOO0O0O.oO0oOoOO;

import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import oOOO0O0O.oO0oO0.OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oOoOO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C8423Wja3o2vx62 extends SimpleFileVisitor {
    @Nullable
    private C8424eyd3OXAZgV directoryNode;
    @NotNull
    private OooO0o entries;
    private final boolean followLinks;

    public final FileVisitResult preVisitDirectory(Object obj, BasicFileAttributes basicFileAttributes) {
        Path path = (Path) obj;
        C8255OooO0o0.OooOOO0(path, "dir");
        C8255OooO0o0.OooOOO0(basicFileAttributes, "attrs");
        this.entries.addLast(new C8424eyd3OXAZgV(path, basicFileAttributes.fileKey(), this.directoryNode));
        FileVisitResult preVisitDirectory = super.preVisitDirectory(path, basicFileAttributes);
        C8255OooO0o0.OooOO0o(preVisitDirectory, "preVisitDirectory(...)");
        return preVisitDirectory;
    }

    public final FileVisitResult visitFile(Object obj, BasicFileAttributes basicFileAttributes) {
        Path path = (Path) obj;
        C8255OooO0o0.OooOOO0(path, "file");
        C8255OooO0o0.OooOOO0(basicFileAttributes, "attrs");
        this.entries.addLast(new C8424eyd3OXAZgV(path, (Object) null, this.directoryNode));
        FileVisitResult visitFile = super.visitFile(path, basicFileAttributes);
        C8255OooO0o0.OooOO0o(visitFile, "visitFile(...)");
        return visitFile;
    }
}
