package com.aibrowser.runtime;

import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class oy2 extends yy2 implements j33, gy2, d03, aj6 {
    public static final HashSet n;
    public final Class l;
    public final b73 m = hw2.t(fc3.k, new hy2(this, (byte) 0));

    static {
        LinkedHashSet linkedHashSet = jx5.a;
        HashSet hashSet = new HashSet();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            hashSet.add(((aq0) it.next()).a().a.toString());
        }
        n = hashSet;
    }

    public oy2(Class cls) {
        this.l = cls;
    }

    public static wp0 f0(aq0 aq0Var, ra5 ra5Var) {
        wf1 wf1Var = ra5Var.a;
        oq1 oq1Var = new oq1(wf1Var.b, aq0Var.a, (byte) 0);
        cv3 cv3VarF = aq0Var.f();
        List listV = qp2.V(wf1Var.b.f().k("Any").Z());
        ci3 ci3Var = wf1Var.a;
        wp0 wp0Var = new wp0(oq1Var, cv3VarF, fq3.l, cq0.k, listV, ci3Var);
        wp0Var.B0(new c92(ci3Var, wp0Var, (byte) 1), sq1.k, null);
        return wp0Var;
    }

    @Override // com.aibrowser.runtime.gy2
    public final boolean B() {
        z13 z13VarJ0 = j0();
        return z13VarJ0 != null && dz.f.I(dz.a[14], z13VarJ0);
    }

    @Override // com.aibrowser.runtime.gy2
    public final String C() {
        a35 a35Var = ((ky2) this.m.getValue()).f;
        yz2 yz2Var = ky2.w[2];
        return (String) a35Var.a();
    }

    @Override // com.aibrowser.runtime.gy2
    public final boolean L(Object obj) {
        Map map = p15.d;
        Class cls = this.l;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return pj6.j0(num.intValue(), obj);
        }
        Class cls2 = (Class) p15.c.get(cls);
        if (cls2 != null) {
            cls = cls2;
        }
        return cls.isInstance(obj);
    }

    @Override // com.aibrowser.runtime.gy2
    public final Collection N() {
        return ((ky2) this.m.getValue()).a();
    }

    @Override // com.aibrowser.runtime.yy2
    public final Collection W() {
        Collection collectionB = i0().B();
        collectionB.getClass();
        return collectionB;
    }

    @Override // com.aibrowser.runtime.yy2
    public final Collection X() {
        z13 z13VarJ0 = j0();
        ArrayList arrayList = z13VarJ0 != null ? z13VarJ0.h : null;
        return arrayList == null ? lq1.k : arrayList;
    }

    @Override // com.aibrowser.runtime.yy2
    public final Collection Y(cv3 cv3Var) {
        um3 um3VarJ = i0().Z().J();
        ez3 ez3Var = ez3.l;
        Collection collectionG = um3VarJ.g(cv3Var, ez3Var);
        um3 um3VarO0 = i0().o0();
        um3VarO0.getClass();
        return is0.T0(collectionG, um3VarO0.g(cv3Var, ez3Var));
    }

    @Override // com.aibrowser.runtime.yy2
    public final su4 Z(int i) {
        uq3 uq3VarI0 = i0();
        hg1 hg1Var = uq3VarI0 instanceof hg1 ? (hg1) uq3VarI0 : null;
        if (hg1Var != null) {
            jv4 jv4Var = hg1Var.o;
            pa2 pa2Var = tx2.h;
            pa2Var.getClass();
            gw4 gw4Var = (gw4) fm7.b(jv4Var, pa2Var, i);
            if (gw4Var != null) {
                ah3 ah3Var = new ah3(this);
                xf1 xf1Var = hg1Var.v;
                return (su4) uo6.g(this.l, ah3Var, gw4Var, xf1Var.b, xf1Var.d, hg1Var.p, n.v);
            }
        }
        return null;
    }

    @Override // com.aibrowser.runtime.pp0
    public final Class a() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.yy2
    public final l23 a0(int i) {
        z13 z13VarJ0 = j0();
        if (z13VarJ0 != null) {
            return (l23) is0.G0(i, an8.a(z13VarJ0).a);
        }
        return null;
    }

    @Override // com.aibrowser.runtime.yy2
    public final Collection c0(cv3 cv3Var) {
        um3 um3VarJ = i0().Z().J();
        ez3 ez3Var = ez3.l;
        Collection collectionE = um3VarJ.e(cv3Var, ez3Var);
        um3 um3VarO0 = i0().o0();
        um3VarO0.getClass();
        return is0.T0(collectionE, um3VarO0.e(cv3Var, ez3Var));
    }

    @Override // com.aibrowser.runtime.gy2
    public final List d() {
        a35 a35Var = ((ky2) this.m.getValue()).k;
        yz2 yz2Var = ky2.w[8];
        Object objA = a35Var.a();
        objA.getClass();
        return (List) objA;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof oy2) && hw2.n(this).equals(hw2.n((gy2) obj));
    }

    public final aq0 g0() {
        mt4 mt4VarC;
        aq0 aq0Var = ua5.a;
        Class cls = this.l;
        if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            componentType.getClass();
            mt4VarC = componentType.isPrimitive() ? cx2.b(componentType.getSimpleName()).c() : null;
            if (mt4VarC != null) {
                return new aq0(ey5.k, mt4VarC.l);
            }
            c62 c62VarI = dy5.g.i();
            return new aq0(c62VarI.b(), c62VarI.a.g());
        }
        if (cls.equals(Void.TYPE)) {
            return ua5.a;
        }
        mt4VarC = cls.isPrimitive() ? cx2.b(cls.getSimpleName()).c() : null;
        if (mt4VarC != null) {
            return new aq0(ey5.k, mt4VarC.k);
        }
        aq0 aq0VarA = p15.a(cls);
        if (!aq0VarA.c) {
            String str = os2.a;
            aq0 aq0VarG = os2.g(aq0VarA.a());
            if (aq0VarG != null) {
                return aq0VarG;
            }
        }
        return aq0VarA;
    }

    @Override // com.aibrowser.runtime.dy2
    public final List getAnnotations() {
        a35 a35Var = ((ky2) this.m.getValue()).e;
        yz2 yz2Var = ky2.w[1];
        Object objA = a35Var.a();
        objA.getClass();
        return (List) objA;
    }

    @Override // com.aibrowser.runtime.gy2
    public final List getTypeParameters() {
        a35 a35Var = ((ky2) this.m.getValue()).i;
        yz2 yz2Var = ky2.w[6];
        Object objA = a35Var.a();
        objA.getClass();
        return (List) objA;
    }

    public final bq0 h0() {
        bq0 bq0VarA;
        z13 z13VarJ0 = j0();
        if (z13VarJ0 != null && (bq0VarA = dz.a(z13VarJ0)) != null) {
            return bq0VarA;
        }
        Class cls = this.l;
        if (cls.isAnnotation()) {
            return bq0.ANNOTATION_CLASS;
        }
        if (cls.isInterface()) {
            return bq0.INTERFACE;
        }
        if (cls.isEnum()) {
            return bq0.ENUM_CLASS;
        }
        return cls.getSuperclass().isEnum() ? bq0.ENUM_ENTRY : bq0.CLASS;
    }

    @Override // com.aibrowser.runtime.gy2
    public final int hashCode() {
        return hw2.n(this).hashCode();
    }

    public final uq3 i0() {
        return ((ky2) this.m.getValue()).b();
    }

    public final z13 j0() {
        return ((ky2) this.m.getValue()).c();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0052  */
    public final List k0(um3 um3Var, ly2 ly2Var) {
        ud1 ud1Var;
        ny2 ny2Var = new ny2(this, (byte) 0);
        Collection<f91> collectionA = ln7.a(um3Var, null, 3);
        ArrayList arrayList = new ArrayList();
        for (f91 f91Var : collectionA) {
            if (f91Var instanceof ck0) {
                ck0 ck0Var = (ck0) f91Var;
                if (qp2.o(ck0Var.e(), vf1.h)) {
                    ud1Var = null;
                } else if ((ck0Var.h() != 2) == (ly2Var == ly2.k)) {
                    ud1Var = (ud1) f91Var.w(ny2Var, nm6.a);
                } else {
                    ud1Var = null;
                }
            } else {
                ud1Var = null;
            }
            if (ud1Var != null) {
                arrayList.add(ud1Var);
            }
        }
        return is0.j1(arrayList);
    }

    @Override // com.aibrowser.runtime.gy2
    public final boolean o() {
        z13 z13VarJ0 = j0();
        if (z13VarJ0 != null) {
            return dz.e.I(dz.a[10], z13VarJ0);
        }
        Class cls = this.l;
        return (cls.getDeclaringClass() == null || Modifier.isStatic(cls.getModifiers())) ? false : true;
    }

    @Override // com.aibrowser.runtime.gy2
    public final String q() {
        a35 a35Var = ((ky2) this.m.getValue()).g;
        yz2 yz2Var = ky2.w[3];
        return (String) a35Var.a();
    }

    public final String toString() {
        aq0 aq0VarG0 = g0();
        c62 c62Var = aq0VarG0.a;
        return "class ".concat((c62Var.a.c() ? "" : l8.j(new StringBuilder(), c62Var.a.a, '.')).concat(q06.Z(aq0VarG0.b.a.a, '.', '$')));
    }

    @Override // com.aibrowser.runtime.gy2
    public final Collection v() {
        a35 a35Var = ((ky2) this.m.getValue()).h;
        yz2 yz2Var = ky2.w[4];
        Object objA = a35Var.a();
        objA.getClass();
        return (Collection) objA;
    }

    @Override // com.aibrowser.runtime.j33
    public final GenericDeclaration w() {
        return this.l;
    }
}
