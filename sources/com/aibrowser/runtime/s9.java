package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class s9 {
    public final m9 a;
    public final String b;
    public final List c;
    public final o9 d;
    public final String e;

    public s9(m9 m9Var, String str, List list, o9 o9Var, String str2, int i) {
        list = (i & 4) != 0 ? lq1.k : list;
        o9Var = (i & 8) != 0 ? null : o9Var;
        str2 = (i & 16) != 0 ? null : str2;
        m9Var.getClass();
        str.getClass();
        list.getClass();
        this.a = m9Var;
        this.b = str;
        this.c = list;
        this.d = o9Var;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s9)) {
            return false;
        }
        s9 s9Var = (s9) obj;
        return this.a == s9Var.a && qp2.o(this.b, s9Var.b) && this.c.equals(s9Var.c) && qp2.o(this.d, s9Var.d) && qp2.o(this.e, s9Var.e);
    }

    public final int hashCode() {
        int iE = gt2.e(ps4.c(this.a.hashCode() * 31, this.b, 31), 31, this.c);
        o9 o9Var = this.d;
        int iHashCode = (iE + (o9Var == null ? 0 : o9Var.hashCode())) * 31;
        String str = this.e;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AiRequest(operation=");
        sb.append(this.a);
        sb.append(", userInput=");
        sb.append(this.b);
        sb.append(", history=");
        sb.append(this.c);
        sb.append(", context=");
        sb.append(this.d);
        sb.append(", targetLanguage=");
        return ps4.n(sb, this.e, ")");
    }
}
