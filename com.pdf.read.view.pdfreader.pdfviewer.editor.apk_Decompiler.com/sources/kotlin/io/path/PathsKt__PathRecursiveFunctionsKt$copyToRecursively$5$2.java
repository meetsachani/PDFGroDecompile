package kotlin.io.path;

import java.nio.file.FileSystemLoopException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoOO.C8421HISPj7KHQ7;
import oOOO0O0O.oO0oOoOO.C8422R7N8DF4OVS;

final /* synthetic */ class PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5$2 extends FunctionReferenceImpl implements Function2<Path, BasicFileAttributes, FileVisitResult> {
    final /* synthetic */ Function3<Object, Path, Path, CopyActionResult> $copyAction;
    final /* synthetic */ Path $normalizedTarget;
    final /* synthetic */ Function3<Path, Path, Exception, OnErrorResult> $onError;
    final /* synthetic */ ArrayList<Path> $stack;
    final /* synthetic */ Path $target;
    final /* synthetic */ Path $this_copyToRecursively;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5$2(ArrayList<Path> arrayList, Function3<Object, ? super Path, ? super Path, ? extends CopyActionResult> function3, Path path, Path path2, Path path3, Function3<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> function32) {
        super(2, C8253OooO0Oo.class, "copy", "copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(Ljava/util/ArrayList;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/attribute/BasicFileAttributes;)Ljava/nio/file/FileVisitResult;", 0);
        this.$stack = arrayList;
        this.$copyAction = function3;
        this.$this_copyToRecursively = path;
        this.$target = path2;
        this.$normalizedTarget = path3;
        this.$onError = function32;
    }

    public final FileVisitResult invoke(Path path, BasicFileAttributes basicFileAttributes) {
        C8255OooO0o0.OooOOO0(path, "p0");
        C8255OooO0o0.OooOOO0(basicFileAttributes, "p1");
        ArrayList<Path> arrayList = this.$stack;
        Function3<Object, Path, Path, CopyActionResult> function3 = this.$copyAction;
        Path path2 = this.$this_copyToRecursively;
        Path path3 = this.$target;
        Path path4 = this.$normalizedTarget;
        Function3<Path, Path, Exception, OnErrorResult> function32 = this.$onError;
        try {
            if (!arrayList.isEmpty()) {
                C3595DxDJysLV5r.OooOO0O(path);
                Object o000OO = OooOO0.o000OO(arrayList);
                C8255OooO0o0.OooOO0o(o000OO, "last(...)");
                Path path5 = (Path) o000OO;
                if (!Files.isSymbolicLink(path)) {
                    if (Files.isSameFile(path, path5)) {
                        throw new FileSystemLoopException(path.toString());
                    }
                }
            }
            int i = C8422R7N8DF4OVS.HISPj7KHQ7[function3.invoke(C8421HISPj7KHQ7.HISPj7KHQ7, path, C3595DxDJysLV5r.OooOOOo(path2, path3, path4, path)).ordinal()];
            if (i == 1) {
                return FileVisitResult.CONTINUE;
            }
            if (i == 2) {
                return FileVisitResult.TERMINATE;
            }
            if (i == 3) {
                return FileVisitResult.SKIP_SUBTREE;
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e) {
            return C3595DxDJysLV5r.OooOOo0(function32, path2, path3, path4, path, e);
        }
    }
}
