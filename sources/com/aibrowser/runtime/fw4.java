package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fw4 extends ma2 {
    public int A;
    public int B;
    public List C;
    public List D;
    public List E;
    public List F;
    public List G;
    public List H;
    public List I;
    public List J;
    public ov4 K;
    public ov4 L;
    public int n;
    public int o;
    public int p;
    public int q;
    public rw4 r;
    public int s;
    public List t;
    public rw4 u;
    public int v;
    public List w;
    public List x;
    public List y;
    public zw4 z;

    public static fw4 i() {
        fw4 fw4Var = new fw4();
        fw4Var.o = 518;
        fw4Var.p = 2054;
        rw4 rw4Var = rw4.E;
        fw4Var.r = rw4Var;
        List list = Collections.EMPTY_LIST;
        fw4Var.t = list;
        fw4Var.u = rw4Var;
        fw4Var.w = list;
        fw4Var.x = list;
        fw4Var.y = list;
        fw4Var.z = zw4.x;
        fw4Var.C = list;
        fw4Var.D = list;
        fw4Var.E = list;
        fw4Var.F = list;
        fw4Var.G = list;
        fw4Var.H = list;
        fw4Var.I = list;
        fw4Var.J = list;
        ov4 ov4Var = ov4.o;
        fw4Var.K = ov4Var;
        fw4Var.L = ov4Var;
        return fw4Var;
    }

    public final Object clone() {
        fw4 fw4VarI = i();
        fw4VarI.k(h());
        return fw4VarI;
    }

    @Override // com.aibrowser.runtime.ja2
    public final d1 d() {
        gw4 gw4VarH = h();
        if (gw4VarH.c()) {
            return gw4VarH;
        }
        throw new lu0((byte) 11);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // com.aibrowser.runtime.ja2
    public final ja2 e(yr0 yr0Var, nw1 nw1Var) throws Throwable {
        gw4 gw4Var = null;
        try {
            try {
                gw4.P.getClass();
                k(new gw4(yr0Var, nw1Var));
                return this;
            } catch (zp2 e) {
                gw4 gw4Var2 = (gw4) e.k;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    gw4Var = gw4Var2;
                    if (gw4Var != null) {
                        k(gw4Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (gw4Var != null) {
                k(gw4Var);
            }
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final /* bridge */ /* synthetic */ ja2 f(qa2 qa2Var) {
        k((gw4) qa2Var);
        return this;
    }

    public final gw4 h() {
        int i;
        gw4 gw4Var = new gw4(this);
        int i2 = this.n;
        int i3 = (i2 & 1) != 1 ? 0 : 1;
        gw4Var.n = this.o;
        if ((i2 & 2) == 2) {
            i3 |= 2;
        }
        gw4Var.o = this.p;
        if ((i2 & 4) == 4) {
            i3 |= 4;
        }
        gw4Var.p = this.q;
        if ((i2 & 8) == 8) {
            i3 |= 8;
        }
        gw4Var.q = this.r;
        if ((i2 & 16) == 16) {
            i3 |= 16;
        }
        gw4Var.r = this.s;
        if ((i2 & 32) == 32) {
            this.t = Collections.unmodifiableList(this.t);
            i = this.n & (-33);
            this.n = i;
        } else {
            i = i2;
        }
        gw4Var.s = this.t;
        if ((i2 & 64) == 64) {
            i3 |= 32;
        }
        gw4Var.t = this.u;
        if ((i2 & 128) == 128) {
            i3 |= 64;
        }
        gw4Var.u = this.v;
        if ((i & 256) == 256) {
            this.w = Collections.unmodifiableList(this.w);
            i = this.n & (-257);
            this.n = i;
        }
        gw4Var.v = this.w;
        if ((i & 512) == 512) {
            this.x = Collections.unmodifiableList(this.x);
            i = this.n & (-513);
            this.n = i;
        }
        gw4Var.w = this.x;
        if ((i & 1024) == 1024) {
            this.y = Collections.unmodifiableList(this.y);
            i = this.n & (-1025);
            this.n = i;
        }
        gw4Var.y = this.y;
        if ((i2 & 2048) == 2048) {
            i3 |= 128;
        }
        gw4Var.z = this.z;
        if ((i2 & 4096) == 4096) {
            i3 |= 256;
        }
        gw4Var.A = this.A;
        if ((i2 & 8192) == 8192) {
            i3 |= 512;
        }
        gw4Var.B = this.B;
        if ((i & 16384) == 16384) {
            this.C = Collections.unmodifiableList(this.C);
            i = this.n & (-16385);
            this.n = i;
        }
        gw4Var.C = this.C;
        if ((i & 32768) == 32768) {
            this.D = Collections.unmodifiableList(this.D);
            i = this.n & (-32769);
            this.n = i;
        }
        gw4Var.D = this.D;
        if ((i & 65536) == 65536) {
            this.E = Collections.unmodifiableList(this.E);
            i = this.n & (-65537);
            this.n = i;
        }
        gw4Var.E = this.E;
        if ((i & 131072) == 131072) {
            this.F = Collections.unmodifiableList(this.F);
            i = this.n & (-131073);
            this.n = i;
        }
        gw4Var.F = this.F;
        if ((i & 262144) == 262144) {
            this.G = Collections.unmodifiableList(this.G);
            i = this.n & (-262145);
            this.n = i;
        }
        gw4Var.G = this.G;
        if ((i & 524288) == 524288) {
            this.H = Collections.unmodifiableList(this.H);
            i = this.n & (-524289);
            this.n = i;
        }
        gw4Var.H = this.H;
        if ((i & 1048576) == 1048576) {
            this.I = Collections.unmodifiableList(this.I);
            i = this.n & (-1048577);
            this.n = i;
        }
        gw4Var.I = this.I;
        if ((i & 2097152) == 2097152) {
            this.J = Collections.unmodifiableList(this.J);
            this.n &= -2097153;
        }
        gw4Var.J = this.J;
        if ((i2 & 4194304) == 4194304) {
            i3 |= 1024;
        }
        gw4Var.K = this.K;
        if ((i2 & 8388608) == 8388608) {
            i3 |= 2048;
        }
        gw4Var.L = this.L;
        gw4Var.m = i3;
        return gw4Var;
    }

    public final void k(gw4 gw4Var) {
        ov4 ov4Var;
        ov4 ov4Var2;
        zw4 zw4Var;
        rw4 rw4Var;
        rw4 rw4Var2;
        if (gw4Var == gw4.O) {
            return;
        }
        int i = gw4Var.m;
        if ((i & 1) == 1) {
            int i2 = gw4Var.n;
            this.n = 1 | this.n;
            this.o = i2;
        }
        if ((i & 2) == 2) {
            int i3 = gw4Var.o;
            this.n = 2 | this.n;
            this.p = i3;
        }
        if ((i & 4) == 4) {
            int i4 = gw4Var.p;
            this.n = 4 | this.n;
            this.q = i4;
        }
        if ((i & 8) == 8) {
            rw4 rw4Var3 = gw4Var.q;
            if ((this.n & 8) != 8 || (rw4Var2 = this.r) == rw4.E) {
                this.r = rw4Var3;
            } else {
                qw4 qw4VarR = rw4.r(rw4Var2);
                qw4VarR.k(rw4Var3);
                this.r = qw4VarR.h();
            }
            this.n |= 8;
        }
        if ((gw4Var.m & 16) == 16) {
            int i5 = gw4Var.r;
            this.n = 16 | this.n;
            this.s = i5;
        }
        if (!gw4Var.s.isEmpty()) {
            if (this.t.isEmpty()) {
                this.t = gw4Var.s;
                this.n &= -33;
            } else {
                if ((this.n & 32) != 32) {
                    this.t = new ArrayList(this.t);
                    this.n |= 32;
                }
                this.t.addAll(gw4Var.s);
            }
        }
        if ((gw4Var.m & 32) == 32) {
            rw4 rw4Var4 = gw4Var.t;
            if ((this.n & 64) != 64 || (rw4Var = this.u) == rw4.E) {
                this.u = rw4Var4;
            } else {
                qw4 qw4VarR2 = rw4.r(rw4Var);
                qw4VarR2.k(rw4Var4);
                this.u = qw4VarR2.h();
            }
            this.n |= 64;
        }
        if ((gw4Var.m & 64) == 64) {
            int i6 = gw4Var.u;
            this.n |= 128;
            this.v = i6;
        }
        if (!gw4Var.v.isEmpty()) {
            if (this.w.isEmpty()) {
                this.w = gw4Var.v;
                this.n &= -257;
            } else {
                if ((this.n & 256) != 256) {
                    this.w = new ArrayList(this.w);
                    this.n |= 256;
                }
                this.w.addAll(gw4Var.v);
            }
        }
        if (!gw4Var.w.isEmpty()) {
            if (this.x.isEmpty()) {
                this.x = gw4Var.w;
                this.n &= -513;
            } else {
                if ((this.n & 512) != 512) {
                    this.x = new ArrayList(this.x);
                    this.n |= 512;
                }
                this.x.addAll(gw4Var.w);
            }
        }
        if (!gw4Var.y.isEmpty()) {
            if (this.y.isEmpty()) {
                this.y = gw4Var.y;
                this.n &= -1025;
            } else {
                if ((this.n & 1024) != 1024) {
                    this.y = new ArrayList(this.y);
                    this.n |= 1024;
                }
                this.y.addAll(gw4Var.y);
            }
        }
        if ((gw4Var.m & 128) == 128) {
            zw4 zw4Var2 = gw4Var.z;
            if ((this.n & 2048) != 2048 || (zw4Var = this.z) == zw4.x) {
                this.z = zw4Var2;
            } else {
                yw4 yw4VarI = yw4.i();
                yw4VarI.k(zw4Var);
                yw4VarI.k(zw4Var2);
                this.z = yw4VarI.h();
            }
            this.n |= 2048;
        }
        int i7 = gw4Var.m;
        if ((i7 & 256) == 256) {
            int i8 = gw4Var.A;
            this.n |= 4096;
            this.A = i8;
        }
        if ((i7 & 512) == 512) {
            int i9 = gw4Var.B;
            this.n |= 8192;
            this.B = i9;
        }
        if (!gw4Var.C.isEmpty()) {
            if (this.C.isEmpty()) {
                this.C = gw4Var.C;
                this.n &= -16385;
            } else {
                if ((this.n & 16384) != 16384) {
                    this.C = new ArrayList(this.C);
                    this.n |= 16384;
                }
                this.C.addAll(gw4Var.C);
            }
        }
        if (!gw4Var.D.isEmpty()) {
            if (this.D.isEmpty()) {
                this.D = gw4Var.D;
                this.n &= -32769;
            } else {
                if ((this.n & 32768) != 32768) {
                    this.D = new ArrayList(this.D);
                    this.n |= 32768;
                }
                this.D.addAll(gw4Var.D);
            }
        }
        if (!gw4Var.E.isEmpty()) {
            if (this.E.isEmpty()) {
                this.E = gw4Var.E;
                this.n &= -65537;
            } else {
                if ((this.n & 65536) != 65536) {
                    this.E = new ArrayList(this.E);
                    this.n |= 65536;
                }
                this.E.addAll(gw4Var.E);
            }
        }
        if (!gw4Var.F.isEmpty()) {
            if (this.F.isEmpty()) {
                this.F = gw4Var.F;
                this.n &= -131073;
            } else {
                if ((this.n & 131072) != 131072) {
                    this.F = new ArrayList(this.F);
                    this.n |= 131072;
                }
                this.F.addAll(gw4Var.F);
            }
        }
        if (!gw4Var.G.isEmpty()) {
            if (this.G.isEmpty()) {
                this.G = gw4Var.G;
                this.n &= -262145;
            } else {
                if ((this.n & 262144) != 262144) {
                    this.G = new ArrayList(this.G);
                    this.n |= 262144;
                }
                this.G.addAll(gw4Var.G);
            }
        }
        if (!gw4Var.H.isEmpty()) {
            if (this.H.isEmpty()) {
                this.H = gw4Var.H;
                this.n &= -524289;
            } else {
                if ((this.n & 524288) != 524288) {
                    this.H = new ArrayList(this.H);
                    this.n |= 524288;
                }
                this.H.addAll(gw4Var.H);
            }
        }
        if (!gw4Var.I.isEmpty()) {
            if (this.I.isEmpty()) {
                this.I = gw4Var.I;
                this.n &= -1048577;
            } else {
                if ((this.n & 1048576) != 1048576) {
                    this.I = new ArrayList(this.I);
                    this.n |= 1048576;
                }
                this.I.addAll(gw4Var.I);
            }
        }
        if (!gw4Var.J.isEmpty()) {
            if (this.J.isEmpty()) {
                this.J = gw4Var.J;
                this.n &= -2097153;
            } else {
                if ((this.n & 2097152) != 2097152) {
                    this.J = new ArrayList(this.J);
                    this.n |= 2097152;
                }
                this.J.addAll(gw4Var.J);
            }
        }
        if ((gw4Var.m & 1024) == 1024) {
            ov4 ov4Var3 = gw4Var.K;
            if ((this.n & 4194304) != 4194304 || (ov4Var2 = this.K) == ov4.o) {
                this.K = ov4Var3;
            } else {
                nv4 nv4VarI = ov4.i(ov4Var2);
                nv4VarI.l(ov4Var3);
                this.K = nv4VarI.g();
            }
            this.n |= 4194304;
        }
        if ((gw4Var.m & 2048) == 2048) {
            ov4 ov4Var4 = gw4Var.L;
            if ((this.n & 8388608) != 8388608 || (ov4Var = this.L) == ov4.o) {
                this.L = ov4Var4;
            } else {
                nv4 nv4VarI2 = ov4.i(ov4Var);
                nv4VarI2.l(ov4Var4);
                this.L = nv4VarI2.g();
            }
            this.n |= 8388608;
        }
        g(gw4Var);
        this.k = this.k.b(gw4Var.l);
    }
}
