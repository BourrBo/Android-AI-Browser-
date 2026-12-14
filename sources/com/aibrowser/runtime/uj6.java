package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uj6 extends j2 {
    public final ArrayList u;
    public boolean v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj6(int i, wn wnVar, f91 f91Var, ci3 ci3Var, cv3 cv3Var, yp6 yp6Var, boolean z) {
        super(i, wnVar, f91Var, ci3Var, cv3Var, yp6Var, z);
        if (f91Var == null) {
            B(19);
            throw null;
        }
        if (wnVar == null) {
            B(20);
            throw null;
        }
        if (yp6Var == null) {
            B(21);
            throw null;
        }
        if (cv3Var == null) {
            B(22);
            throw null;
        }
        if (ci3Var == null) {
            B(25);
            throw null;
        }
        this.u = new ArrayList(1);
        this.v = false;
    }

    public static /* synthetic */ void B(int i) {
        String str = (i == 5 || i == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 5 || i == 28) ? 2 : 3];
        switch (i) {
            case 1:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case lo8.a /* 9 */:
            case xb8.e /* 15 */:
            case 22:
                objArr[0] = "name";
                break;
            case 4:
            case 11:
            case 18:
            case 25:
                objArr[0] = "storageManager";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case 28:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case lo8.c /* 12 */:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case lo8.b /* 10 */:
            case 16:
            case 23:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case 26:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = "type";
                break;
        }
        if (i == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i) {
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case 28:
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
            case lo8.c /* 12 */:
            case 13:
            case 14:
            case xb8.e /* 15 */:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "<init>";
                break;
            case 26:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 5 && i != 28) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static uj6 v0(int i, wn wnVar, f91 f91Var, ci3 ci3Var, cv3 cv3Var, yp6 yp6Var, boolean z) {
        if (f91Var == null) {
            B(6);
            throw null;
        }
        if (wnVar == null) {
            B(7);
            throw null;
        }
        if (yp6Var == null) {
            B(8);
            throw null;
        }
        if (cv3Var == null) {
            B(9);
            throw null;
        }
        if (ci3Var != null) {
            return new uj6(i, wnVar, f91Var, ci3Var, cv3Var, yp6Var, z);
        }
        B(11);
        throw null;
    }

    public static uj6 w0(s sVar, yp6 yp6Var, cv3 cv3Var, int i, ci3 ci3Var) {
        vn vnVar = pm8.m;
        if (ci3Var == null) {
            B(4);
            throw null;
        }
        uj6 uj6VarV0 = v0(i, vnVar, sVar, ci3Var, cv3Var, yp6Var, false);
        zr5 zr5VarN = tf1.e(sVar).n();
        if (uj6VarV0.v) {
            lw.r("Type parameter descriptor is already initialized: ".concat(uj6VarV0.x0()));
            return null;
        }
        if (!zo8.a(zr5VarN)) {
            uj6VarV0.u.add(zr5VarN);
        }
        if (uj6VarV0.v) {
            lw.r("Type parameter descriptor is already initialized: ".concat(uj6VarV0.x0()));
            return null;
        }
        uj6VarV0.v = true;
        return uj6VarV0;
    }

    @Override // com.aibrowser.runtime.j2
    public final List u0() {
        if (!this.v) {
            lw.r("Type parameter descriptor is not initialized: ".concat(x0()));
            return null;
        }
        ArrayList arrayList = this.u;
        if (arrayList != null) {
            return arrayList;
        }
        B(28);
        throw null;
    }

    public final String x0() {
        return getName() + " declared in " + rf1.f(q());
    }
}
