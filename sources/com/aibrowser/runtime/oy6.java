package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class oy6 implements cy1 {
    public final q0 a;
    public final Integer b;
    public final Integer c;
    public final pe4 d;

    public oy6(pe4 pe4Var) {
        xa2 xa2Var = uy6.a;
        Integer numValueOf = Integer.valueOf(pe4Var != pe4.l ? 1 : 4);
        Integer num = pe4Var != pe4.m ? null : 4;
        xa2Var.getClass();
        this.a = xa2Var;
        this.b = numValueOf;
        this.c = num;
        this.d = pe4Var;
    }

    @Override // com.aibrowser.runtime.cy1
    public final ey0 a() {
        int iIntValue = this.b.intValue();
        ey0 ey0Var = new ey0();
        if (iIntValue < 0) {
            lw.e(ps4.i("The minimum number of digits (", iIntValue, ") is negative"));
            return null;
        }
        if (iIntValue <= 9) {
            return this.c != null ? new ey0() : ey0Var;
        }
        lw.e(ps4.i("The minimum number of digits (", iIntValue, ") exceeds the length of an Int"));
        return null;
    }

    @Override // com.aibrowser.runtime.cy1
    public final qi4 b() {
        q0 q0Var = this.a;
        pu4 pu4VarA = q0Var.a();
        String strC = q0Var.c();
        pu4VarA.getClass();
        strC.getClass();
        Integer num = this.b;
        Integer num2 = this.c;
        ArrayList arrayListY = qp2.Y(yk7.a(num, null, num2, pu4VarA, strC, true));
        arrayListY.add(yk7.a(num, 4, num2, pu4VarA, strC, false));
        List listW = qp2.W(new ym4("+"), new n14(qp2.V(new in6(5, null, pu4VarA, strC, false))));
        lq1 lq1Var = lq1.k;
        arrayListY.add(new qi4(listW, lq1Var));
        return new qi4(lq1Var, arrayListY);
    }

    @Override // com.aibrowser.runtime.cy1
    public final q0 c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oy6) {
            return this.d == ((oy6) obj).d;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.d.hashCode() * 31);
    }
}
