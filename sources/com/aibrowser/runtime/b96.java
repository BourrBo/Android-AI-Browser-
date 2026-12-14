package com.aibrowser.runtime;

import android.icu.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class b96 implements uy5, bz5 {
    public fr2 m;
    public final hi4 k = new hi4(null, a96.f);
    public final hi4 l = new hi4(null, z86.g);
    public y86 n = new y86();

    @Override // com.aibrowser.runtime.bz5
    public final dz5 a() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.bz5
    public final void b(dz5 dz5Var) {
        this.n = (y86) dz5Var;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0243  */
    public final pb6 d(a96 a96Var, z86 z86Var) {
        ArrayList arrayList;
        pb6 pb6Var;
        pb6 pb6Var2;
        pb6 pb6Var3;
        pb6 pb6Var4;
        ph3 ph3Var;
        CharSequence charSequence;
        jc6 jc6Var;
        Object objG;
        l76 l76VarD = a96Var.a.d();
        List listT = l76VarD.k;
        za6 za6Var = l76VarD.l;
        if (za6Var != null) {
            kc6 kc6Var = za6Var.a;
            arrayList = new ArrayList();
            qn2 qn2Var = kc6Var.b;
            if (qn2Var.d != qn2Var.e) {
                int i = 4;
                while (true) {
                    kt3 kt3Var = qn2Var.b;
                    if (i >= kt3Var.b) {
                        break;
                    }
                    if (!ql8.c(kt3Var.c(i)) && (objG = qn2Var.a.g(i / 4)) != null) {
                        long jN = qn2Var.n(i);
                        int iD = ql8.d(jN);
                        if (iD > kc6Var.c) {
                            iD -= kc6Var.c();
                        }
                        int iC = (int) (jN & 2147483647L);
                        if (iC > kc6Var.c) {
                            iC -= kc6Var.c();
                        }
                        arrayList.add(new zm(iD, iC, objG));
                    }
                    i += 4;
                }
            }
        } else {
            arrayList = null;
        }
        if ((listT == null || listT.isEmpty()) && (arrayList == null || arrayList.isEmpty())) {
            listT = null;
        } else if (listT == null || listT.isEmpty()) {
            listT = arrayList;
        } else if (arrayList != null && !arrayList.isEmpty()) {
            df3 df3VarF = qp2.F();
            df3VarF.addAll(listT);
            df3VarF.addAll(arrayList);
            listT = qp2.t(df3VarF);
        }
        y86 y86Var = (y86) sv5.f(this.n);
        pb6 pb6Var5 = y86Var.n;
        if (pb6Var5 != null && (charSequence = y86Var.c) != null && q06.R(charSequence, l76VarD) && qp2.o(y86Var.d, listT) && qp2.o(y86Var.e, l76VarD.o) && y86Var.g == a96Var.c && y86Var.h == a96Var.d && y86Var.k == z86Var.b && y86Var.i == z86Var.a.a() && y86Var.j == z86Var.a.e0() && tz0.b(y86Var.m, z86Var.d) && qp2.o(y86Var.l, z86Var.c) && !pb6Var5.b.a.a()) {
            jc6 jc6Var2 = y86Var.f;
            boolean zC = jc6Var2 != null ? jc6Var2.c(a96Var.b) : false;
            jc6 jc6Var3 = y86Var.f;
            boolean z = jc6Var3 != null && (jc6Var3 == (jc6Var = a96Var.b) || jc6Var3.a.b(jc6Var.a));
            if (zC && z) {
                return pb6Var5;
            }
            if (zC) {
                ob6 ob6Var = pb6Var5.a;
                return new pb6(new ob6(ob6Var.a, a96Var.b, ob6Var.c, ob6Var.d, ob6Var.e, ob6Var.f, ob6Var.g, ob6Var.h, ob6Var.i, ob6Var.j), pb6Var5.b, pb6Var5.c);
            }
        }
        lq1 lq1Var = lq1.k;
        fr2 fr2Var = this.m;
        if (fr2Var == null) {
            fr2Var = new fr2(z86Var.c, z86Var.a, z86Var.b);
            this.m = fr2Var;
        }
        boolean z2 = a96Var.e;
        jc6 jc6VarD = a96Var.b;
        if (z2) {
            qh3 qh3Var = jc6VarD.a.k;
            if (qh3Var == null || (ph3Var = (ph3) qh3Var.k.get(0)) == null) {
                ph3Var = (ph3) vn4.a.w().k.get(0);
            }
            byte directionality = Character.getDirectionality(Character.codePointAt(DecimalFormatSymbols.getInstance(ph3Var.a).getDigitStrings()[0], 0));
            jc6VarD = jc6VarD.d(new jc6(0L, 0L, null, 0L, 0, (directionality == 1 || directionality == 2) ? 2 : 1, 0L, 16711679));
        }
        jc6 jc6Var4 = jc6VarD;
        an anVar = new an(l76VarD.m.toString(), listT == null ? lq1Var : listT);
        boolean z3 = a96Var.d;
        int iH = Integer.MAX_VALUE;
        int i2 = a96Var.c ? 1 : Integer.MAX_VALUE;
        long j = z86Var.d;
        p53 p53Var = z86Var.b;
        cm3 cm3Var = z86Var.a;
        g42 g42Var = z86Var.c;
        os5 os5Var = (os5) fr2Var.l;
        ob6 ob6Var2 = new ob6(anVar, jc6Var4, lq1Var, i2, z3, 1, cm3Var, p53Var, g42Var, j);
        int i3 = i2;
        if (os5Var != null) {
            ej0 ej0Var = new ej0(ob6Var2);
            rj3 rj3Var = (rj3) os5Var.a;
            if (rj3Var != null) {
                pb6Var3 = (pb6) rj3Var.c(ej0Var);
            } else {
                if (qp2.o((ej0) os5Var.b, ej0Var)) {
                    pb6Var3 = (pb6) os5Var.c;
                } else {
                    pb6Var4 = null;
                }
                pb6Var = pb6Var4;
            }
            if (pb6Var3 == null || pb6Var3.b.a.a()) {
                pb6Var4 = null;
            } else {
                pb6Var4 = pb6Var3;
            }
            pb6Var = pb6Var4;
        } else {
            pb6Var = null;
        }
        if (pb6Var != null) {
            hs3 hs3Var = pb6Var.b;
            pb6Var2 = new pb6(ob6Var2, pb6Var.b, uz0.d(j, (((long) ((int) Math.ceil(hs3Var.e))) & 4294967295L) | (((long) ((int) Math.ceil(hs3Var.d))) << 32)));
        } else {
            s00 s00Var = new s00(anVar, cm3Var, g42Var, ip2.H(jc6Var4, p53Var), lq1Var, z3);
            int iJ = tz0.j(j);
            if (z3 && tz0.d(j)) {
                iH = tz0.h(j);
            }
            int iO = iH;
            if (iJ != iO) {
                iO = et2.o((int) Math.ceil(s00Var.c()), iJ, iO);
            }
            hs3 hs3Var2 = new hs3(s00Var, rl3.G(0, iO, 0, tz0.g(j)), i3, 1);
            pb6 pb6Var6 = new pb6(ob6Var2, hs3Var2, uz0.d(j, (((long) ((int) Math.ceil(hs3Var2.e))) & 4294967295L) | (((long) ((int) Math.ceil(hs3Var2.d))) << 32)));
            if (os5Var != null) {
                rj3 rj3Var2 = (rj3) os5Var.a;
                if (rj3Var2 != null) {
                    rj3Var2.d(new ej0(ob6Var2), pb6Var6);
                } else {
                    os5Var.b = new ej0(ob6Var2);
                    os5Var.c = pb6Var6;
                }
            }
            pb6Var2 = pb6Var6;
        }
        if (!pb6Var2.equals(pb6Var5)) {
            jv5 jv5VarH = sv5.h();
            if (!jv5VarH.f()) {
                y86 y86Var2 = this.n;
                synchronized (sv5.c) {
                    y86 y86Var3 = (y86) sv5.w(y86Var2, this, jv5VarH);
                    y86Var3.c = l76VarD;
                    y86Var3.d = listT;
                    y86Var3.e = l76VarD.o;
                    y86Var3.g = a96Var.c;
                    y86Var3.h = a96Var.d;
                    y86Var3.f = a96Var.b;
                    y86Var3.k = z86Var.b;
                    y86Var3.i = z86Var.e;
                    y86Var3.j = z86Var.f;
                    y86Var3.m = z86Var.d;
                    y86Var3.l = z86Var.c;
                    y86Var3.n = pb6Var2;
                }
                sv5.l(jv5VarH, this);
                return pb6Var2;
            }
        }
        return pb6Var2;
    }

    @Override // com.aibrowser.runtime.uy5
    public final Object getValue() {
        z86 z86Var;
        a96 a96Var = (a96) this.k.getValue();
        if (a96Var == null || (z86Var = (z86) this.l.getValue()) == null) {
            return null;
        }
        return d(a96Var, z86Var);
    }

    @Override // com.aibrowser.runtime.bz5
    public final dz5 e(dz5 dz5Var, dz5 dz5Var2, dz5 dz5Var3) {
        return dz5Var3;
    }
}
