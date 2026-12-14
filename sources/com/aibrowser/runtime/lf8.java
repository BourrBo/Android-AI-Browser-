package com.aibrowser.runtime;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class lf8 {
    public static /* synthetic */ void a(int i) {
        String str = (i == 12 || i == 23 || i == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 12 || i == 23 || i == 25) ? 2 : 3];
        switch (i) {
            case 1:
            case 4:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case 14:
            case 16:
            case 18:
            case 31:
            case 33:
            case 35:
                objArr[0] = "annotations";
                break;
            case 2:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case lo8.a /* 9 */:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case 13:
            case xb8.e /* 15 */:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case 11:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case lo8.b /* 10 */:
                objArr[0] = "visibility";
                break;
            case lo8.c /* 12 */:
            case 23:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = "source";
                break;
            case 22:
            case 24:
            case 26:
                objArr[0] = "enumClass";
                break;
            case 27:
            case 28:
            case 29:
                objArr[0] = "descriptor";
                break;
            case 30:
            case 32:
            case 34:
                objArr[0] = "owner";
                break;
        }
        if (i == 12) {
            objArr[1] = "createSetter";
        } else if (i == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i) {
            case 3:
            case 4:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
                objArr[2] = "createSetter";
                break;
            case lo8.c /* 12 */:
            case 23:
            case 25:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case xb8.e /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case 24:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case 26:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case 27:
                objArr[2] = "isEnumValuesMethod";
                break;
            case 28:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case 29:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 30:
            case 31:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case 32:
            case 33:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case 34:
            case 35:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 12 && i != 23 && i != 25) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static e73 b(ak0 ak0Var, s43 s43Var, cv3 cv3Var, wn wnVar, int i) {
        if (ak0Var == null) {
            a(32);
            throw null;
        }
        if (wnVar == null) {
            a(33);
            throw null;
        }
        if (s43Var == null) {
            return null;
        }
        x01 x01Var = new x01(ak0Var, s43Var, cv3Var);
        m35 m35Var = gv3.a;
        return new e73(ak0Var, x01Var, wnVar, cv3.e(gv3.b + '_' + i));
    }

    public static vu4 c(su4 su4Var, wn wnVar) {
        return i(su4Var, wnVar, true, su4Var.d());
    }

    public static zu4 d(su4 su4Var, wn wnVar) {
        vn vnVar = pm8.m;
        qw5 qw5VarD = su4Var.d();
        if (qw5VarD != null) {
            return j(su4Var, wnVar, vnVar, true, su4Var.e(), qw5VarD);
        }
        a(6);
        throw null;
    }

    public static uu4 e(uq3 uq3Var) {
        if (uq3Var == null) {
            a(26);
            throw null;
        }
        xq3 xq3VarC = rf1.c(uq3Var);
        xq3VarC.getClass();
        uq3 uq3VarA = yi8.a(xq3VarC, xx5.A);
        if (uq3VarA == null) {
            return null;
        }
        vn vnVar = pm8.m;
        uf1 uf1Var = vf1.e;
        cv3 cv3Var = ey5.b;
        qw5 qw5VarD = uq3Var.d();
        fq3 fq3Var = fq3.l;
        uu4 uu4VarU0 = uu4.u0(uq3Var, fq3Var, uf1Var, false, cv3Var, 4, qw5VarD);
        vu4 vu4Var = new vu4(uu4VarU0, vnVar, fq3Var, uf1Var, false, false, false, 4, null, uq3Var.d());
        uu4VarU0.x0(vu4Var, null, null, null);
        ui6.l.getClass();
        ui6 ui6Var = ui6.m;
        zi6 zi6VarM = uq3VarA.m();
        List listSingletonList = Collections.singletonList(new jy5(uq3Var.Z()));
        ui6Var.getClass();
        zi6VarM.getClass();
        listSingletonList.getClass();
        zr5 zr5VarC = yo8.c(ui6Var, zi6VarM, listSingletonList, false);
        List list = Collections.EMPTY_LIST;
        uu4VarU0.A0(zr5VarC, list, null, null, list);
        vu4Var.v0(uu4VarU0.k());
        return uu4VarU0;
    }

    public static ur5 f(uq3 uq3Var) {
        if (uq3Var == null) {
            a(24);
            throw null;
        }
        vn vnVar = pm8.m;
        ur5 ur5VarD0 = ur5.D0(uq3Var, ey5.c, 4, uq3Var.d());
        up6 up6Var = new up6(ur5VarD0, null, 0, vnVar, cv3.e("value"), tf1.e(uq3Var).v(), false, false, false, null, uq3Var.d());
        List list = Collections.EMPTY_LIST;
        return ur5VarD0.x0(null, null, list, list, Collections.singletonList(up6Var), uq3Var.Z(), fq3.l, vf1.e);
    }

    public static ur5 g(uq3 uq3Var) {
        if (uq3Var == null) {
            a(22);
            throw null;
        }
        ur5 ur5VarD0 = ur5.D0(uq3Var, ey5.a, 4, uq3Var.d());
        List list = Collections.EMPTY_LIST;
        return ur5VarD0.x0(null, null, list, list, list, tf1.e(uq3Var).h(uq3Var.Z()), fq3.l, vf1.e);
    }

    public static e73 h(ak0 ak0Var, s43 s43Var, wn wnVar) {
        if (s43Var == null) {
            return null;
        }
        return new e73(ak0Var, new kw1(ak0Var, s43Var), wnVar);
    }

    public static vu4 i(su4 su4Var, wn wnVar, boolean z, qw5 qw5Var) {
        if (wnVar == null) {
            a(18);
            throw null;
        }
        if (qw5Var != null) {
            return new vu4(su4Var, wnVar, su4Var.n(), su4Var.e(), z, false, false, 1, null, qw5Var);
        }
        a(19);
        throw null;
    }

    public static zu4 j(su4 su4Var, wn wnVar, wn wnVar2, boolean z, uf1 uf1Var, qw5 qw5Var) {
        if (wnVar == null) {
            a(8);
            throw null;
        }
        if (wnVar2 == null) {
            a(9);
            throw null;
        }
        if (uf1Var == null) {
            a(10);
            throw null;
        }
        if (qw5Var == null) {
            a(11);
            throw null;
        }
        zu4 zu4Var = new zu4(su4Var, wnVar, su4Var.n(), uf1Var, z, false, false, 1, null, qw5Var);
        zu4Var.w = zu4.u0(zu4Var, su4Var.getType(), wnVar2);
        return zu4Var;
    }
}
