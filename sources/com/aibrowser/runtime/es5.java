package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class es5 extends b1 {
    public final Object m;

    public es5(int i, Object obj) {
        super(i, 1);
        this.m = obj;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            this.k++;
            return this.m;
        }
        zu3.r();
        return null;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            this.k--;
            return this.m;
        }
        zu3.r();
        return null;
    }
}
