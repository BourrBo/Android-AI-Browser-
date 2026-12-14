package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class to {
    public final int a;
    public final eh0 b;
    public final eo c;
    public final String d;

    public to(eh0 eh0Var, eo eoVar, String str) {
        this.b = eh0Var;
        this.c = eoVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{eh0Var, eoVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof to)) {
            return false;
        }
        to toVar = (to) obj;
        return es8.a(this.b, toVar.b) && es8.a(this.c, toVar.c) && es8.a(this.d, toVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
