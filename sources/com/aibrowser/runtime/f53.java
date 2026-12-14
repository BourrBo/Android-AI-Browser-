package com.aibrowser.runtime;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class f53 {
    public static final Set e = ix.f1(new String[]{"v", "e", "p", "c", "t"});
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public f53(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f53)) {
            return false;
        }
        f53 f53Var = (f53) obj;
        return qp2.o(this.a, f53Var.a) && qp2.o(this.b, f53Var.b) && qp2.o(this.c, f53Var.c) && this.d.equals(f53Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ps4.c(ps4.c(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("LanSearchPairingPayload(endpoint=", this.a, ", certificatePin=", this.b, ", oneTimeCode=");
        sbR.append(this.c);
        sbR.append(", certificateDer=");
        sbR.append(this.d);
        sbR.append(")");
        return sbR.toString();
    }
}
