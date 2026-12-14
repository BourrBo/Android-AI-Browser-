package com.aibrowser.runtime;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ui0 {
    public final uy3 a;
    public final ti0 b;
    public final ti0 c;
    public final String d;
    public en2 e;
    public final String f;
    public en2 g;
    public final String h;
    public en2 i;
    public final long j;
    public final long k;
    public final String l;
    public final int m;

    public ui0(uy3 uy3Var, ty3 ty3Var, en2 en2Var) {
        this.a = uy3Var;
        this.b = wa8.e(uy3Var.d);
        this.c = wa8.e(ty3Var.c);
        this.m = -1;
        this.j = uy3Var.b;
        this.k = uy3Var.c;
        for (Map.Entry entry : uy3Var.d.a.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) is0.F0((List) entry.getValue());
            if (str2 != null) {
                if (q06.V(str, "Date", true)) {
                    this.d = str2;
                } else if (q06.V(str, "Expires", true)) {
                    this.h = str2;
                } else if (q06.V(str, "Last-Modified", true)) {
                    this.f = str2;
                } else if (q06.V(str, "ETag", true)) {
                    this.l = str2;
                } else if (q06.V(str, "Age", true)) {
                    this.m = bp6.a(-1, str2);
                }
            }
        }
    }

    public final en2 a() {
        en2 en2VarA;
        en2 en2Var = this.i;
        if (en2Var != null) {
            return en2Var;
        }
        String str = this.h;
        if (str == null) {
            return null;
        }
        if (str.equals(sb4.R0)) {
            en2 en2Var2 = en2.m;
            en2VarA = vj8.p(-3217862419201L, 999999999);
        } else {
            en2 en2Var3 = en2.m;
            en2VarA = pl8.a(str, bp6.a);
        }
        this.i = en2VarA;
        return en2VarA;
    }

    public final en2 b() {
        en2 en2Var = this.e;
        if (en2Var != null) {
            return en2Var;
        }
        String str = this.d;
        if (str == null) {
            return null;
        }
        en2 en2Var2 = en2.m;
        en2 en2VarA = pl8.a(str, bp6.a);
        this.e = en2VarA;
        return en2VarA;
    }
}
