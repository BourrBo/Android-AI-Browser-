package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class kk2 implements Iterable, az2 {
    public final z72 k;

    public kk2(z72 z72Var) {
        this.k = z72Var;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new x0((Iterator) this.k.a());
    }
}
