package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yy4 extends k02 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yy4(zr5 zr5Var, zr5 zr5Var2) {
        super(zr5Var, zr5Var2);
        zr5Var.getClass();
        zr5Var2.getClass();
        u43.a.b(zr5Var, zr5Var2);
    }

    public static final ArrayList x0(mf1 mf1Var, s43 s43Var) throws IOException {
        List<zj6> listM0 = s43Var.m0();
        ArrayList arrayList = new ArrayList(js0.p0(listM0, 10));
        for (zj6 zj6Var : listM0) {
            zj6Var.getClass();
            StringBuilder sb = new StringBuilder();
            is0.K0(qp2.V(zj6Var), sb, ", ", null, null, new kf1(mf1Var, (byte) 0), 60);
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    public static final String y0(String str, String str2) {
        if (!j06.g0(str, '<')) {
            return str;
        }
        return j06.G0(str, '<') + '<' + str2 + '>' + j06.E0('>', str, str);
    }

    @Override // com.aibrowser.runtime.k02, com.aibrowser.runtime.s43
    public final um3 J() {
        pq0 pq0VarA = o0().A();
        uq3 uq3Var = pq0VarA instanceof uq3 ? (uq3) pq0VarA : null;
        if (uq3Var == null) {
            zu3.s("Incorrect classifier: ", o0().A());
            return null;
        }
        um3 um3VarK0 = uq3Var.k0(new xy4());
        um3VarK0.getClass();
        return um3VarK0;
    }

    @Override // com.aibrowser.runtime.s43
    public final s43 q0(x43 x43Var) {
        zr5 zr5Var = this.l;
        zr5Var.getClass();
        zr5 zr5Var2 = this.m;
        zr5Var2.getClass();
        return new yy4(zr5Var, zr5Var2);
    }

    @Override // com.aibrowser.runtime.pn6
    public final pn6 s0(boolean z) {
        return new yy4(this.l.s0(z), this.m.s0(z));
    }

    @Override // com.aibrowser.runtime.pn6
    /* JADX INFO: renamed from: t0 */
    public final pn6 q0(x43 x43Var) {
        zr5 zr5Var = this.l;
        zr5Var.getClass();
        zr5 zr5Var2 = this.m;
        zr5Var2.getClass();
        return new yy4(zr5Var, zr5Var2);
    }

    @Override // com.aibrowser.runtime.pn6
    public final pn6 u0(ui6 ui6Var) {
        ui6Var.getClass();
        return new yy4(this.l.u0(ui6Var), this.m.u0(ui6Var));
    }

    @Override // com.aibrowser.runtime.k02
    public final zr5 v0() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.k02
    public final String w0(mf1 mf1Var, mf1 mf1Var2) throws IOException {
        zr5 zr5Var = this.l;
        String strP = mf1Var.P(zr5Var);
        zr5 zr5Var2 = this.m;
        String strP2 = mf1Var.P(zr5Var2);
        if (mf1Var2.a.p()) {
            return "raw (" + strP + ".." + strP2 + ')';
        }
        if (zr5Var2.m0().isEmpty()) {
            return mf1Var.w(strP, strP2, u98.e(this));
        }
        ArrayList arrayListX0 = x0(mf1Var, zr5Var);
        ArrayList arrayListX1 = x0(mf1Var, zr5Var2);
        String strL0 = is0.L0(arrayListX0, ", ", null, null, hb3.s, 30);
        ArrayList arrayListP1 = is0.p1(arrayListX0, arrayListX1);
        if (!arrayListP1.isEmpty()) {
            Iterator it = arrayListP1.iterator();
            while (true) {
                if (!it.hasNext()) {
                    strP2 = y0(strP2, strL0);
                    break;
                }
                gh4 gh4Var = (gh4) it.next();
                String str = (String) gh4Var.k;
                String str2 = (String) gh4Var.l;
                if (!qp2.o(str, j06.w0("out ", str2)) && !str2.equals("*")) {
                    break;
                }
            }
        } else {
            strP2 = y0(strP2, strL0);
            break;
        }
        String strY0 = y0(strP, strL0);
        return strY0.equals(strP2) ? strY0 : mf1Var.w(strY0, strP2, u98.e(this));
    }
}
