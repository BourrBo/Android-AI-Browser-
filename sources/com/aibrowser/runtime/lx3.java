package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lx3 {
    public final xy5 a = rl3.m(mx3.b);
    public final xy5 b;
    public final mz4 c;
    public final uw d;
    public final uw e;
    public ix3 f;
    public int g;
    public kx3 h;
    public final ut3 i;
    public final ut3 j;
    public final ut3 k;
    public boolean l;
    public boolean m;
    public boolean n;

    public lx3() {
        xy5 xy5VarM = rl3.m(new jx3());
        this.b = xy5VarM;
        this.c = qp2.q(xy5VarM);
        this.d = new uw();
        this.e = new uw();
        this.i = b74.a();
        this.j = b74.a();
        this.k = b74.a();
    }

    public final void a(u51 u51Var, kx3 kx3Var, int i) {
        ut3 ut3Var;
        boolean z;
        u51Var.getClass();
        if (kx3Var.a != null) {
            StringBuilder sb = new StringBuilder("Input '");
            sb.append(kx3Var);
            u51 u51Var2 = kx3Var.a;
            sb.append("' is already added to dispatcher ");
            sb.append(u51Var2);
            sb.append('.');
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (i != 0) {
            ut3Var = i != 1 ? this.i : this.j;
        } else {
            ut3Var = this.k;
        }
        ut3Var.g(kx3Var);
        kx3Var.a = u51Var;
        ((jx3) this.c.k.getValue()).getClass();
        if (i != 0) {
            z = i != 1 ? this.n : this.l;
        } else {
            z = this.m;
        }
        kx3Var.b(z);
    }

    public final void b() {
        boolean z;
        boolean z2;
        uw uwVar = this.d;
        if (!uwVar.isEmpty()) {
            Iterator it = uwVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                } else if (((ix3) it.next()).d) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        uw uwVar2 = this.e;
        if (!uwVar2.isEmpty()) {
            Iterator it2 = uwVar2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z2 = false;
                    break;
                } else if (((ix3) it2.next()).d) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
            break;
        }
        boolean z3 = z || z2;
        boolean z4 = this.m != z;
        boolean z5 = this.l != z2;
        boolean z6 = this.n != z3;
        if (z4) {
            ut3 ut3Var = this.k;
            Object[] objArr = ut3Var.b;
            long[] jArr = ut3Var.c;
            int i = ut3Var.e;
            while (i != Integer.MAX_VALUE) {
                int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
                ((kx3) objArr[i]).b(z);
                i = i2;
            }
        }
        if (z5) {
            ut3 ut3Var2 = this.j;
            Object[] objArr2 = ut3Var2.b;
            long[] jArr2 = ut3Var2.c;
            int i3 = ut3Var2.e;
            while (i3 != Integer.MAX_VALUE) {
                int i4 = (int) ((jArr2[i3] >> 31) & 2147483647L);
                ((kx3) objArr2[i3]).b(z2);
                i3 = i4;
            }
        }
        if (z6) {
            ut3 ut3Var3 = this.i;
            Object[] objArr3 = ut3Var3.b;
            long[] jArr3 = ut3Var3.c;
            int i5 = ut3Var3.e;
            while (i5 != Integer.MAX_VALUE) {
                int i6 = (int) ((jArr3[i5] >> 31) & 2147483647L);
                ((kx3) objArr3[i5]).b(z3);
                i5 = i6;
            }
        }
        this.m = z;
        this.l = z2;
        this.n = z3;
        ix3 ix3VarC = this.f;
        if (ix3VarC == null) {
            ix3VarC = c(0);
        }
        d(ix3VarC);
    }

    public final ix3 c(int i) {
        Object next;
        Object next2;
        uw uwVar = this.e;
        uw uwVar2 = this.d;
        Object obj = null;
        if (i == -1) {
            Iterator it = uwVar2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((ix3) next).d);
            ix3 ix3Var = (ix3) next;
            if (ix3Var != null) {
                return ix3Var;
            }
            for (Object obj2 : uwVar) {
                if (((ix3) obj2).d) {
                    obj = obj2;
                    break;
                }
            }
            return (ix3) obj;
        }
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException(("Unsupported direction: '" + i + "'.").toString());
            }
            Iterator it2 = uwVar2.iterator();
            while (it2.hasNext()) {
                ((ix3) it2.next()).getClass();
            }
            Iterator it3 = uwVar.iterator();
            while (it3.hasNext()) {
                ((ix3) it3.next()).getClass();
            }
            return null;
        }
        Iterator it4 = uwVar2.iterator();
        do {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it4.next();
        } while (!((ix3) next2).d);
        ix3 ix3Var2 = (ix3) next2;
        if (ix3Var2 != null) {
            return ix3Var2;
        }
        for (Object obj3 : uwVar) {
            if (((ix3) obj3).d) {
                obj = obj3;
                break;
            }
        }
        return (ix3) obj;
    }

    public final void d(ix3 ix3Var) {
        jx3 jx3Var;
        ix3 ix3VarC = this.f;
        if (ix3VarC == null) {
            ix3VarC = c(0);
        }
        if (qp2.o(ix3VarC, ix3Var)) {
            if (ix3VarC == null) {
                jx3Var = new jx3();
            } else {
                ArrayList arrayList = new ArrayList();
                for (ix3 ix3Var2 : this.d) {
                    if (ix3Var2.d && !ix3Var2.b.isEmpty()) {
                        arrayList.addAll(ix3Var2.b);
                    }
                }
                for (ix3 ix3Var3 : this.e) {
                    if (ix3Var3.d && !ix3Var3.b.isEmpty()) {
                        arrayList.addAll(ix3Var3.b);
                    }
                }
                hq2 hq2Var = ix3VarC.a;
                List list = ix3VarC.c;
                hq2Var.getClass();
                list.getClass();
                jx3Var = new jx3(hq2Var, arrayList, list, arrayList.size());
            }
            xy5 xy5Var = this.b;
            if (qp2.o((jx3) xy5Var.getValue(), jx3Var)) {
                return;
            }
            xy5Var.j(null, jx3Var);
            ut3 ut3Var = this.k;
            Object[] objArr = ut3Var.b;
            long[] jArr = ut3Var.c;
            int i = ut3Var.e;
            while (i != Integer.MAX_VALUE) {
                int i2 = (int) (2147483647L & (jArr[i] >> 31));
                ((kx3) objArr[i]).getClass();
                i = i2;
            }
            ut3 ut3Var2 = this.j;
            Object[] objArr2 = ut3Var2.b;
            long[] jArr2 = ut3Var2.c;
            int i3 = ut3Var2.e;
            while (i3 != Integer.MAX_VALUE) {
                int i4 = (int) ((jArr2[i3] >> 31) & 2147483647L);
                ((kx3) objArr2[i3]).getClass();
                i3 = i4;
            }
            ut3 ut3Var3 = this.i;
            Object[] objArr3 = ut3Var3.b;
            long[] jArr3 = ut3Var3.c;
            int i5 = ut3Var3.e;
            while (i5 != Integer.MAX_VALUE) {
                int i6 = (int) ((jArr3[i5] >> 31) & 2147483647L);
                ((kx3) objArr3[i5]).getClass();
                i5 = i6;
            }
        }
    }
}
