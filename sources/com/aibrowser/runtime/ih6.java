package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ih6 extends b1 {
    public int m;
    public Object[] n;
    public boolean o;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public ih6(Object[] objArr, int i, int i2, int i3) {
        super(i, i2);
        this.m = i3;
        Object[] objArr2 = new Object[i3];
        this.n = objArr2;
        ?? r5 = i == i2 ? 1 : 0;
        this.o = r5;
        objArr2[0] = objArr;
        b(i - r5, 1);
    }

    public final Object a() {
        int i = this.k & 31;
        Object obj = this.n[this.m - 1];
        obj.getClass();
        return ((Object[]) obj)[i];
    }

    public final void b(int i, int i2) {
        int i3 = (this.m - i2) * 5;
        while (i2 < this.m) {
            Object[] objArr = this.n;
            Object obj = objArr[i2 - 1];
            obj.getClass();
            objArr[i2] = ((Object[]) obj)[fo2.w(i, i3)];
            i3 -= 5;
            i2++;
        }
    }

    public final void c(int i) {
        int i2 = 0;
        while (fo2.w(this.k, i2) == i) {
            i2 += 5;
        }
        if (i2 > 0) {
            b(this.k, ((this.m - 1) - (i2 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            zu3.r();
            return null;
        }
        Object objA = a();
        int i = this.k + 1;
        this.k = i;
        if (i == this.l) {
            this.o = true;
            return objA;
        }
        c(0);
        return objA;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            zu3.r();
            return null;
        }
        this.k--;
        if (this.o) {
            this.o = false;
            return a();
        }
        c(31);
        return a();
    }
}
