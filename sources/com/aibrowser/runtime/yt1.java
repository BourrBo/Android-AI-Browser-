package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yt1 extends vm3 {
    public final xh3 b;
    public final xh3 c;
    public final ai3 d;
    public final /* synthetic */ zt1 e;

    public yt1(zt1 zt1Var, ci3 ci3Var) {
        if (ci3Var == null) {
            h(0);
            throw null;
        }
        this.e = zt1Var;
        this.b = ci3Var.b(new xt1(this, (byte) 0));
        this.c = ci3Var.b(new xt1(this, (byte) 1));
        this.d = new ai3(ci3Var, new d2(this, (byte) 20));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    public static /* synthetic */ void h(int i) {
        String str;
        int i2;
        if (i != 3 && i != 7 && i != 9 && i != 12) {
            switch (i) {
                case xb8.e /* 15 */:
                case 16:
                case 17:
                case 18:
                case 19:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 3 && i != 7 && i != 9 && i != 12) {
            switch (i) {
                case xb8.e /* 15 */:
                case 16:
                case 17:
                case 18:
                case 19:
                    i2 = 2;
                    break;
                default:
                    i2 = 3;
                    break;
            }
        } else {
            i2 = 2;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
            case 4:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.b /* 10 */:
                objArr[0] = "name";
                break;
            case 2:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[0] = "location";
                break;
            case 3:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case lo8.a /* 9 */:
            case lo8.c /* 12 */:
            case xb8.e /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                break;
            case 11:
                objArr[0] = "fromSupertypes";
                break;
            case 13:
                objArr[0] = "kindFilter";
                break;
            case 14:
                objArr[0] = "nameFilter";
                break;
            case 20:
                objArr[0] = "p";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i == 3) {
            objArr[1] = "getContributedVariables";
        } else if (i == 7) {
            objArr[1] = "getContributedFunctions";
        } else if (i == 9) {
            objArr[1] = "getSupertypeScope";
        } else if (i != 12) {
            switch (i) {
                case xb8.e /* 15 */:
                    objArr[1] = "getContributedDescriptors";
                    break;
                case 16:
                    objArr[1] = "computeAllDeclarations";
                    break;
                case 17:
                    objArr[1] = "getFunctionNames";
                    break;
                case 18:
                    objArr[1] = "getClassifierNames";
                    break;
                case 19:
                    objArr[1] = "getVariableNames";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                    break;
            }
        } else {
            objArr[1] = "resolveFakeOverrides";
        }
        switch (i) {
            case 1:
            case 2:
                objArr[2] = "getContributedVariables";
                break;
            case 3:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case lo8.a /* 9 */:
            case lo8.c /* 12 */:
            case xb8.e /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
                break;
            case 4:
                objArr[2] = "computeProperties";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[2] = "getContributedFunctions";
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[2] = "computeFunctions";
                break;
            case lo8.b /* 10 */:
            case 11:
                objArr[2] = "resolveFakeOverrides";
                break;
            case 13:
            case 14:
                objArr[2] = "getContributedDescriptors";
                break;
            case 20:
                objArr[2] = "printScopeStructure";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 3 && i != 7 && i != 9 && i != 12) {
            switch (i) {
                case xb8.e /* 15 */:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Set a() {
        Set set = (Set) this.e.s.a();
        if (set != null) {
            return set;
        }
        h(17);
        throw null;
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Collection c(hf1 hf1Var, k82 k82Var) {
        if (hf1Var == null) {
            h(13);
            throw null;
        }
        Collection collection = (Collection) this.d.a();
        if (collection != null) {
            return collection;
        }
        h(15);
        throw null;
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Set d() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        h(18);
        throw null;
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Collection e(cv3 cv3Var, ez3 ez3Var) {
        if (cv3Var != null) {
            return (Collection) this.c.A(cv3Var);
        }
        h(1);
        throw null;
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Set f() {
        Set set = (Set) this.e.s.a();
        if (set != null) {
            return set;
        }
        h(19);
        throw null;
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Collection g(cv3 cv3Var, ez3 ez3Var) {
        if (cv3Var != null) {
            return (Collection) this.b.A(cv3Var);
        }
        h(5);
        throw null;
    }

    public final um3 i() {
        um3 um3VarJ = ((s43) ((g2) this.e.m()).d().iterator().next()).J();
        if (um3VarJ != null) {
            return um3VarJ;
        }
        h(9);
        throw null;
    }

    public final LinkedHashSet j(cv3 cv3Var, Collection collection) {
        if (collection == null) {
            h(11);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        y74.c.h(cv3Var, collection, Collections.EMPTY_SET, this.e, new eg1(linkedHashSet, (byte) 1));
        return linkedHashSet;
    }
}
