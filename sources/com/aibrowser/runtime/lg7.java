package com.aibrowser.runtime;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lg7 extends of7 implements RandomAccess, og7 {
    public static final lg7 n = new lg7(new int[0], 0, false);
    public int[] l;
    public int m;

    public lg7(int[] iArr, int i, boolean z) {
        super(z);
        this.l = iArr;
        this.m = i;
    }

    @Override // com.aibrowser.runtime.qg7
    public final /* bridge */ /* synthetic */ qg7 P(int i) {
        if (i >= this.m) {
            return new lg7(Arrays.copyOf(this.l, i), this.m, true);
        }
        zu3.m();
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        int iIntValue = ((Integer) obj).intValue();
        a();
        if (i < 0 || i > (i2 = this.m)) {
            lw.f(ps4.g(i, this.m, "Index:", ", Size:"));
            return;
        }
        int i3 = i + 1;
        int[] iArr = this.l;
        if (i2 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i3, i2 - i);
        } else {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.l, i, iArr2, i3, this.m - i);
            this.l = iArr2;
        }
        this.l[i] = iIntValue;
        this.m++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.aibrowser.runtime.of7, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Charset charset = rg7.a;
        collection.getClass();
        if (!(collection instanceof lg7)) {
            return super.addAll(collection);
        }
        lg7 lg7Var = (lg7) collection;
        int i = lg7Var.m;
        if (i == 0) {
            return false;
        }
        int i2 = this.m;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArrCopyOf = this.l;
        if (i3 > iArrCopyOf.length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i3);
            this.l = iArrCopyOf;
        }
        System.arraycopy(lg7Var.l, 0, iArrCopyOf, this.m, lg7Var.m);
        this.m = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final int b(int i) {
        e(i);
        return this.l[i];
    }

    public final void c(int i) {
        a();
        int i2 = this.m;
        int[] iArr = this.l;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.l = iArr2;
            iArr = iArr2;
        }
        int i3 = this.m;
        this.m = i3 + 1;
        iArr[i3] = i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(int i) {
        if (i < 0 || i >= this.m) {
            lw.f(ps4.g(i, this.m, "Index:", ", Size:"));
        }
    }

    @Override // com.aibrowser.runtime.of7, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lg7)) {
            return super.equals(obj);
        }
        lg7 lg7Var = (lg7) obj;
        if (this.m == lg7Var.m) {
            int[] iArr = lg7Var.l;
            for (int i = 0; i < this.m; i++) {
                if (this.l[i] == iArr[i]) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        e(i);
        return Integer.valueOf(this.l[i]);
    }

    @Override // com.aibrowser.runtime.of7, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.m; i2++) {
            i = (i * 31) + this.l[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i = this.m;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.l[i2] == iIntValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.aibrowser.runtime.of7, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        a();
        e(i);
        int[] iArr = this.l;
        int i2 = iArr[i];
        int i3 = this.m;
        if (i < i3 - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (i3 - i) - 1);
        }
        this.m--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            lw.f("toIndex < fromIndex");
            return;
        }
        int[] iArr = this.l;
        System.arraycopy(iArr, i2, iArr, i, this.m - i2);
        this.m -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        a();
        e(i);
        int[] iArr = this.l;
        int i2 = iArr[i];
        iArr[i] = iIntValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.m;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        c(((Integer) obj).intValue());
        return true;
    }
}
