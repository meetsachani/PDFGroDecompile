package androidx.media3.common;

import android.net.Uri;
import android.os.Bundle;
import oOOO0O0O.o00O000.C1884OooOooo;
import oOOO0O0O.o00O000.C1896OoooO00;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class eyd3OXAZgV {
    /* access modifiers changed from: private */
    public CharSequence albumArtist;
    /* access modifiers changed from: private */
    public CharSequence albumTitle;
    /* access modifiers changed from: private */
    public CharSequence artist;
    /* access modifiers changed from: private */
    public byte[] artworkData;
    /* access modifiers changed from: private */
    public Integer artworkDataType;
    /* access modifiers changed from: private */
    public Uri artworkUri;
    /* access modifiers changed from: private */
    public CharSequence compilation;
    /* access modifiers changed from: private */
    public CharSequence composer;
    /* access modifiers changed from: private */
    public CharSequence conductor;
    /* access modifiers changed from: private */
    public CharSequence description;
    /* access modifiers changed from: private */
    public Integer discNumber;
    /* access modifiers changed from: private */
    public CharSequence displayTitle;
    /* access modifiers changed from: private */
    public Long durationMs;
    /* access modifiers changed from: private */
    public Bundle extras;
    /* access modifiers changed from: private */
    public Integer folderType;
    /* access modifiers changed from: private */
    public CharSequence genre;
    /* access modifiers changed from: private */
    public Boolean isBrowsable;
    /* access modifiers changed from: private */
    public Boolean isPlayable;
    /* access modifiers changed from: private */
    public Integer mediaType;
    private C1896OoooO00 overallRating;
    /* access modifiers changed from: private */
    public Integer recordingDay;
    /* access modifiers changed from: private */
    public Integer recordingMonth;
    /* access modifiers changed from: private */
    public Integer recordingYear;
    /* access modifiers changed from: private */
    public Integer releaseDay;
    /* access modifiers changed from: private */
    public Integer releaseMonth;
    /* access modifiers changed from: private */
    public Integer releaseYear;
    /* access modifiers changed from: private */
    public CharSequence station;
    /* access modifiers changed from: private */
    public CharSequence subtitle;
    /* access modifiers changed from: private */
    public CharSequence title;
    /* access modifiers changed from: private */
    public Integer totalDiscCount;
    /* access modifiers changed from: private */
    public Integer totalTrackCount;
    /* access modifiers changed from: private */
    public Integer trackNumber;
    private C1896OoooO00 userRating;
    /* access modifiers changed from: private */
    public CharSequence writer;

    public eyd3OXAZgV(C1884OooOooo oooOooo) {
        this.title = oooOooo.HISPj7KHQ7;
        this.artist = oooOooo.Wja3o2vx62;
        this.albumTitle = oooOooo.eyd3OXAZgV;
        this.albumArtist = oooOooo.DxDJysLV5r;
        this.displayTitle = oooOooo.BsUTWEAMAI;
        this.subtitle = oooOooo.R7N8DF4OVS;
        this.description = oooOooo.cWbN6pumKk;
        this.durationMs = oooOooo.SJowARcXwM;
        this.artworkData = oooOooo.OyIbF7L6XB;
        this.artworkDataType = oooOooo.OooO00o;
        this.artworkUri = oooOooo.OooO0O0;
        this.trackNumber = oooOooo.OooO0OO;
        this.totalTrackCount = oooOooo.OooO0Oo;
        this.folderType = oooOooo.OooO0o0;
        this.isBrowsable = oooOooo.OooO0o;
        this.isPlayable = oooOooo.OooO0oO;
        this.recordingYear = oooOooo.OooO;
        this.recordingMonth = oooOooo.OooOO0;
        this.recordingDay = oooOooo.OooOO0O;
        this.releaseYear = oooOooo.OooOO0o;
        this.releaseMonth = oooOooo.OooOOO0;
        this.releaseDay = oooOooo.OooOOO;
        this.writer = oooOooo.OooOOOO;
        this.composer = oooOooo.OooOOOo;
        this.conductor = oooOooo.OooOOo0;
        this.discNumber = oooOooo.OooOOo;
        this.totalDiscCount = oooOooo.OooOOoo;
        this.genre = oooOooo.OooOo00;
        this.compilation = oooOooo.OooOo0;
        this.station = oooOooo.OooOo0O;
        this.mediaType = oooOooo.OooOo0o;
        this.extras = oooOooo.OooOo;
    }

    public final void OooOo(int i, byte[] bArr) {
        if (this.artworkData != null) {
            Integer valueOf = Integer.valueOf(i);
            int i2 = C1919OooOo0o.HISPj7KHQ7;
            if (!valueOf.equals(3) && C1919OooOo0o.HISPj7KHQ7(this.artworkDataType, 3)) {
                return;
            }
        }
        this.artworkData = (byte[]) bArr.clone();
        this.artworkDataType = Integer.valueOf(i);
    }

    public final void OooOoO(CharSequence charSequence) {
        this.albumArtist = charSequence;
    }

    public final void OooOoO0(C1884OooOooo oooOooo) {
        if (oooOooo != null) {
            CharSequence charSequence = oooOooo.HISPj7KHQ7;
            if (charSequence != null) {
                this.title = charSequence;
            }
            CharSequence charSequence2 = oooOooo.Wja3o2vx62;
            if (charSequence2 != null) {
                this.artist = charSequence2;
            }
            CharSequence charSequence3 = oooOooo.eyd3OXAZgV;
            if (charSequence3 != null) {
                this.albumTitle = charSequence3;
            }
            CharSequence charSequence4 = oooOooo.DxDJysLV5r;
            if (charSequence4 != null) {
                this.albumArtist = charSequence4;
            }
            CharSequence charSequence5 = oooOooo.BsUTWEAMAI;
            if (charSequence5 != null) {
                this.displayTitle = charSequence5;
            }
            CharSequence charSequence6 = oooOooo.R7N8DF4OVS;
            if (charSequence6 != null) {
                this.subtitle = charSequence6;
            }
            CharSequence charSequence7 = oooOooo.cWbN6pumKk;
            if (charSequence7 != null) {
                this.description = charSequence7;
            }
            Long l = oooOooo.SJowARcXwM;
            if (l != null) {
                C8253OooO0Oo.OooO0oo(l.longValue() >= 0);
                this.durationMs = l;
            }
            byte[] bArr = oooOooo.OyIbF7L6XB;
            Uri uri = oooOooo.OooO0O0;
            if (!(uri == null && bArr == null)) {
                this.artworkUri = uri;
                this.artworkData = bArr == null ? null : (byte[]) bArr.clone();
                this.artworkDataType = oooOooo.OooO00o;
            }
            Integer num = oooOooo.OooO0OO;
            if (num != null) {
                this.trackNumber = num;
            }
            Integer num2 = oooOooo.OooO0Oo;
            if (num2 != null) {
                this.totalTrackCount = num2;
            }
            Integer num3 = oooOooo.OooO0o0;
            if (num3 != null) {
                this.folderType = num3;
            }
            Boolean bool = oooOooo.OooO0o;
            if (bool != null) {
                this.isBrowsable = bool;
            }
            Boolean bool2 = oooOooo.OooO0oO;
            if (bool2 != null) {
                this.isPlayable = bool2;
            }
            Integer num4 = oooOooo.OooO0oo;
            if (num4 != null) {
                this.recordingYear = num4;
            }
            Integer num5 = oooOooo.OooO;
            if (num5 != null) {
                this.recordingYear = num5;
            }
            Integer num6 = oooOooo.OooOO0;
            if (num6 != null) {
                this.recordingMonth = num6;
            }
            Integer num7 = oooOooo.OooOO0O;
            if (num7 != null) {
                this.recordingDay = num7;
            }
            Integer num8 = oooOooo.OooOO0o;
            if (num8 != null) {
                this.releaseYear = num8;
            }
            Integer num9 = oooOooo.OooOOO0;
            if (num9 != null) {
                this.releaseMonth = num9;
            }
            Integer num10 = oooOooo.OooOOO;
            if (num10 != null) {
                this.releaseDay = num10;
            }
            CharSequence charSequence8 = oooOooo.OooOOOO;
            if (charSequence8 != null) {
                this.writer = charSequence8;
            }
            CharSequence charSequence9 = oooOooo.OooOOOo;
            if (charSequence9 != null) {
                this.composer = charSequence9;
            }
            CharSequence charSequence10 = oooOooo.OooOOo0;
            if (charSequence10 != null) {
                this.conductor = charSequence10;
            }
            Integer num11 = oooOooo.OooOOo;
            if (num11 != null) {
                this.discNumber = num11;
            }
            Integer num12 = oooOooo.OooOOoo;
            if (num12 != null) {
                this.totalDiscCount = num12;
            }
            CharSequence charSequence11 = oooOooo.OooOo00;
            if (charSequence11 != null) {
                this.genre = charSequence11;
            }
            CharSequence charSequence12 = oooOooo.OooOo0;
            if (charSequence12 != null) {
                this.compilation = charSequence12;
            }
            CharSequence charSequence13 = oooOooo.OooOo0O;
            if (charSequence13 != null) {
                this.station = charSequence13;
            }
            Integer num13 = oooOooo.OooOo0o;
            if (num13 != null) {
                this.mediaType = num13;
            }
            Bundle bundle = oooOooo.OooOo;
            if (bundle != null) {
                this.extras = bundle;
            }
        }
    }

    public final void OooOoOO(CharSequence charSequence) {
        this.albumTitle = charSequence;
    }

    public final void OooOoo(CharSequence charSequence) {
        this.composer = charSequence;
    }

    public final void OooOoo0(CharSequence charSequence) {
        this.artist = charSequence;
    }

    public final void OooOooO(CharSequence charSequence) {
        this.conductor = charSequence;
    }

    public final void OooOooo(CharSequence charSequence) {
        this.description = charSequence;
    }

    public final void Oooo(Integer num) {
        this.trackNumber = num;
    }

    public final void Oooo0(Integer num) {
        this.recordingYear = num;
    }

    public final void Oooo000(CharSequence charSequence) {
        this.genre = charSequence;
    }

    public final void Oooo00O(Integer num) {
        this.recordingDay = num;
    }

    public final void Oooo00o(Integer num) {
        this.recordingMonth = num;
    }

    public final void Oooo0O0(Integer num) {
        this.releaseDay = num;
    }

    public final void Oooo0OO(Integer num) {
        this.releaseMonth = num;
    }

    public final void Oooo0o(CharSequence charSequence) {
        this.station = charSequence;
    }

    public final void Oooo0o0(Integer num) {
        this.releaseYear = num;
    }

    public final void Oooo0oO(CharSequence charSequence) {
        this.title = charSequence;
    }

    public final void Oooo0oo(Integer num) {
        this.totalTrackCount = num;
    }

    public final void OoooO00(CharSequence charSequence) {
        this.writer = charSequence;
    }
}
