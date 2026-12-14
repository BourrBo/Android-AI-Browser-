package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class nd4 extends md4 {
    private static final String l = "StructTreeRoot";

    public nd4() {
        super(l);
    }

    public int A() {
        return G().r0(ci0.R3, null, -1);
    }

    public Map<String, Object> B() {
        th0 th0VarL0 = G().l0(ci0.n4);
        if (th0VarL0 instanceof vh0) {
            try {
                return wh0.a((vh0) th0VarL0);
            } catch (IOException e) {
                Log.e("PdfBox-Android", e.getMessage(), e);
            }
        }
        return new HashMap();
    }

    public void C(cc4 cc4Var) {
        G().A0(ci0.n2, cc4Var);
    }

    public void E(th0 th0Var) {
        G().z0(ci0.D2, th0Var);
    }

    public void F(ec4 ec4Var) {
        G().A0(ci0.Q3, ec4Var);
    }

    public void H(int i) {
        G().y0(ci0.R3, i);
    }

    public void I(Map<String, String> map) {
        vh0 vh0Var = new vh0();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            vh0Var.B0(ci0.f0(key), entry.getValue());
        }
        G().z0(ci0.n4, vh0Var);
    }

    public cc4 v() {
        th0 th0VarL0 = G().l0(ci0.n2);
        if (th0VarL0 instanceof vh0) {
            return new ld4((vh0) th0VarL0);
        }
        return null;
    }

    public th0 x() {
        return G().l0(ci0.D2);
    }

    @Deprecated
    public rh0 y() {
        vh0 vh0VarI = G();
        ci0 ci0Var = ci0.D2;
        th0 th0VarL0 = vh0VarI.l0(ci0Var);
        if (!(th0VarL0 instanceof vh0)) {
            if (th0VarL0 instanceof rh0) {
                return (rh0) th0VarL0;
            }
            return null;
        }
        th0 th0VarL1 = ((vh0) th0VarL0).l0(ci0Var);
        if (th0VarL1 instanceof rh0) {
            return (rh0) th0VarL1;
        }
        return null;
    }

    public ec4 z() {
        th0 th0VarL0 = G().l0(ci0.Q3);
        if (th0VarL0 instanceof vh0) {
            return new ec4((vh0) th0VarL0);
        }
        return null;
    }

    public nd4(vh0 vh0Var) {
        super(vh0Var);
    }
}
