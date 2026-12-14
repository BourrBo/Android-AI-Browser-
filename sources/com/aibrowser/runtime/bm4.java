package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bm4 implements Iterator, az2 {
    public final kh6[] k;
    public int l;
    public boolean m = true;

    public bm4(jh6 jh6Var, kh6[] kh6VarArr) {
        this.k = kh6VarArr;
        kh6VarArr[0].a(jh6Var.d, Integer.bitCount(jh6Var.a) * 2, 0);
        this.l = 0;
        a();
    }

    public final void a() {
        int i = this.l;
        kh6[] kh6VarArr = this.k;
        kh6 kh6Var = kh6VarArr[i];
        if (kh6Var.m < kh6Var.l) {
            return;
        }
        while (-1 < i) {
            int iB = b(i);
            if (iB == -1) {
                kh6 kh6Var2 = kh6VarArr[i];
                int i2 = kh6Var2.m;
                Object[] objArr = kh6Var2.k;
                if (i2 < objArr.length) {
                    int length = objArr.length;
                    kh6Var2.m = i2 + 1;
                    iB = b(i);
                }
            }
            if (iB != -1) {
                this.l = iB;
                return;
            }
            if (i > 0) {
                kh6 kh6Var3 = kh6VarArr[i - 1];
                int i3 = kh6Var3.m;
                int length2 = kh6Var3.k.length;
                kh6Var3.m = i3 + 1;
            }
            kh6VarArr[i].a(jh6.e.d, 0, 0);
            i--;
        }
        this.m = false;
    }

    public final int b(int i) {
        kh6[] kh6VarArr = this.k;
        kh6 kh6Var = kh6VarArr[i];
        int i2 = kh6Var.m;
        if (i2 < kh6Var.l) {
            return i;
        }
        Object[] objArr = kh6Var.k;
        if (i2 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i2];
        obj.getClass();
        jh6 jh6Var = (jh6) obj;
        if (i == 6) {
            kh6 kh6Var2 = kh6VarArr[i + 1];
            Object[] objArr2 = jh6Var.d;
            kh6Var2.a(objArr2, objArr2.length, 0);
        } else {
            kh6VarArr[i + 1].a(jh6Var.d, Integer.bitCount(jh6Var.a) * 2, 0);
        }
        return b(i + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.m;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.m) {
            zu3.r();
            return null;
        }
        Object next = this.k[this.l].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
