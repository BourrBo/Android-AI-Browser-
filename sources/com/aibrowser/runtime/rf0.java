package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rf0 implements Iterator {
    public final /* synthetic */ byte k = 1;
    public int l = 0;
    public final int m;
    public final /* synthetic */ Iterable n;

    public rf0(vf7 vf7Var) {
        this.n = vf7Var;
        this.m = vf7Var.c();
    }

    public byte a() {
        byte b = this.k;
        Iterable iterable = this.n;
        switch (b) {
            case 0:
                int i = this.l;
                if (i < this.m) {
                    this.l = i + 1;
                    return ((uf0) iterable).g(i);
                }
                zu3.r();
                return (byte) 0;
            default:
                try {
                    byte[] bArr = ((eg3) iterable).l;
                    int i2 = this.l;
                    this.l = i2 + 1;
                    return bArr[i2];
                } catch (ArrayIndexOutOfBoundsException e) {
                    zu3.n(e.getMessage());
                    return (byte) 0;
                }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.k) {
            case 0:
                return this.l < this.m;
            case 1:
                return this.l < this.m;
            default:
                return this.l < this.m;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.k) {
            case 0:
                return Byte.valueOf(a());
            case 1:
                return Byte.valueOf(a());
            default:
                int i = this.l;
                if (i < this.m) {
                    this.l = i + 1;
                    return Byte.valueOf(((vf7) this.n).b(i));
                }
                zu3.r();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.k) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public rf0(uf0 uf0Var) {
        this.n = uf0Var;
        this.m = uf0Var.size();
    }

    public rf0(eg3 eg3Var) {
        this.n = eg3Var;
        this.m = eg3Var.l.length;
    }
}
