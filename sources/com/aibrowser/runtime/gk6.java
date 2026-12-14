package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gk6 {
    public static final gk6 b = new gk6(ek6.a);
    public final ek6 a;

    public gk6(ek6 ek6Var) {
        this.a = ek6Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        if (i != 1 && i != 2 && i != 8 && i != 34 && i != 37) {
            switch (i) {
                default:
                    switch (i) {
                        default:
                            switch (i) {
                                default:
                                    switch (i) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 11:
                case lo8.c /* 12 */:
                case 13:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 1 && i != 2 && i != 8 && i != 34 && i != 37) {
            switch (i) {
                case 11:
                case lo8.c /* 12 */:
                case 13:
                    i2 = 2;
                    break;
                default:
                    switch (i) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            i2 = 2;
                            break;
                        default:
                            switch (i) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    i2 = 2;
                                    break;
                                default:
                                    switch (i) {
                                        case 40:
                                        case 41:
                                        case 42:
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
            case 2:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case 11:
            case lo8.c /* 12 */:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case 34:
            case 37:
            case 40:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                break;
            case 3:
                objArr[0] = "first";
                break;
            case 4:
                objArr[0] = "second";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                objArr[0] = "substitutionContext";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[0] = "context";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            default:
                objArr[0] = "substitution";
                break;
            case lo8.a /* 9 */:
            case 14:
                objArr[0] = "type";
                break;
            case lo8.b /* 10 */:
            case xb8.e /* 15 */:
                objArr[0] = "howThisTypeIsUsed";
                break;
            case 16:
            case 17:
            case 36:
                objArr[0] = "typeProjection";
                break;
            case 18:
            case 28:
                objArr[0] = "originalProjection";
                break;
            case 26:
                objArr[0] = "originalType";
                break;
            case 27:
                objArr[0] = "substituted";
                break;
            case 33:
                objArr[0] = "annotations";
                break;
            case 35:
            case 38:
                objArr[0] = "typeParameterVariance";
                break;
            case 39:
                objArr[0] = "projectionKind";
                break;
        }
        if (i == 1) {
            objArr[1] = "replaceWithNonApproximatingSubstitution";
        } else if (i == 2) {
            objArr[1] = "replaceWithContravariantApproximatingSubstitution";
        } else if (i == 8) {
            objArr[1] = "getSubstitution";
        } else if (i == 34) {
            objArr[1] = "filterOutUnsafeVariance";
        } else if (i != 37) {
            switch (i) {
                case 11:
                case lo8.c /* 12 */:
                case 13:
                    objArr[1] = "safeSubstitute";
                    break;
                default:
                    switch (i) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            objArr[1] = "unsafeSubstitute";
                            break;
                        default:
                            switch (i) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    objArr[1] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                                    break;
                                default:
                                    switch (i) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            objArr[1] = "combine";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "combine";
        }
        switch (i) {
            case 1:
            case 2:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case 11:
            case lo8.c /* 12 */:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case 34:
            case 37:
            case 40:
            case 41:
            case 42:
                break;
            case 3:
            case 4:
                objArr[2] = "createChainedSubstitutor";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            default:
                objArr[2] = "create";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[2] = "<init>";
                break;
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
                objArr[2] = "safeSubstitute";
                break;
            case 14:
            case xb8.e /* 15 */:
            case 16:
                objArr[2] = "substitute";
                break;
            case 17:
                objArr[2] = "substituteWithoutApproximation";
                break;
            case 18:
                objArr[2] = "unsafeSubstitute";
                break;
            case 26:
            case 27:
            case 28:
                objArr[2] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                break;
            case 33:
                objArr[2] = "filterOutUnsafeVariance";
                break;
            case 35:
            case 36:
            case 38:
            case 39:
                objArr[2] = "combine";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 1 && i != 2 && i != 8 && i != 34 && i != 37) {
            switch (i) {
                case 11:
                case lo8.c /* 12 */:
                case 13:
                    break;
                default:
                    switch (i) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            break;
                        default:
                            switch (i) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    break;
                                default:
                                    switch (i) {
                                        case 40:
                                        case 41:
                                        case 42:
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

    public static yp6 b(yp6 yp6Var, yp6 yp6Var2) {
        if (yp6Var == null) {
            a(38);
            throw null;
        }
        if (yp6Var2 == null) {
            a(39);
            throw null;
        }
        yp6 yp6Var3 = yp6.m;
        if (yp6Var == yp6Var3) {
            if (yp6Var2 != null) {
                return yp6Var2;
            }
            a(40);
            throw null;
        }
        if (yp6Var2 == yp6Var3) {
            if (yp6Var != null) {
                return yp6Var;
            }
            a(41);
            throw null;
        }
        if (yp6Var == yp6Var2) {
            if (yp6Var2 != null) {
                return yp6Var2;
            }
            a(42);
            throw null;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + yp6Var + "' and projection kind '" + yp6Var2 + "' cannot be combined");
    }

    public static int c(yp6 yp6Var, yp6 yp6Var2) {
        yp6 yp6Var3 = yp6.o;
        yp6 yp6Var4 = yp6.n;
        if (yp6Var == yp6Var4 && yp6Var2 == yp6Var3) {
            return 3;
        }
        return (yp6Var == yp6Var3 && yp6Var2 == yp6Var4) ? 2 : 1;
    }

    public static gk6 d(s43 s43Var) {
        if (s43Var == null) {
            a(6);
            throw null;
        }
        return new gk6(bj6.b.a(s43Var.o0(), s43Var.m0()));
    }

    public static gk6 e(ek6 ek6Var, ek6 ek6Var2) {
        if (ek6Var == null) {
            a(3);
            throw null;
        }
        if (ek6Var2 == null) {
            a(4);
            throw null;
        }
        if (ek6Var.e()) {
            ek6Var = ek6Var2;
        } else if (!ek6Var2.e()) {
            ek6Var = new ci1(ek6Var, ek6Var2);
        }
        return new gk6(ek6Var);
    }

    public static String g(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th) {
            if (jh8.a(th)) {
                throw th;
            }
            return "[Exception while computing toString(): " + th + "]";
        }
    }

    public final s43 f(s43 s43Var, yp6 yp6Var) {
        if (s43Var == null) {
            a(9);
            throw null;
        }
        if (this.a.e()) {
            return s43Var;
        }
        try {
            s43 s43VarB = i(new jy5(s43Var, yp6Var), null, 0).b();
            if (s43VarB != null) {
                return s43VarB;
            }
            a(12);
            throw null;
        } catch (fk6 e) {
            return xu1.c(vu1.u, e.getMessage());
        }
    }

    public final s43 h(s43 s43Var, yp6 yp6Var) throws fk6 {
        if (s43Var == null) {
            a(14);
            throw null;
        }
        if (yp6Var == null) {
            a(15);
            throw null;
        }
        ek6 ek6Var = this.a;
        zj6 jy5Var = new jy5(ek6Var.f(s43Var, yp6Var), yp6Var);
        if (!ek6Var.e()) {
            try {
                jy5Var = i(jy5Var, null, 0);
            } catch (fk6 unused) {
                jy5Var = null;
            }
        }
        if (ek6Var.a() || ek6Var.b()) {
            boolean zB = ek6Var.b();
            if (jy5Var == null) {
                jy5Var = null;
            } else if (!jy5Var.c()) {
                s43 s43VarB = jy5Var.b();
                s43VarB.getClass();
                if (lk6.c(s43VarB, th.y, null)) {
                    yp6 yp6VarA = jy5Var.a();
                    yp6VarA.getClass();
                    if (yp6VarA == yp6.o) {
                        jy5Var = new jy5((s43) xb8.a(s43VarB).b, yp6VarA);
                    } else if (zB) {
                        jy5Var = new jy5((s43) xb8.a(s43VarB).a, yp6VarA);
                    } else {
                        zl0 zl0Var = new zl0();
                        gk6 gk6Var = new gk6(zl0Var);
                        if (!zl0Var.e()) {
                            try {
                                jy5Var = gk6Var.i(jy5Var, null, 0);
                            } catch (fk6 unused2) {
                                jy5Var = null;
                            }
                        }
                    }
                }
            }
        }
        if (jy5Var == null) {
            return null;
        }
        return jy5Var.b();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:105:0x0212  */
    /* JADX WARN: Code duplicated, block: B:107:0x021a  */
    /* JADX WARN: Code duplicated, block: B:108:0x021d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0220  */
    /* JADX WARN: Code duplicated, block: B:111:0x0223  */
    /* JADX WARN: Code duplicated, block: B:114:0x0228  */
    /* JADX WARN: Code duplicated, block: B:116:0x022c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0234  */
    /* JADX WARN: Code duplicated, block: B:120:0x0243  */
    /* JADX WARN: Code duplicated, block: B:125:0x0264  */
    /* JADX WARN: Code duplicated, block: B:127:0x0288  */
    /* JADX WARN: Code duplicated, block: B:129:0x028b  */
    /* JADX WARN: Code duplicated, block: B:132:0x028f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0295  */
    /* JADX WARN: Code duplicated, block: B:140:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:144:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:159:0x02af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0130  */
    /* JADX WARN: Code duplicated, block: B:62:0x0141  */
    /* JADX WARN: Code duplicated, block: B:64:0x0151  */
    /* JADX WARN: Code duplicated, block: B:66:0x0157 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x015a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0162  */
    /* JADX WARN: Code duplicated, block: B:74:0x017e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0181  */
    /* JADX WARN: Code duplicated, block: B:80:0x018b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0192 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x0193 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0195  */
    /* JADX WARN: Code duplicated, block: B:86:0x019e  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:91:0x01be  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:96:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ee  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final zj6 i(zj6 zj6Var, tj6 tj6Var, int i) throws fk6 {
        s43 s43VarB;
        yp6 yp6VarA;
        pn6 pn6VarR0;
        g gVar;
        zr5 zr5Var;
        yp6 yp6Var;
        List listG;
        List listM0;
        ArrayList arrayList;
        boolean z;
        s43 s43VarD;
        tj6 tj6Var2;
        zj6 zj6Var2;
        zj6 zj6VarI;
        int iX;
        char c;
        gk6 gk6Var;
        ik2 ik2Var;
        int iC;
        vm vmVarR0;
        h41 h41Var;
        s43 s43VarH;
        wn wnVarC;
        int iX2;
        gk6 gk6Var2 = this;
        s43 s43VarH2 = null;
        if (zj6Var == null) {
            a(18);
            throw null;
        }
        ek6 ek6Var = gk6Var2.a;
        if (i > 100) {
            bv1.x("Recursion too deep. Most likely infinite loop while substituting ", g(zj6Var), "; substitution: ", g(ek6Var));
            return null;
        }
        if (!zj6Var.c()) {
            s43 s43VarB2 = zj6Var.b();
            byte b2 = 1;
            if (s43VarB2 instanceof nk6) {
                nk6 nk6Var = (nk6) s43VarB2;
                pn6 pn6VarK0 = nk6Var.k0();
                s43 s43VarB3 = nk6Var.B();
                zj6 zj6VarI2 = gk6Var2.i(new jy5(pn6VarK0, zj6Var.a()), tj6Var, i + 1);
                return zj6VarI2.c() ? zj6VarI2 : new jy5(v98.d(zj6VarI2.b().r0(), gk6Var2.h(s43VarB3, zj6Var.a())), zj6VarI2.a());
            }
            s43VarB2.getClass();
            s43VarB2.r0();
            if (!(s43VarB2.r0() instanceof yy4)) {
                zj6 zj6VarD = ek6Var.d(s43VarB2);
                if (zj6VarD == null) {
                    zj6VarD = null;
                } else if (s43VarB2.getAnnotations().J(dy5.y)) {
                    zi6 zi6VarO0 = zj6VarD.b().o0();
                    if (zi6VarO0 instanceof wy3) {
                        zj6 zj6Var3 = ((wy3) zi6VarO0).k;
                        yp6 yp6VarA2 = zj6Var3.a();
                        if (c(zj6Var.a(), yp6VarA2) == 3) {
                            zj6VarD = new jy5(zj6Var3.b());
                        } else if (tj6Var != null && c(tj6Var.D(), yp6VarA2) == 3) {
                            zj6VarD = new jy5(zj6Var3.b());
                        }
                    }
                }
                yp6 yp6VarA3 = zj6Var.a();
                int i2 = 0;
                if (zj6VarD == null && (s43VarB2.r0() instanceof k02)) {
                    vm vmVarR1 = s43VarB2.r0();
                    h41 h41Var2 = vmVarR1 instanceof h41 ? (h41) vmVarR1 : null;
                    if (!(h41Var2 != null ? h41Var2.f0() : false)) {
                        k02 k02Var = (k02) s43VarB2.r0();
                        zr5 zr5Var2 = k02Var.m;
                        zr5 zr5Var3 = k02Var.l;
                        int i3 = i + 1;
                        zj6 zj6VarI3 = gk6Var2.i(new jy5(zr5Var3, yp6VarA3), tj6Var, i3);
                        zj6 zj6VarI4 = gk6Var2.i(new jy5(zr5Var2, yp6VarA3), tj6Var, i3);
                        yp6 yp6VarA4 = zj6VarI3.a();
                        if (zj6VarI3.b() != zr5Var3 || zj6VarI4.b() != zr5Var2) {
                            return new jy5(yo8.a(r98.a(zj6VarI3.b()), r98.a(zj6VarI4.b())), yp6VarA4);
                        }
                    } else if (!y23.F(s43VarB2)) {
                        if (zj6VarD != null) {
                            iC = c(yp6VarA3, zj6VarD.a());
                            if (!(s43VarB2.o0() instanceof am0)) {
                                iX2 = ps4.x(iC);
                                if (iX2 != 1) {
                                    return new jy5(s43VarB2.o0().f().p(), yp6.o);
                                }
                                if (iX2 == 2) {
                                    throw new fk6("Out-projection in in-position");
                                }
                            }
                            vmVarR0 = s43VarB2.r0();
                            if (vmVarR0 instanceof h41) {
                                h41Var = (h41) vmVarR0;
                            } else {
                                h41Var = null;
                            }
                            if (h41Var != null) {
                                h41Var = null;
                            } else {
                                h41Var = null;
                            }
                            if (zj6VarD.c()) {
                                return zj6VarD;
                            }
                            if (h41Var != null) {
                                s43VarH = h41Var.R(zj6VarD.b());
                            } else {
                                s43VarH = lk6.h(zj6VarD.b(), s43VarB2.p0());
                            }
                            if (!s43VarB2.getAnnotations().isEmpty()) {
                                wnVarC = ek6Var.c(s43VarB2.getAnnotations());
                                if (wnVarC != null) {
                                    a(33);
                                    throw null;
                                }
                                if (wnVarC.J(dy5.y)) {
                                    wnVarC = new dz1(wnVarC, new yr4(b2));
                                }
                                s43VarH = u98.j(s43VarH, new yn(new wn[]{s43VarH.getAnnotations(), wnVarC}));
                            }
                            if (iC == 1) {
                                yp6VarA3 = b(yp6VarA3, zj6VarD.a());
                            }
                            return new jy5(s43VarH, yp6VarA3);
                        }
                        s43VarB = zj6Var.b();
                        yp6VarA = zj6Var.a();
                        if (!(s43VarB.o0().A() instanceof tj6)) {
                            pn6VarR0 = s43VarB.r0();
                            if (pn6VarR0 instanceof g) {
                                gVar = (g) pn6VarR0;
                            } else {
                                gVar = null;
                            }
                            if (gVar != null) {
                                zr5Var = gVar.m;
                            } else {
                                zr5Var = null;
                            }
                            yp6Var = yp6.m;
                            if (zr5Var != null) {
                                if (ek6Var instanceof ik2) {
                                    ik2Var = (ik2) ek6Var;
                                    if (ik2Var.d) {
                                        gk6Var = new gk6(new ik2(ik2Var.b, ik2Var.c, false));
                                    } else {
                                        gk6Var = gk6Var2;
                                    }
                                } else {
                                    gk6Var = gk6Var2;
                                }
                                s43VarH2 = gk6Var.h(zr5Var, yp6Var);
                            }
                            listG = s43VarB.o0().g();
                            listM0 = s43VarB.m0();
                            arrayList = new ArrayList(listG.size());
                            z = false;
                            while (i2 < listG.size()) {
                                tj6Var2 = (tj6) listG.get(i2);
                                zj6Var2 = (zj6) listM0.get(i2);
                                zj6VarI = gk6Var2.i(zj6Var2, tj6Var2, i + 1);
                                iX = ps4.x(c(tj6Var2.D(), zj6VarI.a()));
                                if (iX != 0) {
                                    if (iX != 1) {
                                        c = 2;
                                        if (iX == 2) {
                                        }
                                    } else {
                                        c = 2;
                                    }
                                    zj6VarI = lk6.j(tj6Var2);
                                } else {
                                    c = 2;
                                    if (tj6Var2.D() != yp6Var) {
                                        zj6VarI = new jy5(zj6VarI.b(), yp6Var);
                                    }
                                }
                                if (zj6VarI != zj6Var2) {
                                    z = true;
                                }
                                arrayList.add(zj6VarI);
                                i2++;
                                gk6Var2 = this;
                            }
                            if (z) {
                                listM0 = arrayList;
                            }
                            wn wnVarC2 = ek6Var.c(s43VarB.getAnnotations());
                            listM0.getClass();
                            wnVarC2.getClass();
                            s43VarD = r98.d(s43VarB, listM0, wnVarC2, 4);
                            if (s43VarD instanceof zr5) {
                                s43VarD = kw7.d((zr5) s43VarD, (zr5) s43VarH2);
                            }
                            return new jy5(s43VarD, yp6VarA);
                        }
                    }
                } else if (!y23.F(s43VarB2) && !zo8.a(s43VarB2)) {
                    if (zj6VarD != null) {
                        iC = c(yp6VarA3, zj6VarD.a());
                        if (!(s43VarB2.o0() instanceof am0)) {
                            iX2 = ps4.x(iC);
                            if (iX2 != 1) {
                                return new jy5(s43VarB2.o0().f().p(), yp6.o);
                            }
                            if (iX2 == 2) {
                                throw new fk6("Out-projection in in-position");
                            }
                        }
                        vmVarR0 = s43VarB2.r0();
                        if (vmVarR0 instanceof h41) {
                            h41Var = (h41) vmVarR0;
                        } else {
                            h41Var = null;
                        }
                        if (h41Var != null || !h41Var.f0()) {
                            h41Var = null;
                        }
                        if (zj6VarD.c()) {
                            return zj6VarD;
                        }
                        if (h41Var != null) {
                            s43VarH = h41Var.R(zj6VarD.b());
                        } else {
                            s43VarH = lk6.h(zj6VarD.b(), s43VarB2.p0());
                        }
                        if (!s43VarB2.getAnnotations().isEmpty()) {
                            wnVarC = ek6Var.c(s43VarB2.getAnnotations());
                            if (wnVarC != null) {
                                a(33);
                                throw null;
                            }
                            if (wnVarC.J(dy5.y)) {
                                wnVarC = new dz1(wnVarC, new yr4(b2));
                            }
                            s43VarH = u98.j(s43VarH, new yn(new wn[]{s43VarH.getAnnotations(), wnVarC}));
                        }
                        if (iC == 1) {
                            yp6VarA3 = b(yp6VarA3, zj6VarD.a());
                        }
                        return new jy5(s43VarH, yp6VarA3);
                    }
                    s43VarB = zj6Var.b();
                    yp6VarA = zj6Var.a();
                    if (!(s43VarB.o0().A() instanceof tj6)) {
                        pn6VarR0 = s43VarB.r0();
                        if (pn6VarR0 instanceof g) {
                            gVar = (g) pn6VarR0;
                        } else {
                            gVar = null;
                        }
                        if (gVar != null) {
                            zr5Var = gVar.m;
                        } else {
                            zr5Var = null;
                        }
                        yp6Var = yp6.m;
                        if (zr5Var != null) {
                            if (ek6Var instanceof ik2) {
                                ik2Var = (ik2) ek6Var;
                                if (ik2Var.d) {
                                    gk6Var = gk6Var2;
                                } else {
                                    gk6Var = new gk6(new ik2(ik2Var.b, ik2Var.c, false));
                                }
                            } else {
                                gk6Var = gk6Var2;
                            }
                            s43VarH2 = gk6Var.h(zr5Var, yp6Var);
                        }
                        listG = s43VarB.o0().g();
                        listM0 = s43VarB.m0();
                        arrayList = new ArrayList(listG.size());
                        z = false;
                        while (i2 < listG.size()) {
                            tj6Var2 = (tj6) listG.get(i2);
                            zj6Var2 = (zj6) listM0.get(i2);
                            zj6VarI = gk6Var2.i(zj6Var2, tj6Var2, i + 1);
                            iX = ps4.x(c(tj6Var2.D(), zj6VarI.a()));
                            if (iX != 0) {
                                if (iX != 1) {
                                    c = 2;
                                    if (iX == 2) {
                                    }
                                } else {
                                    c = 2;
                                }
                                zj6VarI = lk6.j(tj6Var2);
                            } else {
                                c = 2;
                                if (tj6Var2.D() != yp6Var && !zj6VarI.c()) {
                                    zj6VarI = new jy5(zj6VarI.b(), yp6Var);
                                }
                            }
                            if (zj6VarI != zj6Var2) {
                                z = true;
                            }
                            arrayList.add(zj6VarI);
                            i2++;
                            gk6Var2 = this;
                        }
                        if (z) {
                            listM0 = arrayList;
                        }
                        wn wnVarC3 = ek6Var.c(s43VarB.getAnnotations());
                        listM0.getClass();
                        wnVarC3.getClass();
                        s43VarD = r98.d(s43VarB, listM0, wnVarC3, 4);
                        if ((s43VarD instanceof zr5) && (s43VarH2 instanceof zr5)) {
                            s43VarD = kw7.d((zr5) s43VarD, (zr5) s43VarH2);
                        }
                        return new jy5(s43VarD, yp6VarA);
                    }
                }
            }
        }
        return zj6Var;
    }
}
