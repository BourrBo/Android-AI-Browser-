package com.aibrowser.runtime;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wg7 extends of7 implements RandomAccess, pg7 {
    public static final wg7 n = new wg7(new long[0], 0, false);
    public long[] l;
    public int m;

    public wg7(long[] jArr, int i, boolean z) {
        super(z);
        this.l = jArr;
        this.m = i;
    }

    @Override // com.aibrowser.runtime.qg7
    public final /* bridge */ /* synthetic */ qg7 P(int i) {
        if (i >= this.m) {
            return new wg7(Arrays.copyOf(this.l, i), this.m, true);
        }
        zu3.m();
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        long jLongValue = ((Long) obj).longValue();
        a();
        if (i < 0 || i > (i2 = this.m)) {
            lw.f(ps4.g(i, this.m, "Index:", ", Size:"));
            return;
        }
        int i3 = i + 1;
        long[] jArr = this.l;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i3, i2 - i);
        } else {
            long[] jArr2 = new long[((i2 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.l, i, jArr2, i3, this.m - i);
            this.l = jArr2;
        }
        this.l[i] = jLongValue;
        this.m++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.aibrowser.runtime.of7, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Charset charset = rg7.a;
        collection.getClass();
        if (!(collection instanceof wg7)) {
            return super.addAll(collection);
        }
        wg7 wg7Var = (wg7) collection;
        int i = wg7Var.m;
        if (i == 0) {
            return false;
        }
        int i2 = this.m;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArrCopyOf = this.l;
        if (i3 > jArrCopyOf.length) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i3);
            this.l = jArrCopyOf;
        }
        System.arraycopy(wg7Var.l, 0, jArrCopyOf, this.m, wg7Var.m);
        this.m = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final long b(int i) {
        e(i);
        return this.l[i];
    }

    public final void c(long j) {
        a();
        int i = this.m;
        long[] jArr = this.l;
        if (i == jArr.length) {
            long[] jArr2 = new long[((i * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            this.l = jArr2;
            jArr = jArr2;
        }
        int i2 = this.m;
        this.m = i2 + 1;
        jArr[i2] = j;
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
        if (!(obj instanceof wg7)) {
            return super.equals(obj);
        }
        wg7 wg7Var = (wg7) obj;
        if (this.m == wg7Var.m) {
            long[] jArr = wg7Var.l;
            for (int i = 0; i < this.m; i++) {
                if (this.l[i] == jArr[i]) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        e(i);
        return Long.valueOf(this.l[i]);
    }

    @Override // com.aibrowser.runtime.of7, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.m; i2++) {
            long j = this.l[i2];
            Charset charset = rg7.a;
            i = (i * 31) + ((int) (j ^ (j >>> 32)));
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i = this.m;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.l[i2] == jLongValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.aibrowser.runtime.of7, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        a();
        e(i);
        long[] jArr = this.l;
        long j = jArr[i];
        int i2 = this.m;
        if (i < i2 - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (i2 - i) - 1);
        }
        this.m--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            lw.f("toIndex < fromIndex");
            return;
        }
        long[] jArr = this.l;
        System.arraycopy(jArr, i2, jArr, i, this.m - i2);
        this.m -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        a();
        e(i);
        long[] jArr = this.l;
        long j = jArr[i];
        jArr[i] = jLongValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.m;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        c(((Long) obj).longValue());
        return true;
    }
}
