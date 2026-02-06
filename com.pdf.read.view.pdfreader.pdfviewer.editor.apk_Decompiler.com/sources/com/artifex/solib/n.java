package com.artifex.solib;

import android.util.Log;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;

public class n extends OutputStream {
    private final boolean a = false;

    /* renamed from: b  reason: collision with root package name */
    private SOSecureFS f3681b;
    private Object c;

    public n(String str) {
        SOSecureFS a2 = k.a();
        this.f3681b = a2;
        if (a2 == null || !a2.isSecurePath(str)) {
            try {
                this.c = new FileOutputStream(str);
            } catch (FileNotFoundException | SecurityException e) {
                this.c = null;
                e.printStackTrace();
            }
        } else {
            this.c = this.f3681b.getFileHandleForWriting(str);
        }
    }

    public void close() {
        Object obj = this.c;
        if (obj == null || !(obj instanceof FileOutputStream)) {
            SOSecureFS sOSecureFS = this.f3681b;
            if (sOSecureFS != null && obj != null) {
                sOSecureFS.closeFile(obj);
                return;
            }
            return;
        }
        try {
            ((FileOutputStream) obj).close();
        } catch (IOException unused) {
            Log.e("SOOutputStream", "Error: closing FileOutputStream");
        }
    }

    public void flush() {
        String str;
        Object obj = this.c;
        if (obj instanceof FileOutputStream) {
            try {
                ((FileOutputStream) obj).flush();
            } catch (IOException unused) {
                str = "Error: flushing FileOutputStream";
            }
        } else if (!this.f3681b.syncFile(obj)) {
            str = "Error: flushing SecureFS";
            Log.e("SOOutputStream", str);
        }
    }

    public void write(int i) {
        String str;
        Object obj = this.c;
        if (obj instanceof FileOutputStream) {
            try {
                ((FileOutputStream) obj).write(i);
            } catch (IOException unused) {
                str = "Error: writing byte to FileOutputStream";
            }
        } else {
            if (this.f3681b.writeToFile(obj, new byte[]{(byte) (i & 255)}) == -1) {
                str = "Error: writing byte to SecureFS";
                Log.e("SOOutputStream", str);
            }
        }
    }

    public void write(byte[] bArr) {
        String str;
        Object obj = this.c;
        if (obj instanceof FileOutputStream) {
            try {
                ((FileOutputStream) obj).write(bArr);
            } catch (IOException unused) {
                str = "Error: writing byte array to FileOutputStream";
            }
        } else if (this.f3681b.writeToFile(obj, bArr) == -1) {
            str = "Error: writing byte array to SecureFS";
            Log.e("SOOutputStream", str);
        }
    }

    public void write(byte[] bArr, int i, int i2) {
        String str;
        Object obj = this.c;
        if (obj instanceof FileOutputStream) {
            try {
                ((FileOutputStream) obj).write(bArr, i, i2);
            } catch (IOException unused) {
                str = "Error: writing offset byte array to FileOutputStream";
            }
        } else {
            if (this.f3681b.writeToFile(this.c, Arrays.copyOfRange(bArr, i, i2 + i)) == -1) {
                str = "Error: writing offset byte array to SecureFS";
                Log.e("SOOutputStream", str);
            }
        }
    }
}
