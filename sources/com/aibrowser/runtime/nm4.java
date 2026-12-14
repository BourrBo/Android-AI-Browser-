package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nm4 extends b1 {
    public final Object[] m;
    public final ih6 n;

    public nm4(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        super(i, i2);
        this.m = objArr2;
        int i4 = (i2 - 1) & (-32);
        this.n = new ih6(objArr, i > i4 ? i4 : i, i4, i3);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            zu3.r();
            return null;
        }
        ih6 ih6Var = this.n;
        if (ih6Var.hasNext()) {
            this.k++;
            return ih6Var.next();
        }
        int i = this.k;
        this.k = i + 1;
        return this.m[i - ih6Var.l];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            zu3.r();
            return null;
        }
        int i = this.k;
        ih6 ih6Var = this.n;
        int i2 = ih6Var.l;
        if (i <= i2) {
            this.k = i - 1;
            return ih6Var.previous();
        }
        int i3 = i - 1;
        this.k = i3;
        return this.m[i3 - i2];
    }
}
