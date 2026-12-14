package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i9 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final long f;

    public i9(String str, String str2, String str3, String str4, long j, long j2) {
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = j;
        this.f = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i9)) {
            return false;
        }
        i9 i9Var = (i9) obj;
        return this.a.equals(i9Var.a) && this.b.equals(i9Var.b) && this.c.equals(i9Var.c) && qp2.o(this.d, i9Var.d) && this.e == i9Var.e && this.f == i9Var.f;
    }

    public final int hashCode() {
        int iC = ps4.c(ps4.c(this.a.hashCode() * 31, this.b, 31), this.c, 31);
        String str = this.d;
        return Long.hashCode(this.f) + gt2.g(this.e, (iC + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("AiConversationEntity(id=", this.a, ", title=", this.b, ", provider=");
        l8.o(sbR, this.c, ", sourceUrl=", this.d, ", createdAt=");
        sbR.append(this.e);
        return l8.k(sbR, ", updatedAt=", this.f, ")");
    }
}
