package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wz0 implements st5, w53 {
    public long k;
    public ArrayList l;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.aibrowser.runtime.st5
    public final Object a(g11 g11Var) throws Throwable {
        vz0 vz0Var;
        m15 m15Var;
        Throwable th;
        wh1 uh1Var;
        if (g11Var instanceof vz0) {
            vz0Var = (vz0) g11Var;
            int i = vz0Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                vz0Var.n = i - Integer.MIN_VALUE;
            } else {
                vz0Var = new vz0(this, (h11) g11Var);
            }
        } else {
            vz0Var = new vz0(this, (h11) g11Var);
        }
        Object obj = vz0Var.l;
        int i2 = vz0Var.n;
        if (i2 == 0) {
            et2.M(obj);
            if (tz0.k(this.k)) {
                m15 m15Var2 = new m15();
                try {
                    vz0Var.k = m15Var2;
                    vz0Var.n = 1;
                    jl0 jl0Var = new jl0(1, vp2.n(vz0Var));
                    jl0Var.t();
                    m15Var2.k = jl0Var;
                    this.l.add(jl0Var);
                    Object objP = jl0Var.p();
                    e31 e31Var = e31.k;
                    if (objP == e31Var) {
                        return e31Var;
                    }
                    m15Var = m15Var2;
                    ArrayList arrayList = this.l;
                    Object obj2 = m15Var.k;
                    pj6.P(arrayList);
                    arrayList.remove(obj2);
                } catch (Throwable th2) {
                    m15Var = m15Var2;
                    th = th2;
                    ArrayList arrayList2 = this.l;
                    Object obj3 = m15Var.k;
                    pj6.P(arrayList2);
                    arrayList2.remove(obj3);
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            m15Var = vz0Var.k;
            try {
                et2.M(obj);
                ArrayList arrayList3 = this.l;
                Object obj4 = m15Var.k;
                pj6.P(arrayList3);
                arrayList3.remove(obj4);
            } catch (Throwable th3) {
                th = th3;
                ArrayList arrayList4 = this.l;
                Object obj5 = m15Var.k;
                pj6.P(arrayList4);
                arrayList4.remove(obj5);
                throw th;
            }
        }
        long j = this.k;
        int iH = tz0.h(j);
        wh1 uh1Var2 = vh1.a;
        if (iH != Integer.MAX_VALUE) {
            uh1.a(iH);
            uh1Var = new uh1(iH);
        } else {
            uh1Var = uh1Var2;
        }
        int iG = tz0.g(j);
        if (iG != Integer.MAX_VALUE) {
            uh1.a(iG);
            uh1Var2 = new uh1(iG);
        }
        return new jt5(uh1Var, uh1Var2);
    }

    public final void b(long j) {
        this.k = j;
        if (tz0.k(j)) {
            return;
        }
        ArrayList arrayList = this.l;
        if (arrayList.isEmpty()) {
            return;
        }
        this.l = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((g11) it.next()).resumeWith(nm6.a);
        }
    }

    @Override // com.aibrowser.runtime.w53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        b(j);
        um4 um4VarF = vl3Var.F(j);
        return cm3Var.Z(um4VarF.k, um4VarF.l, mq1.k, new l0(um4VarF, (byte) 3));
    }
}
