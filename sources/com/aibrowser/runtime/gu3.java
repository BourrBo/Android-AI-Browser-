package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class gu3 implements kz2, Set, az2 {
    public final eu3 k;
    public final eu3 l;

    public gu3(eu3 eu3Var) {
        this.k = eu3Var;
        this.l = eu3Var;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.l.a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        collection.getClass();
        eu3 eu3Var = this.l;
        int i = eu3Var.d;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            eu3Var.k(it.next());
        }
        return i != eu3Var.d;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.l.b();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.k.c(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.k.c(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gu3.class != obj.getClass()) {
            return false;
        }
        return this.k.equals(((gu3) obj).k);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        return this.k.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.k.g();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new wt3(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.l.l(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        eu3 eu3Var = this.l;
        int i = eu3Var.d;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            eu3Var.i(it.next());
        }
        return i != eu3Var.d;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0053 A[LOOP:0: B:5:0x0014->B:17:0x0053, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0056 A[EDGE_INSN: B:24:0x0056->B:18:0x0056 BREAK  A[LOOP:0: B:5:0x0014->B:17:0x0053], SYNTHETIC] */
    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        eu3 eu3Var = this.l;
        Object[] objArr = eu3Var.b;
        int i = eu3Var.d;
        long[] jArr = eu3Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            if (!is0.y0(collection, objArr[i5])) {
                                eu3Var.m(i5);
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i2 != length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return i != eu3Var.d;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.k.d;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        return rl3.Z(this, objArr);
    }

    public final String toString() {
        return this.k.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return rl3.Y(this);
    }
}
