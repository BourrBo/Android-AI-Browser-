package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gu2 {
    public static final nl2 a = kl8.a(e06.a, "kotlinx.serialization.json.JsonUnquotedLiteral");

    public static final ev2 a(String str) {
        return str == null ? uu2.INSTANCE : new ru2(str, true);
    }

    public static final void b(eu2 eu2Var, String str) {
        throw new IllegalArgumentException("Element " + f35.a.b(eu2Var.getClass()) + " is not a " + str);
    }

    public static final Boolean c(ev2 ev2Var) {
        String strA = ev2Var.a();
        String[] strArr = d06.a;
        strA.getClass();
        if (strA.equalsIgnoreCase("true")) {
            return Boolean.TRUE;
        }
        if (strA.equalsIgnoreCase("false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static final String d(ev2 ev2Var) {
        if (ev2Var instanceof uu2) {
            return null;
        }
        return ev2Var.a();
    }

    public static final Integer e(ev2 ev2Var) {
        Long lValueOf;
        try {
            lValueOf = Long.valueOf(i(ev2Var));
        } catch (cu2 unused) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            if (-2147483648L <= jLongValue && jLongValue <= 2147483647L) {
                return Integer.valueOf((int) jLongValue);
            }
        }
        return null;
    }

    public static final pt2 f(eu2 eu2Var) {
        eu2Var.getClass();
        pt2 pt2Var = eu2Var instanceof pt2 ? (pt2) eu2Var : null;
        if (pt2Var != null) {
            return pt2Var;
        }
        b(eu2Var, "JsonArray");
        throw null;
    }

    public static final yu2 g(eu2 eu2Var) {
        eu2Var.getClass();
        yu2 yu2Var = eu2Var instanceof yu2 ? (yu2) eu2Var : null;
        if (yu2Var != null) {
            return yu2Var;
        }
        b(eu2Var, "JsonObject");
        throw null;
    }

    public static final ev2 h(eu2 eu2Var) {
        eu2Var.getClass();
        ev2 ev2Var = eu2Var instanceof ev2 ? (ev2) eu2Var : null;
        if (ev2Var != null) {
            return ev2Var;
        }
        b(eu2Var, "JsonPrimitive");
        throw null;
    }

    public static final long i(ev2 ev2Var) {
        c06 c06VarD = hw2.d(nt2.d, ev2Var.a());
        String str = c06VarD.f;
        long jI = c06VarD.i();
        if (c06VarD.f() == 10) {
            return jI;
        }
        int i = c06VarD.b;
        int i2 = i > 0 ? i - 1 : i;
        t0.p(c06VarD, ps4.l("Expected input to contain a single valid number, but got '", (i == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' after it"), i2, null, 4);
        throw null;
    }
}
