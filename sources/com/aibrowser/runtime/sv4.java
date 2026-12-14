package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sv4 extends qa2 {
    public static final sv4 t;
    public static final ix2 u = new ix2((byte) 12);
    public final wf0 k;
    public int l;
    public qv4 m;
    public List n;
    public xv4 o;
    public rv4 p;
    public pv4 q;
    public byte r;
    public int s;

    static {
        sv4 sv4Var = new sv4();
        t = sv4Var;
        sv4Var.m = qv4.RETURNS_CONSTANT;
        sv4Var.n = Collections.EMPTY_LIST;
        sv4Var.o = xv4.v;
        sv4Var.p = rv4.AT_MOST_ONCE;
        sv4Var.q = pv4.CONCLUSION_CONDITION;
    }

    public sv4(yr0 yr0Var, nw1 nw1Var) {
        this.r = (byte) -1;
        this.s = -1;
        qv4 qv4Var = qv4.RETURNS_CONSTANT;
        this.m = qv4Var;
        this.n = Collections.EMPTY_LIST;
        this.o = xv4.v;
        rv4 rv4Var = rv4.AT_MOST_ONCE;
        this.p = rv4Var;
        pv4 pv4Var = pv4.CONCLUSION_CONDITION;
        this.q = pv4Var;
        vf0 vf0Var = new vf0();
        uq uqVarT = uq.t(vf0Var, 1);
        boolean z = false;
        char c = 0;
        while (!z) {
            try {
                try {
                    int iN = yr0Var.n();
                    if (iN != 0) {
                        pv4 pv4Var2 = null;
                        qv4 qv4Var2 = null;
                        vv4 vv4VarH = null;
                        rv4 rv4Var2 = null;
                        if (iN == 8) {
                            int iK = yr0Var.k();
                            if (iK == 0) {
                                qv4Var2 = qv4Var;
                            } else if (iK == 1) {
                                qv4Var2 = qv4.CALLS;
                            } else if (iK == 2) {
                                qv4Var2 = qv4.RETURNS_NOT_NULL;
                            } else if (iK == 3) {
                                qv4Var2 = qv4.RETURNS_RESULT_OF;
                            }
                            if (qv4Var2 == null) {
                                uqVarT.I(iN);
                                uqVarT.I(iK);
                            } else {
                                this.l |= 1;
                                this.m = qv4Var2;
                            }
                        } else if (iN == 18) {
                            int i = (c == true ? 1 : 0) & 2;
                            c = c;
                            if (i != 2) {
                                this.n = new ArrayList();
                                c = 2;
                            }
                            this.n.add(yr0Var.g(xv4.w, nw1Var));
                        } else if (iN == 26) {
                            if ((this.l & 2) == 2) {
                                xv4 xv4Var = this.o;
                                xv4Var.getClass();
                                vv4VarH = vv4.h();
                                vv4VarH.i(xv4Var);
                            }
                            xv4 xv4Var2 = (xv4) yr0Var.g(xv4.w, nw1Var);
                            this.o = xv4Var2;
                            if (vv4VarH != null) {
                                vv4VarH.i(xv4Var2);
                                this.o = vv4VarH.g();
                            }
                            this.l |= 2;
                        } else if (iN == 32) {
                            int iK2 = yr0Var.k();
                            if (iK2 == 0) {
                                rv4Var2 = rv4Var;
                            } else if (iK2 == 1) {
                                rv4Var2 = rv4.EXACTLY_ONCE;
                            } else if (iK2 == 2) {
                                rv4Var2 = rv4.AT_LEAST_ONCE;
                            }
                            if (rv4Var2 == null) {
                                uqVarT.I(iN);
                                uqVarT.I(iK2);
                            } else {
                                this.l |= 4;
                                this.p = rv4Var2;
                            }
                        } else if (iN == 40) {
                            int iK3 = yr0Var.k();
                            if (iK3 == 0) {
                                pv4Var2 = pv4Var;
                            } else if (iK3 == 1) {
                                pv4Var2 = pv4.RETURNS_CONDITION;
                            } else if (iK3 == 2) {
                                pv4Var2 = pv4.HOLDSIN_CONDITION;
                            }
                            if (pv4Var2 == null) {
                                uqVarT.I(iN);
                                uqVarT.I(iK3);
                            } else {
                                this.l |= 8;
                                this.q = pv4Var2;
                            }
                        } else if (!yr0Var.q(iN, uqVarT)) {
                        }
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
                if (((c == true ? 1 : 0) & 2) == 2) {
                    this.n = Collections.unmodifiableList(this.n);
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
        if (((c == true ? 1 : 0) & 2) == 2) {
            this.n = Collections.unmodifiableList(this.n);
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
        int i = this.s;
        if (i != -1) {
            return i;
        }
        int iD = (this.l & 1) == 1 ? uq.d(1, this.m.k) : 0;
        for (int i2 = 0; i2 < this.n.size(); i2++) {
            iD += uq.g(2, (d1) this.n.get(i2));
        }
        if ((this.l & 2) == 2) {
            iD += uq.g(3, this.o);
        }
        if ((this.l & 4) == 4) {
            iD += uq.d(4, this.p.k);
        }
        if ((this.l & 8) == 8) {
            iD += uq.d(5, this.q.k);
        }
        int size = this.k.size() + iD;
        this.s = size;
        return size;
    }

    @Override // com.aibrowser.runtime.jo3
    public final boolean c() {
        byte b = this.r;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.n.size(); i++) {
            if (!((xv4) this.n.get(i)).c()) {
                this.r = (byte) 0;
                return false;
            }
        }
        if ((this.l & 2) != 2 || this.o.c()) {
            this.r = (byte) 1;
            return true;
        }
        this.r = (byte) 0;
        return false;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 d() {
        return mx2.k();
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        mx2 mx2VarK = mx2.k();
        mx2VarK.n(this);
        return mx2VarK;
    }

    @Override // com.aibrowser.runtime.d1
    public final void f(uq uqVar) throws IOException {
        b();
        if ((this.l & 1) == 1) {
            uqVar.y(1, this.m.k);
        }
        for (int i = 0; i < this.n.size(); i++) {
            uqVar.B(2, (d1) this.n.get(i));
        }
        if ((this.l & 2) == 2) {
            uqVar.B(3, this.o);
        }
        if ((this.l & 4) == 4) {
            uqVar.y(4, this.p.k);
        }
        if ((this.l & 8) == 8) {
            uqVar.y(5, this.q.k);
        }
        uqVar.E(this.k);
    }

    public sv4() {
        this.r = (byte) -1;
        this.s = -1;
        this.k = wf0.k;
    }

    public sv4(mx2 mx2Var) {
        this.r = (byte) -1;
        this.s = -1;
        this.k = mx2Var.k;
    }
}
