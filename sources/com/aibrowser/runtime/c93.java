package com.aibrowser.runtime;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c93 extends vm3 {
    public static final /* synthetic */ yz2[] m = {new xu4(c93.class, "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;", 0), new xu4(c93.class, "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;", 0), new xu4(c93.class, "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;", 0)};
    public final o b;
    public final c93 c;
    public final vh3 d;
    public final ai3 e;
    public final xh3 f;
    public final el1 g;
    public final xh3 h;
    public final ai3 i;
    public final ai3 j;
    public final ai3 k;
    public final xh3 l;

    public c93(o oVar, q83 q83Var) {
        oVar.getClass();
        this.b = oVar;
        this.c = q83Var;
        ci3 ci3Var = ((is2) oVar.l).a;
        byte b = 0;
        this.d = new vh3(ci3Var, new z83(this, b));
        byte b2 = 1;
        this.e = new ai3(ci3Var, new z83(this, b2));
        this.f = ci3Var.b(new a93(this, b));
        this.g = ci3Var.c(new a93(this, b2));
        byte b3 = 2;
        this.h = ci3Var.b(new a93(this, b3));
        this.i = new ai3(ci3Var, new z83(this, b3));
        byte b4 = 3;
        this.j = new ai3(ci3Var, new z83(this, b4));
        this.k = new ai3(ci3Var, new z83(this, (byte) 4));
        this.l = ci3Var.b(new a93(this, b4));
    }

    public static s43 l(j25 j25Var, o oVar) {
        j25Var.getClass();
        Class<?> declaringClass = ((Method) j25Var.b()).getDeclaringClass();
        declaringClass.getClass();
        return ((oz5) oVar.o).O(j25Var.f(), nm8.a(ik6.l, declaringClass.isAnnotation(), null, 6));
    }

    public static qh0 u(o oVar, g92 g92Var, List list) {
        gh4 gh4Var;
        cv3 cv3Var;
        cv3 cv3VarE;
        oz5 oz5Var = (oz5) oVar.o;
        yq3 yq3Var = ((is2) oVar.l).h;
        kk2 kk2VarO1 = is0.o1(list);
        ArrayList arrayList = new ArrayList(js0.p0(kk2VarO1, 10));
        Iterator it = kk2VarO1.iterator();
        boolean z = false;
        while (true) {
            x0 x0Var = (x0) it;
            if (!((Iterator) x0Var.m).hasNext()) {
                return new qh0(is0.j1(arrayList), z, (byte) 3);
            }
            jk2 jk2Var = (jk2) x0Var.next();
            int i = jk2Var.a;
            p25 p25Var = (p25) jk2Var.b;
            k83 k83VarA = kp8.a(oVar, p25Var);
            qs2 qs2VarA = nm8.a(ik6.l, false, null, 7);
            boolean z2 = p25Var.d;
            n25 n25Var = p25Var.a;
            if (z2) {
                u15 u15Var = n25Var instanceof u15 ? (u15) n25Var : null;
                if (u15Var == null) {
                    bv1.z("Vararg parameter should be an array: ", p25Var);
                    return null;
                }
                pn6 pn6VarN = oz5Var.N(u15Var, qs2VarA, true);
                gh4Var = new gh4(pn6VarN, yq3Var.n.f(pn6VarN));
            } else {
                gh4Var = new gh4(oz5Var.O(n25Var, qs2VarA), null);
            }
            s43 s43Var = (s43) gh4Var.k;
            s43 s43Var2 = (s43) gh4Var.l;
            if (qp2.o(g92Var.getName().b(), "equals") && list.size() == 1 && yq3Var.n.p().equals(s43Var)) {
                cv3VarE = cv3.e("other");
            } else {
                String str = p25Var.c;
                cv3 cv3VarD = str != null ? cv3.d(str) : null;
                if (cv3VarD == null) {
                    z = true;
                }
                if (cv3VarD == null) {
                    cv3VarE = cv3.e("p" + i);
                } else {
                    cv3Var = cv3VarD;
                }
                arrayList.add(new up6(g92Var, null, i, k83VarA, cv3Var, s43Var, false, false, false, s43Var2, qe0.v(p25Var)));
            }
            cv3Var = cv3VarE;
            arrayList.add(new up6(g92Var, null, i, k83VarA, cv3Var, s43Var, false, false, false, s43Var2, qe0.v(p25Var)));
        }
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Set a() {
        return (Set) c48.a(this.i, m[0]);
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public Collection c(hf1 hf1Var, k82 k82Var) {
        hf1Var.getClass();
        return (Collection) this.d.a();
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Set d() {
        return (Set) c48.a(this.k, m[2]);
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public Collection e(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        return !f().contains(cv3Var) ? lq1.k : (Collection) this.l.A(cv3Var);
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Set f() {
        return (Set) c48.a(this.j, m[1]);
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public Collection g(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        ez3Var.getClass();
        return !a().contains(cv3Var) ? lq1.k : (Collection) this.h.A(cv3Var);
    }

    public Set h(hf1 hf1Var, k82 k82Var) {
        hf1Var.getClass();
        return sq1.k;
    }

    public Set i(hf1 hf1Var, k82 k82Var) {
        hf1Var.getClass();
        return sq1.k;
    }

    public m91 k() {
        return l91.a;
    }

    public Set o(hf1 hf1Var) {
        hf1Var.getClass();
        return sq1.k;
    }

    public e73 p() {
        return null;
    }

    public abstract f91 q();

    public boolean r(es2 es2Var) {
        return true;
    }

    public b93 s(j25 j25Var, ArrayList arrayList, s43 s43Var, List list) {
        j25Var.getClass();
        return new b93(s43Var, list, arrayList, lq1.k);
    }

    public final es2 t(j25 j25Var) {
        fq3 fq3Var;
        j25Var.getClass();
        o oVar = this.b;
        es2 es2VarH0 = es2.H0(q(), kp8.a(oVar, j25Var), j25Var.c(), qe0.v(j25Var), ((m91) this.e.a()).b(j25Var.c()) != null && ((ArrayList) j25Var.g()).isEmpty());
        oVar.getClass();
        o oVar2 = new o((is2) oVar.l, new h93(oVar, es2VarH0, j25Var, 0), (b73) oVar.n);
        ArrayList typeParameters = j25Var.getTypeParameters();
        ArrayList arrayList = new ArrayList(js0.p0(typeParameters, 10));
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            tj6 tj6VarU = ((wj6) oVar2.m).U((o25) it.next());
            tj6VarU.getClass();
            arrayList.add(tj6VarU);
        }
        qh0 qh0VarU = u(oVar2, es2VarH0, j25Var.g());
        b93 b93VarS = s(j25Var, arrayList, l(j25Var, oVar2), (List) qh0VarU.c);
        List list = b93VarS.d;
        e73 e73VarP = p();
        ArrayList arrayList2 = b93VarS.c;
        List list2 = b93VarS.b;
        s43 s43Var = b93VarS.a;
        boolean zIsAbstract = Modifier.isAbstract(((Method) j25Var.b()).getModifiers());
        boolean zIsFinal = Modifier.isFinal(((Method) j25Var.b()).getModifiers());
        fq3.k.getClass();
        if (zIsAbstract) {
            fq3Var = fq3.o;
        } else {
            fq3Var = !zIsFinal ? fq3.n : fq3.l;
        }
        es2VarH0.G0(null, e73VarP, lq1.k, arrayList2, list2, s43Var, fq3Var, qa8.b(j25Var.e()), mq1.k);
        es2VarH0.y = Modifier.isNative(j25Var.a.getModifiers());
        es2VarH0.I0(false, qh0VarU.b);
        if (list.isEmpty()) {
            return es2VarH0;
        }
        lw.w("Should not be called");
        return null;
    }

    public String toString() {
        return "Lazy scope for " + q();
    }

    public void j(cv3 cv3Var, ArrayList arrayList) {
    }

    public void m(LinkedHashSet linkedHashSet, cv3 cv3Var) {
    }

    public void n(cv3 cv3Var, ArrayList arrayList) {
    }
}
