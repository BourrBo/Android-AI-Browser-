package com.aibrowser.runtime;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class of8 {
    public static /* synthetic */ void a(int i) {
        String str = i != 18 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i != 18 ? 3 : 2];
        switch (i) {
            case 1:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case 13:
                objArr[0] = "membersFromSupertypes";
                break;
            case 2:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case 14:
                objArr[0] = "membersFromCurrent";
                break;
            case 3:
            case lo8.a /* 9 */:
            case xb8.e /* 15 */:
                objArr[0] = "classDescriptor";
                break;
            case 4:
            case lo8.b /* 10 */:
            case 16:
                objArr[0] = "errorReporter";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case 11:
            case 17:
                objArr[0] = "overridingUtil";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case lo8.c /* 12 */:
            case 19:
            default:
                objArr[0] = "name";
                break;
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            case 20:
                objArr[0] = "annotationClass";
                break;
        }
        if (i != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        } else {
            objArr[1] = "resolveOverrides";
        }
        switch (i) {
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
                objArr[2] = "resolveOverridesForStaticMembers";
                break;
            case lo8.c /* 12 */:
            case 13:
            case 14:
            case xb8.e /* 15 */:
            case 16:
            case 17:
                objArr[2] = "resolveOverrides";
                break;
            case 18:
                break;
            case 19:
            case 20:
                objArr[2] = "getAnnotationParameterByName";
                break;
            default:
                objArr[2] = "resolveOverridesForNonStaticMembers";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i == 18) {
            throw new IllegalStateException(str2);
        }
    }

    public static up6 b(cv3 cv3Var, uq3 uq3Var) {
        if (cv3Var == null) {
            a(19);
            throw null;
        }
        if (uq3Var == null) {
            a(20);
            throw null;
        }
        Collection collectionB = uq3Var.B();
        if (collectionB.size() != 1) {
            return null;
        }
        for (up6 up6Var : ((qp0) collectionB.iterator().next()).K()) {
            if (up6Var.getName().equals(cv3Var)) {
                return up6Var;
            }
        }
        return null;
    }

    public static LinkedHashSet c(cv3 cv3Var, Collection collection, Collection collection2, uq3 uq3Var, pu1 pu1Var, y74 y74Var, boolean z) {
        if (collection == null) {
            a(13);
            throw null;
        }
        if (uq3Var == null) {
            a(15);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        y74Var.h(cv3Var, collection, collection2, uq3Var, new qf1(pu1Var, linkedHashSet, z));
        return linkedHashSet;
    }

    public static LinkedHashSet d(cv3 cv3Var, AbstractCollection abstractCollection, Collection collection, uq3 uq3Var, pu1 pu1Var, y74 y74Var) {
        if (uq3Var != null) {
            return c(cv3Var, abstractCollection, collection, uq3Var, pu1Var, y74Var, false);
        }
        a(3);
        throw null;
    }

    public static LinkedHashSet e(cv3 cv3Var, Collection collection, AbstractCollection abstractCollection, uq3 uq3Var, y74 y74Var) {
        zs8 zs8Var = zs8.u;
        if (collection == null) {
            a(7);
            throw null;
        }
        if (uq3Var != null) {
            return c(cv3Var, collection, abstractCollection, uq3Var, zs8Var, y74Var, true);
        }
        a(9);
        throw null;
    }
}
