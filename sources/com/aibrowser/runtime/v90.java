package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class v90 {
    public final String a;
    public final List b;
    public final boolean c;
    public final boolean d;

    public v90(String str, List list, boolean z, boolean z2) {
        this.a = str;
        this.b = list;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v90)) {
            return false;
        }
        v90 v90Var = (v90) obj;
        return this.a.equals(v90Var.a) && this.b.equals(v90Var.b) && this.c == v90Var.c && this.d == v90Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + gt2.f(gt2.e(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "BrowserFileChooserRequest(id=" + this.a + ", acceptedMimeTypes=" + this.b + ", allowMultiple=" + this.c + ", captureRequested=" + this.d + ")";
    }
}
