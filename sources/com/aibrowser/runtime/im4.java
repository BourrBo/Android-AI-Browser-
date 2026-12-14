package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class im4 extends x1 {
    public final am4 k;

    public im4(am4 am4Var) {
        this.k = am4Var;
    }

    @Override // com.aibrowser.runtime.g0
    public final int a() {
        return this.k.l;
    }

    @Override // com.aibrowser.runtime.g0, java.util.Collection
    public final boolean contains(Object obj) {
        return this.k.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        jh6 jh6Var = this.k.k;
        kh6[] kh6VarArr = new kh6[8];
        for (int i = 0; i < 8; i++) {
            kh6VarArr[i] = new mh6((byte) 0);
        }
        return new hm4(jh6Var, kh6VarArr);
    }
}
