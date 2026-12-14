package com.aibrowser.runtime;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ql7 {
    public static final mv0 a = new mv0(1417917881, false, new nv0((byte) 17));
    public static final mv0 b = new mv0(1490630702, false, new nv0((byte) 18));
    public static final mv0 c = new mv0(-264062683, false, new nv0((byte) 19));
    public static final mv0 d = new mv0(-59290212, false, new nv0((byte) 20));

    public static final void a(nt2 nt2Var, zz2 zz2Var, zz2 zz2Var2, String str) {
        nn5 nn5VarD = zz2Var2.d();
        nn5VarD.getClass();
        b91.I(nt2Var, nn5VarD);
        if (he.m(nn5VarD).contains(str)) {
            String strA = zz2Var.d().a();
            String strA2 = zz2Var2.d().a();
            throw new lu2(ps4.n(ps4.r("Class '", strA2, "' cannot be serialized ", (nt2Var.a.g == zp0.l && qp2.o(strA, strA2)) ? "in ALL_JSON_OBJECTS class discriminator mode" : ps4.f('\'', "as base class '", strA), " because it has property name that conflicts with JSON class discriminator '"), str, "'."), "You can either change class discriminator in JsonConfiguration, or rename property with @SerialName annotation.");
        }
    }

    public static final void b(et2 et2Var) {
        et2Var.getClass();
        if (et2Var instanceof sn5) {
            lw.r("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        } else if (et2Var instanceof it4) {
            lw.r("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        } else if (et2Var instanceof mp4) {
            lw.r("Actual serializer for polymorphic cannot be polymorphic itself");
        }
    }

    public static final String c(nt2 nt2Var, nn5 nn5Var) {
        nn5Var.getClass();
        nt2Var.getClass();
        for (Annotation annotation : nn5Var.getAnnotations()) {
            if (annotation instanceof ut2) {
                return ((ut2) annotation).discriminator();
            }
        }
        return nt2Var.a.e;
    }
}
