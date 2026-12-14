package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class fl1 extends kq3 implements dh6, hl1, m53 {
    public hl1 A;
    public long B;
    public final k82 y;
    public fl1 z;

    public fl1(gl1 gl1Var, int i) {
        this.y = (i & 2) != 0 ? null : gl1Var;
        this.B = 0L;
    }

    @Override // com.aibrowser.runtime.hl1
    public final void E0(al1 al1Var) {
        gg8.c(this, new f0(al1Var, (byte) 28));
    }

    @Override // com.aibrowser.runtime.hl1
    public final void L(al1 al1Var) {
        hl1 hl1Var = this.A;
        if (hl1Var != null) {
            hl1Var.L(al1Var);
            return;
        }
        fl1 fl1Var = this.z;
        if (fl1Var != null) {
            fl1Var.L(al1Var);
        }
    }

    @Override // com.aibrowser.runtime.hl1
    public final void P0(al1 al1Var) {
        dh6 dh6Var;
        fl1 fl1Var;
        fl1 fl1Var2 = this.z;
        if (fl1Var2 == null || !gg8.d(fl1Var2, ig8.a(al1Var))) {
            if (this.k.x) {
                m15 m15Var = new m15();
                fo2.H(this, new el1(m15Var, this, al1Var, (byte) 0));
                dh6Var = (dh6) m15Var.k;
            } else {
                dh6Var = null;
            }
            fl1Var = (fl1) dh6Var;
        } else {
            fl1Var = fl1Var2;
        }
        if (fl1Var != null && fl1Var2 == null) {
            gg8.b(fl1Var, al1Var);
            hl1 hl1Var = this.A;
            if (hl1Var != null) {
                hl1Var.W(al1Var);
            }
        } else if (fl1Var == null && fl1Var2 != null) {
            hl1 hl1Var2 = this.A;
            if (hl1Var2 != null) {
                gg8.b(hl1Var2, al1Var);
            }
            fl1Var2.W(al1Var);
        } else if (!qp2.o(fl1Var, fl1Var2)) {
            if (fl1Var != null) {
                gg8.b(fl1Var, al1Var);
            }
            if (fl1Var2 != null) {
                fl1Var2.W(al1Var);
            }
        } else if (fl1Var != null) {
            fl1Var.P0(al1Var);
        } else {
            hl1 hl1Var3 = this.A;
            if (hl1Var3 != null) {
                hl1Var3.P0(al1Var);
            }
        }
        this.z = fl1Var;
    }

    @Override // com.aibrowser.runtime.hl1
    public final void W(al1 al1Var) {
        hl1 hl1Var = this.A;
        if (hl1Var != null) {
            hl1Var.W(al1Var);
        }
        fl1 fl1Var = this.z;
        if (fl1Var != null) {
            fl1Var.W(al1Var);
        }
        this.z = null;
    }

    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
        this.A = null;
        this.z = null;
    }

    @Override // com.aibrowser.runtime.m53, com.aibrowser.runtime.dm3
    public final void b(long j) {
        this.B = j;
    }

    @Override // com.aibrowser.runtime.dh6
    public final Object q() {
        return wz7.s;
    }

    @Override // com.aibrowser.runtime.hl1
    public final boolean s0(al1 al1Var) {
        fl1 fl1Var = this.z;
        if (fl1Var != null) {
            return fl1Var.s0(al1Var);
        }
        hl1 hl1Var = this.A;
        if (hl1Var != null) {
            return hl1Var.s0(al1Var);
        }
        return false;
    }

    @Override // com.aibrowser.runtime.hl1
    public final void w(al1 al1Var) {
        hl1 hl1Var = this.A;
        if (hl1Var != null) {
            hl1Var.w(al1Var);
            return;
        }
        fl1 fl1Var = this.z;
        if (fl1Var != null) {
            fl1Var.w(al1Var);
        }
    }
}
