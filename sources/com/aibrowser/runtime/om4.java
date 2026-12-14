package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class om4 extends b1 {
    public final mm4 m;
    public int n;
    public ih6 o;
    public int p;

    public om4(mm4 mm4Var, int i) {
        super(i, mm4Var.r);
        this.m = mm4Var;
        this.n = mm4Var.f();
        this.p = -1;
        b();
    }

    public final void a() {
        if (this.n == this.m.f()) {
            return;
        }
        lw.c();
    }

    @Override // com.aibrowser.runtime.b1, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i = this.k;
        mm4 mm4Var = this.m;
        mm4Var.add(i, obj);
        this.k++;
        this.l = mm4Var.a();
        this.n = mm4Var.f();
        this.p = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public final void b() {
        mm4 mm4Var = this.m;
        Object[] objArr = mm4Var.p;
        if (objArr == null) {
            this.o = null;
            return;
        }
        int i = (mm4Var.r - 1) & (-32);
        int i2 = this.k;
        if (i2 > i) {
            i2 = i;
        }
        int i3 = (mm4Var.n / 5) + 1;
        ih6 ih6Var = this.o;
        if (ih6Var == null) {
            this.o = new ih6(objArr, i2, i, i3);
            return;
        }
        ih6Var.k = i2;
        ih6Var.l = i;
        ih6Var.m = i3;
        Object[] objArr2 = ih6Var.n;
        if (objArr2.length < i3) {
            objArr2 = new Object[i3];
            ih6Var.n = objArr2;
        }
        objArr2[0] = objArr;
        ?? r0 = i2 == i ? 1 : 0;
        ih6Var.o = r0;
        ih6Var.b(i2 - r0, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            zu3.r();
            return null;
        }
        int i = this.k;
        this.p = i;
        ih6 ih6Var = this.o;
        mm4 mm4Var = this.m;
        if (ih6Var == null) {
            Object[] objArr = mm4Var.q;
            this.k = i + 1;
            return objArr[i];
        }
        if (ih6Var.hasNext()) {
            this.k++;
            return ih6Var.next();
        }
        Object[] objArr2 = mm4Var.q;
        int i2 = this.k;
        this.k = i2 + 1;
        return objArr2[i2 - ih6Var.l];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            zu3.r();
            return null;
        }
        int i = this.k;
        this.p = i - 1;
        ih6 ih6Var = this.o;
        mm4 mm4Var = this.m;
        if (ih6Var == null) {
            Object[] objArr = mm4Var.q;
            int i2 = i - 1;
            this.k = i2;
            return objArr[i2];
        }
        int i3 = ih6Var.l;
        if (i <= i3) {
            this.k = i - 1;
            return ih6Var.previous();
        }
        Object[] objArr2 = mm4Var.q;
        int i4 = i - 1;
        this.k = i4;
        return objArr2[i4 - i3];
    }

    @Override // com.aibrowser.runtime.b1, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i = this.p;
        if (i == -1) {
            throw new IllegalStateException();
        }
        mm4 mm4Var = this.m;
        mm4Var.b(i);
        int i2 = this.p;
        if (i2 < this.k) {
            this.k = i2;
        }
        this.l = mm4Var.a();
        this.n = mm4Var.f();
        this.p = -1;
        b();
    }

    @Override // com.aibrowser.runtime.b1, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i = this.p;
        if (i == -1) {
            throw new IllegalStateException();
        }
        mm4 mm4Var = this.m;
        mm4Var.set(i, obj);
        this.n = mm4Var.f();
        b();
    }
}
