package com.aibrowser.runtime;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bn7 {
    public static final k3 a;
    public static final k3 b;

    static {
        Boolean bool = Boolean.FALSE;
        a = new k3(bool);
        b = new k3(bool);
    }

    public static final Type a(u25 u25Var) {
        Type[] lowerBounds;
        if (u25Var.i()) {
            Object objO0 = is0.O0(u25Var.s().a());
            ParameterizedType parameterizedType = objO0 instanceof ParameterizedType ? (ParameterizedType) objO0 : null;
            if (qp2.o(parameterizedType != null ? parameterizedType.getRawType() : null, g11.class)) {
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                actualTypeArguments.getClass();
                Object objX0 = ix.X0(actualTypeArguments);
                WildcardType wildcardType = objX0 instanceof WildcardType ? (WildcardType) objX0 : null;
                if (wildcardType != null && (lowerBounds = wildcardType.getLowerBounds()) != null) {
                    return (Type) ix.J0(lowerBounds);
                }
            }
        }
        return null;
    }

    public static final ba1 b(u25 u25Var, String str) {
        str.getClass();
        i92 i92VarO = uo6.o(str);
        ArrayList arrayList = i92VarO.c;
        boolean zO = qp2.o(is0.O0(arrayList), "Lkotlin/jvm/internal/DefaultConstructorMarker;");
        int size = yn8.a(u25Var).size() + (zO ? 1 : 0);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(is0.e1(arrayList, arrayList.size() - size));
        for (gh4 gh4Var : is0.p1(yn8.a(u25Var), is0.f1(size, arrayList))) {
            rz2 rz2Var = (rz2) gh4Var.k;
            String str2 = (String) gh4Var.l;
            rz2Var.getClass();
            if ((rz2Var instanceof v25) && ((v25) rz2Var).f() && uo6.i(rz2Var.getType())) {
                Iterator it = hn5.H(hn5.L(rz2Var.getType(), dj6.u), 1).iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (uo6.k((a03) it.next())) {
                            linkedHashSet.add(Integer.valueOf(arrayList2.size()));
                            vy2 vy2VarJ = rz2Var.getType().J();
                            vy2VarJ.getClass();
                            StringBuilder sb = new StringBuilder(hy5.u);
                            String strReplace = ((oy2) ((gy2) vy2VarJ)).l.getName().replace('.', '/');
                            strReplace.getClass();
                            sb.append(strReplace);
                            sb.append(';');
                            arrayList2.add(sb.toString());
                            break;
                        }
                    }
                }
            }
            arrayList2.add(str2);
        }
        if (zO) {
            arrayList2.add("Lkotlin/jvm/internal/DefaultConstructorMarker;");
        }
        return linkedHashSet.isEmpty() ? new ba1(str, sq1.k) : new ba1(is0.L0(arrayList2, "", "(", ")", null, 56).concat(i92VarO.b), linkedHashSet);
    }
}
