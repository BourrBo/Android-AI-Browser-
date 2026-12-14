package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qn5 implements Iterator, az2 {
    public final /* synthetic */ byte k;
    public int l;
    public final Object m;

    public qn5(tt1 tt1Var) {
        this.k = (byte) 0;
        this.m = tt1Var;
        this.l = tt1Var.c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.k;
        Object obj = this.m;
        switch (b) {
            case 0:
                return this.l > 0;
            case 1:
                return this.l < ((byte[]) obj).length;
            case 2:
                return this.l < ((int[]) obj).length;
            case 3:
                return this.l < ((long[]) obj).length;
            default:
                return this.l < ((short[]) obj).length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.k;
        Object obj = this.m;
        switch (b) {
            case 0:
                tt1 tt1Var = (tt1) obj;
                int i = tt1Var.c;
                int i2 = this.l;
                this.l = i2 - 1;
                return tt1Var.e[i - i2];
            case 1:
                int i3 = this.l;
                byte[] bArr = (byte[]) obj;
                if (i3 < bArr.length) {
                    this.l = i3 + 1;
                    return new el6(bArr[i3]);
                }
                zu3.n(String.valueOf(i3));
                return null;
            case 2:
                int i4 = this.l;
                int[] iArr = (int[]) obj;
                if (i4 < iArr.length) {
                    this.l = i4 + 1;
                    return new kl6(iArr[i4]);
                }
                zu3.n(String.valueOf(i4));
                return null;
            case 3:
                int i5 = this.l;
                long[] jArr = (long[]) obj;
                if (i5 < jArr.length) {
                    this.l = i5 + 1;
                    return new pl6(jArr[i5]);
                }
                zu3.n(String.valueOf(i5));
                return null;
            default:
                int i6 = this.l;
                short[] sArr = (short[]) obj;
                if (i6 < sArr.length) {
                    this.l = i6 + 1;
                    return new vl6(sArr[i6]);
                }
                zu3.n(String.valueOf(i6));
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.k) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public /* synthetic */ qn5(Object obj, byte b) {
        this.k = b;
        this.m = obj;
    }
}
