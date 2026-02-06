package oOOO0O0O.o00OOO;

import com.google.firebase.sessions.settings.RemoteSettings;
import oOOO0O0O.o000ooo0.OooOOO0;

/* renamed from: oOOO0O0O.o00OOO.Oooo0o  reason: case insensitive filesystem */
public final class C2319Oooo0o {
    private static final int ID_UNSET = Integer.MIN_VALUE;
    private final int firstTrackId;
    private String formatId;
    private final String formatIdPrefix;
    private int trackId;
    private final int trackIdIncrement;

    public C2319Oooo0o(int i, int i2) {
        this(Integer.MIN_VALUE, i, i2);
    }

    public final void HISPj7KHQ7() {
        int i = this.trackId;
        this.trackId = i == Integer.MIN_VALUE ? this.firstTrackId : i + this.trackIdIncrement;
        this.formatId = this.formatIdPrefix + this.trackId;
    }

    public final String Wja3o2vx62() {
        if (this.trackId != Integer.MIN_VALUE) {
            return this.formatId;
        }
        throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
    }

    public final int eyd3OXAZgV() {
        int i = this.trackId;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
    }

    public C2319Oooo0o(int i, int i2, int i3) {
        String str;
        if (i != Integer.MIN_VALUE) {
            str = OooOOO0.DxDJysLV5r(i, RemoteSettings.FORWARD_SLASH_STRING);
        } else {
            str = "";
        }
        this.formatIdPrefix = str;
        this.firstTrackId = i2;
        this.trackIdIncrement = i3;
        this.trackId = Integer.MIN_VALUE;
        this.formatId = "";
    }
}
