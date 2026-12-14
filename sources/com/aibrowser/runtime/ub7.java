package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ub7 extends tb7 {
    public final Object k;

    public ub7(Object obj) {
        this.k = obj;
    }

    @Override // com.aibrowser.runtime.tb7
    public final Object a() {
        return this.k;
    }

    @Override // com.aibrowser.runtime.tb7
    public final Object b() {
        return this.k;
    }

    @Override // com.aibrowser.runtime.tb7
    public final boolean c() {
        return true;
    }

    @Override // com.aibrowser.runtime.tb7
    public final boolean equals(Object obj) {
        if (obj instanceof ub7) {
            return this.k.equals(((ub7) obj).k);
        }
        return false;
    }

    @Override // com.aibrowser.runtime.tb7
    public final int hashCode() {
        return this.k.hashCode() + 1502476572;
    }

    public final String toString() {
        return ps4.l("Optional.of(", this.k.toString(), ")");
    }
}
