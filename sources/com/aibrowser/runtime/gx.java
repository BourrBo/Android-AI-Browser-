package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class gx implements Collection, Set, bz2, kz2 {
    public int[] k = rl3.b;
    public Object[] l = rl3.d;
    public int m;

    public gx(int i) {
    }

    public final Object a(int i) {
        int i2 = this.m;
        Object[] objArr = this.l;
        Object obj = objArr[i];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i3 = i2 - 1;
        int[] iArr = this.k;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i3) {
                int i4 = i + 1;
                ix.v0(i, i4, i2, iArr, iArr);
                Object[] objArr2 = this.l;
                ix.y0(objArr2, objArr2, i, i4, i2);
            }
            this.l[i3] = null;
        } else {
            int i5 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            int[] iArr2 = new int[i5];
            this.k = iArr2;
            this.l = new Object[i5];
            if (i > 0) {
                ix.z0(0, i, 6, iArr, iArr2);
                ix.A0(objArr, this.l, 0, i, 6);
            }
            if (i < i3) {
                int i6 = i + 1;
                ix.v0(i, i6, i2, iArr, this.k);
                ix.y0(objArr, this.l, i, i6, i2);
            }
        }
        if (i2 == this.m) {
            this.m = i3;
            return obj;
        }
        lw.c();
        return null;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i;
        int iG0;
        int i2 = this.m;
        if (obj == null) {
            iG0 = pj6.g0(this, null, 0);
            i = 0;
        } else {
            int iHashCode = obj.hashCode();
            i = iHashCode;
            iG0 = pj6.g0(this, obj, iHashCode);
        }
        if (iG0 >= 0) {
            return false;
        }
        int i3 = ~iG0;
        int[] iArr = this.k;
        if (i2 >= iArr.length) {
            int i4 = 8;
            if (i2 >= 8) {
                i4 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.l;
            int[] iArr2 = new int[i4];
            this.k = iArr2;
            this.l = new Object[i4];
            if (i2 != this.m) {
                lw.c();
                return false;
            }
            if (iArr2.length != 0) {
                ix.z0(0, iArr.length, 6, iArr, iArr2);
                ix.A0(objArr, this.l, 0, objArr.length, 6);
            }
        }
        if (i3 < i2) {
            int[] iArr3 = this.k;
            int i5 = i3 + 1;
            ix.v0(i5, i3, i2, iArr3, iArr3);
            Object[] objArr2 = this.l;
            ix.y0(objArr2, objArr2, i5, i3, i2);
        }
        int i6 = this.m;
        if (i2 == i6) {
            int[] iArr4 = this.k;
            if (i3 < iArr4.length) {
                iArr4[i3] = i;
                this.l[i3] = obj;
                this.m = i6 + 1;
                return true;
            }
        }
        lw.c();
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        collection.getClass();
        int size = collection.size() + this.m;
        int i = this.m;
        int[] iArr = this.k;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.l;
            int[] iArr2 = new int[size];
            this.k = iArr2;
            this.l = new Object[size];
            if (i > 0) {
                ix.z0(0, i, 6, iArr, iArr2);
                ix.A0(objArr, this.l, 0, this.m, 6);
            }
        }
        if (this.m != i) {
            lw.c();
            return false;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i = this.m;
        if (i != 0) {
            this.k = rl3.b;
            this.l = rl3.d;
            i = 0;
            this.m = 0;
        }
        if (i == 0) {
            return;
        }
        lw.c();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? pj6.g0(this, null, 0) : pj6.g0(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.m != ((Set) obj).size()) {
            return false;
        }
        try {
            int i = this.m;
            for (int i2 = 0; i2 < i; i2++) {
                if (!((Set) obj).contains(this.l[i2])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.k;
        int i = this.m;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.m <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new xw(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iG0 = obj == null ? pj6.g0(this, null, 0) : pj6.g0(this, obj, obj.hashCode());
        if (iG0 < 0) {
            return false;
        }
        a(iG0);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        boolean z = false;
        for (int i = this.m - 1; -1 < i; i--) {
            if (!is0.y0(collection, this.l[i])) {
                a(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.m;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        Object[] objArrC = n88.c(this.m, objArr);
        ix.y0(this.l, objArrC, 0, 0, this.m);
        return objArrC;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.m * 14);
        sb.append('{');
        int i = this.m;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = this.l[i2];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return ix.C0(this.l, 0, this.m);
    }
}
