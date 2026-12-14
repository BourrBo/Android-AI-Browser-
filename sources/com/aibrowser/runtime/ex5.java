package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ex5 {
    public final String a;
    public final cv3 b;
    public final String c;
    public final String d;
    public final String e;

    public ex5(String str, cv3 cv3Var, String str2, String str3) {
        cv3Var.getClass();
        this.a = str;
        this.b = cv3Var;
        this.c = str2;
        this.d = str3;
        this.e = str + '.' + (cv3Var + '(' + str2 + ')' + str3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ex5)) {
            return false;
        }
        ex5 ex5Var = (ex5) obj;
        return this.a.equals(ex5Var.a) && qp2.o(this.b, ex5Var.b) && this.c.equals(ex5Var.c) && this.d.equals(ex5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ps4.c((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NameAndSignature(classInternalName=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", parameters=");
        sb.append(this.c);
        sb.append(", returnType=");
        return l8.j(sb, this.d, ')');
    }
}
