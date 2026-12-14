package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rt4 {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final Long d;
    public final String e;

    public /* synthetic */ rt4(boolean z, int i, Long l, int i2) {
        this((i2 & 1) != 0 ? false : z, false, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : l, null);
    }

    public static rt4 a(rt4 rt4Var, boolean z, int i, Long l, String str, int i2) {
        int i3 = i;
        boolean z2 = rt4Var.a;
        if ((i2 & 4) != 0) {
            i3 = rt4Var.c;
        }
        if ((i2 & 8) != 0) {
            l = rt4Var.d;
        }
        rt4Var.getClass();
        return new rt4(z2, z, i3, l, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rt4)) {
            return false;
        }
        rt4 rt4Var = (rt4) obj;
        return this.a == rt4Var.a && this.b == rt4Var.b && this.c == rt4Var.c && qp2.o(this.d, rt4Var.d) && qp2.o(this.e, rt4Var.e);
    }

    public final int hashCode() {
        int iB = ps4.b(this.c, gt2.f(Boolean.hashCode(this.a) * 31, 31, this.b), 31);
        Long l = this.d;
        int iHashCode = (iB + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.e;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PrivacyFilterUpdateState(isConfigured=");
        sb.append(this.a);
        sb.append(", isUpdating=");
        sb.append(this.b);
        sb.append(", activeRuleCount=");
        sb.append(this.c);
        sb.append(", lastUpdatedAt=");
        sb.append(this.d);
        sb.append(", lastError=");
        return ps4.n(sb, this.e, ")");
    }

    public rt4(boolean z, boolean z2, int i, Long l, String str) {
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = l;
        this.e = str;
    }
}
