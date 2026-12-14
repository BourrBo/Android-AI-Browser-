package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mw4 extends qa2 {
    public static final mw4 o;
    public static final ix2 p = new ix2((byte) 21);
    public final wf0 k;
    public cc3 l;
    public byte m;
    public int n;

    static {
        mw4 mw4Var = new mw4();
        o = mw4Var;
        mw4Var.l = bc3.l;
    }

    public mw4(yr0 yr0Var) {
        this.m = (byte) -1;
        this.n = -1;
        this.l = bc3.l;
        vf0 vf0Var = new vf0();
        uq uqVarT = uq.t(vf0Var, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                try {
                    try {
                        int iN = yr0Var.n();
                        if (iN != 0) {
                            if (iN == 10) {
                                eg3 eg3VarF = yr0Var.f();
                                if (!z2) {
                                    this.l = new bc3();
                                    z2 = true;
                                }
                                this.l.x(eg3VarF);
                            } else if (!yr0Var.q(iN, uqVarT)) {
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
                if (z2) {
                    this.l = this.l.T();
                }
                try {
                    uqVarT.x();
                } catch (IOException unused) {
                } finally {
                    this.k = vf0Var.d();
                }
                throw th;
            }
        }
        if (z2) {
            this.l = this.l.T();
        }
        try {
            uqVarT.x();
        } catch (IOException unused2) {
        } finally {
            this.k = vf0Var.d();
        }
    }

    @Override // com.aibrowser.runtime.d1
    public final int b() {
        int i = this.n;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        int size = 0;
        while (true) {
            int size2 = this.l.size();
            cc3 cc3Var = this.l;
            if (i2 >= size2) {
                int size3 = this.k.size() + cc3Var.size() + size;
                this.n = size3;
                return size3;
            }
            wf0 wf0VarL = cc3Var.L(i2);
            size += wf0VarL.size() + uq.i(wf0VarL.size());
            i2++;
        }
    }

    @Override // com.aibrowser.runtime.jo3
    public final boolean c() {
        byte b = this.m;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        this.m = (byte) 1;
        return true;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 d() {
        nv4 nv4Var = new nv4((byte) 3);
        nv4Var.n = bc3.l;
        return nv4Var;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        nv4 nv4Var = new nv4((byte) 3);
        nv4Var.n = bc3.l;
        nv4Var.o(this);
        return nv4Var;
    }

    @Override // com.aibrowser.runtime.d1
    public final void f(uq uqVar) throws IOException {
        b();
        for (int i = 0; i < this.l.size(); i++) {
            wf0 wf0VarL = this.l.L(i);
            uqVar.K(1, 2);
            uqVar.I(wf0VarL.size());
            uqVar.E(wf0VarL);
        }
        uqVar.E(this.k);
    }

    public mw4() {
        this.m = (byte) -1;
        this.n = -1;
        this.k = wf0.k;
    }

    public mw4(nv4 nv4Var) {
        this.m = (byte) -1;
        this.n = -1;
        this.k = nv4Var.k;
    }
}
