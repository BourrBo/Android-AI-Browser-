package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class gm4 extends x1 {
    public final am4 k;

    public gm4(am4 am4Var) {
        this.k = am4Var;
    }

    @Override // com.aibrowser.runtime.g0
    public final int a() {
        return this.k.l;
    }

    @Override // com.aibrowser.runtime.g0, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        am4 am4Var = this.k;
        Object obj2 = am4Var.get(key);
        if (obj2 != null) {
            return obj2.equals(entry.getValue());
        }
        return entry.getValue() == null && am4Var.containsKey(entry.getKey());
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        jh6 jh6Var = this.k.k;
        kh6[] kh6VarArr = new kh6[8];
        for (int i = 0; i < 8; i++) {
            kh6VarArr[i] = new lh6();
        }
        return new hm4(jh6Var, kh6VarArr);
    }
}
