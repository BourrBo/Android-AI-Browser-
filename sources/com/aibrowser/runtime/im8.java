package com.aibrowser.runtime;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class im8 {
    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    public static final df3 a(tr2 tr2Var, boolean z) throws IllegalAccessException, InvocationTargetException {
        boolean z2;
        String strH;
        tr2 tr2Var2 = tr2Var;
        Member member = tr2Var2.n;
        df3 df3VarF = qp2.F();
        df3 df3Var = null;
        if (!(tr2Var2 instanceof rr2) && !Modifier.isStatic(member.getModifiers())) {
            zu3.o("Only Java constructors and static functions are supported for now: ", member);
            return null;
        }
        if (member instanceof Constructor) {
            Class declaringClass = ((Constructor) member).getDeclaringClass();
            declaringClass.getClass();
            if (declaringClass.getDeclaringClass() == null || Modifier.isStatic(declaringClass.getModifiers())) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = false;
        }
        Type[] typeArrU = tr2Var2.U();
        if (z && z2) {
            Class<?> declaringClass2 = ((Constructor) member).getDeclaringClass().getDeclaringClass();
            declaringClass2.getClass();
            df3VarF.add(new dn2(tr2Var2, f35.a.b(declaringClass2)));
        }
        ArrayList arrayListK0 = zs8.p.K0(member);
        int size = arrayListK0 != null ? arrayListK0.size() - typeArrU.length : 0;
        TypeVariable[] typeVariableArrV = tr2Var2.V();
        List typeParameters = tr2Var2.getTypeParameters();
        typeVariableArrV.getClass();
        typeParameters.getClass();
        int length = typeVariableArrV.length;
        ArrayList arrayList = new ArrayList(Math.min(js0.p0(typeParameters, 10), length));
        int i = 0;
        for (Object obj : typeParameters) {
            if (i >= length) {
                break;
            }
            arrayList.add(new gh4(typeVariableArrV[i], obj));
            i++;
            df3Var = df3Var;
        }
        df3 df3Var2 = df3Var;
        Map mapX = il3.X(arrayList);
        int length2 = typeArrU.length;
        int i2 = 0;
        while (i2 < length2) {
            Type type = typeArrU[i2];
            if ((i2 != 0 || !z2 || typeArrU.length != tr2Var2.W().length) && (i2 >= 2 || !member.getDeclaringClass().isEnum() || !(member instanceof Constructor) || typeArrU.length != tr2Var2.W().length)) {
                if (arrayListK0 != null) {
                    strH = (String) is0.G0(i2 + size, arrayListK0);
                    if (strH == null) {
                        bv1.e(i2, size, tr2Var2.getName(), type, member);
                        return df3Var2;
                    }
                } else {
                    strH = ps4.h(i2, "arg");
                }
                df3VarF.add(new yr2(tr2Var2, strH, vd8.g(type, mapX, vd8.e(member) ? sj6.k : sj6.m, false, false, null, 28), df3VarF.a(), i2 == typeArrU.length - 1 && tr2Var2.E()));
            }
            i2++;
            tr2Var2 = tr2Var;
        }
        return qp2.t(df3VarF);
    }
}
