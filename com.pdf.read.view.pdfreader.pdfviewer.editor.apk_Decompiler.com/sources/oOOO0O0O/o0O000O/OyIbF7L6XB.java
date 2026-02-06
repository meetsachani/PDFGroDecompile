package oOOO0O0O.o0O000O;

import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.requests.BoxRequest;
import com.box.androidsdk.content.requests.BoxResponse;
import com.moloco.sdk.acm.db.R7N8DF4OVS;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class OyIbF7L6XB extends FutureTask {
    public final ArrayList o0000OO = new ArrayList();
    public final BoxRequest o0000OO0;

    public OyIbF7L6XB(BoxRequest boxRequest) {
        super(new R7N8DF4OVS(boxRequest, 4));
        this.o0000OO0 = boxRequest;
    }

    public final void Wja3o2vx62(SJowARcXwM sJowARcXwM) {
        synchronized (this) {
            this.o0000OO.add(sJowARcXwM);
        }
    }

    public final void done() {
        BoxResponse boxResponse;
        synchronized (this) {
            try {
                boxResponse = (BoxResponse) get();
                e = null;
            } catch (InterruptedException | CancellationException | ExecutionException e) {
                e = e;
                boxResponse = null;
            }
            if (e != null) {
                boxResponse = new BoxResponse(null, new BoxException("Unable to retrieve response from FutureTask.", e), this.o0000OO0);
            }
            Iterator it2 = this.o0000OO.iterator();
            while (it2.hasNext()) {
                ((SJowARcXwM) it2.next()).HISPj7KHQ7(boxResponse);
            }
        }
    }
}
