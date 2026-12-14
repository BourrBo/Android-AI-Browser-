package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rw4 extends na2 {
    public static final rw4 E;
    public static final ix2 F = new ix2(22);
    public int A;
    public List B;
    public byte C;
    public int D;
    public final wf0 l;
    public int m;
    public List n;
    public boolean o;
    public int p;
    public rw4 q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public rw4 w;
    public int x;
    public rw4 y;
    public int z;

    static {
        rw4 rw4Var = new rw4();
        E = rw4Var;
        rw4Var.q();
    }

    public rw4(yr0 yr0Var, nw1 nw1Var) {
        this.C = (byte) -1;
        this.D = -1;
        q();
        vf0 vf0Var = new vf0();
        uq uqVarT = uq.t(vf0Var, 1);
        boolean z = false;
        int i = 0;
        while (!z) {
            try {
                try {
                    int iN = yr0Var.n();
                    ix2 ix2Var = F;
                    qw4 qw4VarR = null;
                    switch (iN) {
                        case 0:
                            break;
                        case qs4.BYTES_FIELD_NUMBER /* 8 */:
                            this.m |= 4096;
                            this.A = yr0Var.k();
                            continue;
                        case 18:
                            if ((i & 1) != 1) {
                                this.n = new ArrayList();
                                i |= 1;
                            }
                            this.n.add(yr0Var.g(pw4.s, nw1Var));
                            continue;
                        case 24:
                            this.m |= 1;
                            this.o = yr0Var.l() != 0;
                            continue;
                        case 32:
                            this.m |= 2;
                            this.p = yr0Var.k();
                            continue;
                        case 42:
                            if ((this.m & 4) == 4) {
                                rw4 rw4Var = this.q;
                                rw4Var.getClass();
                                qw4VarR = r(rw4Var);
                            }
                            rw4 rw4Var2 = (rw4) yr0Var.g(ix2Var, nw1Var);
                            this.q = rw4Var2;
                            if (qw4VarR != null) {
                                qw4VarR.k(rw4Var2);
                                this.q = qw4VarR.h();
                            }
                            this.m |= 4;
                            continue;
                        case 48:
                            this.m |= 16;
                            this.s = yr0Var.k();
                            continue;
                        case 56:
                            this.m |= 32;
                            this.t = yr0Var.k();
                            continue;
                        case 64:
                            this.m |= 8;
                            this.r = yr0Var.k();
                            continue;
                        case 72:
                            this.m |= 64;
                            this.u = yr0Var.k();
                            continue;
                        case 82:
                            if ((this.m & 256) == 256) {
                                rw4 rw4Var3 = this.w;
                                rw4Var3.getClass();
                                qw4VarR = r(rw4Var3);
                            }
                            rw4 rw4Var4 = (rw4) yr0Var.g(ix2Var, nw1Var);
                            this.w = rw4Var4;
                            if (qw4VarR != null) {
                                qw4VarR.k(rw4Var4);
                                this.w = qw4VarR.h();
                            }
                            this.m |= 256;
                            continue;
                        case 88:
                            this.m |= 512;
                            this.x = yr0Var.k();
                            continue;
                        case 96:
                            this.m |= 128;
                            this.v = yr0Var.k();
                            continue;
                        case 106:
                            if ((this.m & 1024) == 1024) {
                                rw4 rw4Var5 = this.y;
                                rw4Var5.getClass();
                                qw4VarR = r(rw4Var5);
                            }
                            rw4 rw4Var6 = (rw4) yr0Var.g(ix2Var, nw1Var);
                            this.y = rw4Var6;
                            if (qw4VarR != null) {
                                qw4VarR.k(rw4Var6);
                                this.y = qw4VarR.h();
                            }
                            this.m |= 1024;
                            continue;
                        case 112:
                            this.m |= 2048;
                            this.z = yr0Var.k();
                            continue;
                        case 802:
                            if ((i & 16384) != 16384) {
                                this.B = new ArrayList();
                                i |= 16384;
                            }
                            this.B.add(yr0Var.g(gv4.r, nw1Var));
                            continue;
                        default:
                            if (!n(yr0Var, uqVarT, nw1Var, iN)) {
                                break;
                            }
                            break;
                    }
                    z = true;
                } catch (zp2 e) {
                    e.k = this;
                    throw e;
                } catch (IOException e2) {
                    zp2 zp2Var = new zp2(e2.getMessage());
                    zp2Var.k = this;
                    throw zp2Var;
                }
            } catch (Throwable th) {
                if ((i & 1) == 1) {
                    this.n = Collections.unmodifiableList(this.n);
                }
                if ((i & 16384) == 16384) {
                    this.B = Collections.unmodifiableList(this.B);
                }
                try {
                    uqVarT.x();
                } catch (IOException unused) {
                } finally {
                    this.l = vf0Var.d();
                }
                m();
                throw th;
            }
        }
        if ((i & 1) == 1) {
            this.n = Collections.unmodifiableList(this.n);
        }
        if ((i & 16384) == 16384) {
            this.B = Collections.unmodifiableList(this.B);
        }
        try {
            uqVarT.x();
        } catch (IOException unused2) {
        } finally {
            this.l = vf0Var.d();
        }
        m();
    }

    public static qw4 r(rw4 rw4Var) {
        qw4 qw4VarI = qw4.i();
        qw4VarI.k(rw4Var);
        return qw4VarI;
    }

    @Override // com.aibrowser.runtime.jo3
    public final d1 a() {
        return E;
    }

    @Override // com.aibrowser.runtime.d1
    public final int b() {
        int i = this.D;
        if (i != -1) {
            return i;
        }
        int iE = (this.m & 4096) == 4096 ? uq.e(1, this.A) : 0;
        for (int i2 = 0; i2 < this.n.size(); i2++) {
            iE += uq.g(2, (d1) this.n.get(i2));
        }
        if ((this.m & 1) == 1) {
            iE += uq.k(3) + 1;
        }
        if ((this.m & 2) == 2) {
            iE += uq.e(4, this.p);
        }
        if ((this.m & 4) == 4) {
            iE += uq.g(5, this.q);
        }
        if ((this.m & 16) == 16) {
            iE += uq.e(6, this.s);
        }
        if ((this.m & 32) == 32) {
            iE += uq.e(7, this.t);
        }
        if ((this.m & 8) == 8) {
            iE += uq.e(8, this.r);
        }
        if ((this.m & 64) == 64) {
            iE += uq.e(9, this.u);
        }
        if ((this.m & 256) == 256) {
            iE += uq.g(10, this.w);
        }
        if ((this.m & 512) == 512) {
            iE += uq.e(11, this.x);
        }
        if ((this.m & 128) == 128) {
            iE += uq.e(12, this.v);
        }
        if ((this.m & 1024) == 1024) {
            iE += uq.g(13, this.y);
        }
        if ((this.m & 2048) == 2048) {
            iE += uq.e(14, this.z);
        }
        for (int i3 = 0; i3 < this.B.size(); i3++) {
            iE += uq.g(100, (d1) this.B.get(i3));
        }
        int size = this.l.size() + j() + iE;
        this.D = size;
        return size;
    }

    @Override // com.aibrowser.runtime.jo3
    public final boolean c() {
        byte b = this.C;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.n.size(); i++) {
            if (!((pw4) this.n.get(i)).c()) {
                this.C = (byte) 0;
                return false;
            }
        }
        if ((this.m & 4) == 4 && !this.q.c()) {
            this.C = (byte) 0;
            return false;
        }
        if ((this.m & 256) == 256 && !this.w.c()) {
            this.C = (byte) 0;
            return false;
        }
        if ((this.m & 1024) == 1024 && !this.y.c()) {
            this.C = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            if (!((gv4) this.B.get(i2)).c()) {
                this.C = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.C = (byte) 1;
            return true;
        }
        this.C = (byte) 0;
        return false;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 d() {
        return qw4.i();
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        return r(this);
    }

    @Override // com.aibrowser.runtime.d1
    public final void f(uq uqVar) throws IOException {
        b();
        ba1 ba1Var = new ba1(this);
        if ((this.m & 4096) == 4096) {
            uqVar.z(1, this.A);
        }
        for (int i = 0; i < this.n.size(); i++) {
            uqVar.B(2, (d1) this.n.get(i));
        }
        if ((this.m & 1) == 1) {
            boolean z = this.o;
            uqVar.K(3, 0);
            uqVar.D(z ? 1 : 0);
        }
        if ((this.m & 2) == 2) {
            uqVar.z(4, this.p);
        }
        if ((this.m & 4) == 4) {
            uqVar.B(5, this.q);
        }
        if ((this.m & 16) == 16) {
            uqVar.z(6, this.s);
        }
        if ((this.m & 32) == 32) {
            uqVar.z(7, this.t);
        }
        if ((this.m & 8) == 8) {
            uqVar.z(8, this.r);
        }
        if ((this.m & 64) == 64) {
            uqVar.z(9, this.u);
        }
        if ((this.m & 256) == 256) {
            uqVar.B(10, this.w);
        }
        if ((this.m & 512) == 512) {
            uqVar.z(11, this.x);
        }
        if ((this.m & 128) == 128) {
            uqVar.z(12, this.v);
        }
        if ((this.m & 1024) == 1024) {
            uqVar.B(13, this.y);
        }
        if ((this.m & 2048) == 2048) {
            uqVar.z(14, this.z);
        }
        for (int i2 = 0; i2 < this.B.size(); i2++) {
            uqVar.B(100, (d1) this.B.get(i2));
        }
        ba1Var.E(200, uqVar);
        uqVar.E(this.l);
    }

    public final boolean p() {
        return (this.m & 16) == 16;
    }

    public final void q() {
        List list = Collections.EMPTY_LIST;
        this.n = list;
        this.o = false;
        this.p = 0;
        rw4 rw4Var = E;
        this.q = rw4Var;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = 0;
        this.v = 0;
        this.w = rw4Var;
        this.x = 0;
        this.y = rw4Var;
        this.z = 0;
        this.A = 0;
        this.B = list;
    }

    public rw4() {
        this.C = (byte) -1;
        this.D = -1;
        this.l = wf0.k;
    }

    public rw4(qw4 qw4Var) {
        super(qw4Var);
        this.C = (byte) -1;
        this.D = -1;
        this.l = qw4Var.k;
    }
}
