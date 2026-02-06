package oOOO0O0O.o0O00O0o;

import android.content.res.AssetManager;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.IOException;

public abstract class Wja3o2vx62 implements BsUTWEAMAI {
    private static final String TAG = "AssetPathFetcher";
    private final AssetManager assetManager;
    private final String assetPath;
    private Object data;

    public Wja3o2vx62(AssetManager assetManager2, String str) {
        this.assetManager = assetManager2;
        this.assetPath = str;
    }

    public final DataSource BsUTWEAMAI() {
        return DataSource.LOCAL;
    }

    public abstract void DxDJysLV5r(Object obj);

    public abstract Object R7N8DF4OVS(AssetManager assetManager2, String str);

    public final void Wja3o2vx62() {
        Object obj = this.data;
        if (obj != null) {
            try {
                DxDJysLV5r(obj);
            } catch (IOException unused) {
            }
        }
    }

    public final void cancel() {
    }

    public final void eyd3OXAZgV(Priority priority, DxDJysLV5r dxDJysLV5r) {
        try {
            Object R7N8DF4OVS = R7N8DF4OVS(this.assetManager, this.assetPath);
            this.data = R7N8DF4OVS;
            dxDJysLV5r.OyIbF7L6XB(R7N8DF4OVS);
        } catch (IOException e) {
            if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Failed to load data from asset manager", e);
            }
            dxDJysLV5r.DxDJysLV5r(e);
        }
    }
}
