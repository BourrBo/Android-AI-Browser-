package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mv4 extends na2 {
    public static final mv4 u;
    public static final ix2 v = new ix2((byte) 10);
    public final wf0 l;
    public int m;
    public int n;
    public List o;
    public List p;
    public List q;
    public List r;
    public byte s;
    public int t;

    static {
        mv4 mv4Var = new mv4();
        u = mv4Var;
        mv4Var.n = 6;
        List list = Collections.EMPTY_LIST;
        mv4Var.o = list;
        mv4Var.p = list;
        mv4Var.q = list;
        mv4Var.r = list;
    }

    public mv4(yr0 yr0Var, nw1 nw1Var) {
        this.s = (byte) -1;
        this.t = -1;
        this.n = 6;
        List list = Collections.EMPTY_LIST;
        this.o = list;
        this.p = list;
        this.q = list;
        this.r = list;
        vf0 vf0Var = new vf0();
        uq uqVarT = uq.t(vf0Var, 1);
        boolean z = false;
        int i = 0;
        while (!z) {
            try {
                try {
                    int iN = yr0Var.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            this.m |= 1;
                            this.n = yr0Var.k();
                        } else if (iN == 18) {
                            if ((i & 2) != 2) {
                                this.o = new ArrayList();
                                i |= 2;
                            }
                            this.o.add(yr0Var.g(zw4.y, nw1Var));
                        } else if (iN == 26) {
                            if ((i & 16) != 16) {
                                this.r = new ArrayList();
                                i |= 16;
                            }
                            this.r.add(yr0Var.g(gv4.r, nw1Var));
                        } else if (iN == 248) {
                            if ((i & 4) != 4) {
                                this.p = new ArrayList();
                                i |= 4;
                            }
                            this.p.add(Integer.valueOf(yr0Var.k()));
                        } else if (iN == 250) {
                            int iE = yr0Var.e(yr0Var.k());
                            if ((i & 4) != 4 && yr0Var.c() > 0) {
                                this.p = new ArrayList();
                                i |= 4;
                            }
                            while (yr0Var.c() > 0) {
                                this.p.add(Integer.valueOf(yr0Var.k()));
                            }
                            yr0Var.d(iE);
                        } else if (iN == 258) {
                            if ((i & 8) != 8) {
                                this.q = new ArrayList();
                                i |= 8;
                            }
                            this.q.add(yr0Var.g(kv4.r, nw1Var));
                        } else if (!n(yr0Var, uqVarT, nw1Var, iN)) {
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if ((i & 2) == 2) {
                        this.o = Collections.unmodifiableList(this.o);
                    }
                    if ((i & 16) == 16) {
                        this.r = Collections.unmodifiableList(this.r);
                    }
                    if ((i & 4) == 4) {
                        this.p = Collections.unmodifiableList(this.p);
                    }
                    if ((i & 8) == 8) {
                        this.q = Collections.unmodifiableList(this.q);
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
            } catch (zp2 e) {
                e.k = this;
                throw e;
            } catch (IOException e2) {
                zp2 zp2Var = new zp2(e2.getMessage());
                zp2Var.k = this;
                throw zp2Var;
            }
        }
        if ((i & 2) == 2) {
            this.o = Collections.unmodifiableList(this.o);
        }
        if ((i & 16) == 16) {
            this.r = Collections.unmodifiableList(this.r);
        }
        if ((i & 4) == 4) {
            this.p = Collections.unmodifiableList(this.p);
        }
        if ((i & 8) == 8) {
            this.q = Collections.unmodifiableList(this.q);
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
        return u;
    }

    @Override // com.aibrowser.runtime.d1
    public final int b() {
        List list;
        int i = this.t;
        if (i != -1) {
            return i;
        }
        int iE = (this.m & 1) == 1 ? uq.e(1, this.n) : 0;
        for (int i2 = 0; i2 < this.o.size(); i2++) {
            iE += uq.g(2, (d1) this.o.get(i2));
        }
        for (int i3 = 0; i3 < this.r.size(); i3++) {
            iE += uq.g(3, (d1) this.r.get(i3));
        }
        int i4 = 0;
        int iF = 0;
        while (true) {
            int size = this.p.size();
            list = this.p;
            if (i4 >= size) {
                break;
            }
            iF += uq.f(((Integer) list.get(i4)).intValue());
            i4++;
        }
        int size2 = (list.size() * 2) + iE + iF;
        for (int i5 = 0; i5 < this.q.size(); i5++) {
            size2 += uq.g(32, (d1) this.q.get(i5));
        }
        int size3 = this.l.size() + j() + size2;
        this.t = size3;
        return size3;
    }

    @Override // com.aibrowser.runtime.jo3
    public final boolean c() {
        byte b = this.s;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.o.size(); i++) {
            if (!((zw4) this.o.get(i)).c()) {
                this.s = (byte) 0;
                return false;
            }
        }
        for (int i2 = 0; i2 < this.q.size(); i2++) {
            if (!((kv4) this.q.get(i2)).c()) {
                this.s = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < this.r.size(); i3++) {
            if (!((gv4) this.r.get(i3)).c()) {
                this.s = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.s = (byte) 1;
            return true;
        }
        this.s = (byte) 0;
        return false;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 d() {
        return lv4.i();
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        lv4 lv4VarI = lv4.i();
        lv4VarI.k(this);
        return lv4VarI;
    }

    @Override // com.aibrowser.runtime.d1
    public final void f(uq uqVar) throws IOException {
        b();
        ba1 ba1Var = new ba1(this);
        if ((this.m & 1) == 1) {
            uqVar.z(1, this.n);
        }
        for (int i = 0; i < this.o.size(); i++) {
            uqVar.B(2, (d1) this.o.get(i));
        }
        for (int i2 = 0; i2 < this.r.size(); i2++) {
            uqVar.B(3, (d1) this.r.get(i2));
        }
        for (int i3 = 0; i3 < this.p.size(); i3++) {
            uqVar.z(31, ((Integer) this.p.get(i3)).intValue());
        }
        for (int i4 = 0; i4 < this.q.size(); i4++) {
            uqVar.B(32, (d1) this.q.get(i4));
        }
        ba1Var.E(19000, uqVar);
        uqVar.E(this.l);
    }

    public mv4() {
        this.s = (byte) -1;
        this.t = -1;
        this.l = wf0.k;
    }

    public mv4(lv4 lv4Var) {
        super(lv4Var);
        this.s = (byte) -1;
        this.t = -1;
        this.l = lv4Var.k;
    }
}
