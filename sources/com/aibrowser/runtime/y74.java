package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.ServiceLoader;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y74 {
    public static final List b = is0.j1(ServiceLoader.load(ax1.class, ax1.class.getClassLoader()));
    public static final y74 c;
    public static final pm8 d;
    public final t43 a;

    static {
        pm8 pm8Var = new pm8((byte) 26);
        d = pm8Var;
        c = new y74(pm8Var);
    }

    public y74(t43 t43Var) {
        if (t43Var != null) {
            this.a = t43Var;
        } else {
            a(5);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        if (i != 11 && i != 12 && i != 16 && i != 21 && i != 93 && i != 96 && i != 101 && i != 42 && i != 43) {
            switch (i) {
                default:
                    switch (i) {
                        default:
                            switch (i) {
                                default:
                                    switch (i) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 24:
                case 25:
                case 26:
                case 27:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 11 && i != 12 && i != 16 && i != 21 && i != 93 && i != 96 && i != 101 && i != 42 && i != 43) {
            switch (i) {
                case 24:
                case 25:
                case 26:
                case 27:
                    i2 = 2;
                    break;
                default:
                    switch (i) {
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            i2 = 2;
                            break;
                        default:
                            switch (i) {
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    i2 = 2;
                                    break;
                                default:
                                    switch (i) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            i2 = 2;
                                            break;
                                        default:
                                            i2 = 3;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            i2 = 2;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[0] = "kotlinTypePreparator";
                break;
            case 2:
                objArr[0] = "customSubtype";
                break;
            case 3:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            default:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 4:
                objArr[0] = "equalityAxioms";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                objArr[0] = "axioms";
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
                objArr[0] = "candidateSet";
                break;
            case lo8.b /* 10 */:
                objArr[0] = "transformFirst";
                break;
            case 11:
            case lo8.c /* 12 */:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 42:
            case 43:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 88:
            case 89:
            case 90:
            case 93:
            case 96:
            case 101:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                break;
            case 13:
                objArr[0] = "f";
                break;
            case 14:
                objArr[0] = "g";
                break;
            case xb8.e /* 15 */:
            case 17:
                objArr[0] = "descriptor";
                break;
            case 18:
                objArr[0] = "result";
                break;
            case 19:
            case 22:
            case 28:
            case 38:
                objArr[0] = "superDescriptor";
                break;
            case 20:
            case 23:
            case 29:
            case 39:
                objArr[0] = "subDescriptor";
                break;
            case 40:
                objArr[0] = "firstParameters";
                break;
            case 41:
                objArr[0] = "secondParameters";
                break;
            case 44:
                objArr[0] = "typeInSuper";
                break;
            case 45:
                objArr[0] = "typeInSub";
                break;
            case 46:
            case 49:
            case 75:
                objArr[0] = "typeCheckerState";
                break;
            case 47:
                objArr[0] = "superTypeParameter";
                break;
            case 48:
                objArr[0] = "subTypeParameter";
                break;
            case 50:
                objArr[0] = "name";
                break;
            case 51:
                objArr[0] = "membersFromSupertypes";
                break;
            case 52:
                objArr[0] = "membersFromCurrent";
                break;
            case 53:
            case 59:
            case 62:
            case 84:
            case 87:
            case 94:
                objArr[0] = "current";
                break;
            case 54:
            case 60:
            case 64:
            case 85:
            case 104:
                objArr[0] = "strategy";
                break;
            case 55:
                objArr[0] = "overriding";
                break;
            case 56:
                objArr[0] = "fromSuper";
                break;
            case 57:
                objArr[0] = "fromCurrent";
                break;
            case 58:
                objArr[0] = "descriptorsFromSuper";
                break;
            case 61:
            case 63:
                objArr[0] = "notOverridden";
                break;
            case 65:
            case 67:
            case 71:
                objArr[0] = "a";
                break;
            case 66:
            case 68:
            case 73:
                objArr[0] = "b";
                break;
            case 69:
                objArr[0] = "candidate";
                break;
            case 70:
            case 86:
            case 91:
            case 107:
                objArr[0] = "descriptors";
                break;
            case 72:
                objArr[0] = "aReturnType";
                break;
            case 74:
                objArr[0] = "bReturnType";
                break;
            case 76:
            case 83:
                objArr[0] = "overridables";
                break;
            case 77:
            case 99:
                objArr[0] = "descriptorByHandle";
                break;
            case 92:
                objArr[0] = "classModality";
                break;
            case 95:
                objArr[0] = "toFilter";
                break;
            case 97:
            case 102:
                objArr[0] = "overrider";
                break;
            case 98:
            case 103:
                objArr[0] = "extractFrom";
                break;
            case 100:
                objArr[0] = "onConflict";
                break;
            case 105:
            case 106:
                objArr[0] = "memberDescriptor";
                break;
        }
        if (i == 11 || i == 12) {
            objArr[1] = "filterOverrides";
        } else if (i == 16) {
            objArr[1] = "getOverriddenDeclarations";
        } else if (i == 21) {
            objArr[1] = "isOverridableBy";
        } else if (i == 93) {
            objArr[1] = "getMinimalModality";
        } else if (i == 96) {
            objArr[1] = "filterVisibleFakeOverrides";
        } else if (i == 101) {
            objArr[1] = "extractMembersOverridableInBothWays";
        } else if (i != 42 && i != 43) {
            switch (i) {
                case 24:
                case 25:
                case 26:
                case 27:
                    objArr[1] = "isOverridableBy";
                    break;
                default:
                    switch (i) {
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            objArr[1] = "isOverridableByWithoutExternalConditions";
                            break;
                        default:
                            switch (i) {
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    objArr[1] = "selectMostSpecificMember";
                                    break;
                                default:
                                    switch (i) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            objArr[1] = "determineModalityForFakeOverride";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "createTypeCheckerState";
        }
        switch (i) {
            case 1:
            case 2:
                objArr[2] = "createWithTypePreparatorAndCustomSubtype";
                break;
            case 3:
            case 4:
                objArr[2] = "create";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[2] = "<init>";
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[2] = "filterOutOverridden";
                break;
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
                objArr[2] = "filterOverrides";
                break;
            case 11:
            case lo8.c /* 12 */:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 42:
            case 43:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 88:
            case 89:
            case 90:
            case 93:
            case 96:
            case 101:
                break;
            case 13:
            case 14:
                objArr[2] = "overrides";
                break;
            case xb8.e /* 15 */:
                objArr[2] = "getOverriddenDeclarations";
                break;
            case 17:
            case 18:
                objArr[2] = "collectOverriddenDeclarations";
                break;
            case 19:
            case 20:
            case 22:
            case 23:
                objArr[2] = "isOverridableBy";
                break;
            case 28:
            case 29:
                objArr[2] = "isOverridableByWithoutExternalConditions";
                break;
            case 38:
            case 39:
                objArr[2] = "getBasicOverridabilityProblem";
                break;
            case 40:
            case 41:
                objArr[2] = "createTypeCheckerState";
                break;
            case 44:
            case 45:
            case 46:
                objArr[2] = "areTypesEquivalent";
                break;
            case 47:
            case 48:
            case 49:
                objArr[2] = "areTypeParametersEquivalent";
                break;
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
                objArr[2] = "generateOverridesInFunctionGroup";
                break;
            case 55:
            case 56:
                objArr[2] = "isVisibleForOverride";
                break;
            case 57:
            case 58:
            case 59:
            case 60:
                objArr[2] = "extractAndBindOverridesForMember";
                break;
            case 61:
                objArr[2] = "allHasSameContainingDeclaration";
                break;
            case 62:
            case 63:
            case 64:
                objArr[2] = "createAndBindFakeOverrides";
                break;
            case 65:
            case 66:
                objArr[2] = "isMoreSpecific";
                break;
            case 67:
            case 68:
                objArr[2] = "isVisibilityMoreSpecific";
                break;
            case 69:
            case 70:
                objArr[2] = "isMoreSpecificThenAllOf";
                break;
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
                objArr[2] = "isReturnTypeMoreSpecific";
                break;
            case 76:
            case 77:
                objArr[2] = "selectMostSpecificMember";
                break;
            case 83:
            case 84:
            case 85:
                objArr[2] = "createAndBindFakeOverride";
                break;
            case 86:
            case 87:
                objArr[2] = "determineModalityForFakeOverride";
                break;
            case 91:
            case 92:
                objArr[2] = "getMinimalModality";
                break;
            case 94:
            case 95:
                objArr[2] = "filterVisibleFakeOverrides";
                break;
            case 97:
            case 98:
            case 99:
            case 100:
            case 102:
            case 103:
            case 104:
                objArr[2] = "extractMembersOverridableInBothWays";
                break;
            case 105:
                objArr[2] = "resolveUnknownVisibilityForMember";
                break;
            case 106:
                objArr[2] = "computeVisibilityToInherit";
                break;
            case 107:
                objArr[2] = "findMaxVisibility";
                break;
            default:
                objArr[2] = "createWithTypeRefiner";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 11 && i != 12 && i != 16 && i != 21 && i != 93 && i != 96 && i != 101 && i != 42 && i != 43) {
            switch (i) {
                case 24:
                case 25:
                case 26:
                case 27:
                    break;
                default:
                    switch (i) {
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            break;
                        default:
                            switch (i) {
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    break;
                                default:
                                    switch (i) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        throw new IllegalStateException(str2);
    }

    public static boolean b(s43 s43Var, s43 s43Var2, xi6 xi6Var) {
        if (s43Var == null) {
            a(44);
            throw null;
        }
        if (s43Var2 == null) {
            a(45);
            throw null;
        }
        if (zo8.a(s43Var) && zo8.a(s43Var2)) {
            return true;
        }
        return qe0.n(xi6Var, s43Var.r0(), s43Var2.r0());
    }

    public static void c(ck0 ck0Var, LinkedHashSet linkedHashSet) {
        if (ck0Var == null) {
            a(17);
            throw null;
        }
        if (ck0Var.h() != 2) {
            linkedHashSet.add(ck0Var);
        } else {
            if (ck0Var.r().isEmpty()) {
                lw.o("No overridden descriptors found for (fake override) ", ck0Var);
                return;
            }
            Iterator it = ck0Var.r().iterator();
            while (it.hasNext()) {
                c((ck0) it.next(), linkedHashSet);
            }
        }
    }

    public static ArrayList d(ak0 ak0Var) {
        e73 e73VarU = ak0Var.U();
        ArrayList arrayList = new ArrayList();
        if (e73VarU != null) {
            arrayList.add(e73VarU.getType());
        }
        Iterator it = ak0Var.K().iterator();
        while (it.hasNext()) {
            arrayList.add(((up6) it.next()).getType());
        }
        return arrayList;
    }

    public static void e(Collection collection, uq3 uq3Var, cs8 cs8Var) {
        fq3 fq3VarN;
        fq3 fq3Var;
        if (collection == null) {
            a(83);
            throw null;
        }
        if (uq3Var == null) {
            a(84);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            ck0 ck0Var = (ck0) obj;
            if (!vf1.e(ck0Var.e()) && vf1.f(ck0Var, uq3Var)) {
                arrayList.add(obj);
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        if (!zIsEmpty) {
            collection = arrayList;
        }
        Iterator it = collection.iterator();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            if (!it.hasNext()) {
                boolean zC = uq3Var.C();
                fq3 fq3Var2 = fq3.o;
                if (zC && uq3Var.n() != fq3Var2 && uq3Var.n() != fq3.m) {
                    z = true;
                }
                if (z2 && !z3) {
                    fq3Var = fq3.n;
                    break;
                }
                if (z2 || !z3) {
                    HashSet<ck0> hashSet = new HashSet();
                    for (ck0 ck0Var2 : collection) {
                        if (ck0Var2 == null) {
                            a(15);
                            throw null;
                        }
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        c(ck0Var2, linkedHashSet);
                        hashSet.addAll(linkedHashSet);
                    }
                    if (!hashSet.isEmpty()) {
                        f91 f91Var = (f91) hashSet.iterator().next();
                        int i = tf1.a;
                        f91Var.getClass();
                        xq3 xq3VarC = rf1.c(f91Var);
                        xq3VarC.getClass();
                        if (xq3VarC.W(hn7.a) != null) {
                            zu3.c();
                            return;
                        }
                    }
                    if (hashSet.size() > 1) {
                        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                        for (Object obj2 : hashSet) {
                            Iterator it2 = linkedHashSet2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    linkedHashSet2.add(obj2);
                                    break;
                                }
                                ak0 ak0Var = (ak0) obj2;
                                ak0 ak0Var2 = (ak0) it2.next();
                                if (!q(ak0Var, ak0Var2)) {
                                    if (q(ak0Var2, ak0Var)) {
                                        break;
                                    }
                                } else {
                                    it2.remove();
                                }
                            }
                        }
                        hashSet = linkedHashSet2;
                    }
                    fq3 fq3VarN2 = uq3Var.n();
                    if (fq3VarN2 == null) {
                        a(92);
                        throw null;
                    }
                    fq3VarN = fq3Var2;
                    for (ck0 ck0Var3 : hashSet) {
                        fq3 fq3VarN3 = (z && ck0Var3.n() == fq3Var2) ? fq3VarN2 : ck0Var3.n();
                        if (fq3VarN3.compareTo(fq3VarN) < 0) {
                            fq3VarN = fq3VarN3;
                        }
                    }
                } else {
                    fq3VarN = z ? uq3Var.n() : fq3Var2;
                    if (fq3VarN == null) {
                        a(90);
                        throw null;
                    }
                }
                fq3Var = fq3VarN;
                break;
            }
            ck0 ck0Var4 = (ck0) it.next();
            int iOrdinal = ck0Var4.n().ordinal();
            if (iOrdinal == 0) {
                fq3Var = fq3.l;
                break;
            } else if (iOrdinal == 1) {
                lw.o("Member cannot have SEALED modality: ", ck0Var4);
                return;
            } else if (iOrdinal == 2) {
                z2 = true;
            } else if (iOrdinal == 3) {
                z3 = true;
            }
        }
        ck0 ck0VarP = ((ck0) s(collection, new dj6((byte) 15))).P(uq3Var, fq3Var, zIsEmpty ? vf1.h : vf1.g);
        cs8Var.c(ck0VarP, collection);
        cs8Var.a(ck0VarP);
    }

    public static ArrayList g(Object obj, LinkedList linkedList, k82 k82Var, k82 k82Var2) {
        if (obj == null) {
            a(97);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        ak0 ak0Var = (ak0) k82Var.A(obj);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            ak0 ak0Var2 = (ak0) k82Var.A(next);
            if (obj == next) {
                it.remove();
            } else {
                int iJ = j(ak0Var, ak0Var2);
                if (iJ == 1) {
                    arrayList.add(next);
                    it.remove();
                } else if (iJ == 3) {
                    k82Var2.A(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    public static x74 i(ak0 ak0Var, ak0 ak0Var2) {
        boolean z;
        x74 x74VarC;
        if (ak0Var == null) {
            a(38);
            throw null;
        }
        if (ak0Var2 == null) {
            a(39);
            throw null;
        }
        boolean z2 = ak0Var instanceof e92;
        if ((z2 && !(ak0Var2 instanceof e92)) || (((z = ak0Var instanceof su4)) && !(ak0Var2 instanceof su4))) {
            return x74.c("Member kind mismatch");
        }
        if (!z2 && !z) {
            zu3.v("This type of CallableDescriptor cannot be checked for overridability: ", ak0Var);
            return null;
        }
        if (!ak0Var.getName().equals(ak0Var2.getName())) {
            return x74.c("Name mismatch");
        }
        if ((ak0Var.U() == null) != (ak0Var2.U() == null)) {
            x74VarC = x74.c("Receiver presence mismatch");
        } else {
            x74VarC = ak0Var.K().size() != ak0Var2.K().size() ? x74.c("Value parameter number mismatch") : null;
        }
        if (x74VarC != null) {
            return x74VarC;
        }
        return null;
    }

    public static int j(ak0 ak0Var, ak0 ak0Var2) {
        y74 y74Var = c;
        int iB = y74Var.l(ak0Var2, ak0Var, null).b();
        int iB2 = y74Var.m(ak0Var, ak0Var2, null, false).b();
        if (iB == 1 && iB2 == 1) {
            return 1;
        }
        return (iB == 3 || iB2 == 3) ? 3 : 2;
    }

    public static boolean k(ak0 ak0Var, ak0 ak0Var2) {
        if (ak0Var == null) {
            a(65);
            throw null;
        }
        if (ak0Var2 == null) {
            a(66);
            throw null;
        }
        s43 s43VarK = ak0Var.k();
        s43 s43VarK2 = ak0Var2.k();
        if (!p(ak0Var, ak0Var2)) {
            return false;
        }
        xi6 xi6VarF = c.f(ak0Var.getTypeParameters(), ak0Var2.getTypeParameters());
        if (ak0Var instanceof e92) {
            return o(ak0Var, s43VarK, ak0Var2, s43VarK2, xi6VarF);
        }
        if (!(ak0Var instanceof su4)) {
            throw new IllegalArgumentException("Unexpected callable: " + ak0Var.getClass());
        }
        su4 su4Var = (su4) ak0Var;
        su4 su4Var2 = (su4) ak0Var2;
        zu4 zu4VarC = su4Var.c();
        zu4 zu4VarC2 = su4Var2.c();
        if (!((zu4VarC == null || zu4VarC2 == null) ? true : p(zu4VarC, zu4VarC2))) {
            return false;
        }
        if (su4Var.T() && su4Var2.T()) {
            return qe0.n(xi6VarF, s43VarK.r0(), s43VarK2.r0());
        }
        return (su4Var.T() || !su4Var2.T()) && o(ak0Var, s43VarK, ak0Var2, s43VarK2, xi6VarF);
    }

    public static boolean o(ak0 ak0Var, s43 s43Var, ak0 ak0Var2, s43 s43Var2, xi6 xi6Var) {
        if (ak0Var == null) {
            a(71);
            throw null;
        }
        if (s43Var == null) {
            a(72);
            throw null;
        }
        if (ak0Var2 == null) {
            a(73);
            throw null;
        }
        if (s43Var2 == null) {
            a(74);
            throw null;
        }
        pn6 pn6VarR0 = s43Var.r0();
        pn6 pn6VarR1 = s43Var2.r0();
        hk6 hk6Var = xi6Var.c;
        if (pn6VarR0 == pn6VarR1) {
            return true;
        }
        o82 o82VarO = hk6Var.O();
        Boolean bool = o82VarO != null ? (Boolean) o82VarO.invoke(pn6VarR0, pn6VarR1) : null;
        return bool != null ? bool.booleanValue() : qe0.l.j(xi6Var, hk6Var, pn6VarR0, pn6VarR1);
    }

    public static boolean p(ak0 ak0Var, ak0 ak0Var2) {
        Integer numB = vf1.b(ak0Var.e(), ak0Var2.e());
        return numB == null || numB.intValue() >= 0;
    }

    public static boolean q(ak0 ak0Var, ak0 ak0Var2) {
        vj8 vj8Var = vj8.q;
        if (ak0Var == null) {
            a(13);
            throw null;
        }
        if (ak0Var2 == null) {
            a(14);
            throw null;
        }
        if (!ak0Var.equals(ak0Var2) && vj8Var.l(ak0Var.s0(), ak0Var2.s0(), false)) {
            return true;
        }
        ak0 ak0VarS0 = ak0Var2.s0();
        int i = rf1.a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        rf1.b(ak0Var.s0(), linkedHashSet);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            if (vj8Var.l(ak0VarS0, (ak0) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    public static void r(ck0 ck0Var, k82 k82Var) {
        uf1 uf1Var;
        uf1 uf1VarG;
        uf1 uf1Var2;
        if (ck0Var == null) {
            a(105);
            throw null;
        }
        for (ck0 ck0Var2 : ck0Var.r()) {
            if (ck0Var2.e() == vf1.g) {
                r(ck0Var2, k82Var);
            }
        }
        if (ck0Var.e() != vf1.g) {
            return;
        }
        Collection<ck0> collectionR = ck0Var.r();
        if (collectionR == null) {
            a(107);
            throw null;
        }
        if (!collectionR.isEmpty()) {
            Iterator it = collectionR.iterator();
            loop3: while (true) {
                uf1Var = null;
                while (true) {
                    if (!it.hasNext()) {
                        break loop3;
                    }
                    uf1 uf1VarE = ((ck0) it.next()).e();
                    if (uf1Var != null) {
                        Integer numB = vf1.b(uf1VarE, uf1Var);
                        if (numB != null) {
                            if (numB.intValue() > 0) {
                            }
                        }
                    }
                    uf1Var = uf1VarE;
                }
            }
            if (uf1Var == null) {
                uf1VarG = null;
                break;
            }
            Iterator it2 = collectionR.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    uf1VarG = uf1Var;
                    break;
                }
                Integer numB2 = vf1.b(uf1Var, ((ck0) it2.next()).e());
                if (numB2 == null || numB2.intValue() < 0) {
                    uf1VarG = null;
                    break;
                }
            }
        } else {
            uf1VarG = vf1.j;
        }
        if (uf1VarG == null) {
            uf1VarG = null;
            break;
        }
        if (ck0Var.h() == 2) {
            for (ck0 ck0Var3 : collectionR) {
                if (ck0Var3.n() != fq3.o && !ck0Var3.e().equals(uf1VarG)) {
                    uf1VarG = null;
                    break;
                }
            }
        } else {
            uf1VarG = vf1.g(uf1VarG.a.l());
        }
        if (uf1VarG == null) {
            if (k82Var != null) {
                k82Var.A(ck0Var);
            }
            uf1Var2 = vf1.e;
        } else {
            uf1Var2 = uf1VarG;
        }
        if (ck0Var instanceof uu4) {
            uu4 uu4Var = (uu4) ck0Var;
            if (uf1Var2 == null) {
                uu4.B(20);
                throw null;
            }
            uu4Var.t = uf1Var2;
            Iterator it3 = ((su4) ck0Var).u().iterator();
            while (it3.hasNext()) {
                r((qu4) it3.next(), uf1VarG == null ? null : k82Var);
            }
            return;
        }
        if (ck0Var instanceof g92) {
            g92 g92Var = (g92) ck0Var;
            if (uf1Var2 != null) {
                g92Var.v = uf1Var2;
                return;
            } else {
                g92.B(10);
                throw null;
            }
        }
        qu4 qu4Var = (qu4) ck0Var;
        qu4Var.u = uf1Var2;
        if (uf1Var2 != qu4Var.r.e()) {
            qu4Var.o = false;
        }
    }

    public static Object s(Collection collection, k82 k82Var) {
        Object next;
        s43 s43VarK;
        if (collection.size() == 1) {
            Object objC0 = is0.C0(collection);
            if (objC0 != null) {
                return objC0;
            }
            a(78);
            throw null;
        }
        ArrayList arrayList = new ArrayList(2);
        ArrayList arrayList2 = new ArrayList(js0.p0(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList2.add(k82Var.A(it.next()));
        }
        Object objC1 = is0.C0(collection);
        ak0 ak0Var = (ak0) k82Var.A(objC1);
        for (Object obj : collection) {
            ak0 ak0Var2 = (ak0) k82Var.A(obj);
            if (ak0Var2 == null) {
                a(69);
                throw null;
            }
            Iterator it2 = arrayList2.iterator();
            do {
                if (!it2.hasNext()) {
                    arrayList.add(obj);
                    break;
                }
            } while (k(ak0Var2, (ak0) it2.next()));
            if (k(ak0Var2, ak0Var) && !k(ak0Var, ak0Var2)) {
                objC1 = obj;
            }
        }
        if (arrayList.isEmpty()) {
            if (objC1 != null) {
                return objC1;
            }
            a(79);
            throw null;
        }
        if (arrayList.size() == 1) {
            Object objC2 = is0.C0(arrayList);
            if (objC2 != null) {
                return objC2;
            }
            a(80);
            throw null;
        }
        Iterator it3 = arrayList.iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
            s43VarK = ((ak0) k82Var.A(next)).k();
            s43VarK.getClass();
        } while (s43VarK.r0() instanceof k02);
        if (next != null) {
            return next;
        }
        Object objC3 = is0.C0(arrayList);
        if (objC3 != null) {
            return objC3;
        }
        a(82);
        throw null;
    }

    public final xi6 f(List list, List list2) {
        k2 k2Var = k2.c;
        if (list == null) {
            a(40);
            throw null;
        }
        if (list2 == null) {
            a(41);
            throw null;
        }
        boolean zIsEmpty = list.isEmpty();
        x43 x43Var = x43.a;
        t43 t43Var = this.a;
        if (zIsEmpty) {
            return new xi6(true, true, true, new d14((HashMap) null, t43Var), k2Var, x43Var);
        }
        HashMap map = new HashMap();
        for (int i = 0; i < list.size(); i++) {
            map.put(((tj6) list.get(i)).m(), ((tj6) list2.get(i)).m());
        }
        return new xi6(true, true, true, new d14(map, t43Var), k2Var, x43Var);
    }

    public final void h(cv3 cv3Var, Collection collection, Collection collection2, uq3 uq3Var, cs8 cs8Var) {
        Integer numB;
        if (collection == null) {
            a(51);
            throw null;
        }
        if (collection2 == null) {
            a(52);
            throw null;
        }
        if (uq3Var == null) {
            a(53);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            ck0 ck0Var = (ck0) it.next();
            if (ck0Var == null) {
                a(57);
                throw null;
            }
            ArrayList arrayList = new ArrayList(collection.size());
            ru5 ru5Var = new ru5();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                ck0 ck0Var2 = (ck0) it2.next();
                int iB = l(ck0Var2, ck0Var, uq3Var).b();
                boolean z = !vf1.e(ck0Var2.e()) && vf1.f(ck0Var2, ck0Var);
                int iX = ps4.x(iB);
                if (iX == 0) {
                    if (z) {
                        ru5Var.add(ck0Var2);
                    }
                    arrayList.add(ck0Var2);
                } else if (iX == 2) {
                    if (z) {
                        cs8Var.b(ck0Var2, ck0Var);
                    }
                    arrayList.add(ck0Var2);
                }
            }
            cs8Var.c(ck0Var, ru5Var);
            linkedHashSet.removeAll(arrayList);
        }
        if (linkedHashSet.size() >= 2) {
            f91 f91VarQ = ((ck0) linkedHashSet.iterator().next()).q();
            if (!linkedHashSet.isEmpty()) {
                Iterator it3 = linkedHashSet.iterator();
                while (it3.hasNext()) {
                    if (((ck0) it3.next()).q() != f91VarQ) {
                        LinkedList<ck0> linkedList = new LinkedList(linkedHashSet);
                        while (!linkedList.isEmpty()) {
                            linkedList.isEmpty();
                            ck0 ck0Var3 = null;
                            for (ck0 ck0Var4 : linkedList) {
                                if (ck0Var3 == null || ((numB = vf1.b(ck0Var3.e(), ck0Var4.e())) != null && numB.intValue() < 0)) {
                                    ck0Var3 = ck0Var4;
                                }
                            }
                            ck0Var3.getClass();
                            e(g(ck0Var3, linkedList, new dj6((byte) 16), new a2(cs8Var, ck0Var3, (byte) 11)), uq3Var, cs8Var);
                        }
                        return;
                    }
                }
            }
        }
        Iterator it4 = linkedHashSet.iterator();
        while (it4.hasNext()) {
            e(Collections.singleton((ck0) it4.next()), uq3Var, cs8Var);
        }
    }

    public final x74 l(ak0 ak0Var, ak0 ak0Var2, uq3 uq3Var) {
        if (ak0Var == null) {
            a(19);
            throw null;
        }
        if (ak0Var2 != null) {
            return m(ak0Var, ak0Var2, uq3Var, false);
        }
        a(20);
        throw null;
    }

    public final x74 m(ak0 ak0Var, ak0 ak0Var2, uq3 uq3Var, boolean z) {
        if (ak0Var == null) {
            a(22);
            throw null;
        }
        if (ak0Var2 == null) {
            a(23);
            throw null;
        }
        x74 x74VarN = n(ak0Var, ak0Var2, z);
        boolean z2 = x74VarN.b() == 1;
        List<ax1> list = b;
        for (ax1 ax1Var : list) {
            if (ax1Var.a() != 1 && (!z2 || ax1Var.a() != 2)) {
                int iX = ps4.x(ax1Var.b(ak0Var, ak0Var2, uq3Var));
                if (iX == 0) {
                    z2 = true;
                } else if (iX == 1) {
                    return x74.c("External condition");
                }
            }
        }
        if (!z2) {
            return x74VarN;
        }
        for (ax1 ax1Var2 : list) {
            if (ax1Var2.a() == 1) {
                int iX2 = ps4.x(ax1Var2.b(ak0Var, ak0Var2, uq3Var));
                if (iX2 == 0) {
                    lw.j("Contract violation in ", ax1Var2.getClass().getName(), " condition. It's not supposed to end with success");
                    return null;
                }
                if (iX2 == 1) {
                    return x74.c("External condition");
                }
            }
        }
        x74 x74Var = x74.c;
        if (x74Var != null) {
            return x74Var;
        }
        x74.a(0);
        throw null;
    }

    public final x74 n(ak0 ak0Var, ak0 ak0Var2, boolean z) {
        boolean zBooleanValue;
        if (ak0Var == null) {
            a(28);
            throw null;
        }
        if (ak0Var2 == null) {
            a(29);
            throw null;
        }
        x74 x74VarI = i(ak0Var, ak0Var2);
        if (x74VarI != null) {
            return x74VarI;
        }
        ArrayList arrayListD = d(ak0Var);
        ArrayList arrayListD2 = d(ak0Var2);
        List typeParameters = ak0Var.getTypeParameters();
        List typeParameters2 = ak0Var2.getTypeParameters();
        if (typeParameters.size() != typeParameters2.size()) {
            for (int i = 0; i < arrayListD.size(); i++) {
                if (!u43.a.a((s43) arrayListD.get(i), (s43) arrayListD2.get(i))) {
                    return x74.c("Type parameter number mismatch");
                }
            }
            return new x74(3, "Type parameter number mismatch");
        }
        xi6 xi6VarF = f(typeParameters, typeParameters2);
        for (int i2 = 0; i2 < typeParameters.size(); i2++) {
            tj6 tj6Var = (tj6) typeParameters.get(i2);
            tj6 tj6Var2 = (tj6) typeParameters2.get(i2);
            if (tj6Var == null) {
                a(47);
                throw null;
            }
            if (tj6Var2 == null) {
                a(48);
                throw null;
            }
            List<s43> upperBounds = tj6Var.getUpperBounds();
            ArrayList arrayList = new ArrayList(tj6Var2.getUpperBounds());
            if (upperBounds.size() == arrayList.size()) {
                for (s43 s43Var : upperBounds) {
                    ListIterator listIterator = arrayList.listIterator();
                    do {
                        if (listIterator.hasNext()) {
                        }
                    } while (!b(s43Var, (s43) listIterator.next(), xi6VarF));
                    listIterator.remove();
                }
            }
            return x74.c("Type parameter bounds mismatch");
        }
        for (int i3 = 0; i3 < arrayListD.size(); i3++) {
            if (!b((s43) arrayListD.get(i3), (s43) arrayListD2.get(i3), xi6VarF)) {
                return x74.c("Value parameter type mismatch");
            }
        }
        if ((ak0Var instanceof e92) && (ak0Var2 instanceof e92) && ((e92) ak0Var).i() != ((e92) ak0Var2).i()) {
            return new x74(3, "Incompatible suspendability");
        }
        if (z) {
            s43 s43VarK = ak0Var.k();
            s43 s43VarK2 = ak0Var2.k();
            if (s43VarK != null && s43VarK2 != null && (!zo8.a(s43VarK2) || !zo8.a(s43VarK))) {
                pn6 pn6VarR0 = s43VarK2.r0();
                pn6 pn6VarR1 = s43VarK.r0();
                hk6 hk6Var = xi6VarF.c;
                if (pn6VarR0 == pn6VarR1) {
                    zBooleanValue = true;
                } else {
                    o82 o82VarO = hk6Var.O();
                    Boolean bool = o82VarO != null ? (Boolean) o82VarO.invoke(pn6VarR0, pn6VarR1) : null;
                    zBooleanValue = bool != null ? bool.booleanValue() : qe0.l.j(xi6VarF, hk6Var, pn6VarR0, pn6VarR1);
                }
                if (!zBooleanValue) {
                    return new x74(3, "Return type mismatch");
                }
            }
        }
        x74 x74Var = x74.c;
        if (x74Var != null) {
            return x74Var;
        }
        x74.a(0);
        throw null;
    }
}
