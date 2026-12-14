package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gw4 extends na2 {
    public static final gw4 O;
    public static final ix2 P = new ix2((byte) 18);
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
    public byte M;
    public int N;
    public final wf0 l;
    public int m;
    public int n;
    public int o;
    public int p;
    public rw4 q;
    public int r;
    public List s;
    public rw4 t;
    public int u;
    public List v;
    public List w;
    public int x;
    public List y;
    public zw4 z;

    static {
        gw4 gw4Var = new gw4();
        O = gw4Var;
        gw4Var.p();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0042  */
    /* JADX WARN: Multi-variable type inference failed */
    public gw4(yr0 yr0Var, nw1 nw1Var) throws Throwable {
        yw4 yw4VarI;
        this.x = -1;
        this.M = (byte) -1;
        this.N = -1;
        p();
        vf0 vf0VarI = wf0.i();
        boolean z = true;
        uq uqVarT = uq.t(vf0VarI, 1);
        boolean z2 = false;
        int i = 0;
        while (true) {
            boolean z3 = z;
            if (z2) {
                if ((i & 32) == 32) {
                    this.s = Collections.unmodifiableList(this.s);
                }
                if ((i & 256) == 256) {
                    this.v = Collections.unmodifiableList(this.v);
                }
                if ((i & 512) == 512) {
                    this.w = Collections.unmodifiableList(this.w);
                }
                if ((i & 65536) == 65536) {
                    this.E = Collections.unmodifiableList(this.E);
                }
                if ((i & 131072) == 131072) {
                    this.F = Collections.unmodifiableList(this.F);
                }
                if ((i & 262144) == 262144) {
                    this.G = Collections.unmodifiableList(this.G);
                }
                if ((i & 1024) == 1024) {
                    this.y = Collections.unmodifiableList(this.y);
                }
                if ((i & 16384) == 16384) {
                    this.C = Collections.unmodifiableList(this.C);
                }
                if ((i & 32768) == 32768) {
                    this.D = Collections.unmodifiableList(this.D);
                }
                if ((i & 524288) == 524288) {
                    this.H = Collections.unmodifiableList(this.H);
                }
                if ((i & 1048576) == 1048576) {
                    this.I = Collections.unmodifiableList(this.I);
                }
                if ((i & 2097152) == 2097152) {
                    this.J = Collections.unmodifiableList(this.J);
                }
                try {
                    uqVarT.l();
                } catch (IOException unused) {
                } finally {
                    this.l = vf0VarI.d();
                }
                m();
                return;
            }
            try {
                try {
                    int iN = yr0Var.n();
                    Cloneable cloneableI = null;
                    switch (iN) {
                        case 0:
                            z2 = z3;
                            z = z3;
                            break;
                        case qs4.BYTES_FIELD_NUMBER /* 8 */:
                            this.m |= 2;
                            this.o = yr0Var.k();
                            z = z3;
                            break;
                        case 16:
                            this.m |= 4;
                            this.p = yr0Var.k();
                            z = z3;
                            break;
                        case 26:
                            if ((this.m & 8) == 8) {
                                rw4 rw4Var = this.q;
                                rw4Var.getClass();
                                cloneableI = rw4.r(rw4Var);
                            }
                            qw4 qw4Var = cloneableI;
                            rw4 rw4Var2 = (rw4) yr0Var.g(rw4.F, nw1Var);
                            this.q = rw4Var2;
                            if (qw4Var != 0) {
                                qw4Var.k(rw4Var2);
                                this.q = qw4Var.h();
                            }
                            this.m |= 8;
                            z = z3;
                            break;
                        case 34:
                            if ((i & 32) != 32) {
                                this.s = new ArrayList();
                                i |= 32;
                            }
                            this.s.add(yr0Var.g(ww4.y, nw1Var));
                            z = z3;
                            break;
                        case 42:
                            if ((this.m & 32) == 32) {
                                rw4 rw4Var3 = this.t;
                                rw4Var3.getClass();
                                cloneableI = rw4.r(rw4Var3);
                            }
                            qw4 qw4Var2 = cloneableI;
                            rw4 rw4Var4 = (rw4) yr0Var.g(rw4.F, nw1Var);
                            this.t = rw4Var4;
                            if (qw4Var2 != 0) {
                                qw4Var2.k(rw4Var4);
                                this.t = qw4Var2.h();
                            }
                            this.m |= 32;
                            z = z3;
                            break;
                        case 50:
                            if ((this.m & 128) == 128) {
                                zw4 zw4Var = this.z;
                                zw4Var.getClass();
                                yw4VarI = yw4.i();
                                yw4VarI.k(zw4Var);
                            } else {
                                yw4VarI = null;
                            }
                            zw4 zw4Var2 = (zw4) yr0Var.g(zw4.y, nw1Var);
                            this.z = zw4Var2;
                            if (yw4VarI != null) {
                                yw4VarI.k(zw4Var2);
                                this.z = yw4VarI.h();
                            }
                            this.m |= 128;
                            z = z3;
                            break;
                        case 56:
                            this.m |= 256;
                            this.A = yr0Var.k();
                            z = z3;
                            break;
                        case 64:
                            this.m |= 512;
                            this.B = yr0Var.k();
                            z = z3;
                            break;
                        case 72:
                            this.m |= 16;
                            this.r = yr0Var.k();
                            z = z3;
                            break;
                        case 80:
                            this.m |= 64;
                            this.u = yr0Var.k();
                            z = z3;
                            break;
                        case 88:
                            this.m |= 1;
                            this.n = yr0Var.k();
                            z = z3;
                            break;
                        case 98:
                            if ((i & 256) != 256) {
                                this.v = new ArrayList();
                                i |= 256;
                            }
                            this.v.add(yr0Var.g(rw4.F, nw1Var));
                            z = z3;
                            break;
                        case 104:
                            if ((i & 512) != 512) {
                                this.w = new ArrayList();
                                i |= 512;
                            }
                            this.w.add(Integer.valueOf(yr0Var.k()));
                            z = z3;
                            break;
                        case 106:
                            int iE = yr0Var.e(yr0Var.k());
                            if ((i & 512) != 512 && yr0Var.c() > 0) {
                                this.w = new ArrayList();
                                i |= 512;
                            }
                            while (yr0Var.c() > 0) {
                                this.w.add(Integer.valueOf(yr0Var.k()));
                            }
                            yr0Var.d(iE);
                            z = z3;
                            break;
                        case 114:
                            if ((i & 65536) != 65536) {
                                this.E = new ArrayList();
                                i |= 65536;
                            }
                            this.E.add(yr0Var.g(gv4.r, nw1Var));
                            z = z3;
                            break;
                        case 122:
                            if ((i & 131072) != 131072) {
                                this.F = new ArrayList();
                                i |= 131072;
                            }
                            this.F.add(yr0Var.g(gv4.r, nw1Var));
                            z = z3;
                            break;
                        case 130:
                            if ((i & 262144) != 262144) {
                                this.G = new ArrayList();
                                i |= 262144;
                            }
                            this.G.add(yr0Var.g(gv4.r, nw1Var));
                            z = z3;
                            break;
                        case 138:
                            if ((i & 1024) != 1024) {
                                this.y = new ArrayList();
                                i |= 1024;
                            }
                            this.y.add(yr0Var.g(zw4.y, nw1Var));
                            z = z3;
                            break;
                        case 248:
                            if ((i & 16384) != 16384) {
                                this.C = new ArrayList();
                                i |= 16384;
                            }
                            this.C.add(Integer.valueOf(yr0Var.k()));
                            z = z3;
                            break;
                        case 250:
                            int iE2 = yr0Var.e(yr0Var.k());
                            if ((i & 16384) != 16384 && yr0Var.c() > 0) {
                                this.C = new ArrayList();
                                i |= 16384;
                            }
                            while (yr0Var.c() > 0) {
                                this.C.add(Integer.valueOf(yr0Var.k()));
                            }
                            yr0Var.d(iE2);
                            z = z3;
                            break;
                        case 258:
                            if ((i & 32768) != 32768) {
                                this.D = new ArrayList();
                                i |= 32768;
                            }
                            this.D.add(yr0Var.g(kv4.r, nw1Var));
                            z = z3;
                            break;
                        case 266:
                            if ((i & 524288) != 524288) {
                                this.H = new ArrayList();
                                i |= 524288;
                            }
                            this.H.add(yr0Var.g(gv4.r, nw1Var));
                            z = z3;
                            break;
                        case 274:
                            if ((i & 1048576) != 1048576) {
                                this.I = new ArrayList();
                                i |= 1048576;
                            }
                            this.I.add(yr0Var.g(gv4.r, nw1Var));
                            z = z3;
                            break;
                        case 282:
                            if ((i & 2097152) != 2097152) {
                                this.J = new ArrayList();
                                i |= 2097152;
                            }
                            this.J.add(yr0Var.g(gv4.r, nw1Var));
                            z = z3;
                            break;
                        case 322:
                            if ((this.m & 1024) == 1024) {
                                ov4 ov4Var = this.K;
                                ov4Var.getClass();
                                cloneableI = ov4.i(ov4Var);
                            }
                            nv4 nv4Var = cloneableI;
                            ov4 ov4Var2 = (ov4) yr0Var.g(ov4.p, nw1Var);
                            this.K = ov4Var2;
                            if (nv4Var != 0) {
                                nv4Var.l(ov4Var2);
                                this.K = nv4Var.g();
                            }
                            this.m |= 1024;
                            z = z3;
                            break;
                        case 330:
                            try {
                                if ((this.m & 2048) == 2048) {
                                    ov4 ov4Var3 = this.L;
                                    ov4Var3.getClass();
                                    cloneableI = ov4.i(ov4Var3);
                                }
                                nv4 nv4Var2 = cloneableI;
                                ov4 ov4Var4 = (ov4) yr0Var.g(ov4.p, nw1Var);
                                this.L = ov4Var4;
                                if (nv4Var2 != 0) {
                                    nv4Var2.l(ov4Var4);
                                    this.L = nv4Var2.g();
                                }
                                this.m |= 2048;
                                z = z3;
                            } catch (zp2 e) {
                                e = e;
                                e.k = this;
                                throw e;
                            } catch (IOException e2) {
                                e = e2;
                                zp2 zp2Var = new zp2(e.getMessage());
                                zp2Var.k = this;
                                throw zp2Var;
                            } catch (Throwable th) {
                                th = th;
                                if ((i & 32) == 32) {
                                    this.s = Collections.unmodifiableList(this.s);
                                }
                                if ((i & 256) == 256) {
                                    this.v = Collections.unmodifiableList(this.v);
                                }
                                if ((i & 512) == 512) {
                                    this.w = Collections.unmodifiableList(this.w);
                                }
                                if ((i & 65536) == 65536) {
                                    this.E = Collections.unmodifiableList(this.E);
                                }
                                if ((i & 131072) == 131072) {
                                    this.F = Collections.unmodifiableList(this.F);
                                }
                                if ((i & 262144) == 262144) {
                                    this.G = Collections.unmodifiableList(this.G);
                                }
                                if ((i & 1024) == 1024) {
                                    this.y = Collections.unmodifiableList(this.y);
                                }
                                if ((i & 16384) == 16384) {
                                    this.C = Collections.unmodifiableList(this.C);
                                }
                                if ((i & 32768) == 32768) {
                                    this.D = Collections.unmodifiableList(this.D);
                                }
                                if ((i & 524288) == 524288) {
                                    this.H = Collections.unmodifiableList(this.H);
                                }
                                if ((i & 1048576) == 1048576) {
                                    this.I = Collections.unmodifiableList(this.I);
                                }
                                if ((i & 2097152) == 2097152) {
                                    this.J = Collections.unmodifiableList(this.J);
                                }
                                try {
                                    uqVarT.l();
                                    break;
                                } catch (IOException unused2) {
                                } finally {
                                    this.l = vf0VarI.d();
                                }
                                m();
                                throw th;
                            }
                            break;
                        default:
                            if (!n(yr0Var, uqVarT, nw1Var, iN)) {
                                z2 = z3;
                            }
                            z = z3;
                            break;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (zp2 e3) {
                e = e3;
            } catch (IOException e4) {
                e = e4;
            }
        }
    }

    @Override // com.aibrowser.runtime.jo3
    public final d1 a() {
        return O;
    }

    @Override // com.aibrowser.runtime.d1
    public final int b() {
        List list;
        List list2;
        int i = this.N;
        if (i != -1) {
            return i;
        }
        int iE = (this.m & 2) == 2 ? uq.e(1, this.o) : 0;
        if ((this.m & 4) == 4) {
            iE += uq.e(2, this.p);
        }
        if ((this.m & 8) == 8) {
            iE += uq.g(3, this.q);
        }
        for (int i2 = 0; i2 < this.s.size(); i2++) {
            iE += uq.g(4, (d1) this.s.get(i2));
        }
        if ((this.m & 32) == 32) {
            iE += uq.g(5, this.t);
        }
        if ((this.m & 128) == 128) {
            iE += uq.g(6, this.z);
        }
        if ((this.m & 256) == 256) {
            iE += uq.e(7, this.A);
        }
        if ((this.m & 512) == 512) {
            iE += uq.e(8, this.B);
        }
        if ((this.m & 16) == 16) {
            iE += uq.e(9, this.r);
        }
        if ((this.m & 64) == 64) {
            iE += uq.e(10, this.u);
        }
        if ((this.m & 1) == 1) {
            iE += uq.e(11, this.n);
        }
        for (int i3 = 0; i3 < this.v.size(); i3++) {
            iE += uq.g(12, (d1) this.v.get(i3));
        }
        int i4 = 0;
        int iF = 0;
        while (true) {
            int size = this.w.size();
            list = this.w;
            if (i4 >= size) {
                break;
            }
            iF += uq.f(((Integer) list.get(i4)).intValue());
            i4++;
        }
        int iG = iE + iF;
        if (!list.isEmpty()) {
            iG = iG + 1 + uq.f(iF);
        }
        this.x = iF;
        for (int i5 = 0; i5 < this.E.size(); i5++) {
            iG += uq.g(14, (d1) this.E.get(i5));
        }
        for (int i6 = 0; i6 < this.F.size(); i6++) {
            iG += uq.g(15, (d1) this.F.get(i6));
        }
        for (int i7 = 0; i7 < this.G.size(); i7++) {
            iG += uq.g(16, (d1) this.G.get(i7));
        }
        for (int i8 = 0; i8 < this.y.size(); i8++) {
            iG += uq.g(17, (d1) this.y.get(i8));
        }
        int i9 = 0;
        int iF2 = 0;
        while (true) {
            int size2 = this.C.size();
            list2 = this.C;
            if (i9 >= size2) {
                break;
            }
            iF2 += uq.f(((Integer) list2.get(i9)).intValue());
            i9++;
        }
        int size3 = (list2.size() * 2) + iG + iF2;
        for (int i10 = 0; i10 < this.D.size(); i10++) {
            size3 += uq.g(32, (d1) this.D.get(i10));
        }
        for (int i11 = 0; i11 < this.H.size(); i11++) {
            size3 += uq.g(33, (d1) this.H.get(i11));
        }
        for (int i12 = 0; i12 < this.I.size(); i12++) {
            size3 += uq.g(34, (d1) this.I.get(i12));
        }
        for (int i13 = 0; i13 < this.J.size(); i13++) {
            size3 += uq.g(35, (d1) this.J.get(i13));
        }
        if ((this.m & 1024) == 1024) {
            size3 += uq.g(40, this.K);
        }
        if ((this.m & 2048) == 2048) {
            size3 += uq.g(41, this.L);
        }
        int size4 = this.l.size() + j() + size3;
        this.N = size4;
        return size4;
    }

    @Override // com.aibrowser.runtime.jo3
    public final boolean c() {
        byte b = this.M;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        int i = this.m;
        if ((i & 4) != 4) {
            this.M = (byte) 0;
            return false;
        }
        if ((i & 8) == 8 && !this.q.c()) {
            this.M = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.s.size(); i2++) {
            if (!((ww4) this.s.get(i2)).c()) {
                this.M = (byte) 0;
                return false;
            }
        }
        if ((this.m & 32) == 32 && !this.t.c()) {
            this.M = (byte) 0;
            return false;
        }
        for (int i3 = 0; i3 < this.v.size(); i3++) {
            if (!((rw4) this.v.get(i3)).c()) {
                this.M = (byte) 0;
                return false;
            }
        }
        for (int i4 = 0; i4 < this.y.size(); i4++) {
            if (!((zw4) this.y.get(i4)).c()) {
                this.M = (byte) 0;
                return false;
            }
        }
        if ((this.m & 128) == 128 && !this.z.c()) {
            this.M = (byte) 0;
            return false;
        }
        for (int i5 = 0; i5 < this.D.size(); i5++) {
            if (!((kv4) this.D.get(i5)).c()) {
                this.M = (byte) 0;
                return false;
            }
        }
        for (int i6 = 0; i6 < this.E.size(); i6++) {
            if (!((gv4) this.E.get(i6)).c()) {
                this.M = (byte) 0;
                return false;
            }
        }
        for (int i7 = 0; i7 < this.F.size(); i7++) {
            if (!((gv4) this.F.get(i7)).c()) {
                this.M = (byte) 0;
                return false;
            }
        }
        for (int i8 = 0; i8 < this.G.size(); i8++) {
            if (!((gv4) this.G.get(i8)).c()) {
                this.M = (byte) 0;
                return false;
            }
        }
        for (int i9 = 0; i9 < this.H.size(); i9++) {
            if (!((gv4) this.H.get(i9)).c()) {
                this.M = (byte) 0;
                return false;
            }
        }
        for (int i10 = 0; i10 < this.I.size(); i10++) {
            if (!((gv4) this.I.get(i10)).c()) {
                this.M = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < this.J.size(); i11++) {
            if (!((gv4) this.J.get(i11)).c()) {
                this.M = (byte) 0;
                return false;
            }
        }
        if ((this.m & 1024) == 1024 && !this.K.c()) {
            this.M = (byte) 0;
            return false;
        }
        if ((this.m & 2048) == 2048 && !this.L.c()) {
            this.M = (byte) 0;
            return false;
        }
        if (i()) {
            this.M = (byte) 1;
            return true;
        }
        this.M = (byte) 0;
        return false;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 d() {
        return fw4.i();
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        fw4 fw4VarI = fw4.i();
        fw4VarI.k(this);
        return fw4VarI;
    }

    @Override // com.aibrowser.runtime.d1
    public final void f(uq uqVar) throws IOException {
        b();
        ba1 ba1Var = new ba1(this);
        if ((this.m & 2) == 2) {
            uqVar.z(1, this.o);
        }
        if ((this.m & 4) == 4) {
            uqVar.z(2, this.p);
        }
        if ((this.m & 8) == 8) {
            uqVar.B(3, this.q);
        }
        for (int i = 0; i < this.s.size(); i++) {
            uqVar.B(4, (d1) this.s.get(i));
        }
        if ((this.m & 32) == 32) {
            uqVar.B(5, this.t);
        }
        if ((this.m & 128) == 128) {
            uqVar.B(6, this.z);
        }
        if ((this.m & 256) == 256) {
            uqVar.z(7, this.A);
        }
        if ((this.m & 512) == 512) {
            uqVar.z(8, this.B);
        }
        if ((this.m & 16) == 16) {
            uqVar.z(9, this.r);
        }
        if ((this.m & 64) == 64) {
            uqVar.z(10, this.u);
        }
        if ((this.m & 1) == 1) {
            uqVar.z(11, this.n);
        }
        for (int i2 = 0; i2 < this.v.size(); i2++) {
            uqVar.B(12, (d1) this.v.get(i2));
        }
        if (this.w.size() > 0) {
            uqVar.I(106);
            uqVar.I(this.x);
        }
        for (int i3 = 0; i3 < this.w.size(); i3++) {
            uqVar.A(((Integer) this.w.get(i3)).intValue());
        }
        for (int i4 = 0; i4 < this.E.size(); i4++) {
            uqVar.B(14, (d1) this.E.get(i4));
        }
        for (int i5 = 0; i5 < this.F.size(); i5++) {
            uqVar.B(15, (d1) this.F.get(i5));
        }
        for (int i6 = 0; i6 < this.G.size(); i6++) {
            uqVar.B(16, (d1) this.G.get(i6));
        }
        for (int i7 = 0; i7 < this.y.size(); i7++) {
            uqVar.B(17, (d1) this.y.get(i7));
        }
        for (int i8 = 0; i8 < this.C.size(); i8++) {
            uqVar.z(31, ((Integer) this.C.get(i8)).intValue());
        }
        for (int i9 = 0; i9 < this.D.size(); i9++) {
            uqVar.B(32, (d1) this.D.get(i9));
        }
        for (int i10 = 0; i10 < this.H.size(); i10++) {
            uqVar.B(33, (d1) this.H.get(i10));
        }
        for (int i11 = 0; i11 < this.I.size(); i11++) {
            uqVar.B(34, (d1) this.I.get(i11));
        }
        for (int i12 = 0; i12 < this.J.size(); i12++) {
            uqVar.B(35, (d1) this.J.get(i12));
        }
        if ((this.m & 1024) == 1024) {
            uqVar.B(40, this.K);
        }
        if ((this.m & 2048) == 2048) {
            uqVar.B(41, this.L);
        }
        ba1Var.E(19000, uqVar);
        uqVar.E(this.l);
    }

    public final void p() {
        this.n = 518;
        this.o = 2054;
        this.p = 0;
        rw4 rw4Var = rw4.E;
        this.q = rw4Var;
        this.r = 0;
        List list = Collections.EMPTY_LIST;
        this.s = list;
        this.t = rw4Var;
        this.u = 0;
        this.v = list;
        this.w = list;
        this.y = list;
        this.z = zw4.x;
        this.A = 0;
        this.B = 0;
        this.C = list;
        this.D = list;
        this.E = list;
        this.F = list;
        this.G = list;
        this.H = list;
        this.I = list;
        this.J = list;
        ov4 ov4Var = ov4.o;
        this.K = ov4Var;
        this.L = ov4Var;
    }

    public gw4() {
        this.x = -1;
        this.M = (byte) -1;
        this.N = -1;
        this.l = wf0.k;
    }

    public gw4(fw4 fw4Var) {
        super(fw4Var);
        this.x = -1;
        this.M = (byte) -1;
        this.N = -1;
        this.l = fw4Var.k;
    }
}
