package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qw4 extends ma2 {
    public int A;
    public int B;
    public List C;
    public int n;
    public List o;
    public boolean p;
    public int q;
    public rw4 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public rw4 x;
    public int y;
    public rw4 z;

    public static qw4 i() {
        qw4 qw4Var = new qw4();
        List list = Collections.EMPTY_LIST;
        qw4Var.o = list;
        rw4 rw4Var = rw4.E;
        qw4Var.r = rw4Var;
        qw4Var.x = rw4Var;
        qw4Var.z = rw4Var;
        qw4Var.C = list;
        return qw4Var;
    }

    public final Object clone() {
        qw4 qw4VarI = i();
        qw4VarI.k(h());
        return qw4VarI;
    }

    @Override // com.aibrowser.runtime.ja2
    public final d1 d() {
        rw4 rw4VarH = h();
        if (rw4VarH.c()) {
            return rw4VarH;
        }
        throw new lu0((byte) 11);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // com.aibrowser.runtime.ja2
    public final ja2 e(yr0 yr0Var, nw1 nw1Var) throws Throwable {
        rw4 rw4Var = null;
        try {
            try {
                rw4.F.getClass();
                k(new rw4(yr0Var, nw1Var));
                return this;
            } catch (zp2 e) {
                rw4 rw4Var2 = (rw4) e.k;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    rw4Var = rw4Var2;
                    if (rw4Var != null) {
                        k(rw4Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (rw4Var != null) {
                k(rw4Var);
            }
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final /* bridge */ /* synthetic */ ja2 f(qa2 qa2Var) {
        k((rw4) qa2Var);
        return this;
    }

    public final rw4 h() {
        int i;
        rw4 rw4Var = new rw4(this);
        int i2 = this.n;
        if ((i2 & 1) == 1) {
            this.o = Collections.unmodifiableList(this.o);
            i = this.n & (-2);
            this.n = i;
        } else {
            i = i2;
        }
        rw4Var.n = this.o;
        int i3 = (i2 & 2) != 2 ? 0 : 1;
        rw4Var.o = this.p;
        if ((i2 & 4) == 4) {
            i3 |= 2;
        }
        rw4Var.p = this.q;
        if ((i2 & 8) == 8) {
            i3 |= 4;
        }
        rw4Var.q = this.r;
        if ((i2 & 16) == 16) {
            i3 |= 8;
        }
        rw4Var.r = this.s;
        if ((i2 & 32) == 32) {
            i3 |= 16;
        }
        rw4Var.s = this.t;
        if ((i2 & 64) == 64) {
            i3 |= 32;
        }
        rw4Var.t = this.u;
        if ((i2 & 128) == 128) {
            i3 |= 64;
        }
        rw4Var.u = this.v;
        if ((i2 & 256) == 256) {
            i3 |= 128;
        }
        rw4Var.v = this.w;
        if ((i2 & 512) == 512) {
            i3 |= 256;
        }
        rw4Var.w = this.x;
        if ((i2 & 1024) == 1024) {
            i3 |= 512;
        }
        rw4Var.x = this.y;
        if ((i2 & 2048) == 2048) {
            i3 |= 1024;
        }
        rw4Var.y = this.z;
        if ((i2 & 4096) == 4096) {
            i3 |= 2048;
        }
        rw4Var.z = this.A;
        if ((i2 & 8192) == 8192) {
            i3 |= 4096;
        }
        rw4Var.A = this.B;
        if ((i & 16384) == 16384) {
            this.C = Collections.unmodifiableList(this.C);
            this.n &= -16385;
        }
        rw4Var.B = this.C;
        rw4Var.m = i3;
        return rw4Var;
    }

    public final qw4 k(rw4 rw4Var) {
        rw4 rw4Var2;
        rw4 rw4Var3;
        rw4 rw4Var4;
        rw4 rw4Var5 = rw4.E;
        if (rw4Var == rw4Var5) {
            return this;
        }
        if (!rw4Var.n.isEmpty()) {
            if (this.o.isEmpty()) {
                this.o = rw4Var.n;
                this.n &= -2;
            } else {
                if ((this.n & 1) != 1) {
                    this.o = new ArrayList(this.o);
                    this.n |= 1;
                }
                this.o.addAll(rw4Var.n);
            }
        }
        int i = rw4Var.m;
        if ((i & 1) == 1) {
            boolean z = rw4Var.o;
            this.n |= 2;
            this.p = z;
        }
        if ((i & 2) == 2) {
            int i2 = rw4Var.p;
            this.n |= 4;
            this.q = i2;
        }
        if ((i & 4) == 4) {
            rw4 rw4Var6 = rw4Var.q;
            if ((this.n & 8) != 8 || (rw4Var4 = this.r) == rw4Var5) {
                this.r = rw4Var6;
            } else {
                qw4 qw4VarR = rw4.r(rw4Var4);
                qw4VarR.k(rw4Var6);
                this.r = qw4VarR.h();
            }
            this.n |= 8;
        }
        if ((rw4Var.m & 8) == 8) {
            int i3 = rw4Var.r;
            this.n |= 16;
            this.s = i3;
        }
        if (rw4Var.p()) {
            int i4 = rw4Var.s;
            this.n |= 32;
            this.t = i4;
        }
        int i5 = rw4Var.m;
        if ((i5 & 32) == 32) {
            int i6 = rw4Var.t;
            this.n |= 64;
            this.u = i6;
        }
        if ((i5 & 64) == 64) {
            int i7 = rw4Var.u;
            this.n |= 128;
            this.v = i7;
        }
        if ((i5 & 128) == 128) {
            int i8 = rw4Var.v;
            this.n |= 256;
            this.w = i8;
        }
        if ((i5 & 256) == 256) {
            rw4 rw4Var7 = rw4Var.w;
            if ((this.n & 512) != 512 || (rw4Var3 = this.x) == rw4Var5) {
                this.x = rw4Var7;
            } else {
                qw4 qw4VarR2 = rw4.r(rw4Var3);
                qw4VarR2.k(rw4Var7);
                this.x = qw4VarR2.h();
            }
            this.n |= 512;
        }
        int i9 = rw4Var.m;
        if ((i9 & 512) == 512) {
            int i10 = rw4Var.x;
            this.n |= 1024;
            this.y = i10;
        }
        if ((i9 & 1024) == 1024) {
            rw4 rw4Var8 = rw4Var.y;
            if ((this.n & 2048) != 2048 || (rw4Var2 = this.z) == rw4Var5) {
                this.z = rw4Var8;
            } else {
                qw4 qw4VarR3 = rw4.r(rw4Var2);
                qw4VarR3.k(rw4Var8);
                this.z = qw4VarR3.h();
            }
            this.n |= 2048;
        }
        int i11 = rw4Var.m;
        if ((i11 & 2048) == 2048) {
            int i12 = rw4Var.z;
            this.n |= 4096;
            this.A = i12;
        }
        if ((i11 & 4096) == 4096) {
            int i13 = rw4Var.A;
            this.n |= 8192;
            this.B = i13;
        }
        if (!rw4Var.B.isEmpty()) {
            if (this.C.isEmpty()) {
                this.C = rw4Var.B;
                this.n &= -16385;
            } else {
                if ((this.n & 16384) != 16384) {
                    this.C = new ArrayList(this.C);
                    this.n |= 16384;
                }
                this.C.addAll(rw4Var.B);
            }
        }
        g(rw4Var);
        this.k = this.k.b(rw4Var.l);
        return this;
    }
}
