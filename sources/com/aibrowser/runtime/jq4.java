package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@tn5
public final class jq4 {
    public static final iq4 Companion = new iq4();
    public final int a;
    public final long b;
    public final xq4 c;
    public final qq4 d;

    public /* synthetic */ jq4(int i, int i2, long j, xq4 xq4Var, qq4 qq4Var) {
        if (15 != (i & 15)) {
            ll7.a(i, 15, hq4.a.d());
            throw null;
        }
        this.a = i2;
        this.b = j;
        this.c = xq4Var;
        this.d = qq4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jq4)) {
            return false;
        }
        jq4 jq4Var = (jq4) obj;
        return this.a == jq4Var.a && this.b == jq4Var.b && qp2.o(this.c, jq4Var.c) && qp2.o(this.d, jq4Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + gt2.g(this.b, Integer.hashCode(this.a) * 31, 31)) * 31);
    }

    public final String toString() {
        return "PortableBackupEnvelope(schemaVersion=" + this.a + ", createdAtEpochMillis=" + this.b + ", preferences=" + this.c + ", browserData=" + this.d + ")";
    }

    public jq4(int i, long j, xq4 xq4Var, qq4 qq4Var) {
        xq4Var.getClass();
        qq4Var.getClass();
        this.a = i;
        this.b = j;
        this.c = xq4Var;
        this.d = qq4Var;
    }
}
