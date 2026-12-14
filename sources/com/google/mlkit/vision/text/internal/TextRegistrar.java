package com.google.mlkit.vision.text.internal;

import com.aibrowser.runtime.bd1;
import com.aibrowser.runtime.dm8;
import com.aibrowser.runtime.ip3;
import com.aibrowser.runtime.lr0;
import com.aibrowser.runtime.mu0;
import com.aibrowser.runtime.pm7;
import com.aibrowser.runtime.ps4;
import com.aibrowser.runtime.tn8;
import com.aibrowser.runtime.uv1;
import com.aibrowser.runtime.vm7;
import com.aibrowser.runtime.wo0;
import com.aibrowser.runtime.wz7;
import com.aibrowser.runtime.zu3;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class TextRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List a() {
        wo0 wo0VarA = mu0.a(tn8.class);
        wo0VarA.a(new bd1(1, 0, ip3.class));
        wo0VarA.d = new wz7((byte) 24);
        mu0 mu0VarB = wo0VarA.b();
        wo0 wo0VarA2 = mu0.a(dm8.class);
        wo0VarA2.a(new bd1(1, 0, tn8.class));
        wo0VarA2.a(new bd1(1, 0, uv1.class));
        wo0VarA2.d = new lr0((byte) 25);
        Object[] objArr = {mu0VarB, wo0VarA2.b()};
        for (int i = 0; i < 2; i++) {
            pm7 pm7Var = vm7.n;
            if (objArr[i] == null) {
                zu3.f(ps4.h(i, "at index "));
                return null;
            }
        }
        return vm7.g(2, objArr);
    }
}
