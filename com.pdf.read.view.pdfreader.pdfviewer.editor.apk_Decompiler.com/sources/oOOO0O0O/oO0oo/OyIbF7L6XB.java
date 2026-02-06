package oOOO0O0O.oO0oO;

import com.ironsource.dc;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import kotlin.io.FileWalkDirection;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOo00.OooOO0;

public abstract class OyIbF7L6XB extends C8258OooOO0 {
    public static String Oooo0(File file) {
        C8255OooO0o0.OooOOO0(file, "<this>");
        String name = file.getName();
        C8255OooO0o0.OooOO0o(name, "getName(...)");
        return OooOO0.o0000o0('.', name, "");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x005e, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r7, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0062, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0064, code lost:
        r8 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0065, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0068, code lost:
        throw r8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void Oooo00O(java.io.File r7, java.io.File r8) {
        /*
            java.lang.String r0 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            java.lang.String r0 = "target"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            boolean r0 = r7.exists()
            if (r0 == 0) goto L_0x0069
            boolean r0 = r8.exists()
            if (r0 == 0) goto L_0x0025
            boolean r0 = r8.delete()
            if (r0 == 0) goto L_0x001d
            goto L_0x0025
        L_0x001d:
            kotlin.io.FileAlreadyExistsException r0 = new kotlin.io.FileAlreadyExistsException
            java.lang.String r1 = "Tried to overwrite the destination, but failed to delete it."
            r0.<init>(r7, r8, r1)
            throw r0
        L_0x0025:
            boolean r0 = r7.isDirectory()
            if (r0 == 0) goto L_0x003a
            boolean r0 = r8.mkdirs()
            if (r0 == 0) goto L_0x0032
            goto L_0x0059
        L_0x0032:
            kotlin.io.FileSystemException r0 = new kotlin.io.FileSystemException
            java.lang.String r1 = "Failed to create target directory."
            r0.<init>(r7, r8, r1)
            throw r0
        L_0x003a:
            java.io.File r0 = r8.getParentFile()
            if (r0 == 0) goto L_0x0043
            r0.mkdirs()
        L_0x0043:
            java.io.FileInputStream r0 = new java.io.FileInputStream
            r0.<init>(r7)
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch:{ all -> 0x005a }
            r7.<init>(r8)     // Catch:{ all -> 0x005a }
            r8 = 8192(0x2000, float:1.14794E-41)
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOo(r0, r7, r8)     // Catch:{ all -> 0x005c }
            r8 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r7, r8)     // Catch:{ all -> 0x005a }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r8)
        L_0x0059:
            return
        L_0x005a:
            r7 = move-exception
            goto L_0x0063
        L_0x005c:
            r8 = move-exception
            throw r8     // Catch:{ all -> 0x005e }
        L_0x005e:
            r1 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r7, r8)     // Catch:{ all -> 0x005a }
            throw r1     // Catch:{ all -> 0x005a }
        L_0x0063:
            throw r7     // Catch:{ all -> 0x0064 }
        L_0x0064:
            r8 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r7)
            throw r8
        L_0x0069:
            kotlin.io.NoSuchFileException r8 = new kotlin.io.NoSuchFileException
            r5 = 2
            r6 = 0
            r3 = 0
            java.lang.String r4 = "The source file doesn't exist."
            r1 = r8
            r2 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oO.OyIbF7L6XB.Oooo00O(java.io.File, java.io.File):void");
    }

    public static boolean Oooo00o(File file) {
        C8255OooO0o0.OooOOO0(file, "<this>");
        FileWalkDirection fileWalkDirection = FileWalkDirection.BOTTOM_UP;
        C8255OooO0o0.OooOOO0(fileWalkDirection, "direction");
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(new SJowARcXwM(file, fileWalkDirection));
        while (true) {
            boolean z = true;
            while (true) {
                if (!r7n8df4ovs.hasNext()) {
                    return z;
                }
                File file2 = (File) r7n8df4ovs.next();
                if (file2.delete() || !file2.exists()) {
                    if (z) {
                    }
                }
                z = false;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0025, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0021, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0022, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String Oooo0O0(java.io.File r3) {
        /*
            java.nio.charset.Charset r0 = oOOO0O0O.oO0oOo00.eyd3OXAZgV.HISPj7KHQ7
            java.lang.String r1 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r1)
            java.lang.String r1 = "charset"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            java.io.InputStreamReader r1 = new java.io.InputStreamReader
            java.io.FileInputStream r2 = new java.io.FileInputStream
            r2.<init>(r3)
            r1.<init>(r2, r0)
            java.lang.String r3 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.Ooooooo(r1)     // Catch:{ all -> 0x001f }
            r0 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r0)
            return r3
        L_0x001f:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0021 }
        L_0x0021:
            r0 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oO.OyIbF7L6XB.Oooo0O0(java.io.File):java.lang.String");
    }

    public static File Oooo0OO(File file) {
        int i;
        File file2;
        int o00000OO;
        File file3 = new File("image_cache");
        String path = file3.getPath();
        C8255OooO0o0.OooOO0o(path, "getPath(...)");
        char c = File.separatorChar;
        boolean z = false;
        int o00000OO2 = OooOO0.o00000OO(path, c, 0, false, 4);
        if (o00000OO2 != 0) {
            i = (o00000OO2 <= 0 || path.charAt(o00000OO2 + -1) != ':') ? (o00000OO2 != -1 || !OooOO0.o000000o(path, ':')) ? 0 : path.length() : o00000OO2 + 1;
        } else if (path.length() <= 1 || path.charAt(1) != c || (o00000OO = OooOO0.o00000OO(path, c, 2, false, 4)) < 0) {
            i = 1;
        } else {
            int o00000OO3 = OooOO0.o00000OO(path, c, o00000OO + 1, false, 4);
            i = o00000OO3 >= 0 ? o00000OO3 + 1 : path.length();
        }
        if (i > 0) {
            return file3;
        }
        String file4 = file.toString();
        C8255OooO0o0.OooOO0o(file4, "toString(...)");
        if (file4.length() == 0) {
            z = true;
        }
        if (z || OooOO0.o000000o(file4, c)) {
            file2 = new File(file4 + file3);
        } else {
            file2 = new File(file4 + c + file3);
        }
        return file2;
    }

    public static final void Oooo0o(FileOutputStream fileOutputStream, String str, Charset charset) {
        C8255OooO0o0.OooOOO0(str, "text");
        C8255OooO0o0.OooOOO0(charset, dc.M);
        if (str.length() < 16384) {
            byte[] bytes = str.getBytes(charset);
            C8255OooO0o0.OooOO0o(bytes, "getBytes(...)");
            fileOutputStream.write(bytes);
            return;
        }
        CharsetEncoder newEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetEncoder onUnmappableCharacter = newEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        CharBuffer allocate = CharBuffer.allocate(8192);
        C8255OooO0o0.OooOO0(onUnmappableCharacter);
        ByteBuffer allocate2 = ByteBuffer.allocate(8192 * ((int) ((float) Math.ceil((double) onUnmappableCharacter.maxBytesPerChar()))));
        C8255OooO0o0.OooOO0o(allocate2, "allocate(...)");
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            int min = Math.min(8192 - i2, str.length() - i);
            int i3 = i + min;
            char[] array = allocate.array();
            C8255OooO0o0.OooOO0o(array, "array(...)");
            str.getChars(i, i3, array, i2);
            allocate.limit(min + i2);
            i2 = 1;
            if (onUnmappableCharacter.encode(allocate, allocate2, i3 == str.length()).isUnderflow()) {
                fileOutputStream.write(allocate2.array(), 0, allocate2.position());
                if (allocate.position() != allocate.limit()) {
                    allocate.put(0, allocate.get());
                } else {
                    i2 = 0;
                }
                allocate.clear();
                allocate2.clear();
                i = i3;
            } else {
                throw new IllegalStateException("Check failed.");
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0024, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0020, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0021, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r1);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void Oooo0o0(java.io.File r1, java.lang.String r2, java.nio.charset.Charset r3) {
        /*
            java.lang.String r0 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "text"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            java.lang.String r0 = "charset"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            java.io.FileOutputStream r0 = new java.io.FileOutputStream
            r0.<init>(r1)
            Oooo0o(r0, r2, r3)     // Catch:{ all -> 0x001e }
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x001e }
            r1 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r1)
            return
        L_0x001e:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0020 }
        L_0x0020:
            r2 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oO.OyIbF7L6XB.Oooo0o0(java.io.File, java.lang.String, java.nio.charset.Charset):void");
    }
}
