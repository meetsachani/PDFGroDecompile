package com.artifex.solib;

import android.util.Log;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public class m extends InputStream {
    private final boolean a = false;

    /* renamed from: b  reason: collision with root package name */
    private SOSecureFS f3680b;
    private Object c;

    public m(String str) {
        SOSecureFS a2 = k.a();
        this.f3680b = a2;
        if (a2 == null || !a2.isSecurePath(str)) {
            try {
                this.c = new FileInputStream(str);
            } catch (FileNotFoundException | SecurityException e) {
                this.c = null;
                e.printStackTrace();
            }
        } else {
            this.c = this.f3680b.getFileHandleForReading(str);
        }
    }

    public int available() {
        String str;
        Object obj = this.c;
        if (obj instanceof FileInputStream) {
            try {
                return ((FileInputStream) obj).available();
            } catch (IOException unused) {
                str = "Available: Error in FileInputStream";
            }
        } else {
            int fileLength = (int) this.f3680b.getFileLength(obj);
            if (fileLength != -1) {
                return fileLength;
            }
            str = "Available: Error in SecureFS";
            Log.e("SOInputStream", str);
            return 0;
        }
    }

    public void close() {
        String str;
        Object obj = this.c;
        if (obj instanceof FileInputStream) {
            try {
                ((FileInputStream) obj).close();
            } catch (IOException unused) {
                str = "Error: closing FileInputStream";
            }
        } else if (!this.f3680b.closeFile(obj)) {
            str = "Error: closing SecureFS";
            Log.e("SOInputStream", str);
        }
    }

    public void mark(int i) {
        Object obj = this.c;
        if (obj instanceof FileInputStream) {
            ((FileInputStream) obj).mark(i);
        }
    }

    public boolean markSupported() {
        Object obj = this.c;
        if (obj instanceof FileInputStream) {
            return ((FileInputStream) obj).markSupported();
        }
        return false;
    }

    public int read() {
        String str;
        Object obj = this.c;
        if (obj instanceof FileInputStream) {
            try {
                return ((FileInputStream) obj).read();
            } catch (IOException unused) {
                str = "Error: reading byte from FileInputStream";
            }
        } else {
            byte[] bArr = new byte[1];
            int readFromFile = this.f3680b.readFromFile(obj, bArr);
            if (readFromFile != -1 && readFromFile != 0) {
                return bArr[0];
            }
            str = "Error: reading byte from SecureFS";
            Log.e("SOInputStream", str);
            return -1;
        }
    }

    public void reset() {
        Object obj = this.c;
        if (obj instanceof FileInputStream) {
            try {
                ((FileInputStream) obj).reset();
            } catch (IOException unused) {
                Log.e("SOInputStream", "Error: resetting FileInputStream");
            }
        }
    }

    public long skip(long j) {
        return 0;
    }

    public int read(byte[] bArr) {
        String str;
        if (bArr == null) {
            return -1;
        }
        if (bArr.length == 0) {
            return 0;
        }
        Object obj = this.c;
        if (obj instanceof FileInputStream) {
            try {
                return ((FileInputStream) obj).read(bArr);
            } catch (IOException unused) {
                str = "Error: reading byte array from FileInputStream";
            } catch (NullPointerException unused2) {
                str = "Error: reading byte array from FileInputStream - NullPointerException";
            }
        } else {
            int readFromFile = this.f3680b.readFromFile(obj, bArr);
            if (readFromFile != -1 && readFromFile != 0) {
                return readFromFile;
            }
            str = "Error: reading byte array from SecureFS";
            Log.e("SOInputStream", str);
            return -1;
        }
    }

    public int read(byte[] bArr, int i, int i2) {
        String str;
        if (bArr == null) {
            return -1;
        }
        if (i2 == 0) {
            return 0;
        }
        Object obj = this.c;
        if (obj instanceof FileInputStream) {
            try {
                return ((FileInputStream) obj).read(bArr, i, i2);
            } catch (IOException unused) {
                str = "Error: reading offset byte array from FileInputStream";
            }
        } else {
            byte[] bArr2 = new byte[i2];
            int readFromFile = this.f3680b.readFromFile(obj, bArr2);
            if (readFromFile == -1 || readFromFile == 0) {
                str = "Error: reading offset byte array from SecureFS";
                Log.e("SOInputStream", str);
                return -1;
            }
            System.arraycopy(bArr2, 0, bArr, i, readFromFile);
            return readFromFile;
        }
    }
}
