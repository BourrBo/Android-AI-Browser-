package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dj4 {
    public final long a;
    public final String b;
    public final String c;
    public final byte[] d;
    public final byte[] e;
    public final long f;
    public final long g;

    public dj4(long j, String str, String str2, byte[] bArr, byte[] bArr2, long j2, long j3) {
        str.getClass();
        str2.getClass();
        bArr.getClass();
        bArr2.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = bArr;
        this.e = bArr2;
        this.f = j2;
        this.g = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dj4)) {
            return false;
        }
        dj4 dj4Var = (dj4) obj;
        return this.a == dj4Var.a && qp2.o(this.b, dj4Var.b) && qp2.o(this.c, dj4Var.c) && qp2.o(this.d, dj4Var.d) && qp2.o(this.e, dj4Var.e) && this.f == dj4Var.f && this.g == dj4Var.g;
    }

    public final int hashCode() {
        return Long.hashCode(this.g) + gt2.g(this.f, (Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + ps4.c(ps4.c(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.d);
        String string2 = Arrays.toString(this.e);
        StringBuilder sb = new StringBuilder("PasswordEntity(id=");
        sb.append(this.a);
        sb.append(", origin=");
        sb.append(this.b);
        l8.o(sb, ", username=", this.c, ", ciphertext=", string);
        sb.append(", initializationVector=");
        sb.append(string2);
        sb.append(", createdAt=");
        sb.append(this.f);
        return l8.k(sb, ", updatedAt=", this.g, ")");
    }
}
