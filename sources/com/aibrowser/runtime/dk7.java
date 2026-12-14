package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dk7 extends mc4 implements ListIterator {
    public final /* synthetic */ fk7 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk7(fk7 fk7Var, int i) {
        super(fk7Var, ((List) fk7Var.l).listIterator(i));
        this.o = fk7Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        fk7 fk7Var = this.o;
        boolean zIsEmpty = fk7Var.isEmpty();
        b();
        ((ListIterator) ((Iterator) this.l)).add(obj);
        if (zIsEmpty) {
            fk7Var.a();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        b();
        return ((ListIterator) ((Iterator) this.l)).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        b();
        return ((ListIterator) ((Iterator) this.l)).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        b();
        return ((ListIterator) ((Iterator) this.l)).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        b();
        return ((ListIterator) ((Iterator) this.l)).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        b();
        ((ListIterator) ((Iterator) this.l)).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk7(fk7 fk7Var) {
        super(fk7Var);
        this.o = fk7Var;
    }
}
