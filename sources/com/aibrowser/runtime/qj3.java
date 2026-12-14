package com.aibrowser.runtime;

import java.net.UnknownHostException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qj3 extends i56 {
    public final uj1 e;
    public final tj1 f;
    public final AtomicReference g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj3(p56 p56Var, uj1 uj1Var, tj1 tj1Var) {
        super(tj1Var.a.concat(" dns"), false);
        p56Var.getClass();
        this.e = uj1Var;
        this.f = tj1Var;
        this.g = new AtomicReference(nj3.b);
    }

    @Override // com.aibrowser.runtime.i56
    public final long c() {
        Object obj;
        nj3 nj3Var = nj3.a;
        AtomicReference atomicReference = this.g;
        try {
            this.e.b(this.f.a);
            loop0: while (true) {
                obj = atomicReference.get();
                pj3 pj3Var = (pj3) obj;
                pj3Var.getClass();
                if (!(pj3Var instanceof oj3)) {
                    break;
                }
                do {
                    if (atomicReference.compareAndSet(obj, nj3Var)) {
                        break loop0;
                    }
                } while (atomicReference.get() == obj);
            }
            return -1L;
        } catch (UnknownHostException unused) {
            while (true) {
                Object obj2 = atomicReference.get();
                pj3 pj3Var2 = (pj3) obj2;
                pj3Var2.getClass();
                if (!(pj3Var2 instanceof oj3)) {
                    return -1L;
                }
                while (!atomicReference.compareAndSet(obj2, nj3Var)) {
                    if (atomicReference.get() != obj2) {
                    }
                }
                return -1L;
            }
        }
    }
}
