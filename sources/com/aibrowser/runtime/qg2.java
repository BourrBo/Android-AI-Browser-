package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qg2 extends kq3 implements dh6, ep4, ux0 {
    public boolean A;
    public zk1 y;
    public mh z;

    public qg2(mh mhVar, zk1 zk1Var) {
        this.y = zk1Var;
        this.z = mhVar;
    }

    @Override // com.aibrowser.runtime.ep4
    public final void J() {
        i1();
    }

    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
        i1();
    }

    public final void e1() {
        mh mhVar;
        m15 m15Var = new m15();
        fo2.F(this, new vm0(m15Var));
        qg2 qg2Var = (qg2) m15Var.k;
        if (qg2Var == null || (mhVar = qg2Var.z) == null) {
            mhVar = this.z;
        }
        f1(mhVar);
    }

    public void f1(yo4 yo4Var) {
        zo4 zo4Var = (zo4) t60.s(this, ay0.w);
        if (zo4Var != null) {
            ((od) zo4Var).a = yo4Var;
        }
    }

    public final void g1() {
        i15 i15Var = new i15();
        i15Var.k = true;
        fo2.H(this, new pg2(i15Var, (byte) 0));
        if (i15Var.k) {
            e1();
        }
    }

    public boolean h1(int i) {
        return (i == 3 || i == 4) ? false : true;
    }

    public final void i1() {
        if (this.A) {
            this.A = false;
            if (this.x) {
                m15 m15Var = new m15();
                fo2.F(this, new cd(m15Var, (byte) 2));
                qg2 qg2Var = (qg2) m15Var.k;
                if (qg2Var != null) {
                    qg2Var.e1();
                } else {
                    f1(null);
                }
            }
        }
    }

    @Override // com.aibrowser.runtime.ep4
    public final void q0(to4 to4Var, uo4 uo4Var, long j) {
        if (uo4Var == uo4.l) {
            List list = to4Var.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (h1(((ap4) list.get(i)).i)) {
                    int i2 = to4Var.f;
                    if (i2 == 4) {
                        this.A = true;
                        g1();
                        return;
                    } else {
                        if (i2 == 5) {
                            i1();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    @Override // com.aibrowser.runtime.ep4
    public final long s() {
        zk1 zk1Var = this.y;
        if (zk1Var != null) {
            return zk1Var.a(t60.Q(this).I);
        }
        int i = jf6.b;
        return n88.a();
    }
}
