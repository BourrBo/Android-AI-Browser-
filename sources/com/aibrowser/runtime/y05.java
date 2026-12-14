package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class y05 extends ox0 {
    public final tj a;
    public final kr b;
    public final Object c;
    public bt2 d;
    public Throwable e;
    public final ArrayList f;
    public List g;
    public eu3 h;
    public final nu3 i;
    public final ArrayList j;
    public final ArrayList k;
    public final du3 l;
    public final gm2 m;
    public final du3 n;
    public final du3 o;
    public ArrayList p;
    public eu3 q;
    public jl0 r;
    public final xy5 s;
    public boolean t;
    public final xy5 u;
    public final kr v;
    public final dt2 w;
    public final u21 x;
    public final wz7 y;
    public static final xy5 z = rl3.m(km4.n);
    public static final AtomicReference A = new AtomicReference(Boolean.FALSE);

    public y05(u21 u21Var) {
        tj tjVar = new tj(new t05(this, (byte) 0));
        this.a = tjVar;
        this.b = new kr(new t05(this, (byte) 1));
        this.c = new Object();
        this.f = new ArrayList();
        this.h = new eu3();
        this.i = new nu3(0, new tx0[16]);
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new du3();
        this.m = new gm2((byte) 12);
        this.n = new du3();
        this.o = new du3();
        this.s = rl3.m(null);
        this.u = rl3.m(v05.m);
        this.v = new kr((byte) 16);
        dt2 dt2Var = new dt2((bt2) u21Var.b0(lr0.G));
        dt2Var.j(new b6(this, (byte) 20));
        this.w = dt2Var;
        this.x = u21Var.T(tjVar).T(dt2Var);
        this.y = new wz7((byte) 17);
    }

    public static final void G(ArrayList arrayList, y05 y05Var, tx0 tx0Var) {
        arrayList.clear();
        synchronized (y05Var.c) {
            Iterator it = y05Var.k.iterator();
            while (it.hasNext()) {
                as3 as3Var = (as3) it.next();
                if (as3Var.b().equals(tx0Var)) {
                    arrayList.add(as3Var);
                    it.remove();
                }
            }
        }
    }

    public static void w(iu3 iu3Var) {
        try {
            if (iu3Var.w() instanceof kv5) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            iu3Var.c();
        } catch (Throwable th) {
            iu3Var.c();
            throw th;
        }
    }

    public final boolean A() {
        return this.i.m != 0 || z() || B() || this.l.j();
    }

    public final boolean B() {
        return !this.t && (((ky) ((s00) this.b.m).c).get() & 134217727) > 0;
    }

    public final boolean C() {
        boolean z2;
        synchronized (this.c) {
            z2 = this.h.h() || this.i.m != 0 || z() || B();
        }
        return z2;
    }

    public final List D() {
        List list = this.g;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = this.f;
        List arrayList2 = arrayList.isEmpty() ? lq1.k : new ArrayList(arrayList);
        this.g = arrayList2;
        return arrayList2;
    }

    public final void E() {
        il0 il0VarY;
        synchronized (this.c) {
            il0VarY = y();
            if (((v05) this.u.getValue()).compareTo(v05.l) <= 0) {
                throw lh8.a("Recomposer shutdown; frame clock awaiter will never resume", this.e);
            }
        }
        if (il0VarY != null) {
            ((jl0) il0VarY).resumeWith(nm6.a);
        }
    }

    public final void F(tx0 tx0Var) {
        synchronized (this.c) {
            ArrayList arrayList = this.k;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((as3) arrayList.get(i)).b().equals(tx0Var)) {
                    ArrayList arrayList2 = new ArrayList();
                    G(arrayList2, this, tx0Var);
                    while (!arrayList2.isEmpty()) {
                        H(arrayList2, null);
                        G(arrayList2, this, tx0Var);
                    }
                    return;
                }
            }
        }
    }

    public final List H(List list, eu3 eu3Var) {
        iu3 iu3VarC;
        ArrayList arrayList;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            tx0 tx0VarB = ((as3) obj).b();
            Object arrayList2 = map.get(tx0VarB);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(tx0VarB, arrayList2);
            }
            ((ArrayList) arrayList2).add(obj);
        }
        for (Map.Entry entry : map.entrySet()) {
            tx0 tx0Var = (tx0) entry.getKey();
            List list2 = (List) entry.getValue();
            if (tx0Var.F.F) {
                ix0.a("Check failed");
            }
            b6 b6Var = new b6(tx0Var, (byte) 19);
            i50 i50Var = new i50((Object) tx0Var, (Object) eu3Var, (byte) 8);
            jv5 jv5VarH = sv5.h();
            iu3 iu3Var = jv5VarH instanceof iu3 ? (iu3) jv5VarH : null;
            if (iu3Var == null || (iu3VarC = iu3Var.C(b6Var, i50Var)) == null) {
                lw.r("Cannot create a mutable snapshot of an read-only snapshot");
                return null;
            }
            try {
                jv5 jv5VarJ = iu3VarC.j();
                try {
                    synchronized (this.c) {
                        try {
                            arrayList = new ArrayList(list2.size());
                            int size2 = list2.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                as3 as3Var = (as3) list2.get(i2);
                                du3 du3Var = this.l;
                                as3Var.getClass();
                                Object objA = ps3.a(du3Var);
                                arrayList.add(new gh4(as3Var, objA));
                            }
                            int size3 = arrayList.size();
                            for (int i3 = 0; i3 < size3; i3++) {
                                gh4 gh4Var = (gh4) arrayList.get(i3);
                                if (gh4Var.l == null) {
                                    gm2 gm2Var = this.m;
                                    ((as3) gh4Var.k).getClass();
                                    if (((du3) gm2Var.k).b(null)) {
                                        ArrayList arrayList3 = new ArrayList(arrayList.size());
                                        int size4 = arrayList.size();
                                        for (int i4 = 0; i4 < size4; i4++) {
                                            gh4 gh4Var2 = (gh4) arrayList.get(i4);
                                            if (gh4Var2.l == null) {
                                                gm2 gm2Var2 = this.m;
                                                ((as3) gh4Var2.k).getClass();
                                                du3 du3Var2 = (du3) gm2Var2.k;
                                                if (du3Var2.i()) {
                                                    ((du3) gm2Var2.l).a();
                                                }
                                            }
                                            arrayList3.add(gh4Var2);
                                        }
                                        arrayList = arrayList3;
                                        break;
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    int size5 = arrayList.size();
                    for (int i5 = 0; i5 < size5; i5++) {
                        if (((gh4) arrayList.get(i5)).l != null) {
                            int size6 = arrayList.size();
                            for (int i6 = 0; i6 < size6; i6++) {
                                if (((gh4) arrayList.get(i6)).l == null) {
                                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                                    int size7 = arrayList.size();
                                    for (int i7 = 0; i7 < size7; i7++) {
                                        gh4 gh4Var3 = (gh4) arrayList.get(i7);
                                        if (gh4Var3.l == null) {
                                        }
                                    }
                                    synchronized (this.c) {
                                        ns0.s0(this.k, arrayList4);
                                    }
                                    ArrayList arrayList5 = new ArrayList(arrayList.size());
                                    int size8 = arrayList.size();
                                    for (int i8 = 0; i8 < size8; i8++) {
                                        Object obj2 = arrayList.get(i8);
                                        if (((gh4) obj2).l != null) {
                                            arrayList5.add(obj2);
                                        }
                                    }
                                    arrayList = arrayList5;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    tx0Var.r(arrayList);
                    jv5.q(jv5VarJ);
                    w(iu3VarC);
                } catch (Throwable th2) {
                    jv5.q(jv5VarJ);
                    throw th2;
                }
            } catch (Throwable th3) {
                w(iu3VarC);
                throw th3;
            }
        }
        return is0.j1(map.keySet());
    }

    public final tx0 I(tx0 tx0Var, eu3 eu3Var) {
        iu3 iu3VarC;
        if (tx0Var.F.F || tx0Var.G == 3) {
            return null;
        }
        eu3 eu3Var2 = this.q;
        if (eu3Var2 == null || !eu3Var2.c(tx0Var)) {
            b6 b6Var = new b6(tx0Var, (byte) 19);
            i50 i50Var = new i50((Object) tx0Var, (Object) eu3Var, (byte) 8);
            jv5 jv5VarH = sv5.h();
            iu3 iu3Var = jv5VarH instanceof iu3 ? (iu3) jv5VarH : null;
            if (iu3Var == null || (iu3VarC = iu3Var.C(b6Var, i50Var)) == null) {
                lw.r("Cannot create a mutable snapshot of an read-only snapshot");
            } else {
                try {
                    jv5 jv5VarJ = iu3VarC.j();
                    if (eu3Var != null) {
                        try {
                            if (eu3Var.h()) {
                                bl blVar = new bl((Object) eu3Var, (Object) tx0Var, (byte) 13);
                                z92 z92Var = tx0Var.F;
                                if (z92Var.F) {
                                    ix0.a("Preparing a composition while composing is not supported");
                                }
                                z92Var.F = true;
                                try {
                                    blVar.a();
                                    z92Var.F = false;
                                } catch (Throwable th) {
                                    z92Var.F = false;
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            jv5.q(jv5VarJ);
                            throw th2;
                        }
                    }
                    boolean zW = tx0Var.w();
                    jv5.q(jv5VarJ);
                    w(iu3VarC);
                    if (zW) {
                        return tx0Var;
                    }
                } catch (Throwable th3) {
                    w(iu3VarC);
                    throw th3;
                }
            }
        }
        return null;
    }

    public final void J(Throwable th, tx0 tx0Var) throws Throwable {
        if (!((Boolean) A.get()).booleanValue() || (th instanceof pw0)) {
            synchronized (this.c) {
                ta8.b("Error was captured in composition.", th);
                u05 u05Var = (u05) this.s.getValue();
                if (u05Var != null) {
                    throw u05Var.a();
                }
                xy5 xy5Var = this.s;
                u05 u05Var2 = new u05(th);
                xy5Var.getClass();
                xy5Var.j(null, u05Var2);
            }
            throw th;
        }
        synchronized (this.c) {
            try {
                ta8.b("Error was captured in composition while live edit was enabled.", th);
                this.j.clear();
                this.i.g();
                this.h = new eu3();
                this.k.clear();
                this.l.a();
                this.n.a();
                xy5 xy5Var2 = this.s;
                u05 u05Var3 = new u05(th);
                xy5Var2.getClass();
                xy5Var2.j(null, u05Var3);
                if (tx0Var != null) {
                    L(tx0Var);
                }
                if (y() != null) {
                    ix0.a("expected to go to inactive state due to composition error");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean K() {
        boolean zA;
        synchronized (this.c) {
            if (this.h.g()) {
                return A();
            }
            List listD = D();
            id5 id5Var = new id5(this.h);
            this.h = new eu3();
            try {
                int size = listD.size();
                for (int i = 0; i < size; i++) {
                    ((tx0) listD.get(i)).x(id5Var);
                    if (((v05) this.u.getValue()).compareTo(v05.l) <= 0) {
                        break;
                    }
                }
                synchronized (this.c) {
                    if (y() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    zA = A();
                }
                return zA;
            } catch (Throwable th) {
                synchronized (this.c) {
                    eu3 eu3Var = this.h;
                    int i2 = eu3Var.d;
                    Iterator<E> it = id5Var.iterator();
                    while (it.hasNext()) {
                        eu3Var.k(it.next());
                    }
                    throw th;
                }
            }
        }
    }

    public final void L(tx0 tx0Var) {
        ArrayList arrayList = this.p;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.p = arrayList;
        }
        if (!arrayList.contains(tx0Var)) {
            arrayList.add(tx0Var);
        }
        if (this.f.remove(tx0Var)) {
            this.g = null;
        }
    }

    @Override // com.aibrowser.runtime.ox0
    public final void a(tx0 tx0Var, o82 o82Var) throws Throwable {
        v05 v05Var;
        boolean zContains;
        iu3 iu3VarC;
        boolean z2 = tx0Var.F.F;
        synchronized (this.c) {
            v05 v05Var2 = (v05) this.u.getValue();
            v05Var = v05.l;
            zContains = v05Var2.compareTo(v05Var) > 0 ? true ^ D().contains(tx0Var) : true;
        }
        try {
            b6 b6Var = new b6(tx0Var, (byte) 19);
            i50 i50Var = new i50((Object) tx0Var, (Object) null, (byte) 8);
            jv5 jv5VarH = sv5.h();
            iu3 iu3Var = jv5VarH instanceof iu3 ? (iu3) jv5VarH : null;
            if (iu3Var == null || (iu3VarC = iu3Var.C(b6Var, i50Var)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                jv5 jv5VarJ = iu3VarC.j();
                try {
                    tx0Var.j(o82Var);
                    jv5.q(jv5VarJ);
                    w(iu3VarC);
                    synchronized (this.c) {
                        if (((v05) this.u.getValue()).compareTo(v05Var) > 0 && !D().contains(tx0Var)) {
                            this.f.add(tx0Var);
                            this.g = null;
                        }
                    }
                    if (!z2) {
                        sv5.h().m();
                    }
                    try {
                        F(tx0Var);
                        try {
                            tx0Var.d();
                            tx0Var.f();
                            if (z2) {
                                return;
                            }
                            sv5.h().m();
                        } catch (Throwable th) {
                            J(th, null);
                        }
                    } catch (Throwable th2) {
                        J(th2, tx0Var);
                    }
                } catch (Throwable th3) {
                    jv5.q(jv5VarJ);
                    throw th3;
                }
            } catch (Throwable th4) {
                w(iu3VarC);
                throw th4;
            }
        } catch (Throwable th5) {
            if (zContains) {
                synchronized (this.c) {
                }
            }
            J(th5, tx0Var);
        }
    }

    @Override // com.aibrowser.runtime.ox0
    public final eu3 b(tx0 tx0Var, gr5 gr5Var, o82 o82Var) {
        kr krVar = this.v;
        try {
            gr5 gr5Var2 = tx0Var.z;
            tx0Var.z = gr5Var;
            try {
                a(tx0Var, o82Var);
                eu3 eu3Var = (eu3) krVar.u();
                if (eu3Var == null) {
                    eu3Var = hd5.a;
                    eu3Var.getClass();
                }
                tx0Var.z = gr5Var2;
                krVar.F(null);
                return eu3Var;
            } catch (Throwable th) {
                tx0Var.z = gr5Var2;
                throw th;
            }
        } catch (Throwable th2) {
            krVar.F(null);
            throw th2;
        }
    }

    @Override // com.aibrowser.runtime.ox0
    public final u21 j() {
        return this.x;
    }

    @Override // com.aibrowser.runtime.ox0
    public final void l(tx0 tx0Var) throws ni1 {
        il0 il0VarY;
        synchronized (this.c) {
            if (this.i.h(tx0Var)) {
                il0VarY = null;
            } else {
                this.i.b(tx0Var);
                il0VarY = y();
            }
        }
        if (il0VarY != null) {
            ((jl0) il0VarY).resumeWith(nm6.a);
        }
    }

    @Override // com.aibrowser.runtime.ox0
    public final zr3 m(as3 as3Var) {
        zr3 zr3Var;
        synchronized (this.c) {
            zr3Var = (zr3) this.n.l(as3Var);
        }
        return zr3Var;
    }

    @Override // com.aibrowser.runtime.ox0
    public final eu3 n(tx0 tx0Var, gr5 gr5Var, eu3 eu3Var) {
        kr krVar = this.v;
        try {
            K();
            tx0Var.x(new id5(eu3Var));
            gr5 gr5Var2 = tx0Var.z;
            tx0Var.z = gr5Var;
            try {
                tx0 tx0VarI = I(tx0Var, null);
                if (tx0VarI != null) {
                    F(tx0Var);
                    tx0VarI.d();
                    tx0VarI.f();
                }
                eu3 eu3Var2 = (eu3) krVar.u();
                if (eu3Var2 == null) {
                    eu3Var2 = hd5.a;
                    eu3Var2.getClass();
                }
                tx0Var.z = gr5Var2;
                krVar.F(null);
                return eu3Var2;
            } catch (Throwable th) {
                tx0Var.z = gr5Var2;
                throw th;
            }
        } catch (Throwable th2) {
            krVar.F(null);
            throw th2;
        }
    }

    @Override // com.aibrowser.runtime.ox0
    public final void q(s05 s05Var) {
        kr krVar = this.v;
        eu3 eu3Var = (eu3) krVar.u();
        if (eu3Var == null) {
            eu3 eu3Var2 = hd5.a;
            eu3Var = new eu3();
            krVar.F(eu3Var);
        }
        eu3Var.a(s05Var);
    }

    @Override // com.aibrowser.runtime.ox0
    public final void r(tx0 tx0Var) {
        synchronized (this.c) {
            try {
                eu3 eu3Var = this.q;
                if (eu3Var == null) {
                    eu3 eu3Var2 = hd5.a;
                    eu3Var = new eu3();
                    this.q = eu3Var;
                }
                eu3Var.a(tx0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.aibrowser.runtime.ox0
    public final kl0 s(ai aiVar) {
        kr krVar = this.b;
        return ((s00) krVar.m).d(new cz3(aiVar), (bl) krVar.n);
    }

    @Override // com.aibrowser.runtime.ox0
    public final void v(tx0 tx0Var) {
        synchronized (this.c) {
            if (this.f.remove(tx0Var)) {
                this.g = null;
            }
            this.i.j(tx0Var);
            this.j.remove(tx0Var);
        }
    }

    public final void x() {
        synchronized (this.c) {
            if (((v05) this.u.getValue()).compareTo(v05.o) >= 0) {
                xy5 xy5Var = this.u;
                v05 v05Var = v05.l;
                xy5Var.getClass();
                xy5Var.j(null, v05Var);
            }
        }
        this.w.a(null);
    }

    public final il0 y() {
        xy5 xy5Var = this.u;
        int iCompareTo = ((v05) xy5Var.getValue()).compareTo(v05.l);
        xy5 xy5Var2 = this.s;
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = this.j;
        nu3 nu3Var = this.i;
        if (iCompareTo > 0) {
            Object value = xy5Var2.getValue();
            v05 v05Var = v05.p;
            v05 v05Var2 = v05.m;
            if (value == null) {
                if (this.d == null) {
                    this.h = new eu3();
                    nu3Var.g();
                    if (z() || B()) {
                        v05Var2 = v05.n;
                    }
                } else {
                    v05Var2 = (nu3Var.m != 0 || this.h.h() || !arrayList2.isEmpty() || !arrayList.isEmpty() || z() || B() || this.l.j()) ? v05Var : v05.o;
                }
            }
            xy5Var.getClass();
            xy5Var.j(null, v05Var2);
            if (v05Var2 != v05Var) {
                return null;
            }
            jl0 jl0Var = this.r;
            this.r = null;
            return jl0Var;
        }
        List listD = D();
        int size = listD.size();
        for (int i = 0; i < size; i++) {
        }
        this.f.clear();
        this.g = lq1.k;
        this.h = new eu3();
        nu3Var.g();
        arrayList2.clear();
        arrayList.clear();
        this.p = null;
        jl0 jl0Var2 = this.r;
        if (jl0Var2 != null) {
            jl0Var2.q(null);
        }
        this.r = null;
        xy5Var2.i(null);
        return null;
    }

    public final boolean z() {
        return !this.t && (((ky) ((s00) this.a.m).c).get() & 134217727) > 0;
    }
}
