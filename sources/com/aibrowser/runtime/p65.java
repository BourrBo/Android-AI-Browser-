package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class p65 implements wc1 {
    public int A;
    public long B;
    public k53 C;
    public wc1 D;
    public p53 E;
    public g50 F;
    public int G;
    public qu2 H;
    public int k;
    public float l = 1.0f;
    public float m = 1.0f;
    public float n = 1.0f;
    public float o;
    public float p;
    public float q;
    public long r;
    public long s;
    public float t;
    public float u;
    public float v;
    public float w;
    public long x;
    public bq5 y;
    public boolean z;

    public p65() {
        long j = wc2.a;
        this.r = j;
        this.s = j;
        this.w = 8.0f;
        this.x = wf6.b;
        this.y = rl3.L;
        this.A = 0;
        this.B = 9205357640488583168L;
        k53 k53Var = k53.a;
        this.C = dp8.a();
        this.D = b91.h();
        this.E = p53.k;
        this.G = 3;
    }

    @Override // com.aibrowser.runtime.wc1
    public final float a() {
        return this.D.a();
    }

    public final void b() {
        f(1.0f);
        g(1.0f);
        c(1.0f);
        if (this.o != 0.0f) {
            this.k |= 8;
            this.o = 0.0f;
        }
        if (this.p != 0.0f) {
            this.k |= 16;
            this.p = 0.0f;
        }
        i(0.0f);
        long j = wc2.a;
        d(j);
        l(j);
        if (this.t != 0.0f) {
            this.k |= 256;
            this.t = 0.0f;
        }
        if (this.u != 0.0f) {
            this.k |= 512;
            this.u = 0.0f;
        }
        if (this.v != 0.0f) {
            this.k |= 1024;
            this.v = 0.0f;
        }
        if (this.w != 8.0f) {
            this.k |= 2048;
            this.w = 8.0f;
        }
        p(wf6.b);
        k(rl3.L);
        e(false);
        if (!qp2.o(this.F, null)) {
            this.k |= 262144;
            this.F = null;
        }
        if (this.G != 3) {
            this.k |= 524288;
            this.G = 3;
        }
        if (this.A != 0) {
            this.k |= 32768;
            this.A = 0;
        }
        k53 k53Var = k53.a;
        k53 k53VarA = dp8.a();
        if (!qp2.o(this.C, k53VarA)) {
            this.k |= 1048576;
            this.C = k53VarA;
        }
        this.B = 9205357640488583168L;
        this.H = null;
        this.k = 0;
    }

    public final void c(float f) {
        if (this.n == f) {
            return;
        }
        this.k |= 4;
        this.n = f;
    }

    public final void d(long j) {
        long j2 = this.r;
        int i = ps0.h;
        if (pl6.a(j2, j)) {
            return;
        }
        this.k |= 64;
        this.r = j;
    }

    public final void e(boolean z) {
        if (this.z != z) {
            this.k |= 16384;
            this.z = z;
        }
    }

    @Override // com.aibrowser.runtime.wc1
    public final float e0() {
        return this.D.e0();
    }

    public final void f(float f) {
        if (this.l == f) {
            return;
        }
        this.k |= 1;
        this.l = f;
    }

    public final void g(float f) {
        if (this.m == f) {
            return;
        }
        this.k |= 2;
        this.m = f;
    }

    public final void i(float f) {
        if (this.q == f) {
            return;
        }
        this.k |= 32;
        this.q = f;
    }

    public final void k(bq5 bq5Var) {
        if (qp2.o(this.y, bq5Var)) {
            return;
        }
        this.k |= 8192;
        this.y = bq5Var;
    }

    public final void l(long j) {
        long j2 = this.s;
        int i = ps0.h;
        if (pl6.a(j2, j)) {
            return;
        }
        this.k |= 128;
        this.s = j;
    }

    public final void p(long j) {
        if (wf6.a(this.x, j)) {
            return;
        }
        this.k |= 4096;
        this.x = j;
    }
}
