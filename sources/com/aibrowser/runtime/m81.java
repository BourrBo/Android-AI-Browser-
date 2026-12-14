package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@tn5(with = t81.class)
public final class m81 extends k81 {
    public static final l81 Companion = new l81();
    public final int b;

    public m81(int i) {
        this.b = i;
        if (i > 0) {
            return;
        }
        lw.e(ps4.i("Unit duration must be positive, but was ", i, " days."));
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m81) {
            return this.b == ((m81) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b ^ 65536;
    }

    public final String toString() {
        int i = this.b;
        return i % 7 == 0 ? r81.a(i / 7, "WEEK") : r81.a(i, "DAY");
    }
}
