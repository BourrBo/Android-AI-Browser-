package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class oz1 implements jv6 {
    public final int a;

    public oz1(int i) {
        this.a = i;
    }

    @Override // com.aibrowser.runtime.jv6
    public final int a(wc1 wc1Var) {
        return 0;
    }

    @Override // com.aibrowser.runtime.jv6
    public final int b(wc1 wc1Var, p53 p53Var) {
        return 0;
    }

    @Override // com.aibrowser.runtime.jv6
    public final int c(wc1 wc1Var) {
        return this.a;
    }

    @Override // com.aibrowser.runtime.jv6
    public final int d(wc1 wc1Var, p53 p53Var) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof oz1) && this.a == ((oz1) obj).a;
    }

    public final int hashCode() {
        return this.a * 961;
    }

    public final String toString() {
        return ps4.i("Insets(left=0, top=", this.a, ", right=0, bottom=0)");
    }
}
