package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class gb3 implements da3 {
    public final int a;
    public final List b;
    public final boolean c;
    public final ab d;
    public final w30 e;
    public final p53 f;
    public final int g;
    public final long h;
    public final Object i;
    public final Object j;
    public final v93 k;
    public int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public boolean s;
    public int t = Integer.MIN_VALUE;
    public final int[] u;

    public gb3(int i, List list, boolean z, ab abVar, w30 w30Var, p53 p53Var, int i2, int i3, int i4, long j, Object obj, Object obj2, v93 v93Var, long j2) {
        this.a = i;
        this.b = list;
        this.c = z;
        this.d = abVar;
        this.e = w30Var;
        this.f = p53Var;
        this.g = i4;
        this.h = j;
        this.i = obj;
        this.j = obj2;
        this.k = v93Var;
        int size = list.size();
        int i5 = 0;
        int iMax = 0;
        for (int i6 = 0; i6 < size; i6++) {
            um4 um4Var = (um4) list.get(i6);
            boolean z2 = this.c;
            i5 += z2 ? um4Var.l : um4Var.k;
            iMax = Math.max(iMax, !z2 ? um4Var.l : um4Var.k);
        }
        this.m = i5;
        this.r = iMax;
        this.u = new int[this.b.size() * 2];
        if (this.c) {
            this.q = this.g;
            this.o = i5;
            this.n = iMax;
            this.p = 0;
            return;
        }
        this.q = 0;
        this.o = iMax;
        this.n = i5;
        this.p = this.g;
    }

    @Override // com.aibrowser.runtime.da3
    public final int a() {
        return this.p;
    }

    @Override // com.aibrowser.runtime.da3
    public final int b() {
        return 1;
    }

    @Override // com.aibrowser.runtime.da3
    public final int c() {
        return this.o;
    }

    @Override // com.aibrowser.runtime.da3
    public final List d() {
        return this.b;
    }

    @Override // com.aibrowser.runtime.da3
    public final int e() {
        return this.q;
    }

    @Override // com.aibrowser.runtime.da3
    public final void f(int i, int i2, int i3) {
        m(i, i2, i3);
    }

    @Override // com.aibrowser.runtime.da3
    public final long g(int i) {
        if (i == 0 && this.b.size() == 0) {
            int i2 = this.l;
            return this.c ? ((long) i2) & 4294967295L : ((long) i2) << 32;
        }
        int i3 = i * 2;
        int[] iArr = this.u;
        return (((long) iArr[i3 + 1]) & 4294967295L) | (((long) iArr[i3]) << 32);
    }

    @Override // com.aibrowser.runtime.da3
    public final int getIndex() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.da3
    public final Object getKey() {
        return this.i;
    }

    @Override // com.aibrowser.runtime.da3
    public final int h() {
        return 0;
    }

    @Override // com.aibrowser.runtime.da3
    public final int i() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.da3
    public final void j() {
        this.s = true;
    }

    public final int k() {
        int i;
        int i2;
        if (this.c) {
            i = this.o;
            i2 = this.q;
        } else {
            i = this.n;
            i2 = this.p;
        }
        int i3 = i + i2;
        if (i3 < 0) {
            return 0;
        }
        return i3;
    }

    public final void l(tm4 tm4Var) {
        if (this.t == Integer.MIN_VALUE) {
            ul2.a("position() should be called first");
        }
        List list = this.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            um4 um4Var = (um4) list.get(i);
            boolean z = this.c;
            if (z) {
                int i2 = um4Var.l;
            } else {
                int i3 = um4Var.k;
            }
            long jG = g(i);
            this.k.a(i, this.i);
            long jC = vn2.c(jG, this.h);
            if (z) {
                tm4.p(tm4Var, um4Var, jC);
            } else {
                tc3 tc3Var = vm4.a;
                if (tm4Var.c() == p53.k || tm4Var.d() == 0) {
                    tm4Var.e(um4Var);
                    um4Var.h0(vn2.c(jC, um4Var.o), 0.0f, tc3Var);
                } else {
                    int iD = (tm4Var.d() - um4Var.k) - ((int) (jC >> 32));
                    tm4Var.e(um4Var);
                    um4Var.h0(vn2.c((((long) iD) << 32) | (4294967295L & ((long) ((int) (jC & 4294967295L)))), um4Var.o), 0.0f, tc3Var);
                }
            }
        }
    }

    public final void m(int i, int i2, int i3) {
        int i4;
        this.l = i;
        boolean z = this.c;
        this.t = z ? i3 : i2;
        List list = this.b;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            um4 um4Var = (um4) list.get(i5);
            int i6 = i5 * 2;
            int[] iArr = this.u;
            if (z) {
                ab abVar = this.d;
                if (abVar == null) {
                    ul2.b("null horizontalAlignment when isVertical == true");
                    lw.m();
                    return;
                } else {
                    iArr[i6] = abVar.a(um4Var.k, i2, this.f);
                    iArr[i6 + 1] = i;
                    i4 = um4Var.l;
                }
            } else {
                iArr[i6] = i;
                int i7 = i6 + 1;
                w30 w30Var = this.e;
                if (w30Var == null) {
                    ul2.b("null verticalAlignment when isVertical == false");
                    lw.m();
                    return;
                } else {
                    iArr[i7] = w30Var.a(um4Var.l, i3);
                    i4 = um4Var.k;
                }
            }
            i += i4;
        }
    }
}
