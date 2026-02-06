package oOOO0O0O.o0OOo0O;

import android.net.Uri;
import android.os.Bundle;
import java.util.Arrays;
import oOOO0O0O.o0OO00oo.C3962HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0O.Ooooo00  reason: case insensitive filesystem */
public final class C4186Ooooo00 implements C4143OooO0O0 {
    private static final int FIELD_ALBUM_ARTIST = 3;
    private static final int FIELD_ALBUM_TITLE = 2;
    private static final int FIELD_ARTIST = 1;
    private static final int FIELD_ARTWORK_DATA = 10;
    private static final int FIELD_ARTWORK_DATA_TYPE = 29;
    private static final int FIELD_ARTWORK_URI = 11;
    private static final int FIELD_COMPILATION = 28;
    private static final int FIELD_COMPOSER = 23;
    private static final int FIELD_CONDUCTOR = 24;
    private static final int FIELD_DESCRIPTION = 6;
    private static final int FIELD_DISC_NUMBER = 25;
    private static final int FIELD_DISPLAY_TITLE = 4;
    private static final int FIELD_EXTRAS = 1000;
    private static final int FIELD_FOLDER_TYPE = 14;
    private static final int FIELD_GENRE = 27;
    private static final int FIELD_IS_PLAYABLE = 15;
    private static final int FIELD_MEDIA_URI = 7;
    private static final int FIELD_OVERALL_RATING = 9;
    private static final int FIELD_RECORDING_DAY = 18;
    private static final int FIELD_RECORDING_MONTH = 17;
    private static final int FIELD_RECORDING_YEAR = 16;
    private static final int FIELD_RELEASE_DAY = 21;
    private static final int FIELD_RELEASE_MONTH = 20;
    private static final int FIELD_RELEASE_YEAR = 19;
    private static final int FIELD_STATION = 30;
    private static final int FIELD_SUBTITLE = 5;
    private static final int FIELD_TITLE = 0;
    private static final int FIELD_TOTAL_DISC_COUNT = 26;
    private static final int FIELD_TOTAL_TRACK_COUNT = 13;
    private static final int FIELD_TRACK_NUMBER = 12;
    private static final int FIELD_USER_RATING = 8;
    private static final int FIELD_WRITER = 22;
    public static final C4186Ooooo00 o000O = new C4186Ooooo00(new Object());
    public static final C3962HISPj7KHQ7 o000OO00 = new C3962HISPj7KHQ7(17);
    public final Integer o000;
    public final CharSequence o0000OO;
    public final CharSequence o0000OO0;
    public final CharSequence o0000OOO;
    public final CharSequence o0000OOo;
    public final CharSequence o0000Oo;
    public final CharSequence o0000Oo0;
    public final CharSequence o0000OoO;
    public final Integer o0000o;
    public final o0OO00O o0000o0;
    public final o0OO00O o0000o0O;
    public final byte[] o0000o0o;
    public final Uri o0000oO0;
    public final Integer o0000oOO;
    public final Integer o0000oOo;
    public final Integer o0000oo0;
    public final Boolean o0000ooO;
    public final CharSequence o000O0;
    public final CharSequence o000O00;
    public final Integer o000O000;
    public final CharSequence o000O00O;
    public final Integer o000O0O;
    public final CharSequence o000O0O0;
    public final Integer o000O0Oo;
    public final Integer o000O0o;
    public final CharSequence o000O0o0;
    public final CharSequence o000O0oO;
    public final Bundle o000O0oo;
    public final Integer o000OO0O;
    public final Integer o000Oo0;
    public final Integer o000OoO;
    public final Integer o000Ooo;

    public C4186Ooooo00(C4185OoooOoo ooooOoo) {
        this.o0000OO0 = ooooOoo.title;
        this.o0000OO = ooooOoo.artist;
        this.o0000OOO = ooooOoo.albumTitle;
        this.o0000OOo = ooooOoo.albumArtist;
        this.o0000Oo0 = ooooOoo.displayTitle;
        this.o0000Oo = ooooOoo.subtitle;
        this.o0000OoO = ooooOoo.description;
        this.o0000o0 = ooooOoo.userRating;
        this.o0000o0O = ooooOoo.overallRating;
        this.o0000o0o = ooooOoo.artworkData;
        this.o0000o = ooooOoo.artworkDataType;
        this.o0000oO0 = ooooOoo.artworkUri;
        this.o0000oOO = ooooOoo.trackNumber;
        this.o0000oOo = ooooOoo.totalTrackCount;
        this.o0000oo0 = ooooOoo.folderType;
        this.o0000ooO = ooooOoo.isPlayable;
        this.o000 = ooooOoo.recordingYear;
        this.o000O000 = ooooOoo.recordingYear;
        this.o000OoO = ooooOoo.recordingMonth;
        this.o000O0o = ooooOoo.recordingDay;
        this.o000Ooo = ooooOoo.releaseYear;
        this.o000O0O = ooooOoo.releaseMonth;
        this.o000Oo0 = ooooOoo.releaseDay;
        this.o000O00 = ooooOoo.writer;
        this.o000O00O = ooooOoo.composer;
        this.o000O0 = ooooOoo.conductor;
        this.o000O0Oo = ooooOoo.discNumber;
        this.o000OO0O = ooooOoo.totalDiscCount;
        this.o000O0O0 = ooooOoo.genre;
        this.o000O0o0 = ooooOoo.compilation;
        this.o000O0oO = ooooOoo.station;
        this.o000O0oo = ooooOoo.extras;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4186Ooooo00.class != obj.getClass()) {
            return false;
        }
        C4186Ooooo00 ooooo00 = (C4186Ooooo00) obj;
        return C4650Oooo0o0.HISPj7KHQ7(this.o0000OO0, ooooo00.o0000OO0) && C4650Oooo0o0.HISPj7KHQ7(this.o0000OO, ooooo00.o0000OO) && C4650Oooo0o0.HISPj7KHQ7(this.o0000OOO, ooooo00.o0000OOO) && C4650Oooo0o0.HISPj7KHQ7(this.o0000OOo, ooooo00.o0000OOo) && C4650Oooo0o0.HISPj7KHQ7(this.o0000Oo0, ooooo00.o0000Oo0) && C4650Oooo0o0.HISPj7KHQ7(this.o0000Oo, ooooo00.o0000Oo) && C4650Oooo0o0.HISPj7KHQ7(this.o0000OoO, ooooo00.o0000OoO) && C4650Oooo0o0.HISPj7KHQ7(this.o0000o0, ooooo00.o0000o0) && C4650Oooo0o0.HISPj7KHQ7(this.o0000o0O, ooooo00.o0000o0O) && Arrays.equals(this.o0000o0o, ooooo00.o0000o0o) && C4650Oooo0o0.HISPj7KHQ7(this.o0000o, ooooo00.o0000o) && C4650Oooo0o0.HISPj7KHQ7(this.o0000oO0, ooooo00.o0000oO0) && C4650Oooo0o0.HISPj7KHQ7(this.o0000oOO, ooooo00.o0000oOO) && C4650Oooo0o0.HISPj7KHQ7(this.o0000oOo, ooooo00.o0000oOo) && C4650Oooo0o0.HISPj7KHQ7(this.o0000oo0, ooooo00.o0000oo0) && C4650Oooo0o0.HISPj7KHQ7(this.o0000ooO, ooooo00.o0000ooO) && C4650Oooo0o0.HISPj7KHQ7(this.o000O000, ooooo00.o000O000) && C4650Oooo0o0.HISPj7KHQ7(this.o000OoO, ooooo00.o000OoO) && C4650Oooo0o0.HISPj7KHQ7(this.o000O0o, ooooo00.o000O0o) && C4650Oooo0o0.HISPj7KHQ7(this.o000Ooo, ooooo00.o000Ooo) && C4650Oooo0o0.HISPj7KHQ7(this.o000O0O, ooooo00.o000O0O) && C4650Oooo0o0.HISPj7KHQ7(this.o000Oo0, ooooo00.o000Oo0) && C4650Oooo0o0.HISPj7KHQ7(this.o000O00, ooooo00.o000O00) && C4650Oooo0o0.HISPj7KHQ7(this.o000O00O, ooooo00.o000O00O) && C4650Oooo0o0.HISPj7KHQ7(this.o000O0, ooooo00.o000O0) && C4650Oooo0o0.HISPj7KHQ7(this.o000O0Oo, ooooo00.o000O0Oo) && C4650Oooo0o0.HISPj7KHQ7(this.o000OO0O, ooooo00.o000OO0O) && C4650Oooo0o0.HISPj7KHQ7(this.o000O0O0, ooooo00.o000O0O0) && C4650Oooo0o0.HISPj7KHQ7(this.o000O0o0, ooooo00.o000O0o0) && C4650Oooo0o0.HISPj7KHQ7(this.o000O0oO, ooooo00.o000O0oO);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.o0000OO0, this.o0000OO, this.o0000OOO, this.o0000OOo, this.o0000Oo0, this.o0000Oo, this.o0000OoO, this.o0000o0, this.o0000o0O, Integer.valueOf(Arrays.hashCode(this.o0000o0o)), this.o0000o, this.o0000oO0, this.o0000oOO, this.o0000oOo, this.o0000oo0, this.o0000ooO, this.o000O000, this.o000OoO, this.o000O0o, this.o000Ooo, this.o000O0O, this.o000Oo0, this.o000O00, this.o000O00O, this.o000O0, this.o000O0Oo, this.o000OO0O, this.o000O0O0, this.o000O0o0, this.o000O0oO});
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence(Integer.toString(0, 36), this.o0000OO0);
        bundle.putCharSequence(Integer.toString(1, 36), this.o0000OO);
        bundle.putCharSequence(Integer.toString(2, 36), this.o0000OOO);
        bundle.putCharSequence(Integer.toString(3, 36), this.o0000OOo);
        bundle.putCharSequence(Integer.toString(4, 36), this.o0000Oo0);
        bundle.putCharSequence(Integer.toString(5, 36), this.o0000Oo);
        bundle.putCharSequence(Integer.toString(6, 36), this.o0000OoO);
        bundle.putByteArray(Integer.toString(10, 36), this.o0000o0o);
        bundle.putParcelable(Integer.toString(11, 36), this.o0000oO0);
        bundle.putCharSequence(Integer.toString(22, 36), this.o000O00);
        bundle.putCharSequence(Integer.toString(23, 36), this.o000O00O);
        bundle.putCharSequence(Integer.toString(24, 36), this.o000O0);
        bundle.putCharSequence(Integer.toString(27, 36), this.o000O0O0);
        bundle.putCharSequence(Integer.toString(28, 36), this.o000O0o0);
        bundle.putCharSequence(Integer.toString(30, 36), this.o000O0oO);
        o0OO00O o0oo00o = this.o0000o0;
        if (o0oo00o != null) {
            bundle.putBundle(Integer.toString(8, 36), o0oo00o.toBundle());
        }
        o0OO00O o0oo00o2 = this.o0000o0O;
        if (o0oo00o2 != null) {
            bundle.putBundle(Integer.toString(9, 36), o0oo00o2.toBundle());
        }
        Integer num = this.o0000oOO;
        if (num != null) {
            bundle.putInt(Integer.toString(12, 36), num.intValue());
        }
        Integer num2 = this.o0000oOo;
        if (num2 != null) {
            bundle.putInt(Integer.toString(13, 36), num2.intValue());
        }
        Integer num3 = this.o0000oo0;
        if (num3 != null) {
            bundle.putInt(Integer.toString(14, 36), num3.intValue());
        }
        Boolean bool = this.o0000ooO;
        if (bool != null) {
            bundle.putBoolean(Integer.toString(15, 36), bool.booleanValue());
        }
        Integer num4 = this.o000O000;
        if (num4 != null) {
            bundle.putInt(Integer.toString(16, 36), num4.intValue());
        }
        Integer num5 = this.o000OoO;
        if (num5 != null) {
            bundle.putInt(Integer.toString(17, 36), num5.intValue());
        }
        Integer num6 = this.o000O0o;
        if (num6 != null) {
            bundle.putInt(Integer.toString(18, 36), num6.intValue());
        }
        Integer num7 = this.o000Ooo;
        if (num7 != null) {
            bundle.putInt(Integer.toString(19, 36), num7.intValue());
        }
        Integer num8 = this.o000O0O;
        if (num8 != null) {
            bundle.putInt(Integer.toString(20, 36), num8.intValue());
        }
        Integer num9 = this.o000Oo0;
        if (num9 != null) {
            bundle.putInt(Integer.toString(21, 36), num9.intValue());
        }
        Integer num10 = this.o000O0Oo;
        if (num10 != null) {
            bundle.putInt(Integer.toString(25, 36), num10.intValue());
        }
        Integer num11 = this.o000OO0O;
        if (num11 != null) {
            bundle.putInt(Integer.toString(26, 36), num11.intValue());
        }
        Integer num12 = this.o0000o;
        if (num12 != null) {
            bundle.putInt(Integer.toString(29, 36), num12.intValue());
        }
        Bundle bundle2 = this.o000O0oo;
        if (bundle2 != null) {
            bundle.putBundle(Integer.toString(1000, 36), bundle2);
        }
        return bundle;
    }
}
