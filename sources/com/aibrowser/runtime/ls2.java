package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ls2 {
    public final ks2 a;
    public final String b;
    public final String c;

    public ls2(ks2 ks2Var, String str, String str2) {
        this.a = ks2Var;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ls2)) {
            return false;
        }
        ls2 ls2Var = (ls2) obj;
        return this.a == ls2Var.a && this.b.equals(ls2Var.b) && qp2.o(this.c, ls2Var.c);
    }

    public final int hashCode() {
        int iC = ps4.c(this.a.hashCode() * 31, this.b, 31);
        String str = this.c;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JavaScriptDialogRequest(kind=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", defaultValue=");
        return ps4.n(sb, this.c, ")");
    }
}
