package com.aibrowser.runtime;

import java.time.YearMonth;
import java.time.format.DateTimeParseException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yy6 implements zz2 {
    public static final yy6 a = new yy6();
    public static final kt4 b = hq2.b("com.aibrowser.runtime.qy6");

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        qy6 qy6Var = (qy6) obj;
        qy6Var.getClass();
        heVar.S(qy6Var.toString());
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        py6 py6Var = qy6.Companion;
        String strM = t91Var.m();
        o36 o36Var = wy6.b;
        o0 o0Var = (o0) o36Var.getValue();
        py6Var.getClass();
        strM.getClass();
        o0Var.getClass();
        if (o0Var != ((o0) o36Var.getValue())) {
            return (qy6) o0Var.c(strM);
        }
        try {
            String string = strM.toString();
            string.getClass();
            return new qy6(YearMonth.parse(ka8.b(3, string.toString())));
        } catch (DateTimeParseException e) {
            throw new h81(e);
        }
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return b;
    }
}
