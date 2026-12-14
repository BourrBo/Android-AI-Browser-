package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jw1 {
    public final String a;
    public final boolean b;
    public final Object c;

    public jw1(String str, boolean z, Object obj) {
        this.a = str;
        this.b = z;
        this.c = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jw1)) {
            return false;
        }
        jw1 jw1Var = (jw1) obj;
        return this.a.equals(jw1Var.a) && this.b == jw1Var.b && qp2.o(this.c, jw1Var.c);
    }

    public final int hashCode() {
        int iF = gt2.f(this.a.hashCode() * 31, 31, this.b);
        Object obj = this.c;
        return iF + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "Extension(id=" + this.a + ", critical=" + this.b + ", value=" + this.c + ')';
    }
}
