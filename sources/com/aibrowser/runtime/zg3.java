package com.aibrowser.runtime;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zg3 implements zz2 {
    public static final zg3 a = new zg3();
    public static final kt4 b = hq2.b("com.aibrowser.runtime.vg3");

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        vg3 vg3Var = (vg3) obj;
        vg3Var.getClass();
        heVar.S(vg3Var.toString());
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        tg3 tg3Var = vg3.Companion;
        String strM = t91Var.m();
        int i = ug3.a;
        o36 o36Var = xg3.a;
        o0 o0Var = (o0) o36Var.getValue();
        tg3Var.getClass();
        strM.getClass();
        o0Var.getClass();
        if (o0Var != ((o0) o36Var.getValue())) {
            return (vg3) o0Var.c(strM);
        }
        try {
            String string = strM.toString();
            string.getClass();
            return new vg3(LocalDate.parse(ka8.b(6, string.toString())));
        } catch (DateTimeParseException e) {
            throw new h81(e);
        }
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return b;
    }
}
