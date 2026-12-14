package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r90 {
    public final String a;
    public final String b;
    public final String c;

    public r90(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r90)) {
            return false;
        }
        r90 r90Var = (r90) obj;
        return this.a.equals(r90Var.a) && this.b.equals(r90Var.b) && this.c.equals(r90Var.c);
    }

    public final int hashCode() {
        return ((((this.c.hashCode() + ps4.c(this.a.hashCode() * 31, this.b, 31)) * 31) + 46670517) * 31) - 141967466;
    }

    public final String toString() {
        return ps4.n(ps4.r("BrowserExtensionMetadata(id=", this.a, ", name=", this.b, ", description="), this.c, ", version=1.0.0, hostAccess=HTTPS pages (protocol guarded))");
    }
}
