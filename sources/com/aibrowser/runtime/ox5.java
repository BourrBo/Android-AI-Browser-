package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ox5 {
    public final int a;

    public /* synthetic */ ox5(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ox5) {
            return this.a == ((ox5) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return ps4.i("SplitVisibilitySettings(value=", this.a, ")");
    }
}
