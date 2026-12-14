package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class md4 implements hi0 {
    private final vh0 k;

    public md4(String str) {
        vh0 vh0Var = new vh0();
        this.k = vh0Var;
        vh0Var.B0(ci0.Z4, str);
    }

    public static md4 f(vh0 vh0Var) {
        String strU0 = vh0Var.u0(ci0.Z4);
        if ("StructTreeRoot".equals(strU0)) {
            return new nd4(vh0Var);
        }
        if (strU0 == null || kd4.l.equals(strU0)) {
            return new kd4(vh0Var);
        }
        lw.n("Dictionary must not include a Type entry with a value that is neither StructTreeRoot nor StructElem.");
        return null;
    }

    private hi0 h(vh0 vh0Var) {
        String strU0 = vh0Var.u0(ci0.Z4);
        if (strU0 == null || kd4.l.equals(strU0)) {
            return new kd4(vh0Var);
        }
        if (fc4.l.equals(strU0)) {
            return new fc4(vh0Var);
        }
        if (bc4.l.equals(strU0)) {
            return new bc4(vh0Var);
        }
        return null;
    }

    public void c(th0 th0Var) {
        if (th0Var == null) {
            return;
        }
        vh0 vh0VarG = G();
        ci0 ci0Var = ci0.D2;
        th0 th0VarL0 = vh0VarG.l0(ci0Var);
        if (th0VarL0 == null) {
            G().z0(ci0Var, th0Var);
            return;
        }
        if (th0VarL0 instanceof rh0) {
            ((rh0) th0VarL0).f0(th0Var);
            return;
        }
        rh0 rh0Var = new rh0();
        rh0Var.f0(th0VarL0);
        rh0Var.f0(th0Var);
        G().z0(ci0Var, rh0Var);
    }

    public void d(kd4 kd4Var) {
        e(kd4Var);
        kd4Var.o0(this);
    }

    public void e(hi0 hi0Var) {
        if (hi0Var == null) {
            return;
        }
        c(hi0Var.G());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    public Object g(th0 th0Var) {
        vh0 vh0Var;
        if (th0Var instanceof vh0) {
            vh0Var = (vh0) th0Var;
        } else if (th0Var instanceof fi0) {
            th0 th0Var2 = ((fi0) th0Var).k;
            if (th0Var2 instanceof vh0) {
                vh0Var = (vh0) th0Var2;
            } else {
                vh0Var = null;
            }
        } else {
            vh0Var = null;
        }
        if (vh0Var != null) {
            return h(vh0Var);
        }
        if (th0Var instanceof bi0) {
            return Integer.valueOf((int) ((bi0) th0Var).k);
        }
        return null;
    }

    @Override // com.aibrowser.runtime.hi0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public vh0 G() {
        return this.k;
    }

    public List<Object> k() {
        ArrayList arrayList = new ArrayList();
        th0 th0VarL0 = G().l0(ci0.D2);
        if (th0VarL0 instanceof rh0) {
            Iterator it = ((rh0) th0VarL0).k.iterator();
            while (it.hasNext()) {
                Object objG = g((th0) it.next());
                if (objG != null) {
                    arrayList.add(objG);
                }
            }
        } else {
            Object objG2 = g(th0VarL0);
            if (objG2 != null) {
                arrayList.add(objG2);
            }
        }
        return arrayList;
    }

    public String l() {
        return G().u0(ci0.Z4);
    }

    public void n(th0 th0Var, Object obj) {
        if (th0Var == null || obj == null) {
            return;
        }
        vh0 vh0VarG = G();
        ci0 ci0Var = ci0.D2;
        th0 th0VarL0 = vh0VarG.l0(ci0Var);
        if (th0VarL0 == null) {
            return;
        }
        th0 th0VarG = obj instanceof hi0 ? ((hi0) obj).G() : null;
        if (!(th0VarL0 instanceof rh0)) {
            boolean zEquals = th0VarL0.equals(th0VarG);
            if (!zEquals && (th0VarL0 instanceof fi0)) {
                zEquals = ((fi0) th0VarL0).k.equals(th0VarG);
            }
            if (zEquals) {
                rh0 rh0Var = new rh0();
                rh0Var.f0(th0Var);
                rh0Var.f0(th0VarG);
                G().z0(ci0Var, rh0Var);
                return;
            }
            return;
        }
        rh0 rh0Var2 = (rh0) th0VarL0;
        ArrayList arrayList = rh0Var2.k;
        int i = 0;
        while (i < arrayList.size()) {
            th0 th0VarG0 = rh0Var2.g0(i);
            if (th0VarG0 == null) {
                if (th0VarG0 == th0VarG) {
                    arrayList.add(i, th0Var);
                }
                i++;
            } else {
                if (th0VarG0.equals(th0VarG) || ((th0VarG0 instanceof fi0) && ((fi0) th0VarG0).k.equals(th0VarG))) {
                    arrayList.add(i, th0Var);
                }
                i++;
            }
        }
        i = -1;
        arrayList.add(i, th0Var);
    }

    public void o(kd4 kd4Var, Object obj) {
        p(kd4Var, obj);
    }

    public void p(hi0 hi0Var, Object obj) {
        if (hi0Var == null) {
            return;
        }
        n(hi0Var.G(), obj);
    }

    public boolean q(th0 th0Var) {
        if (th0Var != null) {
            vh0 vh0VarG = G();
            ci0 ci0Var = ci0.D2;
            th0 th0VarL0 = vh0VarG.l0(ci0Var);
            if (th0VarL0 != null) {
                if (th0VarL0 instanceof rh0) {
                    rh0 rh0Var = (rh0) th0VarL0;
                    ArrayList arrayList = rh0Var.k;
                    boolean zRemove = arrayList.remove(th0Var);
                    if (!zRemove) {
                        for (int i = 0; i < arrayList.size(); i++) {
                            th0 th0VarG0 = rh0Var.g0(i);
                            if ((th0VarG0 instanceof fi0) && ((fi0) th0VarG0).k.equals(th0Var)) {
                                zRemove = arrayList.remove(th0VarG0);
                                break;
                            }
                        }
                    }
                    if (arrayList.size() == 1) {
                        G().z0(ci0.D2, rh0Var.j0(0));
                    }
                    return zRemove;
                }
                boolean zEquals = th0VarL0.equals(th0Var);
                if (!zEquals && (th0VarL0 instanceof fi0)) {
                    zEquals = ((fi0) th0VarL0).k.equals(th0Var);
                }
                if (zEquals) {
                    G().w0(ci0Var);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean r(kd4 kd4Var) {
        boolean zS = s(kd4Var);
        if (zS) {
            kd4Var.o0(null);
        }
        return zS;
    }

    public boolean s(hi0 hi0Var) {
        if (hi0Var == null) {
            return false;
        }
        return q(hi0Var.G());
    }

    public void u(List<Object> list) {
        G().z0(ci0.D2, sh0.b(list));
    }

    public md4(vh0 vh0Var) {
        this.k = vh0Var;
    }
}
