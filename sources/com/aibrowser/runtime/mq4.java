package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@tn5
public final class mq4 {
    public static final lq4 Companion = new lq4();
    public final String a;
    public final String b;
    public final long c;
    public final long d;

    public /* synthetic */ mq4(int i, long j, long j2, String str, String str2) {
        if (15 != (i & 15)) {
            ll7.a(i, 15, kq4.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mq4)) {
            return false;
        }
        mq4 mq4Var = (mq4) obj;
        return qp2.o(this.a, mq4Var.a) && qp2.o(this.b, mq4Var.b) && this.c == mq4Var.c && this.d == mq4Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + gt2.g(this.c, ps4.c(this.a.hashCode() * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("PortableBookmark(url=", this.a, ", title=", this.b, ", createdAt=");
        sbR.append(this.c);
        return l8.k(sbR, ", updatedAt=", this.d, ")");
    }

    public mq4(String str, String str2, long j, long j2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
    }
}
