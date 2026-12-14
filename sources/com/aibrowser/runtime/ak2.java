package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ak2 implements rd6, s11 {
    public Integer a;
    public Integer b;
    public jb c;
    public Integer d;
    public Integer e;
    public Integer f;

    public ak2(Integer num, Integer num2, jb jbVar, Integer num3, Integer num4, Integer num5) {
        this.a = num;
        this.b = num2;
        this.c = jbVar;
        this.d = num3;
        this.e = num4;
        this.f = num5;
    }

    @Override // com.aibrowser.runtime.rd6
    public final void B(Integer num) {
        this.a = num;
    }

    @Override // com.aibrowser.runtime.rd6
    public final Integer C() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.rd6
    public final Integer D() {
        return this.e;
    }

    @Override // com.aibrowser.runtime.rd6
    public final void F(Integer num) {
        this.e = num;
    }

    @Override // com.aibrowser.runtime.s11
    public final Object a() {
        return new ak2(this.a, this.b, this.c, this.d, this.e, this.f);
    }

    @Override // com.aibrowser.runtime.rd6
    public final jb b() {
        return this.c;
    }

    @Override // com.aibrowser.runtime.rd6
    public final void c(jb jbVar) {
        this.c = jbVar;
    }

    public final jh3 d() {
        int iIntValue;
        int iIntValue2;
        Integer num = this.a;
        Integer num2 = this.b;
        jb jbVar = jb.k;
        Integer numValueOf = null;
        if (num != null) {
            iIntValue = num.intValue();
            if (num2 != null && ((iIntValue + 11) % 12) + 1 != (iIntValue2 = num2.intValue())) {
                lw.e(ps4.g(iIntValue, iIntValue2, "Inconsistent hour and hour-of-am-pm: hour is ", ", but hour-of-am-pm is "));
                return null;
            }
            jb jbVar2 = this.c;
            if (jbVar2 != null) {
                if ((jbVar2 == jbVar) != (iIntValue >= 12)) {
                    lw.g("Inconsistent hour and the AM/PM marker: hour is ", iIntValue, ", but the AM/PM marker is ", jbVar2);
                    return null;
                }
            }
        } else {
            if (num2 != null) {
                int iIntValue3 = num2.intValue();
                jb jbVar3 = this.c;
                if (jbVar3 != null) {
                    if (iIntValue3 == 12) {
                        iIntValue3 = 0;
                    }
                    numValueOf = Integer.valueOf(iIntValue3 + (jbVar3 != jbVar ? 0 : 12));
                }
            }
            if (numValueOf == null) {
                throw new h81("Incomplete time: missing hour");
            }
            iIntValue = numValueOf.intValue();
        }
        Integer num3 = this.d;
        wy6.a("minute", num3);
        int iIntValue4 = num3.intValue();
        Integer num4 = this.e;
        int iIntValue5 = num4 != null ? num4.intValue() : 0;
        Integer num5 = this.f;
        return new jh3(iIntValue, iIntValue4, iIntValue5, num5 != null ? num5.intValue() : 0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ak2)) {
            return false;
        }
        ak2 ak2Var = (ak2) obj;
        return qp2.o(this.a, ak2Var.a) && qp2.o(this.b, ak2Var.b) && this.c == ak2Var.c && qp2.o(this.d, ak2Var.d) && qp2.o(this.e, ak2Var.e) && qp2.o(this.f, ak2Var.f);
    }

    @Override // com.aibrowser.runtime.rd6
    public final void f(Integer num) {
        this.b = num;
    }

    @Override // com.aibrowser.runtime.rd6
    public final void g(Integer num) {
        this.f = num;
    }

    public final int hashCode() {
        Integer num = this.a;
        int iIntValue = (num != null ? num.intValue() : 0) * 31;
        Integer num2 = this.b;
        int iIntValue2 = ((num2 != null ? num2.intValue() : 0) * 31) + iIntValue;
        jb jbVar = this.c;
        int iHashCode = ((jbVar != null ? jbVar.hashCode() : 0) * 31) + iIntValue2;
        Integer num3 = this.d;
        int iIntValue3 = ((num3 != null ? num3.intValue() : 0) * 31) + iHashCode;
        Integer num4 = this.e;
        int iIntValue4 = ((num4 != null ? num4.intValue() : 0) * 31) + iIntValue3;
        Integer num5 = this.f;
        return iIntValue4 + (num5 != null ? num5.intValue() : 0);
    }

    @Override // com.aibrowser.runtime.rd6
    public final Integer i() {
        return this.d;
    }

    @Override // com.aibrowser.runtime.rd6
    public final void l(Integer num) {
        this.d = num;
    }

    @Override // com.aibrowser.runtime.rd6
    public final Integer p() {
        return this.f;
    }

    @Override // com.aibrowser.runtime.rd6
    public final Integer s() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    public final String toString() {
        String strU0;
        StringBuilder sb = new StringBuilder();
        Object obj = this.a;
        if (obj == null) {
            obj = "??";
        }
        sb.append(obj);
        sb.append(':');
        Object obj2 = this.d;
        if (obj2 == null) {
            obj2 = "??";
        }
        sb.append(obj2);
        sb.append(':');
        Integer num = this.e;
        sb.append(num != null ? num : "??");
        sb.append('.');
        Integer num2 = this.f;
        if (num2 != null) {
            String strValueOf = String.valueOf(num2.intValue());
            strU0 = j06.u0(9 - strValueOf.length(), strValueOf);
            if (strU0 == null) {
                strU0 = "???";
            }
        } else {
            strU0 = "???";
        }
        sb.append(strU0);
        return sb.toString();
    }

    public /* synthetic */ ak2() {
        this(null, null, null, null, null, null);
    }
}
