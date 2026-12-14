package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class no5 {
    public final boolean a;
    public final nr b;

    public no5(nr nrVar, int i) {
        boolean z = (i & 1) == 0;
        nrVar = (i & 2) != 0 ? null : nrVar;
        this.a = z;
        this.b = nrVar;
    }

    public final boolean a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof no5)) {
            return false;
        }
        no5 no5Var = (no5) obj;
        return this.a == no5Var.a && this.b == no5Var.b;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        nr nrVar = this.b;
        return iHashCode + (nrVar == null ? 0 : nrVar.hashCode());
    }

    public final String toString() {
        return "SettingsAppLockActionState(busy=" + this.a + ", result=" + this.b + ")";
    }
}
