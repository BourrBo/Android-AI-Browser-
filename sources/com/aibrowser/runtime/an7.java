package com.aibrowser.runtime;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class an7 {
    public static final k3 a = new k3(Boolean.TRUE);

    public static final Constructor a(zy2 zy2Var) {
        jk0 jk0VarS;
        zy2Var.getClass();
        r25 r25VarA = uo6.a(zy2Var);
        Member memberB = (r25VarA == null || (jk0VarS = r25VarA.s()) == null) ? null : jk0VarS.b();
        if (memberB instanceof Constructor) {
            return (Constructor) memberB;
        }
        return null;
    }

    public static final Field b(yz2 yz2Var) {
        yz2Var.getClass();
        w25 w25VarC = uo6.c(yz2Var);
        if (w25VarC != null) {
            return w25VarC.x();
        }
        return null;
    }

    public static final Method c(zy2 zy2Var) {
        jk0 jk0VarS;
        zy2Var.getClass();
        r25 r25VarA = uo6.a(zy2Var);
        Member memberB = (r25VarA == null || (jk0VarS = r25VarA.s()) == null) ? null : jk0VarS.b();
        if (memberB instanceof Method) {
            return (Method) memberB;
        }
        return null;
    }
}
