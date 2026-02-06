package zendesk.support.request;

import android.net.Uri;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import oOOO0O0O.OooOo0.C0444OooO0o0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import zendesk.belvedere.q;

class StateRequestAttachment implements Serializable, Comparable<StateRequestAttachment> {
    private final int height;
    private final long id;
    private final transient File localFile;
    private final String localUri;
    private final String mimeType;
    private final String name;
    private final long size;
    private final String thumbnailUrl;
    private final String token;
    private final String url;
    private final int width;

    public StateRequestAttachment(long j, String str, File file, String str2, String str3, String str4, String str5, long j2, int i, int i2, String str6) {
        this.id = j;
        this.localUri = str;
        this.localFile = file;
        this.url = str2;
        this.token = str3;
        this.mimeType = str4;
        this.name = str5;
        this.size = j2;
        this.width = i;
        this.height = i2;
        this.thumbnailUrl = str6;
    }

    public static C0444OooO0o0 convert(List<Object> list, Map<Long, q> map, StateIdMapper stateIdMapper) {
        ArrayList arrayList = new ArrayList();
        Iterator<Object> it2 = list.iterator();
        if (!it2.hasNext()) {
            return convert((List<Object>) arrayList, stateIdMapper, map);
        }
        C2371HISPj7KHQ7.OooOo00(it2.next());
        throw null;
    }

    public int getHeight() {
        return this.height;
    }

    public long getId() {
        return this.id;
    }

    public File getLocalFile() {
        return this.localFile;
    }

    public String getLocalUri() {
        return this.localUri;
    }

    public String getMimeType() {
        return C7545DxDJysLV5r.HISPj7KHQ7(this.mimeType) ? this.mimeType : "application/octet-stream";
    }

    public String getName() {
        return this.name;
    }

    public Uri getParsedLocalUri() {
        return Uri.parse(this.localUri);
    }

    public long getSize() {
        return this.size;
    }

    public String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public String getToken() {
        return this.token;
    }

    public String getUrl() {
        return this.url;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isAvailableLocally() {
        return (this.localUri == null || getParsedLocalUri() == null) ? false : true;
    }

    public BsUTWEAMAI newBuilder() {
        return new BsUTWEAMAI(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RequestAttachment{id=");
        sb.append(this.id);
        sb.append(", localUri='");
        sb.append(this.localUri);
        sb.append("', localFile=");
        sb.append(this.localFile);
        sb.append(", url='");
        sb.append(this.url);
        sb.append("', token='");
        sb.append(this.token);
        sb.append("', mimeType='");
        sb.append(this.mimeType);
        sb.append("', name='");
        sb.append(this.name);
        sb.append("', size='");
        sb.append(this.size);
        sb.append("', width='");
        sb.append(this.width);
        sb.append("', height='");
        return C2371HISPj7KHQ7.OooO0o0(sb, this.height, "'}");
    }

    private StateRequestAttachment(BsUTWEAMAI bsUTWEAMAI) {
        this.localFile = bsUTWEAMAI.localFile;
        this.localUri = bsUTWEAMAI.localUri;
        this.mimeType = bsUTWEAMAI.mimeType;
        this.name = bsUTWEAMAI.name;
        this.id = bsUTWEAMAI.id;
        this.url = bsUTWEAMAI.url;
        this.token = bsUTWEAMAI.token;
        this.size = bsUTWEAMAI.size;
        this.width = bsUTWEAMAI.width;
        this.height = bsUTWEAMAI.height;
        this.thumbnailUrl = bsUTWEAMAI.thumbnailUrl;
    }

    public static C0444OooO0o0 convert(List<Object> list, StateIdMapper stateIdMapper, Map<Long, q> map) {
        HashMap hashMap = new HashMap(list.size());
        Iterator<Object> it2 = list.iterator();
        if (!it2.hasNext()) {
            return new C0444OooO0o0(hashMap, stateIdMapper);
        }
        C2371HISPj7KHQ7.OooOo00(it2.next());
        throw null;
    }

    public int compareTo(StateRequestAttachment stateRequestAttachment) {
        return (int) (this.id - stateRequestAttachment.id);
    }

    public static q convert(StateRequestAttachment stateRequestAttachment) {
        return new q(stateRequestAttachment.getLocalFile(), stateRequestAttachment.getParsedLocalUri(), stateRequestAttachment.getParsedLocalUri(), stateRequestAttachment.getName(), stateRequestAttachment.getMimeType(), stateRequestAttachment.getSize(), (long) stateRequestAttachment.getWidth(), (long) stateRequestAttachment.getHeight());
    }

    public static StateRequestAttachment convert(q qVar) {
        return new StateRequestAttachment(UUID.randomUUID().getMostSignificantBits() & Long.MAX_VALUE, qVar.eyd3OXAZgV().toString(), qVar.HISPj7KHQ7(), "", "", qVar.cWbN6pumKk(), qVar.R7N8DF4OVS(), qVar.SJowARcXwM(), (int) qVar.OyIbF7L6XB(), (int) qVar.OooO00o(), "");
    }
}
