package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class v73 implements da3 {
    public final int a;
    public final Object b;
    public final int c;
    public final p53 d;
    public final List e;
    public final long f;
    public final Object g;
    public final v93 h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public int p = Integer.MIN_VALUE;
    public final long q;
    public long r;
    public int s;
    public int t;
    public boolean u;

    public v73(int i, Object obj, int i2, int i3, p53 p53Var, int i4, int i5, List list, long j, Object obj2, v93 v93Var, long j2, int i6, int i7) {
        this.a = i;
        this.b = obj;
        this.c = i2;
        this.d = p53Var;
        this.e = list;
        this.f = j;
        this.g = obj2;
        this.h = v93Var;
        this.i = i6;
        this.j = i7;
        int size = list.size();
        int iMax = 0;
        for (int i8 = 0; i8 < size; i8++) {
            iMax = Math.max(iMax, ((um4) list.get(i8)).l);
        }
        this.k = iMax;
        this.o = i3;
        this.m = iMax;
        int i9 = this.c;
        this.l = i9;
        this.n = 0;
        this.q = (((long) i9) << 32) | (((long) iMax) & 4294967295L);
        this.r = 0L;
        this.s = -1;
        this.t = -1;
    }

    @Override // com.aibrowser.runtime.da3
    public final int a() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.da3
    public final int b() {
        return this.j;
    }

    @Override // com.aibrowser.runtime.da3
    public final int c() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.da3
    public final List d() {
        return this.e;
    }

    @Override // com.aibrowser.runtime.da3
    public final int e() {
        return this.o;
    }

    @Override // com.aibrowser.runtime.da3
    public final void f(int i, int i2, int i3) {
        m(i, 0, i2, i3, -1, -1);
    }

    @Override // com.aibrowser.runtime.da3
    public final long g(int i) {
        return this.r;
    }

    @Override // com.aibrowser.runtime.da3
    public final int getIndex() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.da3
    public final Object getKey() {
        return this.b;
    }

    @Override // com.aibrowser.runtime.da3
    public final int h() {
        return this.i;
    }

    @Override // com.aibrowser.runtime.da3
    public final int i() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.da3
    public final void j() {
        this.u = true;
    }

    public final int k() {
        return this.m + this.o;
    }

    public final void l(tm4 tm4Var) {
        if (this.p == Integer.MIN_VALUE) {
            ul2.a("position() should be called first");
        }
        List list = this.e;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            um4 um4Var = (um4) list.get(i);
            int i2 = um4Var.l;
            long j = this.r;
            this.h.a(i, this.b);
            tm4.p(tm4Var, um4Var, vn2.c(j, this.f));
        }
    }

    public final void m(int i, int i2, int i3, int i4, int i5, int i6) {
        this.p = i4;
        if (this.d == p53.l) {
            i2 = (i3 - i2) - this.c;
        }
        this.r = (((long) i2) << 32) | (((long) i) & 4294967295L);
        this.s = i5;
        this.t = i6;
    }
}
