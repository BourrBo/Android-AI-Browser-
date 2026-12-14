package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@tn5
public final class uq4 {
    public static final tq4 Companion = new tq4();
    public final String a;
    public final String b;
    public final long c;
    public final int d;

    public /* synthetic */ uq4(int i, String str, String str2, long j, int i2) {
        if (15 != (i & 15)) {
            ll7.a(i, 15, sq4.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uq4)) {
            return false;
        }
        uq4 uq4Var = (uq4) obj;
        return qp2.o(this.a, uq4Var.a) && qp2.o(this.b, uq4Var.b) && this.c == uq4Var.c && this.d == uq4Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + gt2.g(this.c, ps4.c(this.a.hashCode() * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("PortableHistoryEntry(url=", this.a, ", title=", this.b, ", lastVisitedAt=");
        sbR.append(this.c);
        sbR.append(", visitCount=");
        sbR.append(this.d);
        sbR.append(")");
        return sbR.toString();
    }

    public uq4(String str, String str2, long j, int i) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = i;
    }
}
