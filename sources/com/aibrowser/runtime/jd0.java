package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class jd0 extends b1 {
    public final Object[] m;

    public jd0(Object[] objArr, int i, int i2) {
        super(i, i2);
        this.m = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            zu3.r();
            return null;
        }
        int i = this.k;
        this.k = i + 1;
        return this.m[i];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            zu3.r();
            return null;
        }
        int i = this.k - 1;
        this.k = i;
        return this.m[i];
    }
}
