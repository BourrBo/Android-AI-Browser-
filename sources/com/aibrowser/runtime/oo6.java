package com.aibrowser.runtime;

import java.time.format.DateTimeFormatter;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class oo6 implements zz2 {
    public static final oo6 a = new oo6();
    public static final kt4 b = hq2.b("com.aibrowser.runtime.eo6");

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        eo6 eo6Var = (eo6) obj;
        eo6Var.getClass();
        heVar.S(eo6Var.toString());
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        do6 do6Var = eo6.Companion;
        String strM = t91Var.m();
        o36 o36Var = io6.a;
        ho6 ho6Var = (ho6) o36Var.getValue();
        do6Var.getClass();
        strM.getClass();
        ho6Var.getClass();
        if (ho6Var == ((ho6) o36Var.getValue())) {
            DateTimeFormatter dateTimeFormatter = (DateTimeFormatter) lo6.a.getValue();
            dateTimeFormatter.getClass();
            return lo6.a(strM, dateTimeFormatter);
        }
        if (ho6Var == ((ho6) io6.b.getValue())) {
            DateTimeFormatter dateTimeFormatter2 = (DateTimeFormatter) lo6.b.getValue();
            dateTimeFormatter2.getClass();
            return lo6.a(strM, dateTimeFormatter2);
        }
        if (ho6Var != ((ho6) io6.c.getValue())) {
            return (eo6) ho6Var.c(strM);
        }
        DateTimeFormatter dateTimeFormatter3 = (DateTimeFormatter) lo6.c.getValue();
        dateTimeFormatter3.getClass();
        return lo6.a(strM, dateTimeFormatter3);
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return b;
    }
}
