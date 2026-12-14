package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yv4 extends ma2 {
    public xw4 A;
    public List B;
    public ov4 C;
    public List D;
    public List E;
    public List F;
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
    public List z;

    public static yv4 i() {
        yv4 yv4Var = new yv4();
        yv4Var.o = 6;
        yv4Var.p = 6;
        rw4 rw4Var = rw4.E;
        yv4Var.r = rw4Var;
        List list = Collections.EMPTY_LIST;
        yv4Var.t = list;
        yv4Var.u = rw4Var;
        yv4Var.w = list;
        yv4Var.x = list;
        yv4Var.y = list;
        yv4Var.z = list;
        yv4Var.A = xw4.q;
        yv4Var.B = list;
        yv4Var.C = ov4.o;
        yv4Var.D = list;
        yv4Var.E = list;
        yv4Var.F = list;
        return yv4Var;
    }

    public final Object clone() {
        yv4 yv4VarI = i();
        yv4VarI.k(h());
        return yv4VarI;
    }

    @Override // com.aibrowser.runtime.ja2
    public final d1 d() {
        zv4 zv4VarH = h();
        if (zv4VarH.c()) {
            return zv4VarH;
        }
        throw new lu0((byte) 11);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // com.aibrowser.runtime.ja2
    public final ja2 e(yr0 yr0Var, nw1 nw1Var) throws Throwable {
        zv4 zv4Var = null;
        try {
            try {
                zv4.J.getClass();
                k(new zv4(yr0Var, nw1Var));
                return this;
            } catch (zp2 e) {
                zv4 zv4Var2 = (zv4) e.k;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    zv4Var = zv4Var2;
                    if (zv4Var != null) {
                        k(zv4Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (zv4Var != null) {
                k(zv4Var);
            }
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final /* bridge */ /* synthetic */ ja2 f(qa2 qa2Var) {
        k((zv4) qa2Var);
        return this;
    }

    public final zv4 h() {
        int i;
        zv4 zv4Var = new zv4(this);
        int i2 = this.n;
        int i3 = (i2 & 1) != 1 ? 0 : 1;
        zv4Var.n = this.o;
        if ((i2 & 2) == 2) {
            i3 |= 2;
        }
        zv4Var.o = this.p;
        if ((i2 & 4) == 4) {
            i3 |= 4;
        }
        zv4Var.p = this.q;
        if ((i2 & 8) == 8) {
            i3 |= 8;
        }
        zv4Var.q = this.r;
        if ((i2 & 16) == 16) {
            i3 |= 16;
        }
        zv4Var.r = this.s;
        if ((i2 & 32) == 32) {
            this.t = Collections.unmodifiableList(this.t);
            i = this.n & (-33);
            this.n = i;
        } else {
            i = i2;
        }
        zv4Var.s = this.t;
        if ((i2 & 64) == 64) {
            i3 |= 32;
        }
        zv4Var.t = this.u;
        if ((i2 & 128) == 128) {
            i3 |= 64;
        }
        zv4Var.u = this.v;
        if ((i & 256) == 256) {
            this.w = Collections.unmodifiableList(this.w);
            i = this.n & (-257);
            this.n = i;
        }
        zv4Var.v = this.w;
        if ((i & 512) == 512) {
            this.x = Collections.unmodifiableList(this.x);
            i = this.n & (-513);
            this.n = i;
        }
        zv4Var.w = this.x;
        if ((i & 1024) == 1024) {
            this.y = Collections.unmodifiableList(this.y);
            i = this.n & (-1025);
            this.n = i;
        }
        zv4Var.y = this.y;
        if ((i & 2048) == 2048) {
            this.z = Collections.unmodifiableList(this.z);
            i = this.n & (-2049);
            this.n = i;
        }
        zv4Var.z = this.z;
        if ((i2 & 4096) == 4096) {
            i3 |= 128;
        }
        zv4Var.A = this.A;
        if ((i & 8192) == 8192) {
            this.B = Collections.unmodifiableList(this.B);
            i = this.n & (-8193);
            this.n = i;
        }
        zv4Var.B = this.B;
        if ((i2 & 16384) == 16384) {
            i3 |= 256;
        }
        zv4Var.C = this.C;
        if ((i & 32768) == 32768) {
            this.D = Collections.unmodifiableList(this.D);
            i = (-32769) & this.n;
            this.n = i;
        }
        zv4Var.D = this.D;
        if ((i & 65536) == 65536) {
            this.E = Collections.unmodifiableList(this.E);
            i = (-65537) & this.n;
            this.n = i;
        }
        zv4Var.E = this.E;
        if ((i & 131072) == 131072) {
            this.F = Collections.unmodifiableList(this.F);
            this.n &= -131073;
        }
        zv4Var.F = this.F;
        zv4Var.m = i3;
        return zv4Var;
    }

    public final void k(zv4 zv4Var) {
        ov4 ov4Var;
        xw4 xw4Var;
        rw4 rw4Var;
        rw4 rw4Var2;
        if (zv4Var == zv4.I) {
            return;
        }
        int i = zv4Var.m;
        if ((i & 1) == 1) {
            int i2 = zv4Var.n;
            this.n = 1 | this.n;
            this.o = i2;
        }
        if ((i & 2) == 2) {
            int i3 = zv4Var.o;
            this.n = 2 | this.n;
            this.p = i3;
        }
        if ((i & 4) == 4) {
            int i4 = zv4Var.p;
            this.n = 4 | this.n;
            this.q = i4;
        }
        if ((i & 8) == 8) {
            rw4 rw4Var3 = zv4Var.q;
            if ((this.n & 8) != 8 || (rw4Var2 = this.r) == rw4.E) {
                this.r = rw4Var3;
            } else {
                qw4 qw4VarR = rw4.r(rw4Var2);
                qw4VarR.k(rw4Var3);
                this.r = qw4VarR.h();
            }
            this.n |= 8;
        }
        if ((zv4Var.m & 16) == 16) {
            int i5 = zv4Var.r;
            this.n = 16 | this.n;
            this.s = i5;
        }
        if (!zv4Var.s.isEmpty()) {
            if (this.t.isEmpty()) {
                this.t = zv4Var.s;
                this.n &= -33;
            } else {
                if ((this.n & 32) != 32) {
                    this.t = new ArrayList(this.t);
                    this.n |= 32;
                }
                this.t.addAll(zv4Var.s);
            }
        }
        if ((zv4Var.m & 32) == 32) {
            rw4 rw4Var4 = zv4Var.t;
            if ((this.n & 64) != 64 || (rw4Var = this.u) == rw4.E) {
                this.u = rw4Var4;
            } else {
                qw4 qw4VarR2 = rw4.r(rw4Var);
                qw4VarR2.k(rw4Var4);
                this.u = qw4VarR2.h();
            }
            this.n |= 64;
        }
        if ((zv4Var.m & 64) == 64) {
            int i6 = zv4Var.u;
            this.n |= 128;
            this.v = i6;
        }
        if (!zv4Var.v.isEmpty()) {
            if (this.w.isEmpty()) {
                this.w = zv4Var.v;
                this.n &= -257;
            } else {
                if ((this.n & 256) != 256) {
                    this.w = new ArrayList(this.w);
                    this.n |= 256;
                }
                this.w.addAll(zv4Var.v);
            }
        }
        if (!zv4Var.w.isEmpty()) {
            if (this.x.isEmpty()) {
                this.x = zv4Var.w;
                this.n &= -513;
            } else {
                if ((this.n & 512) != 512) {
                    this.x = new ArrayList(this.x);
                    this.n |= 512;
                }
                this.x.addAll(zv4Var.w);
            }
        }
        if (!zv4Var.y.isEmpty()) {
            if (this.y.isEmpty()) {
                this.y = zv4Var.y;
                this.n &= -1025;
            } else {
                if ((this.n & 1024) != 1024) {
                    this.y = new ArrayList(this.y);
                    this.n |= 1024;
                }
                this.y.addAll(zv4Var.y);
            }
        }
        if (!zv4Var.z.isEmpty()) {
            if (this.z.isEmpty()) {
                this.z = zv4Var.z;
                this.n &= -2049;
            } else {
                if ((this.n & 2048) != 2048) {
                    this.z = new ArrayList(this.z);
                    this.n |= 2048;
                }
                this.z.addAll(zv4Var.z);
            }
        }
        if ((zv4Var.m & 128) == 128) {
            xw4 xw4Var2 = zv4Var.A;
            if ((this.n & 4096) != 4096 || (xw4Var = this.A) == xw4.q) {
                this.A = xw4Var2;
            } else {
                fv4 fv4VarI = xw4.i(xw4Var);
                fv4VarI.k(xw4Var2);
                this.A = fv4VarI.h();
            }
            this.n |= 4096;
        }
        if (!zv4Var.B.isEmpty()) {
            if (this.B.isEmpty()) {
                this.B = zv4Var.B;
                this.n &= -8193;
            } else {
                if ((this.n & 8192) != 8192) {
                    this.B = new ArrayList(this.B);
                    this.n |= 8192;
                }
                this.B.addAll(zv4Var.B);
            }
        }
        if ((zv4Var.m & 256) == 256) {
            ov4 ov4Var2 = zv4Var.C;
            if ((this.n & 16384) != 16384 || (ov4Var = this.C) == ov4.o) {
                this.C = ov4Var2;
            } else {
                nv4 nv4VarI = ov4.i(ov4Var);
                nv4VarI.l(ov4Var2);
                this.C = nv4VarI.g();
            }
            this.n |= 16384;
        }
        if (!zv4Var.D.isEmpty()) {
            if (this.D.isEmpty()) {
                this.D = zv4Var.D;
                this.n &= -32769;
            } else {
                if ((this.n & 32768) != 32768) {
                    this.D = new ArrayList(this.D);
                    this.n |= 32768;
                }
                this.D.addAll(zv4Var.D);
            }
        }
        if (!zv4Var.E.isEmpty()) {
            if (this.E.isEmpty()) {
                this.E = zv4Var.E;
                this.n &= -65537;
            } else {
                if ((this.n & 65536) != 65536) {
                    this.E = new ArrayList(this.E);
                    this.n |= 65536;
                }
                this.E.addAll(zv4Var.E);
            }
        }
        if (!zv4Var.F.isEmpty()) {
            if (this.F.isEmpty()) {
                this.F = zv4Var.F;
                this.n &= -131073;
            } else {
                if ((this.n & 131072) != 131072) {
                    this.F = new ArrayList(this.F);
                    this.n |= 131072;
                }
                this.F.addAll(zv4Var.F);
            }
        }
        g(zv4Var);
        this.k = this.k.b(zv4Var.l);
    }
}
