package com.aibrowser.runtime;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class zr2 implements z72 {
    public final /* synthetic */ byte k;
    public final ds2 l;

    public /* synthetic */ zr2(ds2 ds2Var, byte b) {
        this.k = b;
        this.l = ds2Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        lq1 lq1Var = lq1.k;
        ds2 ds2Var = this.l;
        switch (b) {
            case 0:
                jm8.b(ds2Var);
                return lq1Var;
            case 1:
                if (!t25.e(ds2Var)) {
                    return ds2Var.r();
                }
                jm8.b(ds2Var);
                return lq1Var;
            case 2:
                Type genericType = ds2Var.V().getGenericType();
                genericType.getClass();
                return vd8.g(genericType, mq1.k, null, false, false, null, 30);
            default:
                return new cs2(ds2Var);
        }
    }
}
