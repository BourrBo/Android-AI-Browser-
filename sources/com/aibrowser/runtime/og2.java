package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class og2 extends jn6 {
    public final pe4 e;

    public og2(pe4 pe4Var) {
        super(yd6.a, pe4Var == pe4.l ? 2 : 1, pe4Var == pe4.m ? 2 : null);
        this.e = pe4Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof og2) {
            return this.e == ((og2) obj).e;
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }
}
