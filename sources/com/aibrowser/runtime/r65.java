package com.aibrowser.runtime;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r65 implements ListIterator, az2 {
    public final /* synthetic */ byte k = 1;
    public final Object l;
    public final /* synthetic */ Object m;

    public r65(s65 s65Var, int i) {
        this.m = s65Var;
        this.l = s65Var.k.listIterator(is0.W0(i, s65Var));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.k) {
            case 0:
                ListIterator listIterator = (ListIterator) this.l;
                listIterator.add(obj);
                listIterator.previous();
                return;
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                return ((ListIterator) obj).hasPrevious();
            default:
                return ((k15) obj).k < ((y06) this.m).n - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                return ((ListIterator) obj).hasNext();
            default:
                return ((k15) obj).k >= 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                return ((ListIterator) obj).previous();
            default:
                k15 k15Var = (k15) obj;
                int i = k15Var.k + 1;
                y06 y06Var = (y06) this.m;
                t60.X(i, y06Var.n);
                k15Var.k = i;
                return y06Var.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                return (((s65) this.m).size() - 1) - ((ListIterator) obj).previousIndex();
            default:
                return ((k15) obj).k + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                return ((ListIterator) obj).next();
            default:
                k15 k15Var = (k15) obj;
                int i = k15Var.k;
                y06 y06Var = (y06) this.m;
                t60.X(i, y06Var.n);
                k15Var.k = i - 1;
                return y06Var.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                return (((s65) this.m).size() - 1) - ((ListIterator) obj).nextIndex();
            default:
                return ((k15) obj).k;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.k) {
            case 0:
                ((ListIterator) this.l).remove();
                return;
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.k) {
            case 0:
                ((ListIterator) this.l).set(obj);
                return;
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    public r65(k15 k15Var, y06 y06Var) {
        this.l = k15Var;
        this.m = y06Var;
    }
}
