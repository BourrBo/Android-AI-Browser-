package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j46 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;

    public j46(String str, String str2, String str3, List list, List list2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j46)) {
            return false;
        }
        j46 j46Var = (j46) obj;
        if (qp2.o(this.a, j46Var.a) && qp2.o(this.b, j46Var.b) && qp2.o(this.c, j46Var.c) && this.d.equals(j46Var.d)) {
            return this.e.equals(j46Var.e);
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + gt2.e(ps4.c(ps4.c(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31, this.d);
    }

    public final String toString() {
        return k06.M(k06.O("\n            |ForeignKey {\n            |   referenceTable = '" + this.a + "',\n            |   onDelete = '" + this.b + "',\n            |   onUpdate = '" + this.c + "',\n            |   columnNames = {" + g58.f(is0.c1(this.d)) + "\n            |   referenceColumnNames = {" + g58.e(is0.c1(this.e)) + "\n            |}\n        "));
    }
}
