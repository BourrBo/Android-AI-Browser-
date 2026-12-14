package com.aibrowser.runtime;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nh3 implements zz2 {
    public static final nh3 a = new nh3();
    public static final kt4 b = hq2.b("com.aibrowser.runtime.jh3");

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        jh3 jh3Var = (jh3) obj;
        jh3Var.getClass();
        heVar.S(jh3Var.toString());
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        ih3 ih3Var = jh3.Companion;
        String strM = t91Var.m();
        o36 o36Var = mh3.a;
        lh3 lh3Var = (lh3) o36Var.getValue();
        ih3Var.getClass();
        strM.getClass();
        lh3Var.getClass();
        if (lh3Var != ((lh3) o36Var.getValue())) {
            return (jh3) lh3Var.c(strM);
        }
        try {
            return new jh3(LocalTime.parse(strM));
        } catch (DateTimeParseException e) {
            throw new h81(e);
        }
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return b;
    }
}
