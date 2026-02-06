package org.bouncycastle.crypto.util;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.security.SecureRandom;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO00Ooo.C8944OyIbF7L6XB;
import oOOO0O0O.oOOO0.C9185HISPj7KHQ7;
import oOOO0O0O.oOOO00oO.C9191DxDJysLV5r;

public class JournaledAlgorithm implements C9191DxDJysLV5r, Serializable {
    private transient HISPj7KHQ7 algID;
    private transient JournalingSecureRandom journaling;

    public JournaledAlgorithm(HISPj7KHQ7 hISPj7KHQ7, JournalingSecureRandom journalingSecureRandom) {
        if (hISPj7KHQ7 == null) {
            throw new NullPointerException("AlgorithmIdentifier passed to JournaledAlgorithm is null");
        } else if (journalingSecureRandom != null) {
            this.journaling = journalingSecureRandom;
            this.algID = hISPj7KHQ7;
        } else {
            throw new NullPointerException("JournalingSecureRandom passed to JournaledAlgorithm is null");
        }
    }

    public static JournaledAlgorithm getState(File file, SecureRandom secureRandom) throws IOException, ClassNotFoundException {
        if (file != null) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                return new JournaledAlgorithm(C9185HISPj7KHQ7.HISPj7KHQ7(bufferedInputStream), secureRandom);
            } finally {
                bufferedInputStream.close();
            }
        } else {
            throw new NullPointerException("File for loading is null in JournaledAlgorithm");
        }
    }

    private void initFromEncoding(byte[] bArr, SecureRandom secureRandom) {
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(bArr);
        this.algID = HISPj7KHQ7.OooO0O0(OooOOO0.OooOOOO(0));
        this.journaling = new JournalingSecureRandom(C8821OooOO0.OooOO0O(OooOOO0.OooOOOO(1)).o0000OO0, secureRandom);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        initFromEncoding((byte[]) objectInputStream.readObject(), C8944OyIbF7L6XB.Wja3o2vx62());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public HISPj7KHQ7 getAlgorithmIdentifier() {
        return this.algID;
    }

    public byte[] getEncoded() throws IOException {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM();
        sJowARcXwM.HISPj7KHQ7(this.algID);
        sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(this.journaling.getFullTranscript()));
        return new C8862OoooOoO(sJowARcXwM).getEncoded();
    }

    public JournalingSecureRandom getJournalingSecureRandom() {
        return this.journaling;
    }

    public void storeState(File file) throws IOException {
        if (file != null) {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                storeState((OutputStream) fileOutputStream);
            } finally {
                fileOutputStream.close();
            }
        } else {
            throw new NullPointerException("file for storage is null in JournaledAlgorithm");
        }
    }

    public JournaledAlgorithm(byte[] bArr) {
        this(bArr, C8944OyIbF7L6XB.Wja3o2vx62());
    }

    public static JournaledAlgorithm getState(InputStream inputStream, SecureRandom secureRandom) throws IOException, ClassNotFoundException {
        if (inputStream != null) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                return new JournaledAlgorithm(C9185HISPj7KHQ7.HISPj7KHQ7(bufferedInputStream), secureRandom);
            } finally {
                bufferedInputStream.close();
            }
        } else {
            throw new NullPointerException("stream for loading is null in JournaledAlgorithm");
        }
    }

    public void storeState(OutputStream outputStream) throws IOException {
        if (outputStream != null) {
            outputStream.write(getEncoded());
            return;
        }
        throw new NullPointerException("output stream for storage is null in JournaledAlgorithm");
    }

    public JournaledAlgorithm(byte[] bArr, SecureRandom secureRandom) {
        if (bArr == null) {
            throw new NullPointerException("encoding passed to JournaledAlgorithm is null");
        } else if (secureRandom != null) {
            initFromEncoding(bArr, secureRandom);
        } else {
            throw new NullPointerException("random passed to JournaledAlgorithm is null");
        }
    }
}
