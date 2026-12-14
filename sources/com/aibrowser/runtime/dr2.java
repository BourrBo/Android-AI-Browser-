package com.aibrowser.runtime;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dr2 {
    public static final Map a;
    public static final LinkedHashMap b;

    static {
        on onVar = on.TYPE_PARAMETER_BOUNDS;
        on onVar2 = on.TYPE_USE;
        on onVar3 = on.FIELD;
        on onVar4 = on.METHOD_RETURN_TYPE;
        on onVar5 = on.VALUE_PARAMETER;
        List listW = qp2.W(onVar3, onVar4, onVar5, onVar, onVar2);
        List listV = qp2.V(onVar5);
        c62 c62Var = tv2.a;
        e14 e14Var = e14.m;
        Map mapU = il3.U(new gh4(c62Var, new cr2(new vx6(e14Var, false), listW, false, true, true)), new gh4(tv2.b, new cr2(new vx6(e14Var, false), listW, false, true, true)), new gh4(tv2.c, new cr2(new vx6(e14.k, false), listW, 4)));
        a = mapU;
        b = il3.V(mapU, il3.U(new gh4(tv2.h, new cr2(new vx6(e14Var, false), listV, 28)), new gh4(tv2.i, new cr2(new vx6(e14.l, false), listV, 28))));
    }
}
