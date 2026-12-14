package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vg6 {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final String e;

    public vg6(String str, String str2, String str3, String str4, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = str4;
    }

    public static vg6 a(vg6 vg6Var, String str, String str2, String str3, boolean z, String str4, int i) {
        if ((i & 1) != 0) {
            str = vg6Var.a;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            str2 = vg6Var.b;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = vg6Var.c;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            z = vg6Var.d;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            str4 = vg6Var.e;
        }
        vg6Var.getClass();
        return new vg6(str5, str6, str7, str4, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vg6)) {
            return false;
        }
        vg6 vg6Var = (vg6) obj;
        return this.a.equals(vg6Var.a) && this.b.equals(vg6Var.b) && this.c.equals(vg6Var.c) && this.d == vg6Var.d && qp2.o(this.e, vg6Var.e);
    }

    public final int hashCode() {
        int iF = gt2.f(ps4.c(ps4.c(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31, this.d);
        String str = this.e;
        return iF + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("TranslateUiState(sourceText=", this.a, ", targetLanguage=", this.b, ", translatedText=");
        sbR.append(this.c);
        sbR.append(", isStreaming=");
        sbR.append(this.d);
        sbR.append(", error=");
        return ps4.n(sbR, this.e, ")");
    }
}
