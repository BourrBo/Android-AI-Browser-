package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f98 {
    public static /* synthetic */ void a(int i) {
        Object[] objArr = new Object[3];
        switch (i) {
            case 1:
            case 4:
                objArr[0] = "b";
                break;
            case 2:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[0] = "typeCheckingProcedure";
                break;
            case 3:
            default:
                objArr[0] = "a";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case lo8.b /* 10 */:
                objArr[0] = "subtype";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case 11:
                objArr[0] = "supertype";
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[0] = "type";
                break;
            case lo8.a /* 9 */:
                objArr[0] = "typeProjection";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckerProcedureCallbacksImpl";
        switch (i) {
            case 3:
            case 4:
                objArr[2] = "assertEqualTypeConstructors";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[2] = "assertSubtype";
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
                objArr[2] = "capture";
                break;
            case lo8.b /* 10 */:
            case 11:
                objArr[2] = "noCorrespondingSupertype";
                break;
            default:
                objArr[2] = "assertEqualTypes";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static final void b(boolean z, z72 z72Var, z92 z92Var, int i) {
        z92Var.X(-361453782);
        int i2 = i | 6 | (z92Var.h(z72Var) ? 32 : 16);
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            Object objA = (hx3) z92Var.j(dh3.a);
            if (objA == null) {
                z92Var.W(535274673);
                objA = eh3.a(z92Var);
            } else {
                z92Var.W(535271790);
            }
            z92Var.p(false);
            if (objA == null) {
                lw.r("No NavigationEventDispatcherOwner was provided via LocalNavigationEventDispatcherOwner and no OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner. Please provide one of the two.");
                return;
            }
            boolean zF = z92Var.f(objA);
            Object objK = z92Var.K();
            Object obj = dx0.a;
            if (zF || objK == obj) {
                hx3 hx3Var = objA instanceof hx3 ? (hx3) objA : null;
                u51 u51VarB = hx3Var != null ? hx3Var.b() : null;
                g44 g44Var = objA instanceof g44 ? (g44) objA : null;
                objK = new x00(u51VarB, g44Var != null ? g44Var.a() : null);
                z92Var.g0(objK);
            }
            Object obj2 = (x00) objK;
            long j = z92Var.T;
            boolean zF2 = z92Var.f(obj2) | z92Var.e(j);
            Object objK2 = z92Var.K();
            Object obj3 = objK2;
            if (zF2 || objK2 == obj) {
                ew0 ew0Var = new ew0(new y00(j, objA));
                ew0Var.c = new t6((byte) 18);
                z92Var.g0(ew0Var);
                obj3 = ew0Var;
            }
            Object obj4 = (ew0) obj3;
            z92Var.W(-585307852);
            boolean zH = z92Var.h(obj4) | ((i2 & 112) == 32);
            Object objK3 = z92Var.K();
            if (zH || objK3 == obj) {
                objK3 = new f8(obj4, z72Var, (byte) 7);
                z92Var.g0(objK3);
            }
            rl3.n((z72) objK3, z92Var);
            boolean zH2 = z92Var.h(obj4);
            Object objK4 = z92Var.K();
            if (zH2 || objK4 == obj) {
                objK4 = new f0(obj4, (byte) 12);
                z92Var.g0(objK4);
            }
            fo2.a(true, obj4, null, (k82) objK4, z92Var, 6);
            boolean zH3 = z92Var.h(obj2) | z92Var.h(obj4);
            Object objK5 = z92Var.K();
            if (zH3 || objK5 == obj) {
                objK5 = new v(obj2, obj4, (byte) 11);
                z92Var.g0(objK5);
            }
            rl3.g(obj2, obj4, (k82) objK5, z92Var);
            z92Var.p(false);
            z = true;
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new z00(z, z72Var, i, (byte) 0);
        }
    }
}
