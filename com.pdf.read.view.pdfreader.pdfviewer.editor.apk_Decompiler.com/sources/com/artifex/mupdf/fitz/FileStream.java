package com.artifex.mupdf.fitz;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

public class FileStream implements SeekableInputStream, SeekableOutputStream {
    protected RandomAccessFile file;

    public FileStream(File file2, String str) throws IOException {
        this.file = new RandomAccessFile(file2, str);
    }

    public void close() throws IOException {
        this.file.close();
    }

    public long position() throws IOException {
        return this.file.getFilePointer();
    }

    public int read(byte[] bArr) throws IOException {
        return this.file.read(bArr);
    }

    public long seek(long j, int i) throws IOException {
        RandomAccessFile randomAccessFile;
        long j2;
        if (i != 0) {
            if (i == 1) {
                randomAccessFile = this.file;
                j2 = randomAccessFile.getFilePointer();
            } else if (i == 2) {
                randomAccessFile = this.file;
                j2 = randomAccessFile.length();
            }
            randomAccessFile.seek(j2 + j);
        } else {
            this.file.seek(j);
        }
        return this.file.getFilePointer();
    }

    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.file.write(bArr, i, i2);
    }

    public FileStream(String str, String str2) throws IOException {
        this.file = new RandomAccessFile(str, str2);
    }
}
