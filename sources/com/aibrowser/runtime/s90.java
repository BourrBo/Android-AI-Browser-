package com.aibrowser.runtime;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class s90 {
    public final String a;
    public final String b;
    public final Set c;

    public s90(String str, String str2, Set set) {
        set.getClass();
        this.a = str;
        this.b = str2;
        this.c = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s90)) {
            return false;
        }
        s90 s90Var = (s90) obj;
        return this.a.equals(s90Var.a) && this.b.equals(s90Var.b) && this.c.equals(s90Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ps4.c(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("BrowserExtensionScript(id=", this.a, ", source=", this.b, ", allowedOriginRules=");
        sbR.append(this.c);
        sbR.append(")");
        return sbR.toString();
    }
}
