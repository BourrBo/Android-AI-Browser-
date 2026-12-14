package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class go8 {
    public static final gy2 a(vy2 vy2Var) {
        if (vy2Var instanceof gy2) {
            return (gy2) vy2Var;
        }
        Object obj = null;
        if (!(vy2Var instanceof c03)) {
            bv1.y("Cannot calculate JVM erasure for type: ", vy2Var);
            return null;
        }
        List upperBounds = ((c03) vy2Var).getUpperBounds();
        for (Object obj2 : upperBounds) {
            vy2 vy2VarJ = ((a03) obj2).J();
            oy2 oy2Var = vy2VarJ instanceof oy2 ? (oy2) vy2VarJ : null;
            if (oy2Var != null && oy2Var.h0() != bq0.INTERFACE && oy2Var.h0() != bq0.ANNOTATION_CLASS) {
                obj = obj2;
                break;
            }
        }
        a03 a03Var = (a03) obj;
        if (a03Var == null) {
            a03Var = (a03) is0.F0(upperBounds);
        }
        return a03Var != null ? b(a03Var) : f35.a.b(Object.class);
    }

    public static final gy2 b(a03 a03Var) {
        a03Var.getClass();
        vy2 vy2VarJ = a03Var.J();
        if (vy2VarJ != null) {
            return a(vy2VarJ);
        }
        bv1.y("Cannot calculate JVM erasure for type: ", a03Var);
        return null;
    }
}
