package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class m94 extends ac4 {
    public m94(vh0 vh0Var) {
        super(ci0.D, vh0Var);
    }

    private boolean p(String str) {
        rh0 rh0Var = (rh0) k().l0(ci0.K);
        if (rh0Var != null) {
            for (int i = 0; i < rh0Var.k.size(); i++) {
                if (str.equals(rh0Var.i0(i, null))) {
                    return true;
                }
            }
        }
        return false;
    }

    public vc4 m() {
        rh0 rh0Var = (rh0) k().l0(ci0.R);
        if (rh0Var != null) {
            return new vc4(rh0Var);
        }
        return null;
    }

    public String n() {
        return k().u0(ci0.M4);
    }

    public String o() {
        return k().u0(ci0.Z4);
    }

    public boolean q() {
        return p("Bottom");
    }

    public boolean r() {
        return p("Left");
    }

    public boolean s() {
        return p("Right");
    }

    public boolean t() {
        return p("Top");
    }
}
