package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class fw3 extends bw3 implements Iterable, az2 {
    public static final /* synthetic */ int q = 0;
    public final iw3 p;

    public fw3(kw3 kw3Var) {
        super(kw3Var);
        this.p = new iw3(this);
    }

    @Override // com.aibrowser.runtime.bw3
    public final aw3 c(kr krVar) {
        aw3 aw3VarC = super.c(krVar);
        iw3 iw3Var = this.p;
        iw3Var.getClass();
        return iw3Var.d(aw3VarC, krVar, false, iw3Var.a);
    }

    public final aw3 e(kr krVar, bw3 bw3Var) {
        return this.p.d(super.c(krVar), krVar, true, bw3Var);
    }

    @Override // com.aibrowser.runtime.bw3
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof fw3) || !super.equals(obj)) {
            return false;
        }
        iw3 iw3Var = this.p;
        int iE = iw3Var.b.e();
        iw3 iw3Var2 = ((fw3) obj).p;
        if (iE != iw3Var2.b.e() || iw3Var.c != iw3Var2.c) {
            return false;
        }
        for (bw3 bw3Var : (sz0) hn5.G(new x0(iw3Var.b, (byte) 3))) {
            if (!bw3Var.equals(qp2.z(iw3Var2.b, bw3Var.l.a))) {
                return false;
            }
        }
        return true;
    }

    public final aw3 f(String str, boolean z, bw3 bw3Var) {
        aw3 aw3VarF;
        iw3 iw3Var = this.p;
        iw3Var.getClass();
        fw3 fw3Var = iw3Var.a;
        aw3 aw3VarA = fw3Var.l.a(str);
        ArrayList arrayList = new ArrayList();
        Iterator it = fw3Var.iterator();
        while (true) {
            hw3 hw3Var = (hw3) it;
            aw3VarF = null;
            if (!hw3Var.hasNext()) {
                break;
            }
            bw3 bw3Var2 = (bw3) hw3Var.next();
            if (!qp2.o(bw3Var2, bw3Var)) {
                if (bw3Var2 instanceof fw3) {
                    aw3VarF = ((fw3) bw3Var2).f(str, false, fw3Var);
                } else {
                    bw3Var2.getClass();
                    aw3VarF = bw3Var2.l.a(str);
                }
            }
            if (aw3VarF != null) {
                arrayList.add(aw3VarF);
            }
        }
        aw3 aw3Var = (aw3) is0.P0(arrayList);
        fw3 fw3Var2 = fw3Var.m;
        if (fw3Var2 != null && z && !fw3Var2.equals(bw3Var)) {
            aw3VarF = fw3Var2.f(str, true, fw3Var);
        }
        return (aw3) is0.P0(ix.I0(new aw3[]{aw3VarA, aw3Var, aw3VarF}));
    }

    @Override // com.aibrowser.runtime.bw3
    public final int hashCode() {
        iw3 iw3Var = this.p;
        int iC = iw3Var.c;
        ax5 ax5Var = iw3Var.b;
        int iE = ax5Var.e();
        for (int i = 0; i < iE; i++) {
            iC = (((iC * 31) + ax5Var.c(i)) * 31) + ((bw3) ax5Var.f(i)).hashCode();
        }
        return iC;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        iw3 iw3Var = this.p;
        iw3Var.getClass();
        return new hw3(iw3Var);
    }

    @Override // com.aibrowser.runtime.bw3
    public final String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        iw3 iw3Var = this.p;
        String str = iw3Var.e;
        iw3Var.getClass();
        bw3 bw3VarB = (str == null || j06.o0(str)) ? null : iw3Var.b(str, true);
        if (bw3VarB == null) {
            bw3VarB = iw3Var.a(iw3Var.c);
        }
        sb.append(" startDestination=");
        if (bw3VarB == null) {
            String str2 = iw3Var.e;
            if (str2 != null) {
                sb.append(str2);
            } else {
                String str3 = iw3Var.d;
                if (str3 != null) {
                    sb.append(str3);
                } else {
                    sb.append("0x" + Integer.toHexString(iw3Var.c));
                }
            }
        } else {
            sb.append("{");
            sb.append(bw3VarB.toString());
            sb.append("}");
        }
        return sb.toString();
    }
}
