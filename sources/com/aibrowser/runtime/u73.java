package com.aibrowser.runtime;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class u73 implements bm3 {
    public final w73 a;
    public final int b;
    public final boolean c;
    public final float d;
    public final bm3 e;
    public final float f;
    public final boolean g;
    public final d31 h;
    public final wc1 i;
    public final int j;
    public final k82 k;
    public final k82 l;
    public final int m;
    public final List n;
    public final int o;
    public final int p;
    public final int q;
    public final c74 r;
    public final int s;
    public final int t;

    public u73(w73 w73Var, int i, boolean z, float f, bm3 bm3Var, float f2, boolean z2, d31 d31Var, wc1 wc1Var, int i2, k82 k82Var, k82 k82Var2, int i3, List list, int i4, int i5, int i6, c74 c74Var, int i7, int i8) {
        this.a = w73Var;
        this.b = i;
        this.c = z;
        this.d = f;
        this.e = bm3Var;
        this.f = f2;
        this.g = z2;
        this.h = d31Var;
        this.i = wc1Var;
        this.j = i2;
        this.k = k82Var;
        this.l = k82Var2;
        this.m = i3;
        this.n = list;
        this.o = i4;
        this.p = i5;
        this.q = i6;
        this.r = c74Var;
        this.s = i7;
        this.t = i8;
    }

    @Override // com.aibrowser.runtime.bm3
    public final int a() {
        return this.e.a();
    }

    @Override // com.aibrowser.runtime.bm3
    public final int b() {
        return this.e.b();
    }

    @Override // com.aibrowser.runtime.bm3
    public final Map c() {
        return this.e.c();
    }

    @Override // com.aibrowser.runtime.bm3
    public final void d() {
        this.e.d();
    }

    @Override // com.aibrowser.runtime.bm3
    public final k82 e() {
        return this.e.e();
    }

    @Override // com.aibrowser.runtime.bm3
    public final o82 f() {
        return this.e.f();
    }

    @Override // com.aibrowser.runtime.bm3
    public final k82 g() {
        return this.e.g();
    }

    public final u73 h(int i, boolean z) {
        w73 w73Var;
        int i2;
        if (this.g) {
            return null;
        }
        List list = this.n;
        if (list.isEmpty() || (w73Var = this.a) == null) {
            return null;
        }
        int i3 = w73Var.g;
        int i4 = this.b - i;
        if (i4 < 0 || i4 >= i3) {
            return null;
        }
        v73 v73Var = (v73) is0.D0(list);
        v73 v73Var2 = (v73) is0.N0(list);
        if (v73Var.u || v73Var2.u) {
            return null;
        }
        int i5 = this.p;
        int i6 = this.o;
        c74 c74Var = this.r;
        if (i < 0) {
            if (Math.min((v73Var.k() + ip8.a(v73Var, c74Var)) - i6, (v73Var2.k() + ip8.a(v73Var2, c74Var)) - i5) <= (-i)) {
                return null;
            }
        } else if (Math.min(i6 - ip8.a(v73Var, c74Var), i5 - ip8.a(v73Var2, c74Var)) <= i) {
            return null;
        }
        int size = list.size();
        int i7 = 0;
        while (i7 < size) {
            v73 v73Var3 = (v73) list.get(i7);
            v73Var3.getClass();
            if (v73Var3.u) {
                i2 = i4;
            } else {
                long j = v73Var3.r;
                i2 = i4;
                v73Var3.r = (((long) ((int) (j >> 32))) << 32) | (((long) (((int) (j & 4294967295L)) + i)) & 4294967295L);
                if (z) {
                    int size2 = v73Var3.e.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        v73Var3.h.a(i8, v73Var3.b);
                    }
                }
            }
            i7++;
            i4 = i2;
        }
        return new u73(this.a, i4, this.c || i > 0, i, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, list, this.o, this.p, this.q, c74Var, this.s, this.t);
    }

    public final long i() {
        bm3 bm3Var = this.e;
        return (((long) bm3Var.b()) << 32) | (((long) bm3Var.a()) & 4294967295L);
    }
}
