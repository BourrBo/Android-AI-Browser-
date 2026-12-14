package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tw4 extends na2 {
    public static final ix2 A = new ix2((byte) 24);
    public static final tw4 z;
    public final wf0 l;
    public int m;
    public int n;
    public int o;
    public List p;
    public rw4 q;
    public int r;
    public rw4 s;
    public int t;
    public List u;
    public List v;
    public List w;
    public byte x;
    public int y;

    static {
        tw4 tw4Var = new tw4();
        z = tw4Var;
        tw4Var.n = 6;
        tw4Var.o = 0;
        List list = Collections.EMPTY_LIST;
        tw4Var.p = list;
        rw4 rw4Var = rw4.E;
        tw4Var.q = rw4Var;
        tw4Var.r = 0;
        tw4Var.s = rw4Var;
        tw4Var.t = 0;
        tw4Var.u = list;
        tw4Var.v = list;
        tw4Var.w = list;
    }

    public tw4(yr0 yr0Var, nw1 nw1Var) {
        this.x = (byte) -1;
        this.y = -1;
        this.n = 6;
        boolean z2 = false;
        this.o = 0;
        List list = Collections.EMPTY_LIST;
        this.p = list;
        rw4 rw4Var = rw4.E;
        this.q = rw4Var;
        this.r = 0;
        this.s = rw4Var;
        this.t = 0;
        this.u = list;
        this.v = list;
        this.w = list;
        vf0 vf0Var = new vf0();
        uq uqVarT = uq.t(vf0Var, 1);
        int i = 0;
        while (!z2) {
            try {
                try {
                    int iN = yr0Var.n();
                    qw4 qw4VarR = null;
                    switch (iN) {
                        case 0:
                            break;
                        case qs4.BYTES_FIELD_NUMBER /* 8 */:
                            this.m |= 1;
                            this.n = yr0Var.k();
                            continue;
                        case 16:
                            this.m |= 2;
                            this.o = yr0Var.k();
                            continue;
                        case 26:
                            if ((i & 4) != 4) {
                                this.p = new ArrayList();
                                i |= 4;
                            }
                            this.p.add(yr0Var.g(ww4.y, nw1Var));
                            continue;
                        case 34:
                            if ((this.m & 4) == 4) {
                                rw4 rw4Var2 = this.q;
                                rw4Var2.getClass();
                                qw4VarR = rw4.r(rw4Var2);
                            }
                            rw4 rw4Var3 = (rw4) yr0Var.g(rw4.F, nw1Var);
                            this.q = rw4Var3;
                            if (qw4VarR != null) {
                                qw4VarR.k(rw4Var3);
                                this.q = qw4VarR.h();
                            }
                            this.m |= 4;
                            continue;
                        case 40:
                            this.m |= 8;
                            this.r = yr0Var.k();
                            continue;
                        case 50:
                            if ((this.m & 16) == 16) {
                                rw4 rw4Var4 = this.s;
                                rw4Var4.getClass();
                                qw4VarR = rw4.r(rw4Var4);
                            }
                            rw4 rw4Var5 = (rw4) yr0Var.g(rw4.F, nw1Var);
                            this.s = rw4Var5;
                            if (qw4VarR != null) {
                                qw4VarR.k(rw4Var5);
                                this.s = qw4VarR.h();
                            }
                            this.m |= 16;
                            continue;
                        case 56:
                            this.m |= 32;
                            this.t = yr0Var.k();
                            continue;
                        case 66:
                            if ((i & 128) != 128) {
                                this.u = new ArrayList();
                                i |= 128;
                            }
                            this.u.add(yr0Var.g(gv4.r, nw1Var));
                            continue;
                        case 248:
                            if ((i & 256) != 256) {
                                this.v = new ArrayList();
                                i |= 256;
                            }
                            this.v.add(Integer.valueOf(yr0Var.k()));
                            continue;
                        case 250:
                            int iE = yr0Var.e(yr0Var.k());
                            if ((i & 256) != 256 && yr0Var.c() > 0) {
                                this.v = new ArrayList();
                                i |= 256;
                            }
                            while (yr0Var.c() > 0) {
                                this.v.add(Integer.valueOf(yr0Var.k()));
                            }
                            yr0Var.d(iE);
                            continue;
                        case 258:
                            if ((i & 512) != 512) {
                                this.w = new ArrayList();
                                i |= 512;
                            }
                            this.w.add(yr0Var.g(kv4.r, nw1Var));
                            continue;
                        default:
                            if (!n(yr0Var, uqVarT, nw1Var, iN)) {
                                break;
                            }
                            break;
                    }
                    z2 = true;
                } catch (zp2 e) {
                    e.k = this;
                    throw e;
                } catch (IOException e2) {
                    zp2 zp2Var = new zp2(e2.getMessage());
                    zp2Var.k = this;
                    throw zp2Var;
                }
            } catch (Throwable th) {
                if ((i & 4) == 4) {
                    this.p = Collections.unmodifiableList(this.p);
                }
                if ((i & 128) == 128) {
                    this.u = Collections.unmodifiableList(this.u);
                }
                if ((i & 256) == 256) {
                    this.v = Collections.unmodifiableList(this.v);
                }
                if ((i & 512) == 512) {
                    this.w = Collections.unmodifiableList(this.w);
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
        if ((i & 4) == 4) {
            this.p = Collections.unmodifiableList(this.p);
        }
        if ((i & 128) == 128) {
            this.u = Collections.unmodifiableList(this.u);
        }
        if ((i & 256) == 256) {
            this.v = Collections.unmodifiableList(this.v);
        }
        if ((i & 512) == 512) {
            this.w = Collections.unmodifiableList(this.w);
        }
        try {
            uqVarT.x();
        } catch (IOException unused2) {
        } finally {
            this.l = vf0Var.d();
        }
        m();
    }

    @Override // com.aibrowser.runtime.jo3
    public final d1 a() {
        return z;
    }

    @Override // com.aibrowser.runtime.d1
    public final int b() {
        List list;
        int i = this.y;
        if (i != -1) {
            return i;
        }
        int iE = (this.m & 1) == 1 ? uq.e(1, this.n) : 0;
        if ((this.m & 2) == 2) {
            iE += uq.e(2, this.o);
        }
        for (int i2 = 0; i2 < this.p.size(); i2++) {
            iE += uq.g(3, (d1) this.p.get(i2));
        }
        if ((this.m & 4) == 4) {
            iE += uq.g(4, this.q);
        }
        if ((this.m & 8) == 8) {
            iE += uq.e(5, this.r);
        }
        if ((this.m & 16) == 16) {
            iE += uq.g(6, this.s);
        }
        if ((this.m & 32) == 32) {
            iE += uq.e(7, this.t);
        }
        for (int i3 = 0; i3 < this.u.size(); i3++) {
            iE += uq.g(8, (d1) this.u.get(i3));
        }
        int i4 = 0;
        int iF = 0;
        while (true) {
            int size = this.v.size();
            list = this.v;
            if (i4 >= size) {
                break;
            }
            iF += uq.f(((Integer) list.get(i4)).intValue());
            i4++;
        }
        int size2 = (list.size() * 2) + iE + iF;
        for (int i5 = 0; i5 < this.w.size(); i5++) {
            size2 += uq.g(32, (d1) this.w.get(i5));
        }
        int size3 = this.l.size() + j() + size2;
        this.y = size3;
        return size3;
    }

    @Override // com.aibrowser.runtime.jo3
    public final boolean c() {
        byte b = this.x;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.m & 2) != 2) {
            this.x = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.p.size(); i++) {
            if (!((ww4) this.p.get(i)).c()) {
                this.x = (byte) 0;
                return false;
            }
        }
        if ((this.m & 4) == 4 && !this.q.c()) {
            this.x = (byte) 0;
            return false;
        }
        if ((this.m & 16) == 16 && !this.s.c()) {
            this.x = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.u.size(); i2++) {
            if (!((gv4) this.u.get(i2)).c()) {
                this.x = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < this.w.size(); i3++) {
            if (!((kv4) this.w.get(i3)).c()) {
                this.x = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.x = (byte) 1;
            return true;
        }
        this.x = (byte) 0;
        return false;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 d() {
        return sw4.i();
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        sw4 sw4VarI = sw4.i();
        sw4VarI.k(this);
        return sw4VarI;
    }

    @Override // com.aibrowser.runtime.d1
    public final void f(uq uqVar) throws IOException {
        b();
        ba1 ba1Var = new ba1(this);
        if ((this.m & 1) == 1) {
            uqVar.z(1, this.n);
        }
        if ((this.m & 2) == 2) {
            uqVar.z(2, this.o);
        }
        for (int i = 0; i < this.p.size(); i++) {
            uqVar.B(3, (d1) this.p.get(i));
        }
        if ((this.m & 4) == 4) {
            uqVar.B(4, this.q);
        }
        if ((this.m & 8) == 8) {
            uqVar.z(5, this.r);
        }
        if ((this.m & 16) == 16) {
            uqVar.B(6, this.s);
        }
        if ((this.m & 32) == 32) {
            uqVar.z(7, this.t);
        }
        for (int i2 = 0; i2 < this.u.size(); i2++) {
            uqVar.B(8, (d1) this.u.get(i2));
        }
        for (int i3 = 0; i3 < this.v.size(); i3++) {
            uqVar.z(31, ((Integer) this.v.get(i3)).intValue());
        }
        for (int i4 = 0; i4 < this.w.size(); i4++) {
            uqVar.B(32, (d1) this.w.get(i4));
        }
        ba1Var.E(200, uqVar);
        uqVar.E(this.l);
    }

    public tw4() {
        this.x = (byte) -1;
        this.y = -1;
        this.l = wf0.k;
    }

    public tw4(sw4 sw4Var) {
        super(sw4Var);
        this.x = (byte) -1;
        this.y = -1;
        this.l = sw4Var.k;
    }
}
