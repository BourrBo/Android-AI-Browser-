package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class f46 {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final boolean f;
    public final boolean g;
    public final long h;
    public final long i;

    public f46(String str, String str2, String str3, int i, String str4, boolean z, boolean z2, long j, long j2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = str4;
        this.f = z;
        this.g = z2;
        this.h = j;
        this.i = j2;
    }

    public static f46 a(f46 f46Var, String str, String str2, String str3, boolean z, long j, int i) {
        String str4 = f46Var.a;
        if ((i & 2) != 0) {
            str = f46Var.b;
        }
        String str5 = str;
        String str6 = (i & 4) != 0 ? f46Var.c : str2;
        int i2 = f46Var.d;
        String str7 = (i & 16) != 0 ? f46Var.e : str3;
        boolean z2 = (i & 32) != 0 ? f46Var.f : z;
        boolean z3 = f46Var.g;
        long j2 = f46Var.h;
        long j3 = (i & 256) != 0 ? f46Var.i : j;
        str4.getClass();
        str5.getClass();
        str6.getClass();
        return new f46(str4, str5, str6, i2, str7, z2, z3, j2, j3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f46)) {
            return false;
        }
        f46 f46Var = (f46) obj;
        return qp2.o(this.a, f46Var.a) && qp2.o(this.b, f46Var.b) && qp2.o(this.c, f46Var.c) && this.d == f46Var.d && qp2.o(this.e, f46Var.e) && this.f == f46Var.f && this.g == f46Var.g && this.h == f46Var.h && this.i == f46Var.i;
    }

    public final int hashCode() {
        int iB = ps4.b(this.d, ps4.c(ps4.c(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31);
        String str = this.e;
        return Long.hashCode(this.i) + gt2.g(this.h, gt2.f(gt2.f((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.f), 31, this.g), 31);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("TabEntity(id=", this.a, ", url=", this.b, ", title=");
        sbR.append(this.c);
        sbR.append(", position=");
        sbR.append(this.d);
        sbR.append(", groupId=");
        sbR.append(this.e);
        sbR.append(", isPinned=");
        sbR.append(this.f);
        sbR.append(", isActive=");
        sbR.append(this.g);
        sbR.append(", createdAt=");
        sbR.append(this.h);
        return l8.k(sbR, ", lastAccessedAt=", this.i, ")");
    }
}
