package com.aibrowser.runtime;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sl4 {
    public final k10 a;
    public final Uri b;

    public sl4(k10 k10Var, Uri uri) {
        this.a = k10Var;
        this.b = uri;
    }

    public final k10 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sl4)) {
            return false;
        }
        sl4 sl4Var = (sl4) obj;
        return this.a == sl4Var.a && this.b.equals(sl4Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PendingBackup(operation=" + this.a + ", uri=" + this.b + ")";
    }
}
