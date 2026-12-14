package com.aibrowser.runtime;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class no3 {
    public final ba1 a;
    public final oz5 b;
    public final HashMap c;

    public no3(Context context, oz5 oz5Var) {
        ba1 ba1Var = new ba1(context, (byte) 28);
        this.c = new HashMap();
        this.a = ba1Var;
        this.b = oz5Var;
    }

    public final synchronized zg6 a(String str) {
        if (this.c.containsKey(str)) {
            return (zg6) this.c.get(str);
        }
        CctBackendFactory cctBackendFactoryR = this.a.r(str);
        if (cctBackendFactoryR == null) {
            return null;
        }
        oz5 oz5Var = this.b;
        zg6 zg6VarCreate = cctBackendFactoryR.create(new vz((Context) oz5Var.l, (jr0) oz5Var.m, (jr0) oz5Var.n, str));
        this.c.put(str, zg6VarCreate);
        return zg6VarCreate;
    }
}
