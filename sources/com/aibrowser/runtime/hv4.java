package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hv4 extends ma2 {
    public List A;
    public List B;
    public List C;
    public int D;
    public rw4 E;
    public int F;
    public List G;
    public xw4 H;
    public List I;
    public ex4 J;
    public List K;
    public int n;
    public int o;
    public int p;
    public int q;
    public List r;
    public List s;
    public List t;
    public List u;
    public List v;
    public List w;
    public List x;
    public List y;
    public List z;

    public static hv4 i() {
        hv4 hv4Var = new hv4();
        hv4Var.o = 6;
        List list = Collections.EMPTY_LIST;
        hv4Var.r = list;
        hv4Var.s = list;
        hv4Var.t = list;
        hv4Var.u = list;
        hv4Var.v = list;
        hv4Var.w = list;
        hv4Var.x = list;
        hv4Var.y = list;
        hv4Var.z = list;
        hv4Var.A = list;
        hv4Var.B = list;
        hv4Var.C = list;
        hv4Var.E = rw4.E;
        hv4Var.G = list;
        hv4Var.H = xw4.q;
        hv4Var.I = list;
        hv4Var.J = ex4.o;
        hv4Var.K = list;
        return hv4Var;
    }

    public final Object clone() {
        hv4 hv4VarI = i();
        hv4VarI.k(h());
        return hv4VarI;
    }

    @Override // com.aibrowser.runtime.ja2
    public final d1 d() {
        jv4 jv4VarH = h();
        if (jv4VarH.c()) {
            return jv4VarH;
        }
        throw new lu0((byte) 11);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // com.aibrowser.runtime.ja2
    public final ja2 e(yr0 yr0Var, nw1 nw1Var) throws Throwable {
        jv4 jv4Var = null;
        try {
            try {
                jv4.R.getClass();
                k(new jv4(yr0Var, nw1Var));
                return this;
            } catch (zp2 e) {
                jv4 jv4Var2 = (jv4) e.k;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    jv4Var = jv4Var2;
                    if (jv4Var != null) {
                        k(jv4Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (jv4Var != null) {
                k(jv4Var);
            }
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final /* bridge */ /* synthetic */ ja2 f(qa2 qa2Var) {
        k((jv4) qa2Var);
        return this;
    }

    public final jv4 h() {
        int i;
        jv4 jv4Var = new jv4(this);
        int i2 = this.n;
        int i3 = (i2 & 1) != 1 ? 0 : 1;
        jv4Var.n = this.o;
        if ((i2 & 2) == 2) {
            i3 |= 2;
        }
        jv4Var.o = this.p;
        if ((i2 & 4) == 4) {
            i3 |= 4;
        }
        jv4Var.p = this.q;
        if ((i2 & 8) == 8) {
            this.r = Collections.unmodifiableList(this.r);
            i = this.n & (-9);
            this.n = i;
        } else {
            i = i2;
        }
        jv4Var.q = this.r;
        if ((i & 16) == 16) {
            this.s = Collections.unmodifiableList(this.s);
            i = this.n & (-17);
            this.n = i;
        }
        jv4Var.r = this.s;
        if ((i & 32) == 32) {
            this.t = Collections.unmodifiableList(this.t);
            i = this.n & (-33);
            this.n = i;
        }
        jv4Var.s = this.t;
        if ((i & 64) == 64) {
            this.u = Collections.unmodifiableList(this.u);
            i = this.n & (-65);
            this.n = i;
        }
        jv4Var.u = this.u;
        if ((i & 128) == 128) {
            this.v = Collections.unmodifiableList(this.v);
            i = this.n & (-129);
            this.n = i;
        }
        jv4Var.w = this.v;
        if ((i & 256) == 256) {
            this.w = Collections.unmodifiableList(this.w);
            i = this.n & (-257);
            this.n = i;
        }
        jv4Var.x = this.w;
        if ((i & 512) == 512) {
            this.x = Collections.unmodifiableList(this.x);
            i = this.n & (-513);
            this.n = i;
        }
        jv4Var.z = this.x;
        if ((i & 1024) == 1024) {
            this.y = Collections.unmodifiableList(this.y);
            i = this.n & (-1025);
            this.n = i;
        }
        jv4Var.A = this.y;
        if ((i & 2048) == 2048) {
            this.z = Collections.unmodifiableList(this.z);
            i = this.n & (-2049);
            this.n = i;
        }
        jv4Var.B = this.z;
        if ((i & 4096) == 4096) {
            this.A = Collections.unmodifiableList(this.A);
            i = this.n & (-4097);
            this.n = i;
        }
        jv4Var.C = this.A;
        if ((i & 8192) == 8192) {
            this.B = Collections.unmodifiableList(this.B);
            i = this.n & (-8193);
            this.n = i;
        }
        jv4Var.D = this.B;
        if ((i & 16384) == 16384) {
            this.C = Collections.unmodifiableList(this.C);
            i = this.n & (-16385);
            this.n = i;
        }
        jv4Var.E = this.C;
        if ((i2 & 32768) == 32768) {
            i3 |= 8;
        }
        jv4Var.G = this.D;
        if ((i2 & 65536) == 65536) {
            i3 |= 16;
        }
        jv4Var.H = this.E;
        if ((i2 & 131072) == 131072) {
            i3 |= 32;
        }
        jv4Var.I = this.F;
        if ((i & 262144) == 262144) {
            this.G = Collections.unmodifiableList(this.G);
            i = this.n & (-262145);
            this.n = i;
        }
        jv4Var.J = this.G;
        if ((i2 & 524288) == 524288) {
            i3 |= 64;
        }
        jv4Var.K = this.H;
        if ((i & 1048576) == 1048576) {
            this.I = Collections.unmodifiableList(this.I);
            i = this.n & (-1048577);
            this.n = i;
        }
        jv4Var.L = this.I;
        if ((i2 & 2097152) == 2097152) {
            i3 |= 128;
        }
        jv4Var.M = this.J;
        if ((i & 4194304) == 4194304) {
            this.K = Collections.unmodifiableList(this.K);
            this.n &= -4194305;
        }
        jv4Var.N = this.K;
        jv4Var.m = i3;
        return jv4Var;
    }

    public final void k(jv4 jv4Var) {
        ex4 ex4Var;
        xw4 xw4Var;
        rw4 rw4Var;
        if (jv4Var == jv4.Q) {
            return;
        }
        int i = jv4Var.m;
        if ((i & 1) == 1) {
            int i2 = jv4Var.n;
            this.n = 1 | this.n;
            this.o = i2;
        }
        if ((i & 2) == 2) {
            int i3 = jv4Var.o;
            this.n |= 2;
            this.p = i3;
        }
        if ((i & 4) == 4) {
            int i4 = jv4Var.p;
            this.n = 4 | this.n;
            this.q = i4;
        }
        if (!jv4Var.q.isEmpty()) {
            if (this.r.isEmpty()) {
                this.r = jv4Var.q;
                this.n &= -9;
            } else {
                if ((this.n & 8) != 8) {
                    this.r = new ArrayList(this.r);
                    this.n |= 8;
                }
                this.r.addAll(jv4Var.q);
            }
        }
        if (!jv4Var.r.isEmpty()) {
            if (this.s.isEmpty()) {
                this.s = jv4Var.r;
                this.n &= -17;
            } else {
                if ((this.n & 16) != 16) {
                    this.s = new ArrayList(this.s);
                    this.n |= 16;
                }
                this.s.addAll(jv4Var.r);
            }
        }
        if (!jv4Var.s.isEmpty()) {
            if (this.t.isEmpty()) {
                this.t = jv4Var.s;
                this.n &= -33;
            } else {
                if ((this.n & 32) != 32) {
                    this.t = new ArrayList(this.t);
                    this.n |= 32;
                }
                this.t.addAll(jv4Var.s);
            }
        }
        if (!jv4Var.u.isEmpty()) {
            if (this.u.isEmpty()) {
                this.u = jv4Var.u;
                this.n &= -65;
            } else {
                if ((this.n & 64) != 64) {
                    this.u = new ArrayList(this.u);
                    this.n |= 64;
                }
                this.u.addAll(jv4Var.u);
            }
        }
        if (!jv4Var.w.isEmpty()) {
            if (this.v.isEmpty()) {
                this.v = jv4Var.w;
                this.n &= -129;
            } else {
                if ((this.n & 128) != 128) {
                    this.v = new ArrayList(this.v);
                    this.n |= 128;
                }
                this.v.addAll(jv4Var.w);
            }
        }
        if (!jv4Var.x.isEmpty()) {
            if (this.w.isEmpty()) {
                this.w = jv4Var.x;
                this.n &= -257;
            } else {
                if ((this.n & 256) != 256) {
                    this.w = new ArrayList(this.w);
                    this.n |= 256;
                }
                this.w.addAll(jv4Var.x);
            }
        }
        if (!jv4Var.z.isEmpty()) {
            if (this.x.isEmpty()) {
                this.x = jv4Var.z;
                this.n &= -513;
            } else {
                if ((this.n & 512) != 512) {
                    this.x = new ArrayList(this.x);
                    this.n |= 512;
                }
                this.x.addAll(jv4Var.z);
            }
        }
        if (!jv4Var.A.isEmpty()) {
            if (this.y.isEmpty()) {
                this.y = jv4Var.A;
                this.n &= -1025;
            } else {
                if ((this.n & 1024) != 1024) {
                    this.y = new ArrayList(this.y);
                    this.n |= 1024;
                }
                this.y.addAll(jv4Var.A);
            }
        }
        if (!jv4Var.B.isEmpty()) {
            if (this.z.isEmpty()) {
                this.z = jv4Var.B;
                this.n &= -2049;
            } else {
                if ((this.n & 2048) != 2048) {
                    this.z = new ArrayList(this.z);
                    this.n |= 2048;
                }
                this.z.addAll(jv4Var.B);
            }
        }
        if (!jv4Var.C.isEmpty()) {
            if (this.A.isEmpty()) {
                this.A = jv4Var.C;
                this.n &= -4097;
            } else {
                if ((this.n & 4096) != 4096) {
                    this.A = new ArrayList(this.A);
                    this.n |= 4096;
                }
                this.A.addAll(jv4Var.C);
            }
        }
        if (!jv4Var.D.isEmpty()) {
            if (this.B.isEmpty()) {
                this.B = jv4Var.D;
                this.n &= -8193;
            } else {
                if ((this.n & 8192) != 8192) {
                    this.B = new ArrayList(this.B);
                    this.n |= 8192;
                }
                this.B.addAll(jv4Var.D);
            }
        }
        if (!jv4Var.E.isEmpty()) {
            if (this.C.isEmpty()) {
                this.C = jv4Var.E;
                this.n &= -16385;
            } else {
                if ((this.n & 16384) != 16384) {
                    this.C = new ArrayList(this.C);
                    this.n |= 16384;
                }
                this.C.addAll(jv4Var.E);
            }
        }
        int i5 = jv4Var.m;
        if ((i5 & 8) == 8) {
            int i6 = jv4Var.G;
            this.n |= 32768;
            this.D = i6;
        }
        if ((i5 & 16) == 16) {
            rw4 rw4Var2 = jv4Var.H;
            if ((this.n & 65536) != 65536 || (rw4Var = this.E) == rw4.E) {
                this.E = rw4Var2;
            } else {
                qw4 qw4VarR = rw4.r(rw4Var);
                qw4VarR.k(rw4Var2);
                this.E = qw4VarR.h();
            }
            this.n |= 65536;
        }
        if ((jv4Var.m & 32) == 32) {
            int i7 = jv4Var.I;
            this.n |= 131072;
            this.F = i7;
        }
        if (!jv4Var.J.isEmpty()) {
            if (this.G.isEmpty()) {
                this.G = jv4Var.J;
                this.n &= -262145;
            } else {
                if ((this.n & 262144) != 262144) {
                    this.G = new ArrayList(this.G);
                    this.n |= 262144;
                }
                this.G.addAll(jv4Var.J);
            }
        }
        if ((jv4Var.m & 64) == 64) {
            xw4 xw4Var2 = jv4Var.K;
            if ((this.n & 524288) != 524288 || (xw4Var = this.H) == xw4.q) {
                this.H = xw4Var2;
            } else {
                fv4 fv4VarI = xw4.i(xw4Var);
                fv4VarI.k(xw4Var2);
                this.H = fv4VarI.h();
            }
            this.n |= 524288;
        }
        if (!jv4Var.L.isEmpty()) {
            if (this.I.isEmpty()) {
                this.I = jv4Var.L;
                this.n &= -1048577;
            } else {
                if ((this.n & 1048576) != 1048576) {
                    this.I = new ArrayList(this.I);
                    this.n |= 1048576;
                }
                this.I.addAll(jv4Var.L);
            }
        }
        if ((jv4Var.m & 128) == 128) {
            ex4 ex4Var2 = jv4Var.M;
            if ((this.n & 2097152) != 2097152 || (ex4Var = this.J) == ex4.o) {
                this.J = ex4Var2;
            } else {
                nv4 nv4Var = new nv4((byte) 2);
                nv4Var.n = Collections.EMPTY_LIST;
                nv4Var.p(ex4Var);
                nv4Var.p(ex4Var2);
                this.J = nv4Var.k();
            }
            this.n |= 2097152;
        }
        if (!jv4Var.N.isEmpty()) {
            if (this.K.isEmpty()) {
                this.K = jv4Var.N;
                this.n &= -4194305;
            } else {
                if ((this.n & 4194304) != 4194304) {
                    this.K = new ArrayList(this.K);
                    this.n |= 4194304;
                }
                this.K.addAll(jv4Var.N);
            }
        }
        g(jv4Var);
        this.k = this.k.b(jv4Var.l);
    }
}
