package com.aibrowser.runtime;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class ur5 extends g92 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ur5(f91 f91Var, ur5 ur5Var, wn wnVar, cv3 cv3Var, int i, qw5 qw5Var) {
        super(i, wnVar, f91Var, ur5Var, cv3Var, qw5Var);
        if (f91Var == null) {
            B(0);
            throw null;
        }
        if (wnVar == null) {
            B(1);
            throw null;
        }
        if (cv3Var == null) {
            B(2);
            throw null;
        }
        if (i == 0) {
            B(3);
            throw null;
        }
        if (qw5Var != null) {
        } else {
            B(4);
            throw null;
        }
    }

    public static /* synthetic */ void B(int i) {
        String str = (i == 13 || i == 18 || i == 23 || i == 24 || i == 29 || i == 30) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 13 || i == 18 || i == 23 || i == 24 || i == 29 || i == 30) ? 2 : 3];
        switch (i) {
            case 1:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case 27:
                objArr[0] = "annotations";
                break;
            case 2:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[0] = "name";
                break;
            case 3:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case 26:
                objArr[0] = "kind";
                break;
            case 4:
            case lo8.a /* 9 */:
            case 28:
                objArr[0] = "source";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case lo8.b /* 10 */:
            case xb8.e /* 15 */:
            case 20:
                objArr[0] = "typeParameters";
                break;
            case 11:
            case 16:
            case 21:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case lo8.c /* 12 */:
            case 17:
            case 22:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            case 14:
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 25:
                objArr[0] = "newOwner";
                break;
        }
        if (i == 13 || i == 18 || i == 23) {
            objArr[1] = "initialize";
        } else if (i == 24) {
            objArr[1] = "getOriginal";
        } else if (i == 29) {
            objArr[1] = "copy";
        } else if (i != 30) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i) {
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
                objArr[2] = "create";
                break;
            case lo8.b /* 10 */:
            case 11:
            case lo8.c /* 12 */:
            case 14:
            case xb8.e /* 15 */:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                break;
            case 25:
            case 26:
            case 27:
            case 28:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 13 && i != 18 && i != 23 && i != 24 && i != 29 && i != 30) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static ur5 D0(f91 f91Var, cv3 cv3Var, int i, qw5 qw5Var) {
        vn vnVar = pm8.m;
        if (cv3Var == null) {
            B(7);
            throw null;
        }
        if (i == 0) {
            B(8);
            throw null;
        }
        if (qw5Var != null) {
            return new ur5(f91Var, null, vnVar, cv3Var, i, qw5Var);
        }
        B(9);
        throw null;
    }

    @Override // com.aibrowser.runtime.ck0
    /* JADX INFO: renamed from: C0 */
    public ur5 P(f91 f91Var, fq3 fq3Var, uf1 uf1Var) {
        return (ur5) t0(f91Var, fq3Var, uf1Var);
    }

    @Override // com.aibrowser.runtime.i91
    /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final ur5 s0() {
        ur5 ur5Var = (ur5) super.s0();
        if (ur5Var != null) {
            return ur5Var;
        }
        B(24);
        throw null;
    }

    @Override // com.aibrowser.runtime.g92
    /* JADX INFO: renamed from: F0 */
    public final ur5 x0(e73 e73Var, e73 e73Var2, List list, List list2, List list3, s43 s43Var, fq3 fq3Var, uf1 uf1Var) {
        if (list == null) {
            B(14);
            throw null;
        }
        if (list2 == null) {
            B(15);
            throw null;
        }
        if (list3 == null) {
            B(16);
            throw null;
        }
        if (uf1Var != null) {
            return G0(e73Var, e73Var2, list, list2, list3, s43Var, fq3Var, uf1Var, null);
        }
        B(17);
        throw null;
    }

    public ur5 G0(e73 e73Var, e73 e73Var2, List list, List list2, List list3, s43 s43Var, fq3 fq3Var, uf1 uf1Var, Map map) {
        if (list == null) {
            B(19);
            throw null;
        }
        if (list2 == null) {
            B(20);
            throw null;
        }
        if (list3 == null) {
            B(21);
            throw null;
        }
        if (uf1Var == null) {
            B(22);
            throw null;
        }
        super.x0(e73Var, e73Var2, list, list2, list3, s43Var, fq3Var, uf1Var);
        if (map != null && !map.isEmpty()) {
            this.M = new LinkedHashMap(map);
        }
        return this;
    }

    @Override // com.aibrowser.runtime.g92, com.aibrowser.runtime.e92
    public d92 i0() {
        return y0(gk6.b);
    }

    @Override // com.aibrowser.runtime.g92
    public g92 u0(int i, wn wnVar, f91 f91Var, e92 e92Var, cv3 cv3Var, qw5 qw5Var) {
        if (f91Var == null) {
            B(25);
            throw null;
        }
        if (i == 0) {
            B(26);
            throw null;
        }
        if (wnVar == null) {
            B(27);
            throw null;
        }
        ur5 ur5Var = (ur5) e92Var;
        if (cv3Var == null) {
            cv3Var = getName();
        }
        return new ur5(f91Var, ur5Var, wnVar, cv3Var, i, qw5Var);
    }
}
