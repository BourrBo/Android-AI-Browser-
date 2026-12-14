package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qt {
    public final bt a;
    public final xu b;
    public final boolean c;

    public qt(bt btVar, xu xuVar, boolean z) {
        btVar.getClass();
        xuVar.getClass();
        this.a = btVar;
        this.b = xuVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qt)) {
            return false;
        }
        qt qtVar = (qt) obj;
        return this.a == qtVar.a && this.b == qtVar.b && this.c == qtVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "AppLockPolicySummary(mode=" + this.a + ", timeout=" + this.b + ", quickUnlockEnabled=" + this.c + ")";
    }
}
