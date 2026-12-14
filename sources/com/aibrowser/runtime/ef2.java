package com.aibrowser.runtime;

import java.util.AbstractList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ef2 implements ListIterator, az2 {
    public final /* synthetic */ byte k;
    public int l;
    public int m;
    public int n;
    public final Object o;

    public ef2(df3 df3Var, int i) {
        this.k = (byte) 2;
        this.o = df3Var;
        this.l = i;
        this.m = -1;
        this.n = ((AbstractList) df3Var).modCount;
    }

    public void a() {
        if (((AbstractList) ((cf3) this.o).o).modCount == this.n) {
            return;
        }
        lw.c();
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        byte b = this.k;
        Object obj2 = this.o;
        switch (b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                a();
                cf3 cf3Var = (cf3) obj2;
                int i = this.l;
                this.l = i + 1;
                cf3Var.add(i, obj);
                this.m = -1;
                this.n = ((AbstractList) cf3Var).modCount;
                return;
            default:
                b();
                df3 df3Var = (df3) obj2;
                int i2 = this.l;
                this.l = i2 + 1;
                df3Var.add(i2, obj);
                this.m = -1;
                this.n = ((AbstractList) df3Var).modCount;
                return;
        }
    }

    public void b() {
        if (((AbstractList) ((df3) this.o)).modCount == this.n) {
            return;
        }
        lw.c();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        byte b = this.k;
        Object obj = this.o;
        switch (b) {
            case 0:
                return this.l < this.n;
            case 1:
                return this.l < ((cf3) obj).m;
            default:
                return this.l < ((df3) obj).l;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.k) {
            case 0:
                return this.l > this.m;
            case 1:
                return this.l > 0;
            default:
                return this.l > 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.k;
        Object obj = this.o;
        switch (b) {
            case 0:
                tt3 tt3Var = ((gf2) obj).k;
                int i = this.l;
                this.l = i + 1;
                Object objG = tt3Var.g(i);
                objG.getClass();
                return (kq3) objG;
            case 1:
                a();
                int i2 = this.l;
                cf3 cf3Var = (cf3) obj;
                if (i2 >= cf3Var.m) {
                    zu3.r();
                    return null;
                }
                this.l = i2 + 1;
                this.m = i2;
                return cf3Var.k[cf3Var.l + i2];
            default:
                b();
                int i3 = this.l;
                df3 df3Var = (df3) obj;
                if (i3 >= df3Var.l) {
                    zu3.r();
                    return null;
                }
                this.l = i3 + 1;
                this.m = i3;
                return df3Var.k[i3];
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.k) {
            case 0:
                return this.l - this.m;
            case 1:
                return this.l;
            default:
                return this.l;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.k;
        Object obj = this.o;
        switch (b) {
            case 0:
                tt3 tt3Var = ((gf2) obj).k;
                int i = this.l - 1;
                this.l = i;
                Object objG = tt3Var.g(i);
                objG.getClass();
                return (kq3) objG;
            case 1:
                a();
                int i2 = this.l;
                if (i2 <= 0) {
                    zu3.r();
                    return null;
                }
                int i3 = i2 - 1;
                this.l = i3;
                this.m = i3;
                cf3 cf3Var = (cf3) obj;
                return cf3Var.k[cf3Var.l + i3];
            default:
                b();
                int i4 = this.l;
                if (i4 <= 0) {
                    zu3.r();
                    return null;
                }
                int i5 = i4 - 1;
                this.l = i5;
                this.m = i5;
                return ((df3) obj).k[i5];
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i;
        switch (this.k) {
            case 0:
                return (this.l - this.m) - 1;
            case 1:
                i = this.l;
                break;
            default:
                i = this.l;
                break;
        }
        return i - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        byte b = this.k;
        Object obj = this.o;
        switch (b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                cf3 cf3Var = (cf3) obj;
                a();
                int i = this.m;
                if (i == -1) {
                    lw.r("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                cf3Var.b(i);
                this.l = this.m;
                this.m = -1;
                this.n = ((AbstractList) cf3Var).modCount;
                return;
            default:
                df3 df3Var = (df3) obj;
                b();
                int i2 = this.m;
                if (i2 == -1) {
                    lw.r("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                df3Var.b(i2);
                this.l = this.m;
                this.m = -1;
                this.n = ((AbstractList) df3Var).modCount;
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        byte b = this.k;
        Object obj2 = this.o;
        switch (b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                a();
                int i = this.m;
                if (i != -1) {
                    ((cf3) obj2).set(i, obj);
                    return;
                } else {
                    lw.r("Call next() or previous() before replacing element from the iterator.");
                    return;
                }
            default:
                b();
                int i2 = this.m;
                if (i2 != -1) {
                    ((df3) obj2).set(i2, obj);
                    return;
                } else {
                    lw.r("Call next() or previous() before replacing element from the iterator.");
                    return;
                }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ef2(gf2 gf2Var, int i, int i2) {
        this(gf2Var, (i2 & 1) != 0 ? 0 : i, 0, gf2Var.k.b);
        this.k = (byte) 0;
    }

    public ef2(gf2 gf2Var, int i, int i2, int i3) {
        this.k = (byte) 0;
        this.o = gf2Var;
        this.l = i;
        this.m = i2;
        this.n = i3;
    }

    public ef2(cf3 cf3Var, int i) {
        this.k = (byte) 1;
        this.o = cf3Var;
        this.l = i;
        this.m = -1;
        this.n = ((AbstractList) cf3Var).modCount;
    }
}
