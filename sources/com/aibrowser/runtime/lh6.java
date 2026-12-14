package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lh6 extends kh6 {
    @Override // java.util.Iterator
    public final Object next() {
        int i = this.m;
        this.m = i + 2;
        Object[] objArr = this.k;
        return new zk3(objArr[i], objArr[i + 1]);
    }
}
