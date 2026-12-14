package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i2 extends g2 {
    public final pc2 m;
    public final /* synthetic */ j2 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(j2 j2Var, ci3 ci3Var) {
        super(ci3Var);
        pc2 pc2Var = pc2.u;
        if (ci3Var == null) {
            j(0);
            throw null;
        }
        this.n = j2Var;
        this.m = pc2Var;
    }

    public static /* synthetic */ void j(int i) {
        String str = (i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 8) ? 2 : 3];
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[0] = "type";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[0] = "supertypes";
                break;
            case lo8.a /* 9 */:
                objArr[0] = "classifier";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i == 1) {
            objArr[1] = "computeSupertypes";
        } else if (i == 2) {
            objArr[1] = "getParameters";
        } else if (i == 3) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i == 4) {
            objArr[1] = "getBuiltIns";
        } else if (i == 5) {
            objArr[1] = "getSupertypeLoopChecker";
        } else if (i != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
        } else {
            objArr[1] = "processSupertypesWithoutCycles";
        }
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[2] = "reportSupertypeLoopError";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[2] = "processSupertypesWithoutCycles";
                break;
            case lo8.a /* 9 */:
                objArr[2] = "isSameClassifier";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 1 && i != 2 && i != 3 && i != 4 && i != 5 && i != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // com.aibrowser.runtime.zi6
    public final pq0 A() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.zi6
    public final boolean F() {
        return true;
    }

    @Override // com.aibrowser.runtime.g2
    public final Collection a() {
        List listU0 = this.n.u0();
        if (listU0 != null) {
            return listU0;
        }
        j(1);
        throw null;
    }

    @Override // com.aibrowser.runtime.g2
    public final pc2 c() {
        pc2 pc2Var = this.m;
        if (pc2Var != null) {
            return pc2Var;
        }
        j(5);
        throw null;
    }

    @Override // com.aibrowser.runtime.zi6
    public final y23 f() {
        y23 y23VarE = tf1.e(this.n);
        if (y23VarE != null) {
            return y23VarE;
        }
        j(4);
        throw null;
    }

    @Override // com.aibrowser.runtime.zi6
    public final List g() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        j(2);
        throw null;
    }

    @Override // com.aibrowser.runtime.g2
    public final boolean h(pq0 pq0Var) {
        if (!(pq0Var instanceof tj6)) {
            return false;
        }
        return vj8.q.m(this.n, (tj6) pq0Var, true, n.u);
    }

    @Override // com.aibrowser.runtime.g2
    public final List i(List list) {
        List listT0 = this.n.t0(list);
        if (listT0 != null) {
            return listT0;
        }
        j(8);
        throw null;
    }

    public final String toString() {
        return this.n.getName().k;
    }
}
