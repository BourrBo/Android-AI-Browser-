package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xm0 {
    public final String a;
    public final String b;
    public final xf0 c;

    public xm0(String str, String str2) {
        str.getClass();
        str2.getClass();
        if ((!q06.c0(str, "*.", false) || j06.m0(str, "*", 1, false, 4) != -1) && ((!q06.c0(str, "**.", false) || j06.m0(str, "*", 2, false, 4) != -1) && j06.m0(str, "*", 0, false, 6) != -1)) {
            lw.e("Unexpected pattern: ".concat(str));
            throw null;
        }
        String strB = iz6.b(str);
        if (strB == null) {
            lw.n("Invalid pattern: ".concat(str));
            throw null;
        }
        this.a = strB;
        if (q06.c0(str2, "sha1/", false)) {
            this.b = "sha1";
            xf0 xf0Var = xf0.n;
            xf0 xf0VarD = pc2.d(str2.substring(5));
            if (xf0VarD != null) {
                this.c = xf0VarD;
                return;
            } else {
                lw.n("Invalid pin hash: ".concat(str2));
                throw null;
            }
        }
        if (!q06.c0(str2, "sha256/", false)) {
            lw.n("pins must start with 'sha256/' or 'sha1/': ".concat(str2));
            throw null;
        }
        this.b = "sha256";
        xf0 xf0Var2 = xf0.n;
        xf0 xf0VarD2 = pc2.d(str2.substring(7));
        if (xf0VarD2 != null) {
            this.c = xf0VarD2;
        } else {
            lw.n("Invalid pin hash: ".concat(str2));
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xm0)) {
            return false;
        }
        xm0 xm0Var = (xm0) obj;
        return this.a.equals(xm0Var.a) && qp2.o(this.b, xm0Var.b) && qp2.o(this.c, xm0Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ps4.c(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b);
        sb.append('/');
        xf0 xf0Var = xf0.n;
        sb.append(this.c.a());
        return sb.toString();
    }
}
