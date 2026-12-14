package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@tn5(with = er3.class)
public final class o81 extends k81 {
    public static final n81 Companion = new n81();
    public final int b;

    public o81(int i) {
        this.b = i;
        if (i > 0) {
            return;
        }
        lw.e(ps4.i("Unit duration must be positive, but was ", i, " months."));
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o81) {
            return this.b == ((o81) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b ^ 131072;
    }

    public final String toString() {
        int i = this.b;
        if (i % 1200 == 0) {
            return r81.a(i / 1200, "CENTURY");
        }
        if (i % 12 == 0) {
            return r81.a(i / 12, "YEAR");
        }
        return i % 3 == 0 ? r81.a(i / 3, "QUARTER") : r81.a(i, "MONTH");
    }
}
