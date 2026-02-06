package oOOO0O0O.o00O;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Metadata;
import androidx.media3.common.StreamKey;
import androidx.media3.exoplayer.offline.DownloadRequest;
import androidx.media3.exoplayer.scheduler.Requirements;
import androidx.media3.extractor.metadata.dvbsi.AppInfoTable;
import androidx.media3.extractor.metadata.emsg.EventMessage;
import androidx.media3.extractor.metadata.flac.PictureFrame;
import androidx.media3.extractor.metadata.flac.VorbisComment;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import androidx.media3.extractor.metadata.icy.IcyInfo;
import androidx.media3.extractor.metadata.id3.PrivFrame;
import androidx.media3.extractor.metadata.id3.TextInformationFrame;
import androidx.media3.extractor.metadata.id3.UrlLinkFrame;
import androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata;
import androidx.media3.extractor.metadata.mp4.SmtaMetadataEntry;
import androidx.media3.extractor.metadata.scte35.PrivateCommand;
import androidx.media3.extractor.metadata.scte35.SpliceInsertCommand;
import androidx.media3.extractor.metadata.scte35.SpliceNullCommand;
import androidx.media3.extractor.metadata.scte35.SpliceScheduleCommand;
import androidx.media3.extractor.metadata.scte35.TimeSignalCommand;
import androidx.versionedparcelable.ParcelImpl;
import coil.memory.MemoryCache$Key;
import com.b.a.a.a.d;
import com.b.a.a.a.e;
import com.b.a.a.a.f;
import com.b.a.a.a.g;
import com.google.common.collect.ImmutableList;
import java.util.Date;
import java.util.LinkedHashMap;
import oOOO0O0O.o00o.C2644HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class BsUTWEAMAI implements Parcelable.Creator {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ BsUTWEAMAI(int i) {
        this.HISPj7KHQ7 = i;
    }

    /* JADX WARNING: type inference failed for: r0v25, types: [com.b.a.a.a.d, java.lang.Object] */
    public final Object createFromParcel(Parcel parcel) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new PrivFrame(parcel);
            case 1:
                String readString = parcel.readString();
                readString.getClass();
                String readString2 = parcel.readString();
                String[] createStringArray = parcel.createStringArray();
                createStringArray.getClass();
                return new TextInformationFrame(readString, readString2, ImmutableList.copyOf((E[]) createStringArray));
            case 2:
                return new UrlLinkFrame(parcel);
            case 3:
                return new DrmInitData(parcel);
            case 4:
                return new Metadata(parcel);
            case 5:
                return new StreamKey(parcel);
            case 6:
                return new DownloadRequest(parcel);
            case 7:
                return new Requirements(parcel.readInt());
            case 8:
                String readString3 = parcel.readString();
                readString3.getClass();
                return new AppInfoTable(parcel.readInt(), readString3);
            case 9:
                return new PictureFrame(parcel);
            case 10:
                return new VorbisComment(parcel);
            case 11:
                return new EventMessage(parcel);
            case 12:
                return new IcyHeaders(parcel);
            case 13:
                return new IcyInfo(parcel);
            case 14:
                return new MotionPhotoMetadata(parcel);
            case 15:
                return new SmtaMetadataEntry(parcel);
            case 16:
                return new PrivateCommand(parcel);
            case 17:
                return new SpliceInsertCommand(parcel);
            case 18:
                return new Object();
            case 19:
                return new SpliceScheduleCommand(parcel);
            case 20:
                return new TimeSignalCommand(parcel.readLong(), parcel.readLong());
            case 21:
                return new VorbisComment(parcel);
            case 22:
                Object obj = new Object();
                new C2644HISPj7KHQ7(parcel).eyd3OXAZgV();
                return obj;
            case 23:
                return new ParcelImpl(parcel);
            case 24:
                String readString4 = parcel.readString();
                C8255OooO0o0.OooOO0(readString4);
                int readInt = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(readInt);
                for (int i = 0; i < readInt; i++) {
                    String readString5 = parcel.readString();
                    C8255OooO0o0.OooOO0(readString5);
                    String readString6 = parcel.readString();
                    C8255OooO0o0.OooOO0(readString6);
                    linkedHashMap.put(readString5, readString6);
                }
                return new MemoryCache$Key(readString4, linkedHashMap);
            case 25:
                ? obj2 = new Object();
                obj2.o0000OO0 = parcel.readString();
                obj2.o0000OO = parcel.readString();
                obj2.o0000OOO = parcel.readString();
                long readLong = parcel.readLong();
                f fVar = null;
                obj2.o0000OOo = readLong == -1 ? null : new Date(readLong);
                int readInt2 = parcel.readInt();
                if (readInt2 != -1) {
                    fVar = f.values()[readInt2];
                }
                obj2.o0000Oo0 = fVar;
                obj2.o0000Oo = parcel.readString();
                obj2.o0000OoO = parcel.readString();
                obj2.o0000o0 = parcel.readByte() != 0;
                return obj2;
            case 26:
                return new e(parcel);
            case 27:
                return new g(parcel);
            case 28:
                return new com.google.android.exoplayer2.drm.DrmInitData(parcel);
            default:
                String readString7 = parcel.readString();
                readString7.getClass();
                return new com.google.android.exoplayer2.metadata.dvbsi.AppInfoTable(parcel.readInt(), readString7);
        }
    }

    public final Object[] newArray(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new PrivFrame[i];
            case 1:
                return new TextInformationFrame[i];
            case 2:
                return new UrlLinkFrame[i];
            case 3:
                return new DrmInitData[i];
            case 4:
                return new Metadata[i];
            case 5:
                return new StreamKey[i];
            case 6:
                return new DownloadRequest[i];
            case 7:
                return new Requirements[i];
            case 8:
                return new AppInfoTable[i];
            case 9:
                return new PictureFrame[i];
            case 10:
                return new VorbisComment[i];
            case 11:
                return new EventMessage[i];
            case 12:
                return new IcyHeaders[i];
            case 13:
                return new IcyInfo[i];
            case 14:
                return new MotionPhotoMetadata[i];
            case 15:
                return new SmtaMetadataEntry[i];
            case 16:
                return new PrivateCommand[i];
            case 17:
                return new SpliceInsertCommand[i];
            case 18:
                return new SpliceNullCommand[i];
            case 19:
                return new SpliceScheduleCommand[i];
            case 20:
                return new TimeSignalCommand[i];
            case 21:
                return new androidx.media3.extractor.metadata.vorbis.VorbisComment[i];
            case 22:
                return new androidxv1.versionedparcelable.ParcelImpl[i];
            case 23:
                return new ParcelImpl[i];
            case 24:
                return new MemoryCache$Key[i];
            case 25:
                return new d[i];
            case 26:
                return new e[i];
            case 27:
                return new g[i];
            case 28:
                return new com.google.android.exoplayer2.drm.DrmInitData[i];
            default:
                return new com.google.android.exoplayer2.metadata.dvbsi.AppInfoTable[i];
        }
    }
}
