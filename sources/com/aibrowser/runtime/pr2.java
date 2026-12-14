package com.aibrowser.runtime;

import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes2.dex */
public final class pr2 implements z72 {
    public final /* synthetic */ byte k;
    public final rr2 l;

    public /* synthetic */ pr2(rr2 rr2Var, byte b) {
        this.k = b;
        this.l = rr2Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        rr2 rr2Var = this.l;
        switch (b) {
            case 0:
                TypeVariable[] typeParameters = rr2Var.m.a().getTypeParameters();
                TypeVariable[] typeParameters2 = rr2Var.X().getTypeParameters();
                typeParameters2.getClass();
                return (TypeVariable[]) ix.V0(typeParameters, typeParameters2);
            default:
                return t25.e(rr2Var) ? new kk0(rr2Var.X(), t25.c(rr2Var), (byte) 1) : new lk0(rr2Var.X(), (byte) 1);
        }
    }
}
