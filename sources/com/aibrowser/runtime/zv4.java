package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zv4 extends na2 {
    public static final zv4 I;
    public static final ix2 J = new ix2((byte) 15);
    public xw4 A;
    public List B;
    public ov4 C;
    public List D;
    public List E;
    public List F;
    public byte G;
    public int H;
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
    public List z;

    static {
        zv4 zv4Var = new zv4();
        I = zv4Var;
        zv4Var.p();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x0045  */
    /* JADX WARN: Code duplicated, block: B:134:0x0339  */
    /* JADX WARN: Code duplicated, block: B:137:0x0345  */
    /* JADX WARN: Code duplicated, block: B:140:0x0351  */
    /* JADX WARN: Code duplicated, block: B:143:0x035d  */
    /* JADX WARN: Code duplicated, block: B:146:0x0369  */
    /* JADX WARN: Code duplicated, block: B:149:0x0375  */
    /* JADX WARN: Code duplicated, block: B:152:0x0381  */
    /* JADX WARN: Code duplicated, block: B:155:0x038f  */
    /* JADX WARN: Code duplicated, block: B:158:0x039d  */
    /* JADX WARN: Multi-variable type inference failed */
    public zv4(yr0 yr0Var, nw1 nw1Var) throws Throwable {
        int i;
        this.x = -1;
        this.G = (byte) -1;
        this.H = -1;
        p();
        vf0 vf0Var = new vf0();
        boolean z = true;
        uq uqVarT = uq.t(vf0Var, 1);
        boolean z2 = false;
        int i2 = 0;
        while (true) {
            int i3 = 32768;
            int i4 = 131072;
            boolean z3 = z;
            if (z2) {
                if ((i2 & 32) == 32) {
                    this.s = Collections.unmodifiableList(this.s);
                }
                if ((i2 & 2048) == 2048) {
                    this.z = Collections.unmodifiableList(this.z);
                }
                if ((i2 & 256) == 256) {
                    this.v = Collections.unmodifiableList(this.v);
                }
                if ((i2 & 512) == 512) {
                    this.w = Collections.unmodifiableList(this.w);
                }
                if ((i2 & 65536) == 65536) {
                    this.E = Collections.unmodifiableList(this.E);
                }
                if ((i2 & 1024) == 1024) {
                    this.y = Collections.unmodifiableList(this.y);
                }
                if ((i2 & 8192) == 8192) {
                    this.B = Collections.unmodifiableList(this.B);
                }
                if ((i2 & 32768) == 32768) {
                    this.D = Collections.unmodifiableList(this.D);
                }
                if ((i2 & 131072) == 131072) {
                    this.F = Collections.unmodifiableList(this.F);
                }
                try {
                    uqVarT.x();
                } catch (IOException unused) {
                } finally {
                    this.l = vf0Var.d();
                }
                m();
                return;
            }
            try {
                int iN = yr0Var.n();
                Cloneable cloneableR = null;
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
                            cloneableR = rw4.r(rw4Var);
                        }
                        qw4 qw4Var = cloneableR;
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
                        if ((i2 & 32) != 32) {
                            this.s = new ArrayList();
                            i2 |= 32;
                        }
                        this.s.add(yr0Var.g(ww4.y, nw1Var));
                        z = z3;
                        break;
                    case 42:
                        if ((this.m & 32) == 32) {
                            rw4 rw4Var3 = this.t;
                            rw4Var3.getClass();
                            cloneableR = rw4.r(rw4Var3);
                        }
                        qw4 qw4Var2 = cloneableR;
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
                        if ((i2 & 2048) != 2048) {
                            this.z = new ArrayList();
                            i2 |= 2048;
                        }
                        this.z.add(yr0Var.g(zw4.y, nw1Var));
                        z = z3;
                        break;
                    case 56:
                        this.m |= 16;
                        this.r = yr0Var.k();
                        z = z3;
                        break;
                    case 64:
                        this.m |= 64;
                        this.u = yr0Var.k();
                        z = z3;
                        break;
                    case 72:
                        this.m |= 1;
                        this.n = yr0Var.k();
                        z = z3;
                        break;
                    case 82:
                        if ((i2 & 256) != 256) {
                            this.v = new ArrayList();
                            i2 |= 256;
                        }
                        this.v.add(yr0Var.g(rw4.F, nw1Var));
                        z = z3;
                        break;
                    case 88:
                        if ((i2 & 512) != 512) {
                            this.w = new ArrayList();
                            i2 |= 512;
                        }
                        this.w.add(Integer.valueOf(yr0Var.k()));
                        z = z3;
                        break;
                    case 90:
                        int iE = yr0Var.e(yr0Var.k());
                        if ((i2 & 512) != 512 && yr0Var.c() > 0) {
                            this.w = new ArrayList();
                            i2 |= 512;
                        }
                        while (yr0Var.c() > 0) {
                            this.w.add(Integer.valueOf(yr0Var.k()));
                        }
                        yr0Var.d(iE);
                        z = z3;
                        break;
                    case 98:
                        if ((i2 & 65536) != 65536) {
                            this.E = new ArrayList();
                            i2 |= 65536;
                        }
                        this.E.add(yr0Var.g(gv4.r, nw1Var));
                        z = z3;
                        break;
                    case 106:
                        if ((i2 & 1024) != 1024) {
                            this.y = new ArrayList();
                            i2 |= 1024;
                        }
                        this.y.add(yr0Var.g(zw4.y, nw1Var));
                        z = z3;
                        break;
                    case 242:
                        if ((this.m & 128) == 128) {
                            xw4 xw4Var = this.A;
                            xw4Var.getClass();
                            cloneableR = xw4.i(xw4Var);
                        }
                        fv4 fv4Var = cloneableR;
                        xw4 xw4Var2 = (xw4) yr0Var.g(xw4.r, nw1Var);
                        this.A = xw4Var2;
                        if (fv4Var != 0) {
                            fv4Var.k(xw4Var2);
                            this.A = fv4Var.h();
                        }
                        this.m |= 128;
                        z = z3;
                        break;
                    case 248:
                        if ((i2 & 8192) != 8192) {
                            this.B = new ArrayList();
                            i2 |= 8192;
                        }
                        this.B.add(Integer.valueOf(yr0Var.k()));
                        z = z3;
                        break;
                    case 250:
                        i4 = 131072;
                        int iE2 = yr0Var.e(yr0Var.k());
                        if ((i2 & 8192) != 8192 && yr0Var.c() > 0) {
                            this.B = new ArrayList();
                            i2 |= 8192;
                        }
                        while (yr0Var.c() > 0) {
                            i = i3;
                            try {
                                try {
                                    this.B.add(Integer.valueOf(yr0Var.k()));
                                    i3 = i;
                                } catch (Throwable th) {
                                    th = th;
                                    if ((i2 & 32) == 32) {
                                        this.s = Collections.unmodifiableList(this.s);
                                    }
                                    if ((i2 & 2048) == 2048) {
                                        this.z = Collections.unmodifiableList(this.z);
                                    }
                                    if ((i2 & 256) == 256) {
                                        this.v = Collections.unmodifiableList(this.v);
                                    }
                                    if ((i2 & 512) == 512) {
                                        this.w = Collections.unmodifiableList(this.w);
                                    }
                                    if ((i2 & 65536) == 65536) {
                                        this.E = Collections.unmodifiableList(this.E);
                                    }
                                    if ((i2 & 1024) == 1024) {
                                        this.y = Collections.unmodifiableList(this.y);
                                    }
                                    if ((i2 & 8192) == 8192) {
                                        this.B = Collections.unmodifiableList(this.B);
                                    }
                                    if ((i2 & i) == i) {
                                        this.D = Collections.unmodifiableList(this.D);
                                    }
                                    if ((i2 & i4) == i4) {
                                        this.F = Collections.unmodifiableList(this.F);
                                    }
                                    try {
                                        uqVarT.x();
                                        break;
                                    } catch (IOException unused2) {
                                    } finally {
                                        this.l = vf0Var.d();
                                    }
                                    m();
                                    throw th;
                                }
                            } catch (zp2 e) {
                                e = e;
                                e.k = this;
                                throw e;
                            } catch (IOException e2) {
                                e = e2;
                                zp2 zp2Var = new zp2(e.getMessage());
                                zp2Var.k = this;
                                throw zp2Var;
                            }
                        }
                        yr0Var.d(iE2);
                        z = z3;
                        break;
                    case 258:
                        if ((this.m & 256) == 256) {
                            ov4 ov4Var = this.C;
                            ov4Var.getClass();
                            cloneableR = ov4.i(ov4Var);
                        }
                        nv4 nv4Var = cloneableR;
                        ov4 ov4Var2 = (ov4) yr0Var.g(ov4.p, nw1Var);
                        this.C = ov4Var2;
                        if (nv4Var != 0) {
                            nv4Var.l(ov4Var2);
                            this.C = nv4Var.g();
                        }
                        this.m |= 256;
                        z = z3;
                        break;
                    case 266:
                        if ((i2 & 32768) != 32768) {
                            this.D = new ArrayList();
                            i2 |= 32768;
                        }
                        this.D.add(yr0Var.g(kv4.r, nw1Var));
                        z = z3;
                        break;
                    case 274:
                        if ((i2 & 131072) != 131072) {
                            this.F = new ArrayList();
                            i2 |= 131072;
                        }
                        try {
                            try {
                                this.F.add(yr0Var.g(gv4.r, nw1Var));
                                z = z3;
                            } catch (zp2 e3) {
                                e = e3;
                                e.k = this;
                                throw e;
                            } catch (IOException e4) {
                                e = e4;
                                zp2 zp2Var2 = new zp2(e.getMessage());
                                zp2Var2.k = this;
                                throw zp2Var2;
                            } catch (Throwable th2) {
                                th = th2;
                                i = 32768;
                                if ((i2 & 32) == 32) {
                                    this.s = Collections.unmodifiableList(this.s);
                                }
                                if ((i2 & 2048) == 2048) {
                                    this.z = Collections.unmodifiableList(this.z);
                                }
                                if ((i2 & 256) == 256) {
                                    this.v = Collections.unmodifiableList(this.v);
                                }
                                if ((i2 & 512) == 512) {
                                    this.w = Collections.unmodifiableList(this.w);
                                }
                                if ((i2 & 65536) == 65536) {
                                    this.E = Collections.unmodifiableList(this.E);
                                }
                                if ((i2 & 1024) == 1024) {
                                    this.y = Collections.unmodifiableList(this.y);
                                }
                                if ((i2 & 8192) == 8192) {
                                    this.B = Collections.unmodifiableList(this.B);
                                }
                                if ((i2 & i) == i) {
                                    this.D = Collections.unmodifiableList(this.D);
                                }
                                if ((i2 & i4) == i4) {
                                    this.F = Collections.unmodifiableList(this.F);
                                }
                                uqVarT.x();
                                m();
                                throw th;
                            }
                        } catch (zp2 e5) {
                            e = e5;
                        } catch (IOException e6) {
                            e = e6;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        break;
                    default:
                        if (!n(yr0Var, uqVarT, nw1Var, iN)) {
                            z2 = z3;
                        }
                        z = z3;
                        break;
                }
            } catch (zp2 e7) {
                e = e7;
            } catch (IOException e8) {
                e = e8;
            } catch (Throwable th4) {
                th = th4;
                i = 32768;
                i4 = 131072;
            }
        }
    }

    @Override // com.aibrowser.runtime.jo3
    public final d1 a() {
        return I;
    }

    @Override // com.aibrowser.runtime.d1
    public final int b() {
        List list;
        List list2;
        int i = this.H;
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
        for (int i3 = 0; i3 < this.z.size(); i3++) {
            iE += uq.g(6, (d1) this.z.get(i3));
        }
        if ((this.m & 16) == 16) {
            iE += uq.e(7, this.r);
        }
        if ((this.m & 64) == 64) {
            iE += uq.e(8, this.u);
        }
        if ((this.m & 1) == 1) {
            iE += uq.e(9, this.n);
        }
        for (int i4 = 0; i4 < this.v.size(); i4++) {
            iE += uq.g(10, (d1) this.v.get(i4));
        }
        int i5 = 0;
        int iF = 0;
        while (true) {
            int size = this.w.size();
            list = this.w;
            if (i5 >= size) {
                break;
            }
            iF += uq.f(((Integer) list.get(i5)).intValue());
            i5++;
        }
        int iG = iE + iF;
        if (!list.isEmpty()) {
            iG = iG + 1 + uq.f(iF);
        }
        this.x = iF;
        for (int i6 = 0; i6 < this.E.size(); i6++) {
            iG += uq.g(12, (d1) this.E.get(i6));
        }
        for (int i7 = 0; i7 < this.y.size(); i7++) {
            iG += uq.g(13, (d1) this.y.get(i7));
        }
        if ((this.m & 128) == 128) {
            iG += uq.g(30, this.A);
        }
        int i8 = 0;
        int iF2 = 0;
        while (true) {
            int size2 = this.B.size();
            list2 = this.B;
            if (i8 >= size2) {
                break;
            }
            iF2 += uq.f(((Integer) list2.get(i8)).intValue());
            i8++;
        }
        int size3 = (list2.size() * 2) + iG + iF2;
        if ((this.m & 256) == 256) {
            size3 += uq.g(32, this.C);
        }
        for (int i9 = 0; i9 < this.D.size(); i9++) {
            size3 += uq.g(33, (d1) this.D.get(i9));
        }
        for (int i10 = 0; i10 < this.F.size(); i10++) {
            size3 += uq.g(34, (d1) this.F.get(i10));
        }
        int size4 = this.l.size() + j() + size3;
        this.H = size4;
        return size4;
    }

    @Override // com.aibrowser.runtime.jo3
    public final boolean c() {
        byte b = this.G;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        int i = this.m;
        if ((i & 4) != 4) {
            this.G = (byte) 0;
            return false;
        }
        if ((i & 8) == 8 && !this.q.c()) {
            this.G = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.s.size(); i2++) {
            if (!((ww4) this.s.get(i2)).c()) {
                this.G = (byte) 0;
                return false;
            }
        }
        if ((this.m & 32) == 32 && !this.t.c()) {
            this.G = (byte) 0;
            return false;
        }
        for (int i3 = 0; i3 < this.v.size(); i3++) {
            if (!((rw4) this.v.get(i3)).c()) {
                this.G = (byte) 0;
                return false;
            }
        }
        for (int i4 = 0; i4 < this.y.size(); i4++) {
            if (!((zw4) this.y.get(i4)).c()) {
                this.G = (byte) 0;
                return false;
            }
        }
        for (int i5 = 0; i5 < this.z.size(); i5++) {
            if (!((zw4) this.z.get(i5)).c()) {
                this.G = (byte) 0;
                return false;
            }
        }
        if ((this.m & 128) == 128 && !this.A.c()) {
            this.G = (byte) 0;
            return false;
        }
        if ((this.m & 256) == 256 && !this.C.c()) {
            this.G = (byte) 0;
            return false;
        }
        for (int i6 = 0; i6 < this.D.size(); i6++) {
            if (!((kv4) this.D.get(i6)).c()) {
                this.G = (byte) 0;
                return false;
            }
        }
        for (int i7 = 0; i7 < this.E.size(); i7++) {
            if (!((gv4) this.E.get(i7)).c()) {
                this.G = (byte) 0;
                return false;
            }
        }
        for (int i8 = 0; i8 < this.F.size(); i8++) {
            if (!((gv4) this.F.get(i8)).c()) {
                this.G = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.G = (byte) 1;
            return true;
        }
        this.G = (byte) 0;
        return false;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 d() {
        return yv4.i();
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        yv4 yv4VarI = yv4.i();
        yv4VarI.k(this);
        return yv4VarI;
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
        for (int i2 = 0; i2 < this.z.size(); i2++) {
            uqVar.B(6, (d1) this.z.get(i2));
        }
        if ((this.m & 16) == 16) {
            uqVar.z(7, this.r);
        }
        if ((this.m & 64) == 64) {
            uqVar.z(8, this.u);
        }
        if ((this.m & 1) == 1) {
            uqVar.z(9, this.n);
        }
        for (int i3 = 0; i3 < this.v.size(); i3++) {
            uqVar.B(10, (d1) this.v.get(i3));
        }
        if (this.w.size() > 0) {
            uqVar.I(90);
            uqVar.I(this.x);
        }
        for (int i4 = 0; i4 < this.w.size(); i4++) {
            uqVar.A(((Integer) this.w.get(i4)).intValue());
        }
        for (int i5 = 0; i5 < this.E.size(); i5++) {
            uqVar.B(12, (d1) this.E.get(i5));
        }
        for (int i6 = 0; i6 < this.y.size(); i6++) {
            uqVar.B(13, (d1) this.y.get(i6));
        }
        if ((this.m & 128) == 128) {
            uqVar.B(30, this.A);
        }
        for (int i7 = 0; i7 < this.B.size(); i7++) {
            uqVar.z(31, ((Integer) this.B.get(i7)).intValue());
        }
        if ((this.m & 256) == 256) {
            uqVar.B(32, this.C);
        }
        for (int i8 = 0; i8 < this.D.size(); i8++) {
            uqVar.B(33, (d1) this.D.get(i8));
        }
        for (int i9 = 0; i9 < this.F.size(); i9++) {
            uqVar.B(34, (d1) this.F.get(i9));
        }
        ba1Var.E(19000, uqVar);
        uqVar.E(this.l);
    }

    public final void p() {
        this.n = 6;
        this.o = 6;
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
        this.z = list;
        this.A = xw4.q;
        this.B = list;
        this.C = ov4.o;
        this.D = list;
        this.E = list;
        this.F = list;
    }

    public zv4() {
        this.x = -1;
        this.G = (byte) -1;
        this.H = -1;
        this.l = wf0.k;
    }

    public zv4(yv4 yv4Var) {
        super(yv4Var);
        this.x = -1;
        this.G = (byte) -1;
        this.H = -1;
        this.l = yv4Var.k;
    }
}
