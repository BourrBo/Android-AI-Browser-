package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class ac4 {
    private final String a;
    private final vh0 b;
    private final List<Object> c;

    public ac4(ci0 ci0Var, vh0 vh0Var) {
        this.a = ci0Var == null ? null : ci0Var.k;
        this.b = vh0Var;
        this.c = new ArrayList();
    }

    public static ac4 d(ci0 ci0Var, vh0 vh0Var) {
        return ci0.D.equals(ci0Var) ? new m94(vh0Var) : new ac4(ci0Var, vh0Var);
    }

    public void a(ac4 ac4Var) {
        g().add(ac4Var);
    }

    public void b(xb6 xb6Var) {
        g().add(xb6Var);
    }

    public void c(fe4 fe4Var) {
        g().add(fe4Var);
    }

    public String e() {
        if (k() == null) {
            return null;
        }
        return k().v0(ci0.r);
    }

    public String f() {
        if (k() == null) {
            return null;
        }
        return k().v0(ci0.x);
    }

    public List<Object> g() {
        return this.c;
    }

    public String h() {
        if (k() == null) {
            return null;
        }
        return k().v0(ci0.t1);
    }

    public String i() {
        if (k() == null) {
            return null;
        }
        return k().u0(ci0.I2);
    }

    public int j() {
        if (k() == null) {
            return -1;
        }
        return k().r0(ci0.e3, null, -1);
    }

    public vh0 k() {
        return this.b;
    }

    public String l() {
        return this.a;
    }

    public String toString() {
        return "tag=" + this.a + ", properties=" + this.b + ", contents=" + this.c;
    }
}
