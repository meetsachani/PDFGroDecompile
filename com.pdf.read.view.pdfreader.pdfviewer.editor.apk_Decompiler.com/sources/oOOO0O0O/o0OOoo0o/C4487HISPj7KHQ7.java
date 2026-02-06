package oOOO0O0O.o0OOoo0o;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.metadata.flac.VorbisComment;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.metadata.icy.IcyInfo;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.BinaryFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterTocFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.id3.UrlLinkFrame;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import com.google.android.exoplayer2.metadata.scte35.PrivateCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceNullCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand;
import com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand;
import com.google.android.exoplayer2.offline.DownloadRequest;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.material.badge.BadgeState$State;

/* renamed from: oOOO0O0O.o0OOoo0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4487HISPj7KHQ7 implements Parcelable.Creator {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C4487HISPj7KHQ7(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final Object createFromParcel(Parcel parcel) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new Metadata(parcel);
            case 1:
                return new EventMessage(parcel);
            case 2:
                return new PictureFrame(parcel);
            case 3:
                return new VorbisComment(parcel);
            case 4:
                return new IcyHeaders(parcel);
            case 5:
                return new IcyInfo(parcel);
            case 6:
                return new MdtaMetadataEntry(parcel);
            case 7:
                return new MotionPhotoMetadata(parcel);
            case 8:
                return new SmtaMetadataEntry(parcel);
            case 9:
                return new ApicFrame(parcel);
            case 10:
                return new BinaryFrame(parcel);
            case 11:
                return new ChapterFrame(parcel);
            case 12:
                return new ChapterTocFrame(parcel);
            case 13:
                return new CommentFrame(parcel);
            case 14:
                return new GeobFrame(parcel);
            case 15:
                return new InternalFrame(parcel);
            case 16:
                return new MlltFrame(parcel);
            case 17:
                return new PrivFrame(parcel);
            case 18:
                return new TextInformationFrame(parcel);
            case 19:
                return new UrlLinkFrame(parcel);
            case 20:
                return new VorbisComment(parcel);
            case 21:
                return new PrivateCommand(parcel);
            case 22:
                return new SpliceInsertCommand(parcel);
            case 23:
                return new Object();
            case 24:
                return new SpliceScheduleCommand(parcel);
            case 25:
                return new TimeSignalCommand(parcel.readLong(), parcel.readLong());
            case 26:
                return new DownloadRequest(parcel);
            case 27:
                return new StreamKey(parcel);
            case 28:
                return new Requirements(parcel.readInt());
            default:
                return new BadgeState$State(parcel);
        }
    }

    public final Object[] newArray(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new Metadata[i];
            case 1:
                return new EventMessage[i];
            case 2:
                return new PictureFrame[i];
            case 3:
                return new VorbisComment[i];
            case 4:
                return new IcyHeaders[i];
            case 5:
                return new IcyInfo[i];
            case 6:
                return new MdtaMetadataEntry[i];
            case 7:
                return new MotionPhotoMetadata[i];
            case 8:
                return new SmtaMetadataEntry[i];
            case 9:
                return new ApicFrame[i];
            case 10:
                return new BinaryFrame[i];
            case 11:
                return new ChapterFrame[i];
            case 12:
                return new ChapterTocFrame[i];
            case 13:
                return new CommentFrame[i];
            case 14:
                return new GeobFrame[i];
            case 15:
                return new InternalFrame[i];
            case 16:
                return new MlltFrame[i];
            case 17:
                return new PrivFrame[i];
            case 18:
                return new TextInformationFrame[i];
            case 19:
                return new UrlLinkFrame[i];
            case 20:
                return new com.google.android.exoplayer2.metadata.vorbis.VorbisComment[i];
            case 21:
                return new PrivateCommand[i];
            case 22:
                return new SpliceInsertCommand[i];
            case 23:
                return new SpliceNullCommand[i];
            case 24:
                return new SpliceScheduleCommand[i];
            case 25:
                return new TimeSignalCommand[i];
            case 26:
                return new DownloadRequest[i];
            case 27:
                return new StreamKey[i];
            case 28:
                return new Requirements[i];
            default:
                return new BadgeState$State[i];
        }
    }
}
