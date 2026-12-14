package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zu2 extends fu2 {
    public final af3 k = new af3();

    public final void c(String str, fu2 fu2Var) {
        if (fu2Var == null) {
            fu2Var = vu2.k;
        }
        this.k.put(str, fu2Var);
    }

    public final void e(String str, String str2) {
        c(str, str2 == null ? vu2.k : new fv2(str2));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof zu2) && ((zu2) obj).k.equals(this.k);
        }
        return true;
    }

    public final fu2 f(String str) {
        return (fu2) this.k.get(str);
    }

    public final int hashCode() {
        return this.k.hashCode();
    }
}
