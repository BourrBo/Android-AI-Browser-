package com.aibrowser.runtime;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class t55 implements Closeable {
    public final boolean A;
    public final t45 k;
    public final nx4 l;
    public final String m;
    public final int n;
    public final sd2 o;
    public final he2 p;
    public final v55 q;
    public final fw5 r;
    public final t55 s;
    public final t55 t;
    public final t55 u;
    public final long v;
    public final long w;
    public final ld1 x;
    public final qf6 y;
    public si0 z;

    public t55(t45 t45Var, nx4 nx4Var, String str, int i, sd2 sd2Var, he2 he2Var, v55 v55Var, fw5 fw5Var, t55 t55Var, t55 t55Var2, t55 t55Var3, long j, long j2, ld1 ld1Var, qf6 qf6Var) {
        t45Var.getClass();
        nx4Var.getClass();
        str.getClass();
        v55Var.getClass();
        qf6Var.getClass();
        this.k = t45Var;
        this.l = nx4Var;
        this.m = str;
        this.n = i;
        this.o = sd2Var;
        this.p = he2Var;
        this.q = v55Var;
        this.r = fw5Var;
        this.s = t55Var;
        this.t = t55Var2;
        this.u = t55Var3;
        this.v = j;
        this.w = j2;
        this.x = ld1Var;
        this.y = qf6Var;
        boolean z = false;
        if (200 <= i && i < 300) {
            z = true;
        }
        this.A = z;
    }

    public final si0 a() {
        si0 si0Var = this.z;
        if (si0Var != null) {
            return si0Var;
        }
        int i = si0.n;
        si0 si0VarB = va8.b(this.p);
        this.z = si0VarB;
        return si0VarB;
    }

    public final r55 b() {
        r55 r55Var = new r55();
        r55Var.c = -1;
        r55Var.g = v55.k;
        r55Var.o = qf6.j;
        r55Var.a = this.k;
        r55Var.b = this.l;
        r55Var.c = this.n;
        r55Var.d = this.m;
        r55Var.e = this.o;
        r55Var.f = ki6.d(this.p);
        r55Var.g = this.q;
        r55Var.h = this.r;
        r55Var.i = this.s;
        r55Var.j = this.t;
        r55Var.k = this.u;
        r55Var.l = this.v;
        r55Var.m = this.w;
        r55Var.n = this.x;
        r55Var.o = this.y;
        return r55Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.q.close();
    }

    public final String toString() {
        return "Response{protocol=" + this.l + ", code=" + this.n + ", message=" + this.m + ", url=" + this.k.a + '}';
    }
}
