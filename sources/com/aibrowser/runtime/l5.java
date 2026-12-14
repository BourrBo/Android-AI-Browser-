package com.aibrowser.runtime;

import java.io.Closeable;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class l5 implements ks6 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ l5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0175  */
    /* JADX WARN: Code duplicated, block: B:38:0x0179  */
    /* JADX WARN: Code duplicated, block: B:51:0x017c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.aibrowser.runtime.ks6
    public final gs6 c(Class cls, bt3 bt3Var) {
        gs6 gs6Var;
        Closeable closeable;
        hs6 hs6Var;
        is6 is6Var;
        k82 k82Var;
        gs6 gs6Var2 = null;
        switch (this.a) {
            case 0:
                return new n5(new w41(((z41) ((m5) pj6.b0(y75.z(((o62) this.b).getApplicationContext()), m5.class))).b), new ex0(bt3Var));
            case 1:
                final e65 e65Var = new e65();
                gm2 gm2Var = (gm2) this.b;
                b51 b51Var = new b51((z41) gm2Var.k, (w41) gm2Var.l, y75.v(bt3Var));
                b51 b51Var2 = (b51) ((pe2) pj6.b0(b51Var, pe2.class));
                b51Var2.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap(27);
                linkedHashMap.put("com.aibrowser.runtime.e9", b51Var2.c);
                linkedHashMap.put("com.aibrowser.runtime.ha", b51Var2.d);
                linkedHashMap.put("com.aibrowser.runtime.tv", b51Var2.e);
                linkedHashMap.put("com.aibrowser.runtime.a60", b51Var2.f);
                linkedHashMap.put("com.aibrowser.runtime.p90", b51Var2.g);
                linkedHashMap.put("com.aibrowser.runtime.tk1", b51Var2.h);
                linkedHashMap.put("com.aibrowser.runtime.zw1", b51Var2.i);
                linkedHashMap.put("com.aibrowser.runtime.cf2", b51Var2.j);
                linkedHashMap.put("com.aibrowser.runtime.cg2", b51Var2.k);
                linkedHashMap.put("com.aibrowser.runtime.h53", b51Var2.l);
                linkedHashMap.put("com.aibrowser.runtime.j24", b51Var2.m);
                linkedHashMap.put("com.aibrowser.runtime.z24", b51Var2.n);
                linkedHashMap.put("com.aibrowser.runtime.mj4", b51Var2.o);
                linkedHashMap.put("com.aibrowser.runtime.xk4", b51Var2.p);
                linkedHashMap.put("com.aibrowser.runtime.pl4", b51Var2.q);
                linkedHashMap.put("com.aibrowser.runtime.bj5", b51Var2.r);
                linkedHashMap.put("com.aibrowser.runtime.up5", b51Var2.s);
                linkedHashMap.put("com.aibrowser.runtime.r46", b51Var2.t);
                linkedHashMap.put("com.aibrowser.runtime.wg6", b51Var2.u);
                linkedHashMap.put("com.aibrowser.runtime.nu6", b51Var2.v);
                tx4 tx4Var = (tx4) (linkedHashMap.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(linkedHashMap)).get(cls.getName());
                k82 k82Var2 = (k82) bt3Var.a.get(qe2.d);
                ((b51) ((pe2) pj6.b0(b51Var, pe2.class))).getClass();
                Object obj = Collections.EMPTY_MAP.get(cls);
                if (obj == null) {
                    if (k82Var2 != null) {
                        lw.j("Found creation callback but class ", cls.getName(), " does not have an assisted factory specified in @HiltViewModel.");
                    } else if (tx4Var != null) {
                        gs6Var = (gs6) tx4Var.get();
                        gs6Var2 = gs6Var;
                        closeable = new Closeable() { // from class: com.aibrowser.runtime.ne2
                            @Override // java.io.Closeable, java.lang.AutoCloseable
                            public final void close() {
                                e65Var.a();
                            }
                        };
                        gs6Var2.getClass();
                        hs6Var = gs6Var2.a;
                        if (hs6Var.d) {
                            hs6.a(closeable);
                        } else {
                            synchronized (hs6Var.a) {
                                hs6Var.c.add(closeable);
                            }
                        }
                    } else {
                        lw.j("Expected the @HiltViewModel-annotated class ", cls.getName(), " to be available in the multi-binding of @HiltViewModelMap but none was found.");
                    }
                } else if (tx4Var != null) {
                    lw.x("Found the @HiltViewModel-annotated class ", cls.getName(), " in both the multi-bindings of @HiltViewModelMap and @HiltViewModelAssistedMap.");
                } else if (k82Var2 != null) {
                    gs6Var = (gs6) k82Var2.A(obj);
                    gs6Var2 = gs6Var;
                    closeable = new Closeable() { // from class: com.aibrowser.runtime.ne2
                        @Override // java.io.Closeable, java.lang.AutoCloseable
                        public final void close() {
                            e65Var.a();
                        }
                    };
                    gs6Var2.getClass();
                    hs6Var = gs6Var2.a;
                    if (hs6Var.d) {
                        hs6.a(closeable);
                    } else {
                        synchronized (hs6Var.a) {
                            hs6Var.c.add(closeable);
                        }
                    }
                } else {
                    lw.j("Found @HiltViewModel-annotated class ", cls.getName(), " using @AssistedInject but no creation callback was provided in CreationExtras.");
                }
                return gs6Var2;
            default:
                gy2 gy2VarB = f35.a.b(cls);
                is6[] is6VarArr = (is6[]) this.b;
                is6[] is6VarArr2 = (is6[]) Arrays.copyOf(is6VarArr, is6VarArr.length);
                int length = is6VarArr2.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        is6Var = is6VarArr2[i];
                        if (!qp2.o(is6Var.a, gy2VarB)) {
                            i++;
                        }
                    } else {
                        is6Var = null;
                    }
                }
                gs6 gs6Var3 = (is6Var == null || (k82Var = is6Var.b) == null) ? null : (gs6) k82Var.A(bt3Var);
                if (gs6Var3 != null) {
                    return gs6Var3;
                }
                lw.e(ps4.k("No initializer set for given class ", gy2VarB.q()));
                return null;
        }
    }
}
