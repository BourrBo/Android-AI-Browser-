package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bq3 {
    public final gj5 a = gj5.l;

    public bq3(int i) {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bq3) {
            return this.a == ((bq3) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + gt2.f(this.a.hashCode() * 31, 29791, true);
    }
}
