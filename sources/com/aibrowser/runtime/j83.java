package com.aibrowser.runtime;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j83 implements nr4 {
    public static final /* synthetic */ yz2[] h = {new xu4(j83.class, "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;", 0), new xu4(j83.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0), new xu4(j83.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0)};
    public final o a;
    public final q15 b;
    public final zh3 c;
    public final ai3 d;
    public final ta5 e;
    public final ai3 f;
    public final boolean g;

    public j83(o oVar, q15 q15Var, boolean z) {
        oVar.getClass();
        q15Var.getClass();
        this.a = oVar;
        this.b = q15Var;
        ci3 ci3Var = ((is2) oVar.l).a;
        this.c = new zh3(ci3Var, new i83(this, (byte) 0));
        this.d = new ai3(ci3Var, new i83(this, (byte) 1));
        this.e = qe0.v(q15Var);
        this.f = new ai3(ci3Var, new i83(this, (byte) 2));
        this.g = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final rz0 a(r15 r15Var) {
        n25 u15Var;
        s43 s43VarH;
        if (r15Var instanceof h25) {
            return pm8.G0(null, ((h25) r15Var).b);
        }
        if (r15Var instanceof f25) {
            Enum r6 = ((f25) r15Var).b;
            Class<?> enclosingClass = r6.getClass();
            if (!enclosingClass.isEnum()) {
                enclosingClass = enclosingClass.getEnclosingClass();
            }
            enclosingClass.getClass();
            return new bu1(p15.a(enclosingClass), cv3.e(r6.name()));
        }
        boolean z = r15Var instanceof t15;
        o oVar = this.a;
        if (z) {
            t15 t15Var = (t15) r15Var;
            cv3 cv3Var = t15Var.a;
            if (cv3Var == null) {
                cv3Var = sv2.b;
            }
            cv3Var.getClass();
            ArrayList arrayListA = t15Var.a();
            if (!zo8.a((zr5) c48.a(this.d, h[1]))) {
                uq3 uq3VarD = tf1.d(this);
                uq3VarD.getClass();
                up6 up6VarB = of8.b(cv3Var, uq3VarD);
                if (up6VarB == null || (s43VarH = up6VarB.getType()) == null) {
                    s43VarH = ((is2) oVar.l).h.n.h(xu1.c(vu1.N, new String[0]));
                }
                ArrayList arrayList = new ArrayList(js0.p0(arrayListA, 10));
                Iterator it = arrayListA.iterator();
                while (it.hasNext()) {
                    rz0 rz0VarA = a((r15) it.next());
                    if (rz0VarA == null) {
                        rz0VarA = new a14(null);
                    }
                    arrayList.add(rz0VarA);
                }
                return new ok6(arrayList, s43VarH);
            }
        } else {
            if (r15Var instanceof s15) {
                return new un((Object) new j83(oVar, new q15(((s15) r15Var).b), false));
            }
            if (r15Var instanceof b25) {
                Class cls = ((b25) r15Var).b;
                if (cls.isPrimitive()) {
                    u15Var = new l25(cls);
                } else if ((cls instanceof GenericArrayType) || cls.isArray()) {
                    u15Var = new u15(cls);
                } else {
                    u15Var = cls instanceof WildcardType ? new q25((WildcardType) cls) : new c25(cls);
                }
                s43 s43VarO = ((oz5) oVar.o).O(u15Var, nm8.a(ik6.l, false, null, 7));
                if (!zo8.a(s43VarO)) {
                    s43 s43VarB = s43VarO;
                    int i = 0;
                    while (y23.z(s43VarB)) {
                        s43VarB = ((zj6) is0.Z0(s43VarB.m0())).b();
                        s43VarB.getClass();
                        i++;
                    }
                    pq0 pq0VarA = s43VarB.o0().A();
                    if (pq0VarA instanceof uq3) {
                        aq0 aq0VarF = tf1.f(pq0VarA);
                        return aq0VarF == null ? new sy2(new py2(s43VarO)) : new sy2(aq0VarF, i);
                    }
                    if (pq0VarA instanceof tj6) {
                        c62 c62VarI = dy5.a.i();
                        return new sy2(new aq0(c62VarI.b(), c62VarI.a.g()), 0);
                    }
                }
            }
        }
        return null;
    }

    @Override // com.aibrowser.runtime.jn
    public final qw5 d() {
        return this.e;
    }

    @Override // com.aibrowser.runtime.jn
    public final c62 e() {
        yz2 yz2Var = h[0];
        zh3 zh3Var = this.c;
        zh3Var.getClass();
        yz2Var.getClass();
        return (c62) zh3Var.a();
    }

    @Override // com.aibrowser.runtime.jn
    public final Map f() {
        return (Map) c48.a(this.f, h[2]);
    }

    @Override // com.aibrowser.runtime.jn
    public final s43 getType() {
        return (zr5) c48.a(this.d, h[1]);
    }

    public final String toString() {
        return mf1.c.o(this, null);
    }
}
