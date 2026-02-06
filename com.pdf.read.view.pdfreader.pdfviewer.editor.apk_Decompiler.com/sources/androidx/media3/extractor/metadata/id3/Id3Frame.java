package androidx.media3.extractor.metadata.id3;

import androidx.media3.common.Metadata;

public abstract class Id3Frame implements Metadata.Entry {
    public final String o0000OO0;

    public Id3Frame(String str) {
        this.o0000OO0 = str;
    }

    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.o0000OO0;
    }
}
