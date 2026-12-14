package com.aibrowser.runtime;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class qe8 {
    public static Object a(List list, t41 t41Var, ne8 ne8Var) {
        sj3 sj3Var = new sj3((byte) 13);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b(it.next(), t41Var, sj3Var, ne8Var);
        }
        return ne8Var.c();
    }

    public static void b(Object obj, t41 t41Var, sj3 sj3Var, ne8 ne8Var) {
        if (obj != null) {
            if (((HashSet) sj3Var.l).add(obj) && ne8Var.b(obj)) {
                Iterator it = t41Var.l(obj).iterator();
                while (it.hasNext()) {
                    b(it.next(), t41Var, sj3Var, ne8Var);
                }
                ne8Var.a(obj);
                return;
            }
            return;
        }
        Object[] objArr = new Object[3];
        switch (22) {
            case 1:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case 11:
            case xb8.e /* 15 */:
            case 18:
            case 21:
            case 23:
                objArr[0] = "neighbors";
                break;
            case 2:
            case lo8.c /* 12 */:
            case 16:
            case 19:
            case 24:
                objArr[0] = "visited";
                break;
            case 3:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case 13:
            case 25:
                objArr[0] = "handler";
                break;
            case 4:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case 17:
            case 20:
            default:
                objArr[0] = "nodes";
                break;
            case lo8.a /* 9 */:
                objArr[0] = "predicate";
                break;
            case lo8.b /* 10 */:
            case 14:
                objArr[0] = "node";
                break;
            case 22:
                objArr[0] = "current";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS";
        switch (22) {
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
                objArr[2] = "ifAny";
                break;
            case lo8.b /* 10 */:
            case 11:
            case lo8.c /* 12 */:
            case 13:
            case 14:
            case xb8.e /* 15 */:
            case 16:
                objArr[2] = "dfsFromNode";
                break;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                objArr[2] = "topologicalOrder";
                break;
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "doDfs";
                break;
            default:
                objArr[2] = "dfs";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [boolean[], java.io.Serializable] */
    public static Boolean c(List list, t41 t41Var, k82 k82Var) {
        return (Boolean) a(list, t41Var, new s41(k82Var, new boolean[1], (byte) 0));
    }
}
