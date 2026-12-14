package com.aibrowser.runtime;

import android.content.Context;
import android.content.ContextWrapper;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tc3 implements k82 {
    public final /* synthetic */ byte k;

    public /* synthetic */ tc3(x75 x75Var) {
        this.k = (byte) 25;
    }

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
    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) throws Throwable {
        kg2 kg2Var;
        byte b = this.k;
        ww5Var = null;
        ww5 ww5Var = null;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return nm6Var;
            case 1:
                wm4 wm4Var = (wm4) obj;
                if (wm4Var.z()) {
                    gj3 gj3Var = wm4Var.l;
                    if (!gj3Var.y) {
                        k82 k82VarG = wm4Var.k.g();
                        if (wm4Var.k.f() != null) {
                            gj3Var.M0();
                        } else if (k82VarG == null) {
                            gj3Var.r = null;
                            gj3Var.s = null;
                            gj3Var.q = null;
                            gj3Var.M0();
                        } else {
                            gj3Var.r = null;
                            gj3Var.s = null;
                            gj3Var.q0(wm4Var, 9223372034707292159L, 0L);
                            gj3Var.q = k82VarG;
                        }
                    }
                }
                return nm6Var;
            case 2:
                wm4 wm4Var2 = (wm4) obj;
                if (wm4Var2.z() && (kg2Var = wm4Var2.m) != null) {
                    gj3 gj3Var2 = wm4Var2.l;
                    du3 du3Var = gj3Var2.B;
                    eu3 eu3Var = du3Var != null ? (eu3) du3Var.g(kg2Var) : null;
                    if (eu3Var != null) {
                        ew3 ew3Var = gj3Var2.A;
                        if (ew3Var != null) {
                            ew3Var.b(kg2Var);
                        }
                        gj3Var2.I0(eu3Var);
                        eu3Var.b();
                    }
                }
                return nm6Var;
            case 3:
                return new d10(y75.v((o31) obj));
            case 4:
                Context context = (Context) obj;
                context.getClass();
                if (context instanceof ContextWrapper) {
                    return ((ContextWrapper) context).getBaseContext();
                }
                return null;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                bw3 bw3Var = (bw3) obj;
                bw3Var.getClass();
                return bw3Var.m;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((cz3) obj).c();
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                qz3 qz3Var = (qz3) obj;
                i63 i63Var = qz3Var.E;
                try {
                    if (qz3Var.z()) {
                        qz3Var.z1(true);
                        break;
                    }
                    return nm6Var;
                } catch (Throwable th) {
                    i63Var.Z(th);
                    throw null;
                }
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                n84 n84Var = ((qz3) obj).d0;
                if (n84Var != null) {
                    ((vc2) n84Var).c();
                }
                return nm6Var;
            case lo8.a /* 9 */:
                e24 e24Var = (e24) obj;
                if (e24Var.z()) {
                    e24Var.k.z0();
                }
                return nm6Var;
            case lo8.b /* 10 */:
                return nm6Var;
            case 11:
                zl4 zl4Var = (zl4) obj;
                int i = yg.a;
                zn1 zn1Var = ie.b;
                zl4Var.getClass();
                Context context2 = (Context) qp2.g0(zl4Var, zn1Var);
                wc1 wc1Var = (wc1) qp2.g0(zl4Var, ay0.h);
                z74 z74Var = (z74) qp2.g0(zl4Var, a84.a);
                if (z74Var == null) {
                    return null;
                }
                return new nf(context2, wc1Var, z74Var.a, z74Var.b);
            case lo8.c /* 12 */:
                i63 i63Var2 = (i63) obj;
                if (i63Var2.I()) {
                    i63.U(i63Var2, false, 7);
                }
                return nm6Var;
            case 13:
                i63 i63Var3 = (i63) obj;
                if (i63Var3.I()) {
                    i63.W(i63Var3, false, 7);
                }
                return nm6Var;
            case 14:
                i63 i63Var4 = (i63) obj;
                if (i63Var4.I()) {
                    i63Var4.G();
                }
                return nm6Var;
            case xb8.e /* 15 */:
                i63 i63Var5 = (i63) obj;
                if (i63Var5.I()) {
                    i63Var5.V(false);
                }
                return nm6Var;
            case 16:
                i63 i63Var6 = (i63) obj;
                if (i63Var6.I()) {
                    i63Var6.V(false);
                }
                return nm6Var;
            case 17:
                i63 i63Var7 = (i63) obj;
                if (i63Var7.I()) {
                    i63Var7.T(false);
                }
                return nm6Var;
            case 18:
                i63 i63Var8 = (i63) obj;
                if (i63Var8.I()) {
                    i63Var8.T(false);
                }
                return nm6Var;
            case 19:
                obj.getClass();
                return Boolean.valueOf(!((r84) obj).z());
            case 20:
                return nm6Var;
            case 21:
                ((Context) obj).getClass();
                return lq1.k;
            case 22:
                a13 a13Var = (a13) obj;
                a13Var.a = (short) 6000;
                Float fValueOf = Float.valueOf(90.0f);
                a13Var.a(fValueOf, 300).b = rr3.a;
                a13Var.a(fValueOf, 1500);
                Float fValueOf2 = Float.valueOf(180.0f);
                a13Var.a(fValueOf2, 1800);
                a13Var.a(fValueOf2, 3000);
                Float fValueOf3 = Float.valueOf(270.0f);
                a13Var.a(fValueOf3, 3300);
                a13Var.a(fValueOf3, 4500);
                Float fValueOf4 = Float.valueOf(360.0f);
                a13Var.a(fValueOf4, 4800);
                a13Var.a(fValueOf4, 6000);
                return nm6Var;
            case 23:
                ju4 ju4Var = ju4.c;
                yz2[] yz2VarArr = sm5.a;
                tm5 tm5Var = rm5.c;
                yz2 yz2Var = sm5.a[1];
                tm5Var.getClass();
                ((um5) obj).a(tm5Var, ju4Var);
                return nm6Var;
            case 24:
                ((z72) obj).a();
                return nm6Var;
            case 25:
                ((m71) obj).getClass();
                throw new n04(0);
            case 26:
                return nm6Var;
            case 27:
                return new sb5((Map) obj);
            case 28:
                return obj;
            default:
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                k82 k82Var = (k82) sc5.i.l;
                Boolean bool = Boolean.FALSE;
                ww5 ww5Var2 = (qp2.o(obj2, bool) || obj2 == null) ? null : (ww5) k82Var.A(obj2);
                Object obj3 = list.get(1);
                ww5 ww5Var3 = (qp2.o(obj3, bool) || obj3 == null) ? null : (ww5) k82Var.A(obj3);
                Object obj4 = list.get(2);
                ww5 ww5Var4 = (qp2.o(obj4, bool) || obj4 == null) ? null : (ww5) k82Var.A(obj4);
                Object obj5 = list.get(3);
                if (!qp2.o(obj5, bool) && obj5 != null) {
                    ww5Var = (ww5) k82Var.A(obj5);
                }
                return new tb6(ww5Var2, ww5Var3, ww5Var4, ww5Var);
        }
    }

    public /* synthetic */ tc3(byte b) {
        this.k = b;
    }
}
