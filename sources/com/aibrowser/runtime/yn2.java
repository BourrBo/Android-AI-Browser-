package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class yn2 extends wn2 {
    public static final yn2 n = new yn2(1, 0, 1);

    public final boolean a(int i) {
        return this.k <= i && i <= this.l;
    }

    @Override // com.aibrowser.runtime.wn2
    public final boolean equals(Object obj) {
        if (!(obj instanceof yn2)) {
            return false;
        }
        if (isEmpty() && ((yn2) obj).isEmpty()) {
            return true;
        }
        yn2 yn2Var = (yn2) obj;
        return this.k == yn2Var.k && this.l == yn2Var.l;
    }

    @Override // com.aibrowser.runtime.wn2
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.k * 31) + this.l;
    }

    @Override // com.aibrowser.runtime.wn2
    public final boolean isEmpty() {
        return this.k > this.l;
    }

    @Override // com.aibrowser.runtime.wn2
    public final String toString() {
        return this.k + ".." + this.l;
    }
}
