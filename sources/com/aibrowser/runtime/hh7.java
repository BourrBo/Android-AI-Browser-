package com.aibrowser.runtime;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hh7 extends of7 implements RandomAccess {
    public static final hh7 n = new hh7(new Object[0], 0, false);
    public Object[] l;
    public int m;

    public hh7(Object[] objArr, int i, boolean z) {
        super(z);
        this.l = objArr;
        this.m = i;
    }

    @Override // com.aibrowser.runtime.qg7
    public final /* bridge */ /* synthetic */ qg7 P(int i) {
        if (i >= this.m) {
            return new hh7(Arrays.copyOf(this.l, i), this.m, true);
        }
        zu3.m();
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        a();
        if (i < 0 || i > (i2 = this.m)) {
            lw.f(ps4.g(i, this.m, "Index:", ", Size:"));
            return;
        }
        int i3 = i + 1;
        Object[] objArr = this.l;
        if (i2 < objArr.length) {
            System.arraycopy(objArr, i, objArr, i3, i2 - i);
        } else {
            Object[] objArr2 = new Object[((i2 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.l, i, objArr2, i3, this.m - i);
            this.l = objArr2;
        }
        this.l[i] = obj;
        this.m++;
        ((AbstractList) this).modCount++;
    }

    public final void b(int i) {
        if (i < 0 || i >= this.m) {
            lw.f(ps4.g(i, this.m, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        b(i);
        return this.l[i];
    }

    @Override // com.aibrowser.runtime.of7, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        a();
        b(i);
        Object[] objArr = this.l;
        Object obj = objArr[i];
        int i2 = this.m;
        if (i < i2 - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.m--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        a();
        b(i);
        Object[] objArr = this.l;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.m;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i = this.m;
        Object[] objArrCopyOf = this.l;
        if (i == objArrCopyOf.length) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, ((i * 3) / 2) + 1);
            this.l = objArrCopyOf;
        }
        int i2 = this.m;
        this.m = i2 + 1;
        objArrCopyOf[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
