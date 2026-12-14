package com.aibrowser.runtime;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gj6 {
    public final LinkedHashMap a;

    public gj6(LinkedHashMap linkedHashMap) {
        this.a = linkedHashMap;
    }

    public final gj6 a() {
        LinkedHashMap linkedHashMap = this.a;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(il3.T(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            us2 us2Var = (us2) entry.getValue();
            linkedHashMap2.put(key, new us2(us2Var.a, us2Var.b, us2Var.c, true, true));
        }
        return new gj6(linkedHashMap2);
    }
}
