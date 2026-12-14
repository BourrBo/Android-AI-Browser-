package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class d62 {
    public static final cv3 e = cv3.g("<root>");
    public final String a;
    public transient c62 b;
    public transient d62 c;
    public transient cv3 d;

    static {
        Pattern.compile("\\.").getClass();
    }

    public d62(c62 c62Var, String str) {
        str.getClass();
        this.a = str;
        this.b = c62Var;
    }

    public static final List f(d62 d62Var) {
        if (d62Var.c()) {
            return new ArrayList();
        }
        List listF = f(d62Var.e());
        listF.add(d62Var.g());
        return listF;
    }

    public final d62 a(cv3 cv3Var) {
        String strB;
        cv3Var.getClass();
        if (c()) {
            strB = cv3Var.b();
        } else {
            strB = this.a + '.' + cv3Var.b();
        }
        strB.getClass();
        return new d62(strB, this, cv3Var);
    }

    public final void b() {
        String str = this.a;
        int length = str.length() - 1;
        boolean z = false;
        while (true) {
            if (length < 0) {
                length = -1;
                break;
            }
            char cCharAt = str.charAt(length);
            if (cCharAt == '.' && !z) {
                break;
            }
            if (cCharAt == '`') {
                z = !z;
            } else if (cCharAt == '\\') {
                length--;
            }
            length--;
        }
        if (length >= 0) {
            this.d = cv3.d(str.substring(length + 1));
            this.c = new d62(str.substring(0, length));
        } else {
            this.d = cv3.d(str);
            this.c = c62.c.a;
        }
    }

    public final boolean c() {
        return this.a.length() == 0;
    }

    public final boolean d() {
        return this.b != null || j06.l0(this.a, '<', 0, 6) < 0;
    }

    public final d62 e() {
        d62 d62Var = this.c;
        if (d62Var != null) {
            return d62Var;
        }
        if (c()) {
            lw.r("root");
            return null;
        }
        b();
        d62 d62Var2 = this.c;
        d62Var2.getClass();
        return d62Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d62) {
            return qp2.o(this.a, ((d62) obj).a);
        }
        return false;
    }

    public final cv3 g() {
        cv3 cv3Var = this.d;
        if (cv3Var != null) {
            return cv3Var;
        }
        if (c()) {
            lw.r("root");
            return null;
        }
        b();
        cv3 cv3Var2 = this.d;
        cv3Var2.getClass();
        return cv3Var2;
    }

    public final boolean h(cv3 cv3Var) {
        cv3Var.getClass();
        if (!c()) {
            String str = this.a;
            int iL0 = j06.l0(str, '.', 0, 6);
            if (iL0 == -1) {
                iL0 = str.length();
            }
            int i = iL0;
            String strB = cv3Var.b();
            strB.getClass();
            if (i == strB.length() && q06.X(this.a, 0, strB, 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final c62 i() {
        c62 c62Var = this.b;
        if (c62Var != null) {
            return c62Var;
        }
        c62 c62Var2 = new c62(this);
        this.b = c62Var2;
        return c62Var2;
    }

    public final String toString() {
        if (!c()) {
            return this.a;
        }
        String strB = e.b();
        strB.getClass();
        return strB;
    }

    public d62(String str) {
        this.a = str;
    }

    public d62(String str, d62 d62Var, cv3 cv3Var) {
        this.a = str;
        this.c = d62Var;
        this.d = cv3Var;
    }
}
