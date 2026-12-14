package com.aibrowser.runtime;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cg7 extends of7 implements RandomAccess, ng7 {
    public static final cg7 n = new cg7(new float[0], 0, false);
    public float[] l;
    public int m;

    public cg7(float[] fArr, int i, boolean z) {
        super(z);
        this.l = fArr;
        this.m = i;
    }

    @Override // com.aibrowser.runtime.qg7
    public final /* bridge */ /* synthetic */ qg7 P(int i) {
        if (i >= this.m) {
            return new cg7(Arrays.copyOf(this.l, i), this.m, true);
        }
        zu3.m();
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        float fFloatValue = ((Float) obj).floatValue();
        a();
        if (i < 0 || i > (i2 = this.m)) {
            lw.f(ps4.g(i, this.m, "Index:", ", Size:"));
            return;
        }
        int i3 = i + 1;
        float[] fArr = this.l;
        if (i2 < fArr.length) {
            System.arraycopy(fArr, i, fArr, i3, i2 - i);
        } else {
            float[] fArr2 = new float[((i2 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            System.arraycopy(this.l, i, fArr2, i3, this.m - i);
            this.l = fArr2;
        }
        this.l[i] = fFloatValue;
        this.m++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.aibrowser.runtime.of7, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Charset charset = rg7.a;
        collection.getClass();
        if (!(collection instanceof cg7)) {
            return super.addAll(collection);
        }
        cg7 cg7Var = (cg7) collection;
        int i = cg7Var.m;
        if (i == 0) {
            return false;
        }
        int i2 = this.m;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        float[] fArrCopyOf = this.l;
        if (i3 > fArrCopyOf.length) {
            fArrCopyOf = Arrays.copyOf(fArrCopyOf, i3);
            this.l = fArrCopyOf;
        }
        System.arraycopy(cg7Var.l, 0, fArrCopyOf, this.m, cg7Var.m);
        this.m = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void b(float f) {
        a();
        int i = this.m;
        float[] fArr = this.l;
        if (i == fArr.length) {
            float[] fArr2 = new float[((i * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            this.l = fArr2;
            fArr = fArr2;
        }
        int i2 = this.m;
        this.m = i2 + 1;
        fArr[i2] = f;
    }

    public final void c(int i) {
        if (i < 0 || i >= this.m) {
            lw.f(ps4.g(i, this.m, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.aibrowser.runtime.of7, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cg7)) {
            return super.equals(obj);
        }
        cg7 cg7Var = (cg7) obj;
        if (this.m == cg7Var.m) {
            float[] fArr = cg7Var.l;
            for (int i = 0; i < this.m; i++) {
                if (Float.floatToIntBits(this.l[i]) == Float.floatToIntBits(fArr[i])) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        c(i);
        return Float.valueOf(this.l[i]);
    }

    @Override // com.aibrowser.runtime.of7, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i = 0; i < this.m; i++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.l[i]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i = this.m;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.l[i2] == fFloatValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.aibrowser.runtime.of7, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        a();
        c(i);
        float[] fArr = this.l;
        float f = fArr[i];
        int i2 = this.m;
        if (i < i2 - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (i2 - i) - 1);
        }
        this.m--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            lw.f("toIndex < fromIndex");
            return;
        }
        float[] fArr = this.l;
        System.arraycopy(fArr, i2, fArr, i, this.m - i2);
        this.m -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        a();
        c(i);
        float[] fArr = this.l;
        float f = fArr[i];
        fArr[i] = fFloatValue;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.m;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        b(((Float) obj).floatValue());
        return true;
    }
}
