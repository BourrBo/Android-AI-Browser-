package com.aibrowser.runtime;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class fb3 implements bm3 {
    public final gb3 a;
    public final int b;
    public final boolean c;
    public final float d;
    public final bm3 e;
    public final float f;
    public final boolean g;
    public final d31 h;
    public final wc1 i;
    public final long j;
    public final int k;
    public final List l;
    public final int m;
    public final int n;
    public final int o;
    public final c74 p;
    public final int q;
    public final int r;

    public fb3(gb3 gb3Var, int i, boolean z, float f, bm3 bm3Var, float f2, boolean z2, d31 d31Var, wc1 wc1Var, long j, int i2, List list, int i3, int i4, int i5, c74 c74Var, int i6, int i7) {
        this.a = gb3Var;
        this.b = i;
        this.c = z;
        this.d = f;
        this.e = bm3Var;
        this.f = f2;
        this.g = z2;
        this.h = d31Var;
        this.i = wc1Var;
        this.j = j;
        this.k = i2;
        this.l = list;
        this.m = i3;
        this.n = i4;
        this.o = i5;
        this.p = c74Var;
        this.q = i6;
        this.r = i7;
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

    public final fb3 h(int i, boolean z) {
        gb3 gb3Var;
        if (this.g) {
            return null;
        }
        List list = this.l;
        if (list.isEmpty() || (gb3Var = this.a) == null) {
            return null;
        }
        int iK = gb3Var.k();
        int i2 = this.b - i;
        if (i2 < 0 || i2 >= iK) {
            return null;
        }
        gb3 gb3Var2 = (gb3) is0.D0(list);
        gb3 gb3Var3 = (gb3) is0.N0(list);
        if (gb3Var2.s || gb3Var3.s) {
            return null;
        }
        int i3 = gb3Var2.l;
        int i4 = this.n;
        int i5 = this.m;
        if (i < 0) {
            if (Math.min((gb3Var2.k() + i3) - i5, (gb3Var3.k() + gb3Var3.l) - i4) <= (-i)) {
                return null;
            }
        } else if (Math.min(i5 - i3, i4 - gb3Var3.l) <= i) {
            return null;
        }
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            gb3 gb3Var4 = (gb3) list.get(i6);
            boolean z2 = gb3Var4.c;
            int[] iArr = gb3Var4.u;
            if (!gb3Var4.s) {
                gb3Var4.l += i;
                int length = iArr.length;
                for (int i7 = 0; i7 < length; i7++) {
                    int i8 = i7 & 1;
                    if ((z2 && i8 != 0) || (!z2 && i8 == 0)) {
                        iArr[i7] = iArr[i7] + i;
                    }
                }
                if (z) {
                    int size2 = gb3Var4.b.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        gb3Var4.k.a(i9, gb3Var4.i);
                    }
                }
            }
        }
        return new fb3(this.a, i2, this.c || i > 0, i, this.e, this.f, this.g, this.h, this.i, this.j, this.k, list, this.m, this.n, this.o, this.p, this.q, this.r);
    }

    public final long i() {
        bm3 bm3Var = this.e;
        return (((long) bm3Var.b()) << 32) | (((long) bm3Var.a()) & 4294967295L);
    }
}
