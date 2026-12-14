package com.aibrowser.runtime;

import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wc4 implements hi0 {
    public final vh0 k;
    public final lc l;
    public final HashMap m;

    public wc4(vh0 vh0Var) {
        this.m = new HashMap();
        if (vh0Var == null) {
            lw.n("resourceDictionary is null");
            throw null;
        }
        this.k = vh0Var;
        this.l = null;
    }

    @Override // com.aibrowser.runtime.hi0
    public final th0 G() {
        return this.k;
    }

    public final ci0 c(ci0 ci0Var, String str, hi0 hi0Var) {
        String strH;
        ci0 ci0VarF0;
        vh0 vh0Var = this.k;
        vh0 vh0VarI0 = vh0Var.i0(ci0Var);
        if (vh0VarI0 != null) {
            th0 th0VarG = hi0Var.G();
            boolean zContainsValue = vh0VarI0.k.containsValue(th0VarG);
            if (!zContainsValue && (th0VarG instanceof fi0)) {
                zContainsValue = vh0VarI0.k.containsValue(((fi0) th0VarG).k);
            }
            if (zContainsValue) {
                th0 th0VarG2 = hi0Var.G();
                for (Map.Entry entry : vh0VarI0.k.entrySet()) {
                    Object value = entry.getValue();
                    if (value.equals(th0VarG2) || ((value instanceof fi0) && ((fi0) value).k.equals(th0VarG2))) {
                        return (ci0) entry.getKey();
                    }
                }
                return null;
            }
        }
        if (vh0VarI0 != null && ci0.M1.equals(ci0Var)) {
            for (Map.Entry entry2 : vh0VarI0.k.entrySet()) {
                if ((entry2.getValue() instanceof fi0) && hi0Var.G() == ((fi0) entry2.getValue()).k) {
                    return (ci0) entry2.getKey();
                }
            }
        }
        vh0 vh0VarI1 = vh0Var.i0(ci0Var);
        if (vh0VarI1 == null) {
            ci0VarF0 = ci0.f0(str.concat("1"));
        } else {
            int size = vh0VarI1.k.keySet().size();
            do {
                size++;
                strH = ps4.h(size, str);
            } while (vh0VarI1.k.containsKey(ci0.f0(strH)));
            ci0VarF0 = ci0.f0(strH);
        }
        vh0 vh0VarI2 = vh0Var.i0(ci0Var);
        if (vh0VarI2 == null) {
            vh0VarI2 = new vh0();
            vh0Var.z0(ci0Var, vh0VarI2);
        }
        vh0VarI2.A0(ci0VarF0, hi0Var);
        return ci0VarF0;
    }

    public final th0 d(ci0 ci0Var, ci0 ci0Var2) {
        vh0 vh0VarI0 = this.k.i0(ci0Var);
        if (vh0VarI0 == null) {
            return null;
        }
        return vh0VarI0.l0(ci0Var2);
    }

    public final x94 e(ci0 ci0Var, boolean z) {
        x94 x94VarU;
        ci0 ci0Var2 = ci0.H0;
        fi0 fi0VarH = h(ci0Var2, ci0Var);
        lc lcVar = this.l;
        if (lcVar != null && fi0VarH != null && (x94VarU = lcVar.u(fi0VarH)) != null) {
            return x94VarU;
        }
        th0 th0VarD = d(ci0Var2, ci0Var);
        x94 x94VarC = th0VarD != null ? x94.c(th0VarD, this, z) : x94.c(ci0Var, this, z);
        if (lcVar != null && fi0VarH != null) {
            ((HashMap) lcVar.l).put(fi0VarH, new SoftReference(x94VarC));
        }
        return x94VarC;
    }

    public final ja4 f(ci0 ci0Var) {
        ci0 ci0Var2 = ci0.B1;
        fi0 fi0VarH = h(ci0Var2, ci0Var);
        lc lcVar = this.l;
        if (lcVar != null && fi0VarH != null) {
            SoftReference softReference = (SoftReference) ((HashMap) lcVar.n).get(fi0VarH);
            ja4 ja4Var = softReference != null ? (ja4) softReference.get() : null;
            if (ja4Var != null) {
                return ja4Var;
            }
        }
        th0 th0VarD = d(ci0Var2, ci0Var);
        ja4 ja4Var2 = th0VarD instanceof vh0 ? new ja4((vh0) th0VarD) : null;
        if (lcVar != null && fi0VarH != null) {
            ((HashMap) lcVar.n).put(fi0VarH, new SoftReference(ja4Var2));
        }
        return ja4Var2;
    }

    public final ya4 g(ci0 ci0Var) {
        SoftReference softReference;
        ya4 ya4Var;
        ci0 ci0Var2 = ci0.M1;
        fi0 fi0VarH = h(ci0Var2, ci0Var);
        HashMap map = this.m;
        lc lcVar = this.l;
        if (lcVar != null && fi0VarH != null) {
            SoftReference softReference2 = (SoftReference) ((HashMap) lcVar.k).get(fi0VarH);
            ya4 ya4Var2 = softReference2 != null ? (ya4) softReference2.get() : null;
            if (ya4Var2 != null) {
                return ya4Var2;
            }
        } else if (fi0VarH == null && (softReference = (SoftReference) map.get(ci0Var)) != null && (ya4Var = (ya4) softReference.get()) != null) {
            return ya4Var;
        }
        th0 th0VarD = d(ci0Var2, ci0Var);
        ya4 ya4VarA = th0VarD instanceof vh0 ? t25.a((vh0) th0VarD, lcVar) : null;
        if (lcVar != null && fi0VarH != null) {
            ((HashMap) lcVar.k).put(fi0VarH, new SoftReference(ya4VarA));
            return ya4VarA;
        }
        if (fi0VarH == null) {
            map.put(ci0Var, new SoftReference(ya4VarA));
        }
        return ya4VarA;
    }

    public final fi0 h(ci0 ci0Var, ci0 ci0Var2) {
        vh0 vh0VarI0 = this.k.i0(ci0Var);
        if (vh0VarI0 == null) {
            return null;
        }
        th0 th0VarS0 = vh0VarI0.s0(ci0Var2);
        if (th0VarS0 instanceof fi0) {
            return (fi0) th0VarS0;
        }
        return null;
    }

    public final Set i(ci0 ci0Var) {
        vh0 vh0VarI0 = this.k.i0(ci0Var);
        return vh0VarI0 == null ? Collections.EMPTY_SET : vh0VarI0.k.keySet();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0090  */
    public final fe4 k(ci0 ci0Var) {
        ci0 ci0Var2 = ci0.r5;
        fi0 fi0VarH = h(ci0Var2, ci0Var);
        fe4 fe4VarG = null;
        lc lcVar = this.l;
        if (lcVar != null && fi0VarH != null) {
            SoftReference softReference = (SoftReference) ((HashMap) lcVar.m).get(fi0VarH);
            fe4 fe4Var = softReference != null ? (fe4) softReference.get() : null;
            if (fe4Var != null) {
                return fe4Var;
            }
        }
        th0 th0VarD = d(ci0Var2, ci0Var);
        if (th0VarD != null) {
            fe4VarG = th0VarD instanceof fi0 ? fe4.g(((fi0) th0VarD).k, this) : fe4.g(th0VarD, this);
        }
        if (lcVar != null && fi0VarH != null) {
            if (fe4VarG instanceof ob4) {
                th0 th0VarL0 = ((ki0) fe4VarG.k.l).l0(ci0.H0);
                if (th0VarL0 instanceof ci0) {
                    ci0 ci0Var3 = (ci0) th0VarL0;
                    if ((!ci0Var3.equals(ci0.g1) || !l(ci0.Z0)) && ((!ci0Var3.equals(ci0.j1) || !l(ci0.c1)) && ((!ci0Var3.equals(ci0.h1) || !l(ci0.b1)) && !l(ci0Var3)))) {
                        ((HashMap) lcVar.m).put(fi0VarH, new SoftReference(fe4VarG));
                    }
                } else {
                    ((HashMap) lcVar.m).put(fi0VarH, new SoftReference(fe4VarG));
                }
            } else {
                ((HashMap) lcVar.m).put(fi0VarH, new SoftReference(fe4VarG));
            }
        }
        return fe4VarG;
    }

    public final boolean l(ci0 ci0Var) {
        return d(ci0.H0, ci0Var) != null;
    }

    public wc4() {
        this.m = new HashMap();
        this.k = new vh0();
        this.l = null;
    }

    public wc4(vh0 vh0Var, lc lcVar) {
        this.m = new HashMap();
        this.k = vh0Var;
        this.l = lcVar;
    }
}
