package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wb6 {
    public final int a;

    public final boolean equals(Object obj) {
        if (obj instanceof wb6) {
            return this.a == ((wb6) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return ps4.i("TextObfuscationMode(value=", this.a, ")");
    }
}
