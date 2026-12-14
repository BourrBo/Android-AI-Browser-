package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class km4 extends x1 implements Set, Collection, az2 {
    public static final km4 n;
    public final Object k;
    public final Object l;
    public final am4 m;

    static {
        hq3 hq3Var = hq3.n;
        n = new km4(hq3Var, hq3Var, am4.m);
    }

    public km4(Object obj, Object obj2, am4 am4Var) {
        this.k = obj;
        this.l = obj2;
        this.m = am4Var;
    }

    @Override // com.aibrowser.runtime.g0
    public final int a() {
        return this.m.l;
    }

    @Override // com.aibrowser.runtime.g0, java.util.Collection
    public final boolean contains(Object obj) {
        return this.m.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new wt3(this.k, this.m);
    }
}
