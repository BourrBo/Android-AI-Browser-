package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.Resources;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vq5 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ vq5(Object obj, k82 k82Var, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
        this.n = k82Var;
        this.m = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v63, types: [com.aibrowser.runtime.k82] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.aibrowser.runtime.g11] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v12 */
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
    public final Object A(Object obj) throws IOException {
        gm2 gm2Var;
        bb6 bb6Var;
        boolean z;
        byte b = this.k;
        final byte b2 = 2;
        ?? r5 = 0;
        bb6 bb6Var2 = null;
        r5 = 0;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.m;
        Object obj3 = this.n;
        Object obj4 = this.l;
        boolean z2 = false;
        z = false;
        boolean z3 = false;
        z2 = false;
        final byte b3 = 1;
        switch (b) {
            case 0:
                return new xq5((z72) obj4, (z72) obj2, (yq5) obj, (k82) obj3);
            case 1:
                v vVar = (v) obj3;
                aa0 aa0Var = (aa0) obj;
                aa0Var.getClass();
                xy5 xy5Var = ((r46) obj4).l;
                c46 c46Var = (c46) xy5Var.getValue();
                if (qp2.o(c46Var.a, (String) obj2)) {
                    c46 c46VarA = c46.a(c46Var, null, false, null, false, false, null, null, null, 254);
                    xy5Var.getClass();
                    xy5Var.j(null, c46VarA);
                }
                vVar.A(aa0Var);
                return nm6Var;
            case 2:
                k82 k82Var = (k82) obj3;
                kb6 kb6Var = (kb6) ((m15) obj2).k;
                bb6 bb6VarF = ((gm2) obj4).f((List) obj);
                if (kb6Var != null) {
                    kb6Var.c(null, bb6VarF);
                }
                k82Var.A(bb6VarF);
                return nm6Var;
            case 3:
                v86 v86Var = (v86) obj2;
                i15 i15Var = (i15) obj3;
                i96 i96Var = (i96) obj;
                switch (((n03) obj4).ordinal()) {
                    case 0:
                        i96Var.e.a = null;
                        if (i96Var.g.l.length() > 0) {
                            if (!zb6.d(i96Var.f)) {
                                boolean zJ = i96Var.j();
                                long j = i96Var.f;
                                if (!zJ) {
                                    int iF = zb6.f(j);
                                    i96Var.E(iF, iF);
                                } else {
                                    int iG = zb6.g(j);
                                    i96Var.E(iG, iG);
                                }
                            } else {
                                i96Var.o();
                            }
                        }
                        break;
                    case 1:
                        i96Var.e.a = null;
                        if (i96Var.g.l.length() > 0) {
                            if (!zb6.d(i96Var.f)) {
                                boolean zJ2 = i96Var.j();
                                long j2 = i96Var.f;
                                if (!zJ2) {
                                    int iG2 = zb6.g(j2);
                                    i96Var.E(iG2, iG2);
                                } else {
                                    int iF2 = zb6.f(j2);
                                    i96Var.E(iF2, iF2);
                                }
                            } else {
                                i96Var.t();
                            }
                        }
                        break;
                    case 2:
                        i96Var.u();
                        break;
                    case 3:
                        i96Var.p();
                        break;
                    case 4:
                        i96Var.q();
                        break;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        i96Var.s();
                        break;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        i96Var.A();
                        break;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        i96Var.x();
                        break;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        i96Var.y();
                        break;
                    case lo8.a /* 9 */:
                        i96Var.z();
                        break;
                    case lo8.b /* 10 */:
                        i96Var.B();
                        break;
                    case 11:
                        i96Var.m();
                        break;
                    case lo8.c /* 12 */:
                    case 48:
                        break;
                    case 13:
                        i96Var.C();
                        break;
                    case 14:
                        i96Var.n();
                        break;
                    case xb8.e /* 15 */:
                        i96Var.w();
                        break;
                    case 16:
                        i96Var.v();
                        break;
                    case 17:
                        v86Var.b.a(false);
                        break;
                    case 18:
                        v86Var.b.o();
                        break;
                    case 19:
                        v86Var.b.c();
                        break;
                    case 20:
                        List listA = i96Var.a(new xn5((byte) 17));
                        if (listA != null) {
                            v86Var.a(listA);
                        }
                        break;
                    case 21:
                        List listA2 = i96Var.a(new xn5((byte) 18));
                        if (listA2 != null) {
                            v86Var.a(listA2);
                        }
                        break;
                    case 22:
                        List listA3 = i96Var.a(new xn5((byte) 19));
                        if (listA3 != null) {
                            v86Var.a(listA3);
                        }
                        break;
                    case 23:
                        List listA4 = i96Var.a(new xn5((byte) 20));
                        if (listA4 != null) {
                            v86Var.a(listA4);
                        }
                        break;
                    case 24:
                        List listA5 = i96Var.a(new xn5((byte) 21));
                        if (listA5 != null) {
                            v86Var.a(listA5);
                        }
                        break;
                    case 25:
                        List listA6 = i96Var.a(new xn5((byte) 22));
                        if (listA6 != null) {
                            v86Var.a(listA6);
                        }
                        break;
                    case 26:
                        i96Var.e.a = null;
                        an anVar = i96Var.g;
                        if (anVar.l.length() > 0) {
                            i96Var.E(0, anVar.l.length());
                        }
                        break;
                    case 27:
                        i96Var.o();
                        i96Var.D();
                        break;
                    case 28:
                        i96Var.t();
                        i96Var.D();
                        break;
                    case 29:
                        i96Var.B();
                        i96Var.D();
                        break;
                    case 30:
                        i96Var.m();
                        i96Var.D();
                        break;
                    case 31:
                        i96Var.C();
                        i96Var.D();
                        break;
                    case 32:
                        i96Var.n();
                        i96Var.D();
                        break;
                    case 33:
                        i96Var.w();
                        i96Var.D();
                        break;
                    case 34:
                        i96Var.v();
                        i96Var.D();
                        break;
                    case 35:
                        i96Var.p();
                        i96Var.D();
                        break;
                    case 36:
                        i96Var.u();
                        i96Var.D();
                        break;
                    case 37:
                        i96Var.q();
                        i96Var.D();
                        break;
                    case 38:
                        i96Var.s();
                        i96Var.D();
                        break;
                    case 39:
                        i96Var.A();
                        i96Var.D();
                        break;
                    case 40:
                        i96Var.x();
                        i96Var.D();
                        break;
                    case 41:
                        i96Var.y();
                        i96Var.D();
                        break;
                    case 42:
                        i96Var.z();
                        i96Var.D();
                        break;
                    case 43:
                        i96Var.e.a = null;
                        if (i96Var.g.l.length() > 0) {
                            long j3 = i96Var.f;
                            int i = zb6.c;
                            int i2 = (int) (j3 & 4294967295L);
                            i96Var.E(i2, i2);
                        }
                        break;
                    case 44:
                        if (!v86Var.e) {
                            v86Var.a(qp2.V(new pt0(1, "\n")));
                        } else {
                            i15Var.k = v86Var.a.x.l.r.b(v86Var.k);
                        }
                        break;
                    case 45:
                        if (!v86Var.e) {
                            v86Var.a(qp2.V(new pt0(1, "\t")));
                        } else {
                            i15Var.k = false;
                        }
                        break;
                    case 46:
                        v86Var.h.a(i96Var.i());
                        im6 im6Var = v86Var.h;
                        gm2 gm2Var2 = im6Var.a;
                        if (gm2Var2 != null && (gm2Var = (gm2) gm2Var2.k) != null) {
                            im6Var.a = gm2Var;
                            im6Var.c -= ((bb6) gm2Var2.l).a.l.length();
                            im6Var.b = new gm2(im6Var.b, (bb6) gm2Var2.l);
                            bb6Var = (bb6) gm2Var.l;
                        }
                        if (r5 != 0) {
                            r5 = bb6Var;
                            v86Var.j.A(r5);
                        }
                        break;
                    case 47:
                        im6 im6Var2 = v86Var.h;
                        gm2 gm2Var3 = im6Var2.b;
                        if (gm2Var3 != null) {
                            im6Var2.b = (gm2) gm2Var3.k;
                            bb6 bb6Var3 = (bb6) gm2Var3.l;
                            im6Var2.a = new gm2(im6Var2.a, bb6Var3);
                            im6Var2.c = bb6Var3.a.l.length() + im6Var2.c;
                            bb6Var2 = (bb6) gm2Var3.l;
                        }
                        if (bb6Var2 != null) {
                            v86Var.j.A(bb6Var2);
                        }
                        break;
                    default:
                        bv1.p();
                        return null;
                }
                r5 = bb6Var;
                return nm6Var;
            case 4:
                final y96 y96Var = (y96) obj4;
                final d31 d31Var = (d31) obj2;
                Context context = (Context) obj3;
                k66 k66Var = (k66) obj;
                k66Var.a();
                v66 v66Var = v66.Cut;
                boolean z4 = (zb6.d(y96Var.l().b) || !y96Var.h() || (y96Var.f instanceof nj4) || y96Var.h == null) ? false : true;
                final da6 da6Var = new da6(y96Var, r5, z2 ? (byte) 1 : (byte) 0);
                final byte b4 = z2 ? (byte) 1 : (byte) 0;
                ds3.j0(k66Var, context.getResources(), v66Var, z4, new tl5(new z72() { // from class: com.aibrowser.runtime.ba6
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b5 = b4;
                        nm6 nm6Var2 = nm6.a;
                        g31 g31Var = g31.n;
                        k82 k82Var2 = da6Var;
                        d31 d31Var2 = d31Var;
                        switch (b5) {
                            case 0:
                                qp2.U(d31Var2, null, g31Var, new ea6((byte) 0, null, k82Var2), 1);
                                break;
                            default:
                                qp2.U(d31Var2, null, g31Var, new ea6((byte) 1, null, k82Var2), 1);
                                break;
                        }
                        return nm6Var2;
                    }
                }, null, (byte) 1));
                v66 v66Var2 = v66.Copy;
                boolean z5 = (zb6.d(y96Var.l().b) || (y96Var.f instanceof nj4) || y96Var.h == null) ? false : true;
                final da6 da6Var2 = new da6(y96Var, r5, b3);
                final byte b5 = z2 ? (byte) 1 : (byte) 0;
                ds3.j0(k66Var, context.getResources(), v66Var2, z5, new tl5(new z72() { // from class: com.aibrowser.runtime.ba6
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b6 = b5;
                        nm6 nm6Var2 = nm6.a;
                        g31 g31Var = g31.n;
                        k82 k82Var2 = da6Var2;
                        d31 d31Var2 = d31Var;
                        switch (b6) {
                            case 0:
                                qp2.U(d31Var2, null, g31Var, new ea6((byte) 0, null, k82Var2), 1);
                                break;
                            default:
                                qp2.U(d31Var2, null, g31Var, new ea6((byte) 1, null, k82Var2), 1);
                                break;
                        }
                        return nm6Var2;
                    }
                }, null, (byte) 1));
                v66 v66Var3 = v66.Paste;
                boolean z6 = y96Var.h() && ((Boolean) y96Var.x.getValue()).booleanValue() && y96Var.h != null;
                final da6 da6Var3 = new da6(y96Var, r5, b2);
                final byte b6 = z2 ? (byte) 1 : (byte) 0;
                ds3.j0(k66Var, context.getResources(), v66Var3, z6, new tl5(new z72() { // from class: com.aibrowser.runtime.ba6
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b7 = b6;
                        nm6 nm6Var2 = nm6.a;
                        g31 g31Var = g31.n;
                        k82 k82Var2 = da6Var3;
                        d31 d31Var2 = d31Var;
                        switch (b7) {
                            case 0:
                                qp2.U(d31Var2, null, g31Var, new ea6((byte) 0, null, k82Var2), 1);
                                break;
                            default:
                                qp2.U(d31Var2, null, g31Var, new ea6((byte) 1, null, k82Var2), 1);
                                break;
                        }
                        return nm6Var2;
                    }
                }, null, (byte) 1));
                v66 v66Var4 = v66.SelectAll;
                boolean z7 = zb6.e(y96Var.l().b) != y96Var.l().a.l.length();
                final byte b7 = z2 ? (byte) 1 : (byte) 0;
                ds3.j0(k66Var, context.getResources(), v66Var4, z7, new tl5(new z72() { // from class: com.aibrowser.runtime.ca6
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b8 = b3;
                        nm6 nm6Var2 = nm6.a;
                        y96 y96Var2 = y96Var;
                        switch (b8) {
                            case 0:
                                return Boolean.valueOf(!y96Var2.B);
                            case 1:
                                bb6 bb6VarB = y96.b(y96Var2.l().a, fo2.d(0, y96Var2.l().a.l.length()));
                                y96Var2.c.A(bb6VarB);
                                long j4 = bb6VarB.b;
                                y96Var2.w = new zb6(j4);
                                y96Var2.u = bb6.a(y96Var2.u, null, j4, 5);
                                y96Var2.e(true);
                                return nm6Var2;
                            default:
                                z72 z72Var = y96Var2.g;
                                if (z72Var != null) {
                                    z72Var.a();
                                }
                                return nm6Var2;
                        }
                    }
                }, new z72() { // from class: com.aibrowser.runtime.ca6
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b8 = b7;
                        nm6 nm6Var2 = nm6.a;
                        y96 y96Var2 = y96Var;
                        switch (b8) {
                            case 0:
                                return Boolean.valueOf(!y96Var2.B);
                            case 1:
                                bb6 bb6VarB = y96.b(y96Var2.l().a, fo2.d(0, y96Var2.l().a.l.length()));
                                y96Var2.c.A(bb6VarB);
                                long j4 = bb6VarB.b;
                                y96Var2.w = new zb6(j4);
                                y96Var2.u = bb6.a(y96Var2.u, null, j4, 5);
                                y96Var2.e(true);
                                return nm6Var2;
                            default:
                                z72 z72Var = y96Var2.g;
                                if (z72Var != null) {
                                    z72Var.a();
                                }
                                return nm6Var2;
                        }
                    }
                }, (byte) 1));
                v66 v66Var5 = v66.Autofill;
                if (y96Var.h() && zb6.d(y96Var.l().b)) {
                    z2 = true;
                }
                ds3.j0(k66Var, context.getResources(), v66Var5, z2, new tl5(new z72() { // from class: com.aibrowser.runtime.ca6
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b8 = b2;
                        nm6 nm6Var2 = nm6.a;
                        y96 y96Var2 = y96Var;
                        switch (b8) {
                            case 0:
                                return Boolean.valueOf(!y96Var2.B);
                            case 1:
                                bb6 bb6VarB = y96.b(y96Var2.l().a, fo2.d(0, y96Var2.l().a.l.length()));
                                y96Var2.c.A(bb6VarB);
                                long j4 = bb6VarB.b;
                                y96Var2.w = new zb6(j4);
                                y96Var2.u = bb6.a(y96Var2.u, null, j4, 5);
                                y96Var2.e(true);
                                return nm6Var2;
                            default:
                                z72 z72Var = y96Var2.g;
                                if (z72Var != null) {
                                    z72Var.a();
                                }
                                return nm6Var2;
                        }
                    }
                }, null, (byte) 1));
                k66Var.a();
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                l15 l15Var = (l15) obj4;
                ra6 ra6Var = (ra6) obj2;
                l15Var.k = ll5.a(ra6Var.k().c());
                ((l15) obj3).k = 0L;
                ra6Var.x(true);
                o53 o53VarR = ra6Var.r();
                ra6Var.o.setValue(new c34(o53VarR != null ? o53VarR.e(0L) : 9205357640488583168L));
                ra6Var.C(kd2.k, l15Var.k);
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ra6 ra6Var2 = (ra6) obj2;
                w76 w76Var = (w76) obj3;
                c34 c34Var = (c34) obj;
                ((m73) obj4).a();
                boolean z8 = ra6Var2.j;
                rb6 rb6Var = ra6Var2.b;
                if (z8 && ra6Var2.i) {
                    w76Var.a();
                    if (ra6Var2.a.d().m.length() > 0) {
                        ra6Var2.y(true);
                    }
                    ra6Var2.z(nc6.k);
                    ra6Var2.w(h78.b(rb6Var, rb6Var.a(c34Var.a)));
                }
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ra6 ra6Var3 = (ra6) obj4;
                final d31 d31Var2 = (d31) obj2;
                Context context2 = (Context) obj3;
                k66 k66Var2 = (k66) obj;
                k66Var2.a();
                v66 v66Var6 = v66.Cut;
                boolean z9 = (zb6.d(ra6Var3.a.d().n) || !ra6Var3.n() || ra6Var3.d) ? false : true;
                g11 g11Var = null;
                final ta6 ta6Var = new ta6(ra6Var3, g11Var, z2 ? (byte) 1 : (byte) 0);
                z72 z72Var = new z72() { // from class: com.aibrowser.runtime.ba6
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b8 = b3;
                        nm6 nm6Var2 = nm6.a;
                        g31 g31Var = g31.n;
                        k82 k82Var2 = ta6Var;
                        d31 d31Var3 = d31Var2;
                        switch (b8) {
                            case 0:
                                qp2.U(d31Var3, null, g31Var, new ea6((byte) 0, null, k82Var2), 1);
                                break;
                            default:
                                qp2.U(d31Var3, null, g31Var, new ea6((byte) 1, null, k82Var2), 1);
                                break;
                        }
                        return nm6Var2;
                    }
                };
                Resources resources = context2.getResources();
                nc6 nc6Var = nc6.k;
                ds3.j0(k66Var2, resources, v66Var6, z9, new wb0(z72Var, (Object) null, ra6Var3, nc6Var, (byte) 14));
                v66 v66Var7 = v66.Copy;
                boolean z10 = (zb6.d(ra6Var3.a.d().n) || ra6Var3.d) ? false : true;
                final ta6 ta6Var2 = new ta6(ra6Var3, g11Var, b3);
                ds3.j0(k66Var2, context2.getResources(), v66Var7, z10, new wb0(new z72() { // from class: com.aibrowser.runtime.ba6
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b8 = b3;
                        nm6 nm6Var2 = nm6.a;
                        g31 g31Var = g31.n;
                        k82 k82Var2 = ta6Var2;
                        d31 d31Var3 = d31Var2;
                        switch (b8) {
                            case 0:
                                qp2.U(d31Var3, null, g31Var, new ea6((byte) 0, null, k82Var2), 1);
                                break;
                            default:
                                qp2.U(d31Var3, null, g31Var, new ea6((byte) 1, null, k82Var2), 1);
                                break;
                        }
                        return nm6Var2;
                    }
                }, (Object) null, ra6Var3, nc6Var, (byte) 14));
                v66 v66Var8 = v66.Paste;
                if (!ra6Var3.n()) {
                    z = false;
                } else if (ra6Var3.z.b) {
                    z = true;
                } else {
                    z72 z72Var2 = ra6Var3.n;
                    if (z72Var2 != null && z72Var2.a() != null) {
                        zu3.c();
                    }
                    z = false;
                }
                final ta6 ta6Var3 = new ta6(ra6Var3, g11Var, b2);
                ds3.j0(k66Var2, context2.getResources(), v66Var8, z, new wb0(new z72() { // from class: com.aibrowser.runtime.ba6
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b8 = b3;
                        nm6 nm6Var2 = nm6.a;
                        g31 g31Var = g31.n;
                        k82 k82Var2 = ta6Var3;
                        d31 d31Var3 = d31Var2;
                        switch (b8) {
                            case 0:
                                qp2.U(d31Var3, null, g31Var, new ea6((byte) 0, null, k82Var2), 1);
                                break;
                            default:
                                qp2.U(d31Var3, null, g31Var, new ea6((byte) 1, null, k82Var2), 1);
                                break;
                        }
                        return nm6Var2;
                    }
                }, (Object) null, ra6Var3, nc6Var, (byte) 14));
                v66 v66Var9 = v66.SelectAll;
                bg6 bg6Var = ra6Var3.a;
                ds3.j0(k66Var2, context2.getResources(), v66Var9, zb6.e(bg6Var.d().n) != bg6Var.d().m.length(), new wb0(new m20(ra6Var3, (byte) 8), new m20(ra6Var3, (byte) 7), ra6Var3, nc6.m, (byte) 14));
                v66 v66Var10 = v66.Autofill;
                if (ra6Var3.n() && zb6.d(ra6Var3.a.d().n)) {
                    z3 = true;
                }
                ds3.j0(k66Var2, context2.getResources(), v66Var10, z3, new wb0(new m20(ra6Var3, (byte) 9), (Object) null, ra6Var3, nc6Var, (byte) 14));
                k66Var2.a();
                return nm6Var;
            default:
                ya3 ya3Var = (ya3) obj;
                ya3Var.getClass();
                List list = ((mu6) ((ku3) obj4).getValue()).a;
                lu6 lu6Var = lu6.r;
                ya3Var.N(list.size(), new p8(list, (byte) 19), new p8(list, (byte) 20, false), new mv0(802480018, true, new w8(list, (k82) obj3, (gs6) obj2, (byte) 5)));
                return nm6Var;
        }
    }

    public /* synthetic */ vq5(Object obj, Object obj2, Object obj3, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
    }
}
