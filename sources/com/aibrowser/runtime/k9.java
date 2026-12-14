package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k9 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;

    public k9(long j, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k9)) {
            return false;
        }
        k9 k9Var = (k9) obj;
        return qp2.o(this.a, k9Var.a) && qp2.o(this.b, k9Var.b) && qp2.o(this.c, k9Var.c) && this.d == k9Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ps4.c(ps4.c(ps4.c(Long.hashCode(0L) * 31, this.a, 31), this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("AiMessageEntity(id=0, conversationId=", this.a, ", role=", this.b, ", content=");
        sbR.append(this.c);
        sbR.append(", createdAt=");
        sbR.append(this.d);
        sbR.append(")");
        return sbR.toString();
    }
}
