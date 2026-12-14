package com.aibrowser.runtime;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j94 implements hi0 {
    public final /* synthetic */ byte k;
    public vh0 l;

    public j94(byte b) {
        this.k = b;
        switch (b) {
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                break;
            default:
                vh0 vh0Var = new vh0();
                this.l = vh0Var;
                vh0Var.z0(ci0.n3, new vh0());
                break;
        }
    }

    @Override // com.aibrowser.runtime.hi0
    public final th0 G() {
        switch (this.k) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                break;
        }
        return this.l;
    }

    public l94 c() {
        vh0 vh0Var = this.l;
        if (vh0Var instanceof ki0) {
            return new l94((ki0) vh0Var);
        }
        lw.r("This entry is not an appearance stream");
        return null;
    }

    public w94 d(ci0 ci0Var) {
        x94 x94Var;
        th0 th0VarS0 = this.l.s0(ci0Var);
        if (!(th0VarS0 instanceof rh0)) {
            return null;
        }
        rh0 rh0Var = (rh0) th0VarS0;
        int size = rh0Var.k.size();
        if (size == 1) {
            x94Var = da4.l;
        } else {
            if (size != 3) {
                return null;
            }
            x94Var = ea4.l;
        }
        return new w94(rh0Var, x94Var);
    }

    public vh0 e() {
        vh0 vh0Var = this.l;
        ci0 ci0Var = ci0.S0;
        th0 th0VarL0 = vh0Var.l0(ci0Var);
        if (th0VarL0 instanceof vh0) {
            return (vh0) th0VarL0;
        }
        vh0 vh0Var2 = new vh0();
        vh0Var2.D0(ci0.o3, "Top");
        vh0Var.z0(ci0Var, vh0Var2);
        return vh0Var2;
    }

    public ub4 f() {
        vh0 vh0Var = this.l;
        ci0 ci0Var = ci0.S0;
        rh0 rh0Var = (rh0) vh0Var.l0(ci0Var);
        if (rh0Var == null) {
            rh0Var = new rh0();
            rh0Var.f0(bi0.p);
            vh0Var.z0(ci0Var, rh0Var);
        }
        return new ub4(rh0Var, 0);
    }

    public j94 g() {
        th0 th0VarL0 = this.l.l0(ci0.n3);
        if (th0VarL0 instanceof vh0) {
            return new j94((vh0) th0VarL0, (byte) 2);
        }
        return null;
    }

    public String h() {
        return this.l.u0(ci0.I3);
    }

    public wh0 i() {
        vh0 vh0Var = this.l;
        if (vh0Var instanceof ki0) {
            lw.r("This entry is not an appearance subdictionary");
            return null;
        }
        HashMap map = new HashMap();
        for (ci0 ci0Var : vh0Var.k.keySet()) {
            th0 th0VarL0 = vh0Var.l0(ci0Var);
            if (th0VarL0 instanceof ki0) {
                map.put(ci0Var, new l94((ki0) th0VarL0));
            }
        }
        return new wh0(map, vh0Var);
    }

    public float k() {
        vh0 vh0Var = this.l;
        ci0 ci0Var = ci0.k5;
        if (vh0Var.l0(ci0Var) instanceof ci0) {
            return 0.0f;
        }
        return vh0Var.q0(ci0Var, 1.0f);
    }

    public String toString() {
        switch (this.k) {
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                StringBuilder sb = new StringBuilder();
                vh0 vh0Var = this.l;
                sb.append(vh0Var.u0(ci0.j4));
                sb.append("-");
                sb.append(h());
                sb.append("-");
                sb.append(vh0Var.r0(ci0.N4, null, -1));
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ j94(vh0 vh0Var, byte b) {
        this.k = b;
        this.l = vh0Var;
    }
}
