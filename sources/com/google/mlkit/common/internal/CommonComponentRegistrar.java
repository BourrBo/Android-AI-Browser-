package com.google.mlkit.common.internal;

import com.aibrowser.runtime.ao2;
import com.aibrowser.runtime.bd1;
import com.aibrowser.runtime.c45;
import com.aibrowser.runtime.d45;
import com.aibrowser.runtime.es3;
import com.aibrowser.runtime.gk7;
import com.aibrowser.runtime.hq3;
import com.aibrowser.runtime.ip3;
import com.aibrowser.runtime.lj7;
import com.aibrowser.runtime.lp3;
import com.aibrowser.runtime.lr0;
import com.aibrowser.runtime.mu0;
import com.aibrowser.runtime.oq5;
import com.aibrowser.runtime.rj7;
import com.aibrowser.runtime.sq0;
import com.aibrowser.runtime.uv1;
import com.aibrowser.runtime.wo0;
import com.aibrowser.runtime.wz7;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List a() {
        mu0 mu0Var = oq5.b;
        wo0 wo0VarA = mu0.a(hq3.class);
        wo0VarA.a(new bd1(1, 0, ip3.class));
        wo0VarA.d = new es3((byte) 22, false);
        mu0 mu0VarB = wo0VarA.b();
        wo0 wo0VarA2 = mu0.a(lp3.class);
        wo0VarA2.d = new wz7((byte) 22);
        mu0 mu0VarB2 = wo0VarA2.b();
        wo0 wo0VarA3 = mu0.a(d45.class);
        wo0VarA3.a(new bd1(2, 0, c45.class));
        wo0VarA3.d = new lr0((byte) 23);
        mu0 mu0VarB3 = wo0VarA3.b();
        wo0 wo0VarA4 = mu0.a(uv1.class);
        wo0VarA4.a(new bd1(1, 1, lp3.class));
        wo0VarA4.d = new hq3((byte) 23);
        mu0 mu0VarB4 = wo0VarA4.b();
        wo0 wo0VarA5 = mu0.a(sq0.class);
        wo0VarA5.d = new es3((byte) 23, false);
        mu0 mu0VarB5 = wo0VarA5.b();
        wo0 wo0VarA6 = mu0.a(lr0.class);
        wo0VarA6.a(new bd1(1, 0, sq0.class));
        wo0VarA6.d = new wz7((byte) 23);
        mu0 mu0VarB6 = wo0VarA6.b();
        wo0 wo0VarA7 = mu0.a(wz7.class);
        wo0VarA7.a(new bd1(1, 0, ip3.class));
        wo0VarA7.d = new lr0((byte) 24);
        mu0 mu0VarB7 = wo0VarA7.b();
        wo0 wo0VarA8 = mu0.a(c45.class);
        wo0VarA8.a = true;
        wo0VarA8.a(new bd1(1, 1, wz7.class));
        wo0VarA8.d = new hq3((byte) 24);
        mu0 mu0VarB8 = wo0VarA8.b();
        lj7 lj7Var = rj7.n;
        Object[] objArr = {mu0Var, mu0VarB, mu0VarB2, mu0VarB3, mu0VarB4, mu0VarB5, mu0VarB6, mu0VarB7, mu0VarB8};
        ao2.F(9, objArr);
        return new gk7(9, objArr);
    }
}
