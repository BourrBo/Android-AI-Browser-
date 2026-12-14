package com.aibrowser.runtime;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class fe1 implements z72 {
    public final /* synthetic */ byte k;
    public final he1 l;

    public /* synthetic */ fe1(he1 he1Var, byte b) {
        this.k = b;
        this.l = he1Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        he1 he1Var = this.l;
        switch (b) {
            case 0:
                return uo6.d(he1Var.w());
            default:
                oh4 oh4VarW = he1Var.w();
                ud1 ud1Var = he1Var.l;
                if (!(oh4VarW instanceof e73) || !qp2.o(uo6.h(ud1Var), oh4VarW) || (ud1Var.k.d == null && ud1Var.W().h() != 2)) {
                    return (Type) ud1Var.s().a().get(he1Var.m);
                }
                yy2 yy2VarD = ud1Var.D();
                oy2 oy2Var = yy2VarD instanceof oy2 ? (oy2) yy2VarD : null;
                if (oy2Var != null) {
                    return hw2.m(oy2Var);
                }
                bv1.y("Cannot determine receiver Java type of inherited declaration: ", oh4VarW);
                return null;
        }
    }
}
