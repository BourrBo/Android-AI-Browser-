package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tc1 implements Iterator, az2 {
    public int k = -1;
    public int l;
    public int m;
    public yn2 n;
    public int o;
    public final /* synthetic */ uc1 p;

    public tc1(uc1 uc1Var) {
        this.p = uc1Var;
        int iO = et2.o(0, 0, uc1Var.a.length());
        this.l = iO;
        this.m = iO;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    /* JADX WARN: Code duplicated, block: B:13:0x0036  */
    /* JADX WARN: Code duplicated, block: B:15:0x0046  */
    /* JADX WARN: Code duplicated, block: B:16:0x005a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0077  */
    public final void a() {
        gh4 gh4Var;
        uc1 uc1Var = this.p;
        CharSequence charSequence = uc1Var.a;
        int i = this.m;
        if (i < 0) {
            this.k = 0;
            this.n = null;
            return;
        }
        int i2 = uc1Var.b;
        if (i2 > 0) {
            int i3 = this.o + 1;
            this.o = i3;
            if (i3 >= i2) {
                int i4 = this.l;
                charSequence.getClass();
                this.n = new yn2(i4, charSequence.length() - 1, 1);
                this.m = -1;
            } else if (i > charSequence.length()) {
                int i5 = this.l;
                charSequence.getClass();
                this.n = new yn2(i5, charSequence.length() - 1, 1);
                this.m = -1;
            } else {
                gh4Var = (gh4) uc1Var.c.invoke(charSequence, Integer.valueOf(this.m));
                if (gh4Var == null) {
                    int i6 = this.l;
                    charSequence.getClass();
                    this.n = new yn2(i6, charSequence.length() - 1, 1);
                    this.m = -1;
                } else {
                    int iIntValue = ((Number) gh4Var.k).intValue();
                    int iIntValue2 = ((Number) gh4Var.l).intValue();
                    this.n = et2.R(this.l, iIntValue);
                    int i7 = iIntValue + iIntValue2;
                    this.l = i7;
                    this.m = i7 + (iIntValue2 == 0 ? 1 : 0);
                }
            }
        } else if (i > charSequence.length()) {
            int i8 = this.l;
            charSequence.getClass();
            this.n = new yn2(i8, charSequence.length() - 1, 1);
            this.m = -1;
        } else {
            gh4Var = (gh4) uc1Var.c.invoke(charSequence, Integer.valueOf(this.m));
            if (gh4Var == null) {
                int i9 = this.l;
                charSequence.getClass();
                this.n = new yn2(i9, charSequence.length() - 1, 1);
                this.m = -1;
            } else {
                int iIntValue3 = ((Number) gh4Var.k).intValue();
                int iIntValue4 = ((Number) gh4Var.l).intValue();
                this.n = et2.R(this.l, iIntValue3);
                int i10 = iIntValue3 + iIntValue4;
                this.l = i10;
                this.m = i10 + (iIntValue4 == 0 ? 1 : 0);
            }
        }
        this.k = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.k == -1) {
            a();
        }
        return this.k == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.k == -1) {
            a();
        }
        if (this.k == 0) {
            zu3.r();
            return null;
        }
        yn2 yn2Var = this.n;
        yn2Var.getClass();
        this.n = null;
        this.k = -1;
        return yn2Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
