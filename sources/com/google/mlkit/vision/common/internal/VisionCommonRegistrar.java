package com.google.mlkit.vision.common.internal;

import com.aibrowser.runtime.bd1;
import com.aibrowser.runtime.ds3;
import com.aibrowser.runtime.es3;
import com.aibrowser.runtime.gk8;
import com.aibrowser.runtime.mu0;
import com.aibrowser.runtime.ps4;
import com.aibrowser.runtime.qs8;
import com.aibrowser.runtime.rn8;
import com.aibrowser.runtime.wo0;
import com.aibrowser.runtime.zu3;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List a() {
        wo0 wo0VarA = mu0.a(es3.class);
        wo0VarA.a(new bd1(2, 0, ds3.class));
        wo0VarA.d = es3.s;
        Object[] objArr = {wo0VarA.b()};
        for (int i = 0; i < 1; i++) {
            gk8 gk8Var = rn8.l;
            if (objArr[i] == null) {
                zu3.f(ps4.h(i, "at index "));
                return null;
            }
        }
        gk8 gk8Var2 = rn8.l;
        return new qs8(1, objArr);
    }
}
