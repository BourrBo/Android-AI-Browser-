package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nh6 extends kh6 {
    public final em4 n;

    public nh6(em4 em4Var) {
        this.n = em4Var;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.m;
        this.m = i + 2;
        Object[] objArr = this.k;
        return new nt3(this.n, objArr[i], objArr[i + 1]);
    }
}
