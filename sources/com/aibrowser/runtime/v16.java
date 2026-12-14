package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class v16 {
    public final String a;
    public final kg5 b;
    public final String c;

    public v16(String str, kg5 kg5Var, String str2) {
        str.getClass();
        kg5Var.getClass();
        this.a = str;
        this.b = kg5Var;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v16)) {
            return false;
        }
        v16 v16Var = (v16) obj;
        return qp2.o(this.a, v16Var.a) && this.b == v16Var.b && qp2.o(this.c, v16Var.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SuggestionRequest(query=");
        sb.append(this.a);
        sb.append(", engine=");
        sb.append(this.b);
        sb.append(", endpoint=");
        return ps4.n(sb, this.c, ")");
    }
}
