package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uv4 extends na2 {
    public static final uv4 r;
    public static final ix2 s = new ix2((byte) 13);
    public final wf0 l;
    public int m;
    public int n;
    public List o;
    public byte p;
    public int q;

    static {
        uv4 uv4Var = new uv4();
        r = uv4Var;
        uv4Var.n = 0;
        uv4Var.o = Collections.EMPTY_LIST;
    }

    public uv4(yr0 yr0Var, nw1 nw1Var) {
        this.p = (byte) -1;
        this.q = -1;
        boolean z = false;
        this.n = 0;
        this.o = Collections.EMPTY_LIST;
        vf0 vf0Var = new vf0();
        uq uqVarT = uq.t(vf0Var, 1);
        char c = 0;
        while (!z) {
            try {
                try {
                    try {
                        int iN = yr0Var.n();
                        if (iN != 0) {
                            if (iN == 8) {
                                this.m |= 1;
                                this.n = yr0Var.k();
                            } else if (iN == 18) {
                                if ((c & 2) != 2) {
                                    this.o = new ArrayList();
                                    c = 2;
                                }
                                this.o.add(yr0Var.g(gv4.r, nw1Var));
                            } else if (!n(yr0Var, uqVarT, nw1Var, iN)) {
                            }
                        }
                        z = true;
                    } catch (IOException e) {
                        zp2 zp2Var = new zp2(e.getMessage());
                        zp2Var.k = this;
                        throw zp2Var;
                    }
                } catch (zp2 e2) {
                    e2.k = this;
                    throw e2;
                }
            } catch (Throwable th) {
                if ((c & 2) == 2) {
                    this.o = Collections.unmodifiableList(this.o);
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
        if ((c & 2) == 2) {
            this.o = Collections.unmodifiableList(this.o);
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
        return r;
    }

    @Override // com.aibrowser.runtime.d1
    public final int b() {
        int i = this.q;
        if (i != -1) {
            return i;
        }
        int iE = (this.m & 1) == 1 ? uq.e(1, this.n) : 0;
        for (int i2 = 0; i2 < this.o.size(); i2++) {
            iE += uq.g(2, (d1) this.o.get(i2));
        }
        int size = this.l.size() + j() + iE;
        this.q = size;
        return size;
    }

    @Override // com.aibrowser.runtime.jo3
    public final boolean c() {
        byte b = this.p;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.o.size(); i++) {
            if (!((gv4) this.o.get(i)).c()) {
                this.p = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.p = (byte) 1;
            return true;
        }
        this.p = (byte) 0;
        return false;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 d() {
        tv4 tv4Var = new tv4();
        tv4Var.p = Collections.EMPTY_LIST;
        return tv4Var;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        tv4 tv4Var = new tv4();
        tv4Var.p = Collections.EMPTY_LIST;
        tv4Var.i(this);
        return tv4Var;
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
        ba1Var.E(200, uqVar);
        uqVar.E(this.l);
    }

    public uv4() {
        this.p = (byte) -1;
        this.q = -1;
        this.l = wf0.k;
    }

    public uv4(tv4 tv4Var) {
        super(tv4Var);
        this.p = (byte) -1;
        this.q = -1;
        this.l = tv4Var.k;
    }
}
