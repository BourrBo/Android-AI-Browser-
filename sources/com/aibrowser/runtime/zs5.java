package com.aibrowser.runtime;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zs5 {
    public final String a;
    public final String b;
    public final Set c;

    public zs5(String str, String str2, Set set) {
        this.a = str;
        this.b = str2;
        this.c = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zs5)) {
            return false;
        }
        zs5 zs5Var = (zs5) obj;
        return this.a.equals(zs5Var.a) && this.b.equals(zs5Var.b) && this.c.equals(zs5Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ps4.c(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("SitePermissionRequest(id=", this.a, ", origin=", this.b, ", permissions=");
        sbR.append(this.c);
        sbR.append(")");
        return sbR.toString();
    }
}
