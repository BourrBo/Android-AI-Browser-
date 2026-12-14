package com.aibrowser.runtime;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jj5 {
    public static final jj5 b = new jj5();
    public final HashMap a;

    public jj5() {
        HashMap map = new HashMap();
        this.a = map;
        HashMap map2 = new HashMap();
        if (map.containsKey("Standard")) {
            lw.r("The security handler name is already registered");
            throw null;
        }
        map.put("Standard", gy5.class);
        map2.put(fy5.class, gy5.class);
        if (map.containsKey("Adobe.PubSec")) {
            lw.r("The security handler name is already registered");
            throw null;
        }
        map.put("Adobe.PubSec", xx4.class);
        map2.put(wx4.class, xx4.class);
    }
}
