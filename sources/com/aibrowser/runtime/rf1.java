package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rf1 {
    public static final /* synthetic */ int a = 0;

    static {
        new c62("kotlin.jvm.JvmName");
    }

    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        switch (i) {
            case 4:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case lo8.c /* 12 */:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 4:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case lo8.c /* 12 */:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
            case 2:
            case 3:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case 11:
            case 13:
            case 14:
            case xb8.e /* 15 */:
            case 21:
            case 23:
            case 24:
            case 34:
            case 35:
            case 36:
            case 57:
            case 58:
            case 60:
            case 63:
            case 81:
            case 94:
                objArr[0] = "descriptor";
                break;
            case 4:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case lo8.c /* 12 */:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            case 16:
                objArr[0] = "first";
                break;
            case 17:
                objArr[0] = "second";
                break;
            case 18:
            case 19:
                objArr[0] = "aClass";
                break;
            case 20:
                objArr[0] = "kotlinType";
                break;
            case 25:
                objArr[0] = "declarationDescriptor";
                break;
            case 26:
            case 28:
                objArr[0] = "subClass";
                break;
            case 27:
            case 29:
            case 33:
                objArr[0] = "superClass";
                break;
            case 30:
            case 32:
            case 45:
            case 66:
                objArr[0] = "type";
                break;
            case 31:
                objArr[0] = "other";
                break;
            case 37:
                objArr[0] = "classKind";
                break;
            case 38:
            case 39:
            case 41:
            case 44:
            case 48:
            case 54:
            case 67:
            case 68:
            case 69:
            case 76:
            case 77:
                objArr[0] = "classDescriptor";
                break;
            case 46:
                objArr[0] = "typeConstructor";
                break;
            case 55:
                objArr[0] = "innerClassName";
                break;
            case 56:
                objArr[0] = "location";
                break;
            case 65:
                objArr[0] = "variable";
                break;
            case 70:
                objArr[0] = "f";
                break;
            case 72:
                objArr[0] = "current";
                break;
            case 73:
                objArr[0] = "result";
                break;
            case 74:
                objArr[0] = "memberDescriptor";
                break;
            case 78:
            case 79:
            case 80:
                objArr[0] = "annotated";
                break;
            case 84:
            case 86:
            case 89:
            case 91:
                objArr[0] = "scope";
                break;
            case 87:
            case 90:
            case 92:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case 4:
                objArr[1] = "getFqNameSafe";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[1] = "getFqNameUnsafe";
                break;
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
                objArr[1] = "getFqNameFromTopLevelClass";
                break;
            case lo8.c /* 12 */:
                objArr[1] = "getClassIdForNonLocalClass";
                break;
            case 22:
                objArr[1] = "getContainingModule";
                break;
            case 40:
                objArr[1] = "getSuperclassDescriptors";
                break;
            case 42:
            case 43:
                objArr[1] = "getSuperClassType";
                break;
            case 47:
                objArr[1] = "getClassDescriptorForTypeConstructor";
                break;
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
                objArr[1] = "getDefaultConstructorVisibility";
                break;
            case 59:
                objArr[1] = "unwrapFakeOverride";
                break;
            case 61:
            case 62:
                objArr[1] = "unwrapSubstitutionOverride";
                break;
            case 64:
                objArr[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 71:
                objArr[1] = "getAllOverriddenDescriptors";
                break;
            case 75:
                objArr[1] = "getAllOverriddenDeclarations";
                break;
            case 82:
            case 83:
                objArr[1] = "getContainingSourceFile";
                break;
            case 85:
                objArr[1] = "getAllDescriptors";
                break;
            case 88:
                objArr[1] = "getFunctionByName";
                break;
            case 93:
                objArr[1] = "getPropertyByName";
                break;
            case 95:
                objArr[1] = "getDirectMember";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
        }
        switch (i) {
            case 1:
                objArr[2] = "isLocal";
                break;
            case 2:
                objArr[2] = "getFqName";
                break;
            case 3:
                objArr[2] = "getFqNameSafe";
                break;
            case 4:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case lo8.c /* 12 */:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                objArr[2] = "getFqNameSafeIfPossible";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[2] = "getFqNameUnsafe";
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[2] = "getFqNameFromTopLevelClass";
                break;
            case 11:
                objArr[2] = "getClassIdForNonLocalClass";
                break;
            case 13:
                objArr[2] = "isExtension";
                break;
            case 14:
                objArr[2] = "isOverride";
                break;
            case xb8.e /* 15 */:
                objArr[2] = "isStaticDeclaration";
                break;
            case 16:
            case 17:
                objArr[2] = "areInSameModule";
                break;
            case 18:
            case 19:
                objArr[2] = "getParentOfType";
                break;
            case 20:
            case 23:
                objArr[2] = "getContainingModuleOrNull";
                break;
            case 21:
                objArr[2] = "getContainingModule";
                break;
            case 24:
                objArr[2] = "getContainingClass";
                break;
            case 25:
                objArr[2] = "isAncestor";
                break;
            case 26:
            case 27:
                objArr[2] = "isDirectSubclass";
                break;
            case 28:
            case 29:
                objArr[2] = "isSubclass";
                break;
            case 30:
            case 31:
                objArr[2] = "isSameClass";
                break;
            case 32:
            case 33:
                objArr[2] = "isSubtypeOfClass";
                break;
            case 34:
                objArr[2] = "isAnonymousObject";
                break;
            case 35:
                objArr[2] = "isAnonymousFunction";
                break;
            case 36:
                objArr[2] = "isEnumEntry";
                break;
            case 37:
                objArr[2] = "isKindOf";
                break;
            case 38:
                objArr[2] = "hasAbstractMembers";
                break;
            case 39:
                objArr[2] = "getSuperclassDescriptors";
                break;
            case 41:
                objArr[2] = "getSuperClassType";
                break;
            case 44:
                objArr[2] = "getSuperClassDescriptor";
                break;
            case 45:
                objArr[2] = "getClassDescriptorForType";
                break;
            case 46:
                objArr[2] = "getClassDescriptorForTypeConstructor";
                break;
            case 48:
                objArr[2] = "getDefaultConstructorVisibility";
                break;
            case 54:
            case 55:
            case 56:
                objArr[2] = "getInnerClassByName";
                break;
            case 57:
                objArr[2] = "isStaticNestedClass";
                break;
            case 58:
                objArr[2] = "unwrapFakeOverride";
                break;
            case 60:
                objArr[2] = "unwrapSubstitutionOverride";
                break;
            case 63:
                objArr[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 65:
            case 66:
                objArr[2] = "shouldRecordInitializerForProperty";
                break;
            case 67:
                objArr[2] = "classCanHaveAbstractFakeOverride";
                break;
            case 68:
                objArr[2] = "classCanHaveAbstractDeclaration";
                break;
            case 69:
                objArr[2] = "classCanHaveOpenMembers";
                break;
            case 70:
                objArr[2] = "getAllOverriddenDescriptors";
                break;
            case 72:
            case 73:
                objArr[2] = "collectAllOverriddenDescriptors";
                break;
            case 74:
                objArr[2] = "getAllOverriddenDeclarations";
                break;
            case 76:
                objArr[2] = "isSingletonOrAnonymousObject";
                break;
            case 77:
                objArr[2] = "canHaveDeclaredConstructors";
                break;
            case 78:
                objArr[2] = "getJvmName";
                break;
            case 79:
                objArr[2] = "findJvmNameAnnotation";
                break;
            case 80:
                objArr[2] = "hasJvmNameAnnotation";
                break;
            case 81:
                objArr[2] = "getContainingSourceFile";
                break;
            case 84:
                objArr[2] = "getAllDescriptors";
                break;
            case 86:
            case 87:
                objArr[2] = "getFunctionByName";
                break;
            case 89:
            case 90:
                objArr[2] = "getFunctionByNameOrNull";
                break;
            case 91:
            case 92:
                objArr[2] = "getPropertyByName";
                break;
            case 94:
                objArr[2] = "getDirectMember";
                break;
            default:
                objArr[2] = "getDispatchReceiverParameterIfNeeded";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case 4:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case lo8.c /* 12 */:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static void b(ak0 ak0Var, LinkedHashSet linkedHashSet) {
        if (ak0Var == null) {
            a(72);
            throw null;
        }
        if (linkedHashSet.contains(ak0Var)) {
            return;
        }
        Iterator it = ak0Var.s0().r().iterator();
        while (it.hasNext()) {
            ak0 ak0VarS0 = ((ak0) it.next()).s0();
            b(ak0VarS0, linkedHashSet);
            linkedHashSet.add(ak0VarS0);
        }
    }

    public static xq3 c(f91 f91Var) {
        if (f91Var == null) {
            a(21);
            throw null;
        }
        xq3 xq3VarD = d(f91Var);
        if (xq3VarD != null) {
            return xq3VarD;
        }
        a(22);
        throw null;
    }

    public static xq3 d(f91 f91Var) {
        if (f91Var == null) {
            a(23);
            throw null;
        }
        while (f91Var != null) {
            if (f91Var instanceof xq3) {
                return (xq3) f91Var;
            }
            if (f91Var instanceof rb3) {
                return ((rb3) f91Var).m;
            }
            f91Var = f91Var.q();
        }
        return null;
    }

    public static qe0 e(f91 f91Var) {
        qe0 qe0Var = qe0.t;
        if (f91Var instanceof zu4) {
            f91Var = ((zu4) f91Var).r;
        }
        if (f91Var instanceof h91) {
            ((h91) f91Var).d().getClass();
        }
        return qe0Var;
    }

    public static d62 f(f91 f91Var) {
        if (f91Var != null) {
            c62 c62VarG = g(f91Var);
            return c62VarG != null ? c62VarG.a : f(f91Var.q()).a(f91Var.getName());
        }
        a(2);
        throw null;
    }

    public static c62 g(f91 f91Var) {
        if (f91Var == null) {
            a(5);
            throw null;
        }
        if ((f91Var instanceof xq3) || xu1.f(f91Var)) {
            return c62.c;
        }
        if (f91Var instanceof rb3) {
            return ((rb3) f91Var).n;
        }
        if (f91Var instanceof ie4) {
            return ((je4) ((ie4) f91Var)).o;
        }
        return null;
    }

    public static f91 h(f91 f91Var, Class cls, boolean z) {
        if (f91Var == null) {
            return null;
        }
        if (z) {
            f91Var = f91Var.q();
        }
        while (f91Var != null) {
            if (cls.isInstance(f91Var)) {
                return f91Var;
            }
            f91Var = f91Var.q();
        }
        return null;
    }

    public static uq3 i(uq3 uq3Var) {
        if (uq3Var == null) {
            a(44);
            throw null;
        }
        for (s43 s43Var : uq3Var.m().d()) {
            if (s43Var == null) {
                a(45);
                throw null;
            }
            zi6 zi6VarO0 = s43Var.o0();
            if (zi6VarO0 == null) {
                a(46);
                throw null;
            }
            uq3 uq3Var2 = (uq3) zi6VarO0.A();
            if (uq3Var2 == null) {
                a(47);
                throw null;
            }
            if (uq3Var2.f0() != cq0.l) {
                return uq3Var2;
            }
        }
        return null;
    }

    public static boolean j(f91 f91Var) {
        return l(f91Var, cq0.k) && f91Var.getName().equals(kx5.a);
    }

    public static boolean k(f91 f91Var) {
        return l(f91Var, cq0.p) && ((uq3) f91Var).v0();
    }

    public static boolean l(f91 f91Var, cq0 cq0Var) {
        return (f91Var instanceof uq3) && ((uq3) f91Var).f0() == cq0Var;
    }

    public static boolean m(f91 f91Var) {
        if (f91Var == null) {
            a(1);
            throw null;
        }
        while (f91Var != null) {
            if (j(f91Var) || ((f91Var instanceof k91) && ((k91) f91Var).e() == vf1.f)) {
                return true;
            }
            f91Var = f91Var.q();
        }
        return false;
    }

    public static boolean n(s43 s43Var, f91 f91Var) {
        if (s43Var == null) {
            a(30);
            throw null;
        }
        if (f91Var == null) {
            a(31);
            throw null;
        }
        pq0 pq0VarA = s43Var.o0().A();
        if (pq0VarA == null) {
            return false;
        }
        f91 f91VarS0 = pq0VarA.s0();
        return (f91VarS0 instanceof pq0) && (f91Var instanceof pq0) && ((pq0) f91Var).m().equals(((pq0) f91VarS0).m());
    }

    public static boolean o(f91 f91Var) {
        return (l(f91Var, cq0.k) || l(f91Var, cq0.l)) && ((uq3) f91Var).n() == fq3.m;
    }

    public static boolean p(s43 s43Var, f91 f91Var) {
        if (s43Var == null) {
            a(32);
            throw null;
        }
        if (f91Var == null) {
            a(33);
            throw null;
        }
        if (n(s43Var, f91Var)) {
            return true;
        }
        Iterator it = s43Var.o0().d().iterator();
        while (it.hasNext()) {
            if (p((s43) it.next(), f91Var)) {
                return true;
            }
        }
        return false;
    }

    public static boolean q(f91 f91Var) {
        return f91Var != null && (f91Var.q() instanceof ie4);
    }

    public static ck0 r(ck0 ck0Var) {
        while (ck0Var.h() == 2) {
            Collection collectionR = ck0Var.r();
            if (collectionR.isEmpty()) {
                lw.o("Fake override should have at least one overridden descriptor: ", ck0Var);
                return null;
            }
            ck0Var = (ck0) collectionR.iterator().next();
        }
        return ck0Var;
    }
}
