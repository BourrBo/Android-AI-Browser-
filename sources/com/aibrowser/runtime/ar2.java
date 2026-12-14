package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ar2 extends qp0 implements zq2 {
    public Boolean O;
    public Boolean P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ar2(uq3 uq3Var, ar2 ar2Var, wn wnVar, boolean z, int i, qw5 qw5Var) {
        super(uq3Var, ar2Var, wnVar, z, i, qw5Var);
        if (uq3Var == null) {
            B(0);
            throw null;
        }
        if (wnVar == null) {
            B(1);
            throw null;
        }
        if (i == 0) {
            B(2);
            throw null;
        }
        if (qw5Var == null) {
            B(3);
            throw null;
        }
        this.O = null;
        this.P = null;
    }

    public static /* synthetic */ void B(int i) {
        String str = (i == 11 || i == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 11 || i == 18) ? 2 : 3];
        switch (i) {
            case 1:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case lo8.a /* 9 */:
            case xb8.e /* 15 */:
                objArr[0] = "annotations";
                break;
            case 2:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case lo8.b /* 10 */:
                objArr[0] = "source";
                break;
            case 4:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case lo8.c /* 12 */:
                objArr[0] = "newOwner";
                break;
            case 11:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i) {
            case 4:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[2] = "createJavaConstructor";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 11:
            case 18:
                break;
            case lo8.c /* 12 */:
            case 13:
            case 14:
            case xb8.e /* 15 */:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 11 && i != 18) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static ar2 J0(uq3 uq3Var, wn wnVar, boolean z, ta5 ta5Var) {
        if (uq3Var != null) {
            return new ar2(uq3Var, null, wnVar, z, 1, ta5Var);
        }
        B(4);
        throw null;
    }

    @Override // com.aibrowser.runtime.g92, com.aibrowser.runtime.ak0
    public final boolean A() {
        return this.P.booleanValue();
    }

    @Override // com.aibrowser.runtime.g92
    public final void A0(boolean z) {
        this.P = Boolean.valueOf(z);
    }

    @Override // com.aibrowser.runtime.qp0
    /* JADX INFO: renamed from: C0 */
    public final /* bridge */ /* synthetic */ qp0 u0(int i, wn wnVar, f91 f91Var, e92 e92Var, cv3 cv3Var, qw5 qw5Var) {
        return K0(f91Var, e92Var, i, wnVar, qw5Var);
    }

    public final ar2 K0(f91 f91Var, e92 e92Var, int i, wn wnVar, qw5 qw5Var) {
        if (f91Var == null) {
            B(7);
            throw null;
        }
        if (i == 0) {
            B(8);
            throw null;
        }
        if (wnVar == null) {
            B(9);
            throw null;
        }
        if (qw5Var == null) {
            B(10);
            throw null;
        }
        if (i != 1 && i != 4) {
            StringBuilder sb = new StringBuilder("Attempt at creating a constructor that is not a declaration: \ncopy from: ");
            sb.append(this);
            sb.append("\nnewOwner: ");
            sb.append(f91Var);
            String strY = l8.y(i);
            sb.append("\nkind: ");
            sb.append(strY);
            throw new IllegalStateException(sb.toString());
        }
        uq3 uq3Var = (uq3) f91Var;
        ar2 ar2Var = (ar2) e92Var;
        if (i == 0) {
            B(13);
            throw null;
        }
        ar2 ar2Var2 = new ar2(uq3Var, ar2Var, wnVar, this.N, i, qw5Var);
        Boolean bool = this.O;
        bool.getClass();
        ar2Var2.O = bool;
        Boolean bool2 = this.P;
        bool2.getClass();
        ar2Var2.P = bool2;
        return ar2Var2;
    }

    @Override // com.aibrowser.runtime.qp0, com.aibrowser.runtime.g92
    public final /* bridge */ /* synthetic */ g92 u0(int i, wn wnVar, f91 f91Var, e92 e92Var, cv3 cv3Var, qw5 qw5Var) {
        return K0(f91Var, e92Var, i, wnVar, qw5Var);
    }

    @Override // com.aibrowser.runtime.zq2
    public final zq2 v(s43 s43Var, ArrayList arrayList, s43 s43Var2, gh4 gh4Var) {
        ar2 ar2VarK0 = K0(q(), null, h(), getAnnotations(), d());
        ar2VarK0.x0(s43Var == null ? null : lf8.h(ar2VarK0, s43Var, pm8.m), this.t, lq1.k, getTypeParameters(), ja8.a(arrayList, K(), ar2VarK0), s43Var2, n(), e());
        if (gh4Var != null) {
            kg1 kg1Var = (kg1) gh4Var.k;
            Object obj = gh4Var.l;
            Map linkedHashMap = ar2VarK0.M;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                ar2VarK0.M = linkedHashMap;
            }
            linkedHashMap.put(kg1Var, obj);
        }
        return ar2VarK0;
    }

    @Override // com.aibrowser.runtime.g92
    public final void z0(boolean z) {
        this.O = Boolean.valueOf(z);
    }
}
