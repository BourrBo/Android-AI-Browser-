package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@tn5
public final class ts {
    public static final ss Companion = new ss();
    public final int a;
    public final String b;
    public final int c;
    public final String d;
    public final String e;
    public final long f;
    public final int g;

    public /* synthetic */ ts(int i, int i2, String str, int i3, String str2, String str3, long j, int i4) {
        if (127 != (i & 127)) {
            ll7.a(i, 127, rs.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
        this.c = i3;
        this.d = str2;
        this.e = str3;
        this.f = j;
        this.g = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ts)) {
            return false;
        }
        ts tsVar = (ts) obj;
        return this.a == tsVar.a && qp2.o(this.b, tsVar.b) && this.c == tsVar.c && qp2.o(this.d, tsVar.d) && qp2.o(this.e, tsVar.e) && this.f == tsVar.f && this.g == tsVar.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + gt2.g(this.f, ps4.c(ps4.c(ps4.b(this.c, ps4.c(Integer.hashCode(this.a) * 31, this.b, 31), 31), this.d, 31), this.e, 31), 31);
    }

    public final String toString() {
        return "AppLockCredential(schemaVersion=" + this.a + ", algorithm=" + this.b + ", iterations=" + this.c + ", saltBase64=" + this.d + ", verifierBase64=" + this.e + ", createdAtEpochMillis=" + this.f + ", integrityVersion=" + this.g + ")";
    }

    public ts(long j, String str, String str2) {
        this.a = 1;
        this.b = "PBKDF2WithHmacSHA256";
        this.c = 600000;
        this.d = str;
        this.e = str2;
        this.f = j;
        this.g = 1;
    }
}
