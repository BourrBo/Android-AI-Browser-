package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class x03 {
    public static final x03 g = new x03(0, 127);
    public final int a;
    public final Boolean b;
    public final int c;
    public final int d;
    public final Boolean e;
    public final qh3 f;

    public x03(int i, int i2) {
        this(-1, (i2 & 2) != 0 ? null : Boolean.FALSE, (i2 & 4) != 0 ? 0 : 7, (i2 & 8) != 0 ? -1 : i, null, null);
    }

    public final int a() {
        int i = this.d;
        lj2 lj2Var = new lj2(i);
        if (i == -1) {
            lj2Var = null;
        }
        if (lj2Var != null) {
            return lj2Var.a;
        }
        return 1;
    }

    public final boolean b() {
        return this.a == -1 && this.b == null && this.c == 0 && this.d == -1 && this.e == null && this.f == null;
    }

    public final rj2 c(boolean z) {
        int i = this.a;
        w03 w03Var = new w03(i);
        if (i == -1) {
            w03Var = null;
        }
        int i2 = w03Var != null ? w03Var.a : 0;
        Boolean bool = this.b;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        int i3 = this.c;
        y03 y03Var = i3 != 0 ? new y03(i3) : null;
        int i4 = y03Var != null ? y03Var.a : 1;
        int iA = a();
        qh3 qh3Var = this.f;
        if (qh3Var == null) {
            qh3Var = qh3.m;
        }
        return new rj2(z, i2, zBooleanValue, i4, iA, qh3Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x03)) {
            return false;
        }
        x03 x03Var = (x03) obj;
        return this.a == x03Var.a && qp2.o(this.b, x03Var.b) && this.c == x03Var.c && this.d == x03Var.d && qp2.o(this.e, x03Var.e) && qp2.o(this.f, x03Var.f);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Boolean bool = this.b;
        int iB = ps4.b(this.d, ps4.b(this.c, (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31, 31), 961);
        Boolean bool2 = this.e;
        int iHashCode2 = (iB + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        qh3 qh3Var = this.f;
        return iHashCode2 + (qh3Var != null ? qh3Var.k.hashCode() : 0);
    }

    public final String toString() {
        String strA = w03.a(this.a);
        String strA2 = y03.a(this.c);
        String strA3 = lj2.a(this.d);
        StringBuilder sb = new StringBuilder("KeyboardOptions(capitalization=");
        sb.append(strA);
        sb.append(", autoCorrectEnabled=");
        sb.append(this.b);
        sb.append(", keyboardType=");
        l8.o(sb, strA2, ", imeAction=", strA3, ", platformImeOptions=nullshowKeyboardOnFocus=");
        sb.append(this.e);
        sb.append(", hintLocales=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }

    public x03(int i, Boolean bool, int i2, int i3, Boolean bool2, qh3 qh3Var) {
        this.a = i;
        this.b = bool;
        this.c = i2;
        this.d = i3;
        this.e = bool2;
        this.f = qh3Var;
    }
}
