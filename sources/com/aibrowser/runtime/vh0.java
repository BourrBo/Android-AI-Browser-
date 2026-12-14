package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class vh0 extends th0 {
    public Map k = new gu5();

    public static String o0(th0 th0Var, ArrayList arrayList) throws IOException {
        if (th0Var == null) {
            return "null";
        }
        if (arrayList.contains(th0Var)) {
            return String.valueOf(th0Var.hashCode());
        }
        arrayList.add(th0Var);
        if (!(th0Var instanceof vh0)) {
            if (!(th0Var instanceof rh0)) {
                if (!(th0Var instanceof fi0)) {
                    return th0Var.toString();
                }
                return "COSObject{" + o0(((fi0) th0Var).k, arrayList) + "}";
            }
            StringBuilder sb = new StringBuilder("COSArray{");
            Iterator it = ((rh0) th0Var).k.iterator();
            while (it.hasNext()) {
                sb.append(o0((th0) it.next(), arrayList));
                sb.append(";");
            }
            sb.append("}");
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder("COSDictionary{");
        for (Map.Entry entry : ((vh0) th0Var).k.entrySet()) {
            sb2.append(entry.getKey());
            sb2.append(":");
            sb2.append(o0((th0) entry.getValue(), arrayList));
            sb2.append(";");
        }
        sb2.append("}");
        if (th0Var instanceof ki0) {
            ry4 ry4VarH0 = ((ki0) th0Var).H0();
            byte[] bArrE = wk8.e(ry4VarH0);
            sb2.append("COSStream{");
            sb2.append(Arrays.hashCode(bArrE));
            sb2.append("}");
            ry4VarH0.close();
        }
        return sb2.toString();
    }

    public final void A0(ci0 ci0Var, hi0 hi0Var) {
        z0(ci0Var, hi0Var != null ? hi0Var.G() : null);
    }

    public final void B0(ci0 ci0Var, String str) {
        z0(ci0Var, str != null ? ci0.f0(str) : null);
    }

    public final void D0(ci0 ci0Var, String str) {
        z0(ci0Var, str != null ? new li0(str) : null);
    }

    public final void f0(vh0 vh0Var) {
        Map map = this.k;
        if (map instanceof gu5) {
            if (vh0Var.k.size() + map.size() >= 1000) {
                this.k = new LinkedHashMap(this.k);
            }
        }
        this.k.putAll(vh0Var.k);
    }

    public final boolean g0(ci0 ci0Var, ci0 ci0Var2, boolean z) {
        th0 th0VarM0 = m0(ci0Var, ci0Var2);
        if (th0VarM0 instanceof uh0) {
            return th0VarM0 == uh0.n;
        }
        return z;
    }

    public final rh0 h0(ci0 ci0Var) {
        th0 th0VarL0 = l0(ci0Var);
        if (th0VarL0 instanceof rh0) {
            return (rh0) th0VarL0;
        }
        return null;
    }

    public final vh0 i0(ci0 ci0Var) {
        th0 th0VarL0 = l0(ci0Var);
        if (th0VarL0 instanceof vh0) {
            return (vh0) th0VarL0;
        }
        return null;
    }

    public final ci0 j0(ci0 ci0Var) {
        th0 th0VarL0 = l0(ci0Var);
        if (th0VarL0 instanceof ci0) {
            return (ci0) th0VarL0;
        }
        return null;
    }

    public final ki0 k0(ci0 ci0Var) {
        th0 th0VarL0 = l0(ci0Var);
        if (th0VarL0 instanceof ki0) {
            return (ki0) th0VarL0;
        }
        return null;
    }

    public final th0 l0(ci0 ci0Var) {
        th0 th0Var = (th0) this.k.get(ci0Var);
        if (th0Var instanceof fi0) {
            th0Var = ((fi0) th0Var).k;
        }
        if (th0Var instanceof di0) {
            return null;
        }
        return th0Var;
    }

    public final th0 m0(ci0 ci0Var, ci0 ci0Var2) {
        th0 th0VarL0 = l0(ci0Var);
        return (th0VarL0 != null || ci0Var2 == null) ? th0VarL0 : l0(ci0Var2);
    }

    public final th0 n0(String str) {
        return l0(ci0.f0(str));
    }

    public final boolean p0(ci0 ci0Var, int i) {
        return (r0(ci0Var, null, 0) & i) == i;
    }

    public final float q0(ci0 ci0Var, float f) {
        th0 th0VarL0 = l0(ci0Var);
        return th0VarL0 instanceof ei0 ? ((ei0) th0VarL0).f0() : f;
    }

    public final int r0(ci0 ci0Var, ci0 ci0Var2, int i) {
        th0 th0VarM0 = m0(ci0Var, ci0Var2);
        return th0VarM0 instanceof ei0 ? ((ei0) th0VarM0).h0() : i;
    }

    public final th0 s0(ci0 ci0Var) {
        return (th0) this.k.get(ci0Var);
    }

    public final long t0(ci0 ci0Var) {
        th0 th0VarL0 = l0(ci0Var);
        if (th0VarL0 instanceof ei0) {
            return ((ei0) th0VarL0).i0();
        }
        return -1L;
    }

    public final String toString() {
        try {
            return o0(this, new ArrayList());
        } catch (IOException e) {
            return "COSDictionary{" + e.getMessage() + "}";
        }
    }

    public final String u0(ci0 ci0Var) {
        th0 th0VarL0 = l0(ci0Var);
        if (th0VarL0 instanceof ci0) {
            return ((ci0) th0VarL0).k;
        }
        if (th0VarL0 instanceof li0) {
            return ((li0) th0VarL0).f0();
        }
        return null;
    }

    public final String v0(ci0 ci0Var) {
        th0 th0VarL0 = l0(ci0Var);
        if (th0VarL0 instanceof li0) {
            return ((li0) th0VarL0).f0();
        }
        return null;
    }

    public final void w0(ci0 ci0Var) {
        this.k.remove(ci0Var);
    }

    public final void x0(ci0 ci0Var, float f) {
        z0(ci0Var, new yh0(f));
    }

    public final void y0(ci0 ci0Var, int i) {
        z0(ci0Var, bi0.j0(i));
    }

    public final void z0(ci0 ci0Var, th0 th0Var) {
        if (th0Var == null) {
            w0(ci0Var);
            return;
        }
        Map map = this.k;
        if ((map instanceof gu5) && map.size() >= 1000) {
            this.k = new LinkedHashMap(this.k);
        }
        this.k.put(ci0Var, th0Var);
    }

    public void C0() {
    }
}
