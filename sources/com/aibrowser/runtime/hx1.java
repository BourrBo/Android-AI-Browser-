package com.aibrowser.runtime;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hx1 {
    public final HashMap a;
    public final boolean b;
    public final boolean c;

    public hx1(HashMap map, boolean z, boolean z2) {
        this.a = map;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hx1)) {
            return false;
        }
        hx1 hx1Var = (hx1) obj;
        return this.a.equals(hx1Var.a) && this.b == hx1Var.b && this.c == hx1Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + gt2.f(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "FakeOverrideMembers(members=" + this.a + ", containsInheritedStatics=" + this.b + ", containsPackagePrivate=" + this.c + ')';
    }
}
