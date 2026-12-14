package com.aibrowser.runtime;

import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class x63 implements mw0 {
    public final i63 k;
    public ox0 l;
    public h16 m;
    public int n;
    public int o;
    public final du3 p;
    public final du3 q;
    public final q63 r;
    public final n63 s;
    public final du3 t;
    public final g16 u;
    public final du3 v;
    public final nu3 w;
    public int x;
    public int y;
    public final String z;

    public x63(i63 i63Var, h16 h16Var) {
        this.k = i63Var;
        this.m = h16Var;
        long[] jArr = gd5.a;
        this.p = new du3();
        this.q = new du3();
        this.r = new q63(this);
        this.s = new n63(this);
        this.t = new du3();
        this.u = new g16();
        this.v = new du3();
        this.w = new nu3(0, new Object[16]);
        this.z = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";
    }

    public static void b(o63 o63Var) {
        nk4 nk4Var = o63Var.f;
        if (nk4Var != null) {
            nk4Var.c();
            o63Var.f = null;
            tx0 tx0Var = o63Var.c;
            if (tx0Var != null) {
                tx0Var.m();
            }
            o63Var.c = null;
        }
    }

    public final void a(o63 o63Var, boolean z) {
        nk4 nk4Var = o63Var.f;
        if (nk4Var != null) {
            jv5 jv5VarS = qu2.s();
            k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
            jv5 jv5VarZ = qu2.z(jv5VarS);
            try {
                i63 i63Var = this.k;
                i63Var.A = true;
                if (z) {
                    while (!nk4Var.f()) {
                        try {
                            nk4Var.j(new bv1());
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                nk4Var.a();
                o63Var.f = null;
                i63Var.A = false;
                qu2.G(jv5VarS, jv5VarZ, k82VarE);
            } catch (Throwable th2) {
                qu2.G(jv5VarS, jv5VarZ, k82VarE);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x004f A[LOOP:0: B:5:0x0014->B:17:0x004f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[EDGE_INSN: B:21:0x0052->B:18:0x0052 BREAK  A[LOOP:0: B:5:0x0014->B:17:0x004f], SYNTHETIC] */
    @Override // com.aibrowser.runtime.mw0
    public final void c() {
        tx0 tx0Var;
        i63 i63Var = this.k;
        i63Var.A = true;
        du3 du3Var = this.p;
        Object[] objArr = du3Var.c;
        long[] jArr = du3Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && (tx0Var = ((o63) objArr[(i << 3) + i3]).c) != null) {
                            tx0Var.m();
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        i63Var.Q();
        i63Var.A = false;
        du3Var.a();
        this.q.a();
        this.y = 0;
        this.x = 0;
        this.t.a();
        h();
    }

    @Override // com.aibrowser.runtime.mw0
    public final void d() {
        i(true);
    }

    public final d16 e(Object obj) {
        return !this.k.I() ? new u63() : new v63(this, obj);
    }

    public final void f(int i) {
        boolean z;
        boolean z2 = false;
        this.x = 0;
        List listO = this.k.o();
        mu3 mu3Var = (mu3) listO;
        int i2 = (mu3Var.k.m - this.y) - 1;
        if (i <= i2) {
            this.u.clear();
            if (i <= i2) {
                int i3 = i;
                while (true) {
                    Object objG = this.p.g((i63) mu3Var.get(i3));
                    objG.getClass();
                    this.u.k.a(((o63) objG).a);
                    if (i3 == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            this.m.h(this.u);
            jv5 jv5VarS = qu2.s();
            k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
            jv5 jv5VarZ = qu2.z(jv5VarS);
            z = false;
            while (i2 >= i) {
                try {
                    i63 i63Var = (i63) ((mu3) listO).get(i2);
                    Object objG2 = this.p.g(i63Var);
                    objG2.getClass();
                    o63 o63Var = (o63) objG2;
                    Object obj = o63Var.a;
                    if (this.u.k.c(obj)) {
                        this.x++;
                        if (((Boolean) o63Var.g.getValue()).booleanValue()) {
                            m63 m63Var = i63Var.Q;
                            m63Var.p.v = g63.m;
                            mj3 mj3Var = m63Var.q;
                            if (mj3Var != null) {
                                mj3Var.T0();
                            }
                            l(o63Var, false);
                            if (o63Var.h) {
                                z = true;
                            }
                        }
                    } else {
                        i63 i63Var2 = this.k;
                        i63Var2.A = true;
                        this.p.l(i63Var);
                        tx0 tx0Var = o63Var.c;
                        if (tx0Var != null) {
                            tx0Var.m();
                        }
                        this.k.R(i2, 1);
                        i63Var2.A = false;
                    }
                    this.q.l(obj);
                    i2--;
                } catch (Throwable th) {
                    qu2.G(jv5VarS, jv5VarZ, k82VarE);
                    throw th;
                }
            }
            qu2.G(jv5VarS, jv5VarZ, k82VarE);
        } else {
            z = false;
        }
        if (z) {
            synchronized (sv5.c) {
                eu3 eu3Var = sv5.j.h;
                if (eu3Var != null && eu3Var.h()) {
                    z2 = true;
                }
            }
            if (z2) {
                sv5.c();
            }
        }
        h();
    }

    public final void g(Object obj) {
        h();
        i63 i63Var = (i63) this.t.l(obj);
        i63 i63Var2 = this.k;
        if (i63Var != null) {
            if (this.y <= 0) {
                rl2.b("No pre-composed items to dispose");
            }
            int i = ((mu3) i63Var2.o()).k.i(i63Var);
            if (i < ((mu3) i63Var2.o()).k.m - this.y) {
                rl2.b("Item is not in pre-composed item range");
            }
            this.x++;
            this.y--;
            o63 o63Var = (o63) this.p.g(i63Var);
            if (o63Var != null) {
                b(o63Var);
            }
            int i2 = (((mu3) i63Var2.o()).k.m - this.y) - this.x;
            j(i, i2);
            f(i2);
        }
        if (this.w.h(obj)) {
            i63.W(i63Var2, true, 6);
        }
    }

    public final void h() {
        int i = ((mu3) this.k.o()).k.m;
        int i2 = this.p.e;
        if (i2 != i) {
            rl2.a("Inconsistency between the count of nodes tracked by the state (" + i2 + ") and the children count on the SubcomposeLayout (" + i + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        int i3 = this.x;
        int i4 = this.y;
        if ((i - i3) - i4 < 0) {
            StringBuilder sbQ = ps4.q("Incorrect state. Total children ", i, ". Reusable children ", i3, ". Precomposed children ");
            sbQ.append(i4);
            rl2.a(sbQ.toString());
        }
        int i5 = this.t.e;
        int i6 = this.y;
        if (i5 == i6) {
            return;
        }
        rl2.a("Incorrect state. Precomposed children " + i6 + ". Map size " + i5);
    }

    public final void i(boolean z) {
        this.y = 0;
        this.t.a();
        List listO = this.k.o();
        int i = ((mu3) listO).k.m;
        if (this.x != i) {
            this.x = i;
            jv5 jv5VarS = qu2.s();
            k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
            jv5 jv5VarZ = qu2.z(jv5VarS);
            for (int i2 = 0; i2 < i; i2++) {
                try {
                    i63 i63Var = (i63) ((mu3) listO).get(i2);
                    o63 o63Var = (o63) this.p.g(i63Var);
                    if (o63Var != null && ((Boolean) o63Var.g.getValue()).booleanValue()) {
                        m63 m63Var = i63Var.Q;
                        m63Var.p.v = g63.m;
                        mj3 mj3Var = m63Var.q;
                        if (mj3Var != null) {
                            mj3Var.T0();
                        }
                        l(o63Var, z);
                        o63Var.a = y75.N;
                    }
                } catch (Throwable th) {
                    qu2.G(jv5VarS, jv5VarZ, k82VarE);
                    throw th;
                }
            }
            qu2.G(jv5VarS, jv5VarZ, k82VarE);
            this.q.a();
        }
        h();
    }

    public final void j(int i, int i2) {
        i63 i63Var = this.k;
        i63Var.A = true;
        i63Var.M(i, i2, 1);
        i63Var.A = false;
    }

    public final void k(Object obj, o82 o82Var, boolean z) {
        i63 i63Var = this.k;
        if (i63Var.I()) {
            h();
            if (this.q.c(obj)) {
                return;
            }
            this.v.l(obj);
            du3 du3Var = this.t;
            Object objG = du3Var.g(obj);
            if (objG == null) {
                objG = n(obj);
                if (objG != null) {
                    j(((mu3) i63Var.o()).k.i(objG), ((mu3) i63Var.o()).k.m);
                    this.y++;
                } else {
                    int i = ((mu3) i63Var.o()).k.m;
                    i63 i63Var2 = new i63(2);
                    i63Var.A = true;
                    i63Var.C(i, i63Var2);
                    i63Var.A = false;
                    this.y++;
                    objG = i63Var2;
                }
                du3Var.n(obj, objG);
            }
            m((i63) objG, obj, z, o82Var);
        }
    }

    public final void l(o63 o63Var, boolean z) {
        tx0 tx0Var;
        if (z || !o63Var.h) {
            o63Var.g = ip2.A(Boolean.FALSE);
        } else {
            o63Var.g.setValue(Boolean.FALSE);
        }
        if (o63Var.f != null) {
            b(o63Var);
            return;
        }
        if (z) {
            tx0 tx0Var2 = o63Var.c;
            if (tx0Var2 != null) {
                tx0Var2.l();
                return;
            }
            return;
        }
        e74 outOfFrameExecutor = ((sd) l63.a(this.k)).getOutOfFrameExecutor();
        if (outOfFrameExecutor != null) {
            ((sd) outOfFrameExecutor).D(new s6(o63Var, (byte) 29));
        } else {
            if (o63Var.h || (tx0Var = o63Var.c) == null) {
                return;
            }
            tx0Var.l();
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0092 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:44:0x0076, B:47:0x0082, B:58:0x00ab, B:60:0x00bd, B:63:0x00d2, B:65:0x00d6, B:77:0x011a, B:66:0x00e3, B:67:0x00ee, B:69:0x00f2, B:71:0x0107, B:75:0x0111, B:74:0x010c, B:76:0x0117, B:61:0x00c0, B:56:0x0092, B:57:0x009e, B:80:0x0124, B:81:0x012e), top: B:84:0x0076 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x009e A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:44:0x0076, B:47:0x0082, B:58:0x00ab, B:60:0x00bd, B:63:0x00d2, B:65:0x00d6, B:77:0x011a, B:66:0x00e3, B:67:0x00ee, B:69:0x00f2, B:71:0x0107, B:75:0x0111, B:74:0x010c, B:76:0x0117, B:61:0x00c0, B:56:0x0092, B:57:0x009e, B:80:0x0124, B:81:0x012e), top: B:84:0x0076 }] */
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
    public final void m(i63 i63Var, Object obj, boolean z, o82 o82Var) {
        boolean z2;
        du3 du3Var = this.p;
        Object objG = du3Var.g(i63Var);
        Object obj2 = objG;
        if (objG == null) {
            mv0 mv0Var = he.b;
            o63 o63Var = new o63();
            o63Var.a = obj;
            o63Var.b = mv0Var;
            o63Var.c = null;
            o63Var.g = ip2.A(Boolean.TRUE);
            du3Var.n(i63Var, o63Var);
            obj2 = o63Var;
        }
        o63 o63Var2 = (o63) obj2;
        boolean z3 = o63Var2.b != o82Var;
        if (o63Var2.f != null) {
            if (z3) {
                b(o63Var2);
            } else if (z) {
                return;
            } else {
                a(o63Var2, true);
            }
        }
        tx0 tx0Var = o63Var2.c;
        if (tx0Var != null) {
            synchronized (tx0Var.n) {
                z2 = tx0Var.x.e > 0;
            }
        } else {
            z2 = true;
        }
        if (z3 || z2 || o63Var2.d) {
            o63Var2.b = o82Var;
            if (o63Var2.f != null) {
                rl2.a("new subcompose call while paused composition is still active");
            }
            jv5 jv5VarS = qu2.s();
            k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
            jv5 jv5VarZ = qu2.z(jv5VarS);
            try {
                i63 i63Var2 = this.k;
                i63Var2.A = true;
                tx0 tx0Var2 = o63Var2.c;
                ox0 ox0Var = this.l;
                if (ox0Var == null) {
                    rl2.c("parent composition reference not set");
                    throw new lu0((char) 0);
                }
                if (tx0Var2 != null) {
                    if (tx0Var2.G == 3) {
                        if (z) {
                            ViewGroup.LayoutParams layoutParams = jy6.a;
                            tx0Var2 = bl7.a(new kr(i63Var), ox0Var);
                        } else {
                            ViewGroup.LayoutParams layoutParams2 = jy6.a;
                            tx0Var2 = new tx0(new kr(i63Var), ox0Var);
                        }
                    }
                } else if (z) {
                    ViewGroup.LayoutParams layoutParams3 = jy6.a;
                    tx0Var2 = bl7.a(new kr(i63Var), ox0Var);
                } else {
                    ViewGroup.LayoutParams layoutParams4 = jy6.a;
                    tx0Var2 = new tx0(new kr(i63Var), ox0Var);
                }
                o63Var2.c = tx0Var2;
                o82 mv0Var2 = o63Var2.b;
                if (((sd) l63.a(this.k)).getOutOfFrameExecutor() != null) {
                    o63Var2.h = false;
                } else {
                    o63Var2.h = true;
                    mv0Var2 = new mv0(1524156494, true, new k70(o63Var2, mv0Var2, (byte) 4));
                }
                if (z) {
                    if (o63Var2.e) {
                        tx0Var2.i();
                        tx0Var2.q();
                        o63Var2.f = tx0Var2.k(true, mv0Var2);
                    } else {
                        o63Var2.f = tx0Var2.k(tx0Var2.i(), mv0Var2);
                    }
                } else if (o63Var2.e) {
                    tx0Var2.i();
                    tx0Var2.q();
                    z92 z92Var = tx0Var2.F;
                    z92Var.z = 0;
                    z92Var.y = true;
                    tx0Var2.k.a(tx0Var2, mv0Var2);
                    if (z92Var.F || z92Var.z != 0) {
                        ur4.a("Cannot disable reuse from root if it was caused by other groups");
                    }
                    z92Var.z = -1;
                    z92Var.y = false;
                } else {
                    tx0Var2.A(mv0Var2);
                }
                o63Var2.e = false;
                i63Var2.A = false;
                qu2.G(jv5VarS, jv5VarZ, k82VarE);
                o63Var2.d = false;
            } catch (Throwable th) {
                qu2.G(jv5VarS, jv5VarZ, k82VarE);
                throw th;
            }
        }
    }

    public final i63 n(Object obj) {
        du3 du3Var;
        int i;
        if (this.x == 0) {
            return null;
        }
        mu3 mu3Var = (mu3) this.k.o();
        int i2 = mu3Var.k.m - this.y;
        int i3 = i2 - this.x;
        int i4 = i2 - 1;
        int i5 = i4;
        while (true) {
            du3Var = this.p;
            if (i5 < i3) {
                i = -1;
                break;
            }
            Object objG = du3Var.g((i63) mu3Var.get(i5));
            objG.getClass();
            if (qp2.o(((o63) objG).a, obj)) {
                i = i5;
                break;
            }
            i5--;
        }
        if (i == -1) {
            while (true) {
                if (i4 < i3) {
                    i5 = i4;
                    break;
                }
                Object objG2 = du3Var.g((i63) mu3Var.get(i4));
                objG2.getClass();
                o63 o63Var = (o63) objG2;
                Object obj2 = o63Var.a;
                if (obj2 == y75.N || this.m.i(obj, obj2)) {
                    o63Var.a = obj;
                    i5 = i4;
                    i = i5;
                    break;
                }
                i4--;
            }
        }
        if (i == -1) {
            return null;
        }
        if (i5 != i3) {
            j(i5, i3);
        }
        this.x--;
        i63 i63Var = (i63) mu3Var.get(i3);
        Object objG3 = du3Var.g(i63Var);
        objG3.getClass();
        o63 o63Var2 = (o63) objG3;
        o63Var2.g = ip2.A(Boolean.TRUE);
        o63Var2.e = true;
        o63Var2.d = true;
        return i63Var;
    }
}
