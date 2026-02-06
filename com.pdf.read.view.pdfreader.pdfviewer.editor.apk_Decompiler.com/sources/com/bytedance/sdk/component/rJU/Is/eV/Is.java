package com.bytedance.sdk.component.rJU.Is.eV;

import com.bytedance.sdk.component.rJU.Is.vDE.Eq.vDE;
import java.util.List;
import org.json.JSONObject;

public interface Is<T> {
    vDE Is(List<T> list);

    vDE Is(JSONObject jSONObject);
}
