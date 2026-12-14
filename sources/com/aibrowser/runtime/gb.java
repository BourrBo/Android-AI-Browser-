package com.aibrowser.runtime;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gb {
    public final hb a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public hb h;
    public boolean b = true;
    public final HashMap i = new HashMap();

    public gb(hb hbVar) {
        this.a = hbVar;
    }

    public final void a(cb cbVar, int i, qz3 qz3Var) {
        long jB;
        float f = i;
        long jFloatToRawIntBits = ((long) Float.floatToRawIntBits(f)) << 32;
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(f)) & 4294967295L;
        loop0: while (true) {
            jB = jFloatToRawIntBits | jFloatToRawIntBits2;
            do {
                jB = b(qz3Var, jB);
                qz3Var = qz3Var.G;
                qz3Var.getClass();
                if (qz3Var.equals(this.a.i())) {
                    break loop0;
                }
            } while (!c(qz3Var).containsKey(cbVar));
            float fD = d(qz3Var, cbVar);
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(fD);
            long jFloatToRawIntBits4 = Float.floatToRawIntBits(fD);
            jFloatToRawIntBits = jFloatToRawIntBits3 << 32;
            jFloatToRawIntBits2 = jFloatToRawIntBits4 & 4294967295L;
        }
        int iRound = Math.round(cbVar instanceof fg2 ? Float.intBitsToFloat((int) (jB & 4294967295L)) : Float.intBitsToFloat((int) (jB >> 32)));
        HashMap map = this.i;
        if (map.containsKey(cbVar)) {
            int iIntValue = ((Number) il3.S(cbVar, map)).intValue();
            fg2 fg2Var = fb.a;
            iRound = ((Number) cbVar.a.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iRound))).intValue();
        }
        map.put(cbVar, Integer.valueOf(iRound));
    }

    public long b(qz3 qz3Var, long j) {
        n84 n84Var = qz3Var.d0;
        if (n84Var != null) {
            vc2 vc2Var = (vc2) n84Var;
            float[] fArrB = vc2Var.b();
            if (!vc2Var.C) {
                j = tl3.b(j, fArrB);
            }
        }
        return pj6.p0(j, qz3Var.P);
    }

    public Map c(qz3 qz3Var) {
        return qz3Var.A0().c();
    }

    public int d(qz3 qz3Var, cb cbVar) {
        return qz3Var.W(cbVar);
    }

    public final boolean e() {
        return this.c || this.e || this.f || this.g;
    }

    public final boolean f() {
        i();
        return this.h != null;
    }

    public final void g() {
        this.b = true;
        hb hbVar = this.a;
        hb hbVarK = hbVar.k();
        if (hbVarK == null) {
            return;
        }
        if (this.c) {
            hbVarK.U();
        } else if (this.e || this.d) {
            hbVarK.requestLayout();
        }
        if (this.f) {
            hbVar.U();
        }
        if (this.g) {
            hbVar.requestLayout();
        }
        hbVarK.c().g();
    }

    public final void h() {
        HashMap map = this.i;
        map.clear();
        f0 f0Var = new f0(this, (byte) 4);
        hb hbVar = this.a;
        hbVar.d(f0Var);
        map.putAll(c(hbVar.i()));
        this.b = false;
    }

    public final void i() {
        gb gbVarC;
        gb gbVarC2;
        boolean zE = e();
        hb hbVar = this.a;
        if (!zE) {
            hb hbVarK = hbVar.k();
            if (hbVarK == null) {
                return;
            }
            hbVar = hbVarK.c().h;
            if (hbVar == null || !hbVar.c().e()) {
                hb hbVar2 = this.h;
                if (hbVar2 == null || hbVar2.c().e()) {
                    return;
                }
                hb hbVarK2 = hbVar2.k();
                if (hbVarK2 != null && (gbVarC2 = hbVarK2.c()) != null) {
                    gbVarC2.i();
                }
                hb hbVarK3 = hbVar2.k();
                hbVar = (hbVarK3 == null || (gbVarC = hbVarK3.c()) == null) ? null : gbVarC.h;
            }
        }
        this.h = hbVar;
    }
}
