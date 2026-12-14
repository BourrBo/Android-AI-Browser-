package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qv2 {
    public final s45 a;
    public final s45 b;
    public final Map c = mq1.k;
    public final boolean d;

    public qv2(s45 s45Var, s45 s45Var2) {
        this.a = s45Var;
        this.b = s45Var2;
        new o36(new d2(this, (byte) 27));
        s45 s45Var3 = s45.IGNORE;
        this.d = s45Var == s45Var3 && s45Var2 == s45Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qv2)) {
            return false;
        }
        qv2 qv2Var = (qv2) obj;
        return this.a == qv2Var.a && this.b == qv2Var.b && this.c.equals(qv2Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        s45 s45Var = this.b;
        return this.c.hashCode() + ((iHashCode + (s45Var == null ? 0 : s45Var.hashCode())) * 31);
    }

    public final String toString() {
        return "Jsr305Settings(globalLevel=" + this.a + ", migrationLevel=" + this.b + ", userDefinedLevelForSpecificAnnotation=" + this.c + ')';
    }
}
