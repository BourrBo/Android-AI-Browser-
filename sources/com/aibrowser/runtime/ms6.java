package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ms6 {
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a() {
        LinkedHashMap linkedHashMap = this.a;
        Map mapY = il3.Y(linkedHashMap);
        linkedHashMap.clear();
        Iterator it = mapY.values().iterator();
        while (it.hasNext()) {
            ((gs6) it.next()).b();
        }
    }

    public final String toString() {
        String strC = f35.a.b(ms6.class).C();
        if (strC == null) {
            strC = "ViewModelStore";
        }
        int iHashCode = hashCode();
        rl3.u(16);
        String string = Integer.toString(iHashCode, 16);
        string.getClass();
        return strC + "@" + string + "(keys=" + is0.n1(this.a.keySet()) + ")";
    }
}
