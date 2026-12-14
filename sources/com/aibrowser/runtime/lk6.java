package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class lk6 {
    public static final tu1 a = xu1.c(vu1.v, new String[0]);
    public static final tu1 b = xu1.c(vu1.s, new String[0]);
    public static final kk6 c = new kk6("NO_EXPECTED_TYPE");
    public static final kk6 d = new kk6("UNIT_EXPECTED_TYPE");

    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:75:0x010b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0120  */
    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        if (i != 4 && i != 9 && i != 11 && i != 15 && i != 17 && i != 19 && i != 26 && i != 35 && i != 48 && i != 53 && i != 6 && i != 7) {
            switch (i) {
                case 56:
                case 57:
                case 58:
                case 59:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 4 && i != 9 && i != 11 && i != 15 && i != 17 && i != 19 && i != 26 && i != 35 && i != 48 && i != 53 && i != 6 && i != 7) {
            switch (i) {
                case 56:
                case 57:
                case 58:
                case 59:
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
            case 4:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case lo8.a /* 9 */:
            case 11:
            case xb8.e /* 15 */:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case 56:
            case 57:
            case 58:
            case 59:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.b /* 10 */:
            case 18:
            case 23:
            case 25:
            case 27:
            case 28:
            case 29:
            case 30:
            case 38:
            case 40:
            default:
                objArr[0] = "type";
                break;
            case lo8.c /* 12 */:
                objArr[0] = "typeConstructor";
                break;
            case 13:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 14:
                objArr[0] = "refinedTypeFactory";
                break;
            case 16:
                objArr[0] = "parameters";
                break;
            case 20:
                objArr[0] = "subType";
                break;
            case 21:
                objArr[0] = "superType";
                break;
            case 22:
                objArr[0] = "substitutor";
                break;
            case 24:
                objArr[0] = "result";
                break;
            case 31:
            case 33:
                objArr[0] = "clazz";
                break;
            case 32:
                objArr[0] = "typeArguments";
                break;
            case 34:
                objArr[0] = "projections";
                break;
            case 36:
                objArr[0] = "a";
                break;
            case 37:
                objArr[0] = "b";
                break;
            case 39:
                objArr[0] = "typeParameters";
                break;
            case 41:
                objArr[0] = "typeParameterConstructors";
                break;
            case 42:
                objArr[0] = "specialType";
                break;
            case 43:
            case 44:
                objArr[0] = "isSpecialType";
                break;
            case 45:
            case 46:
                objArr[0] = "parameterDescriptor";
                break;
            case 47:
            case 51:
                objArr[0] = "numberValueTypeConstructor";
                break;
            case 49:
            case 50:
                objArr[0] = "supertypes";
                break;
            case 52:
            case 55:
                objArr[0] = "expectedType";
                break;
            case 54:
                objArr[0] = "literalTypeConstructor";
                break;
        }
        if (i == 4) {
            objArr[1] = "makeNullableAsSpecified";
        } else if (i == 9) {
            objArr[1] = "makeNullableIfNeeded";
        } else if (i == 11 || i == 15) {
            objArr[1] = "makeUnsubstitutedType";
        } else if (i == 17) {
            objArr[1] = "getDefaultTypeProjections";
        } else if (i == 19) {
            objArr[1] = "getImmediateSupertypes";
        } else if (i == 26) {
            objArr[1] = "getAllSupertypes";
        } else if (i == 35) {
            objArr[1] = "substituteProjectionsForParameters";
        } else if (i == 48) {
            objArr[1] = "getDefaultPrimitiveNumberType";
        } else if (i != 53) {
            if (i != 6 && i != 7) {
                switch (i) {
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                        objArr[1] = "getPrimitiveNumberType";
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                        break;
                }
            } else {
                objArr[1] = "makeNullableIfNeeded";
            }
        } else {
            objArr[1] = "getPrimitiveNumberType";
        }
        switch (i) {
            case 1:
                objArr[2] = "makeNullable";
                break;
            case 2:
                objArr[2] = "makeNotNullable";
                break;
            case 3:
                objArr[2] = "makeNullableAsSpecified";
                break;
            case 4:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case lo8.a /* 9 */:
            case 11:
            case xb8.e /* 15 */:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case 56:
            case 57:
            case 58:
            case 59:
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[2] = "makeNullableIfNeeded";
                break;
            case lo8.b /* 10 */:
                objArr[2] = "canHaveSubtypes";
                break;
            case lo8.c /* 12 */:
            case 13:
            case 14:
                objArr[2] = "makeUnsubstitutedType";
                break;
            case 16:
                objArr[2] = "getDefaultTypeProjections";
                break;
            case 18:
                objArr[2] = "getImmediateSupertypes";
                break;
            case 20:
            case 21:
            case 22:
                objArr[2] = "createSubstitutedSupertype";
                break;
            case 23:
            case 24:
                objArr[2] = "collectAllSupertypes";
                break;
            case 25:
                objArr[2] = "getAllSupertypes";
                break;
            case 27:
                objArr[2] = "isNullableType";
                break;
            case 28:
                objArr[2] = "acceptsNullable";
                break;
            case 29:
                objArr[2] = "hasNullableSuperType";
                break;
            case 30:
                objArr[2] = "getClassDescriptor";
                break;
            case 31:
            case 32:
                objArr[2] = "substituteParameters";
                break;
            case 33:
            case 34:
                objArr[2] = "substituteProjectionsForParameters";
                break;
            case 36:
            case 37:
                objArr[2] = "equalTypes";
                break;
            case 38:
            case 39:
                objArr[2] = "dependsOnTypeParameters";
                break;
            case 40:
            case 41:
                objArr[2] = "dependsOnTypeConstructors";
                break;
            case 42:
            case 43:
            case 44:
                objArr[2] = "contains";
                break;
            case 45:
            case 46:
                objArr[2] = "makeStarProjection";
                break;
            case 47:
            case 49:
                objArr[2] = "getDefaultPrimitiveNumberType";
                break;
            case 50:
                objArr[2] = "findByFqName";
                break;
            case 51:
            case 52:
            case 54:
            case 55:
                objArr[2] = "getPrimitiveNumberType";
                break;
            case 60:
                objArr[2] = "isTypeParameter";
                break;
            case 61:
                objArr[2] = "isReifiedTypeParameter";
                break;
            case 62:
                objArr[2] = "isNonReifiedTypeParameter";
                break;
            case 63:
                objArr[2] = "getTypeParameterDescriptorOrNull";
                break;
            default:
                objArr[2] = "noExpectedType";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 4 && i != 9 && i != 11 && i != 15 && i != 17 && i != 19 && i != 26 && i != 35 && i != 48 && i != 53 && i != 6 && i != 7) {
            switch (i) {
                case 56:
                case 57:
                case 58:
                case 59:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public static boolean b(s43 s43Var) {
        if (s43Var == null) {
            a(28);
            throw null;
        }
        if (s43Var.p0()) {
            return true;
        }
        return (s43Var.r0() instanceof k02) && b(((k02) s43Var.r0()).m);
    }

    public static boolean c(s43 s43Var, k82 k82Var, ru5 ru5Var) {
        if (s43Var == null) {
            return false;
        }
        pn6 pn6VarR0 = s43Var.r0();
        if (l(s43Var)) {
            return ((Boolean) k82Var.A(pn6VarR0)).booleanValue();
        }
        if (ru5Var != null && ru5Var.contains(s43Var)) {
            return false;
        }
        if (((Boolean) k82Var.A(pn6VarR0)).booleanValue()) {
            return true;
        }
        if (ru5Var == null) {
            ru5Var = new ru5();
        }
        ru5Var.add(s43Var);
        k02 k02Var = pn6VarR0 instanceof k02 ? (k02) pn6VarR0 : null;
        if (k02Var != null && (c(k02Var.l, k82Var, ru5Var) || c(k02Var.m, k82Var, ru5Var))) {
            return true;
        }
        if ((pn6VarR0 instanceof dc1) && c(((dc1) pn6VarR0).l, k82Var, ru5Var)) {
            return true;
        }
        zi6 zi6VarO0 = s43Var.o0();
        if (zi6VarO0 instanceof gp2) {
            Iterator it = ((gp2) zi6VarO0).l.iterator();
            while (it.hasNext()) {
                if (c((s43) it.next(), k82Var, ru5Var)) {
                    return true;
                }
            }
            return false;
        }
        for (zj6 zj6Var : s43Var.m0()) {
            if (!zj6Var.c() && c(zj6Var.b(), k82Var, ru5Var)) {
                return true;
            }
        }
        return false;
    }

    public static List d(List list) {
        if (list == null) {
            a(16);
            throw null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new jy5(((tj6) it.next()).Z()));
        }
        return is0.j1(arrayList);
    }

    public static boolean e(s43 s43Var) throws fk6 {
        if (s43Var == null) {
            a(27);
            throw null;
        }
        if (!s43Var.p0() && (!(s43Var.r0() instanceof k02) || !e(((k02) s43Var.r0()).m))) {
            if (!(s43Var.r0() instanceof dc1)) {
                if (f(s43Var)) {
                    if (!(s43Var.o0().A() instanceof uq3)) {
                        gk6 gk6VarD = gk6.d(s43Var);
                        Collection<s43> collectionD = s43Var.o0().d();
                        ArrayList arrayList = new ArrayList(collectionD.size());
                        for (s43 s43Var2 : collectionD) {
                            if (s43Var2 == null) {
                                a(21);
                                throw null;
                            }
                            s43 s43VarH = gk6VarD.h(s43Var2, yp6.m);
                            s43 s43VarH2 = s43VarH != null ? h(s43VarH, s43Var.p0()) : null;
                            if (s43VarH2 != null) {
                                arrayList.add(s43VarH2);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (e((s43) it.next())) {
                                return true;
                            }
                        }
                    }
                    return false;
                }
                zi6 zi6VarO0 = s43Var.o0();
                if (zi6VarO0 instanceof gp2) {
                    Iterator it2 = ((gp2) zi6VarO0).l.iterator();
                    while (it2.hasNext()) {
                        if (e((s43) it2.next())) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static boolean f(s43 s43Var) {
        if (s43Var == null) {
            a(60);
            throw null;
        }
        if ((s43Var.o0().A() instanceof tj6 ? (tj6) s43Var.o0().A() : null) != null) {
            return true;
        }
        s43Var.o0();
        return false;
    }

    public static pn6 g(s43 s43Var, boolean z) {
        if (s43Var == null) {
            a(3);
            throw null;
        }
        pn6 pn6VarS0 = s43Var.r0().s0(z);
        if (pn6VarS0 != null) {
            return pn6VarS0;
        }
        a(4);
        throw null;
    }

    public static s43 h(s43 s43Var, boolean z) {
        if (s43Var != null) {
            return z ? g(s43Var, true) : s43Var;
        }
        a(8);
        throw null;
    }

    public static zr5 i(zr5 zr5Var, boolean z) {
        if (zr5Var == null) {
            a(5);
            throw null;
        }
        if (!z) {
            return zr5Var;
        }
        zr5 zr5VarV0 = zr5Var.s0(true);
        if (zr5VarV0 != null) {
            return zr5VarV0;
        }
        a(6);
        throw null;
    }

    public static jy5 j(tj6 tj6Var) {
        if (tj6Var != null) {
            return new jy5(tj6Var);
        }
        a(45);
        throw null;
    }

    public static zj6 k(tj6 tj6Var, qs2 qs2Var) {
        if (tj6Var != null) {
            return qs2Var.a == ik6.k ? new jy5(t38.a(tj6Var)) : new jy5(tj6Var);
        }
        a(46);
        throw null;
    }

    public static boolean l(s43 s43Var) {
        if (s43Var != null) {
            return s43Var == c || s43Var == d;
        }
        a(0);
        throw null;
    }
}
