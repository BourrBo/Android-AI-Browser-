package com.aibrowser.runtime;

import java.io.ByteArrayInputStream;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r8 implements z72 {
    public final /* synthetic */ byte k;
    public final Object l;
    public final Object m;
    public final Object n;

    public /* synthetic */ r8(Object obj, Object obj2, Object obj3, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj = this.n;
        Object obj2 = this.m;
        Object obj3 = this.l;
        switch (b) {
            case 0:
                ((o82) obj3).invoke((m9) obj2, (String) obj);
                return nm6Var;
            case 1:
                return ((ix2) obj3).a((ByteArrayInputStream) obj2, ((rg1) obj).b.a.p);
            case 2:
                oy2 oy2Var = (oy2) obj3;
                Class cls = (Class) obj2;
                aq0 aq0Var = (aq0) obj;
                Class cls2 = oy2Var.l;
                if (qp2.o(cls2.getSuperclass(), cls)) {
                    Type genericSuperclass = cls2.getGenericSuperclass();
                    genericSuperclass.getClass();
                    return genericSuperclass;
                }
                Class<?>[] interfaces = cls2.getInterfaces();
                interfaces.getClass();
                int iP0 = ix.P0(cls, interfaces);
                if (iP0 < 0) {
                    bv1.s("No superclass of ", oy2Var, " in Java reflection for ", aq0Var);
                    return null;
                }
                Type type = cls2.getGenericInterfaces()[iP0];
                type.getClass();
                return type;
            case 3:
                c93 c93Var = (c93) obj3;
                return new zh3(((is2) c93Var.b.l).a, new h2(c93Var, (g25) obj2, (m15) obj));
            default:
                qp2.U((d31) obj3, null, null, new r12((nb3) obj2, (il4) obj, null, (byte) 11), 3);
                return nm6Var;
        }
    }
}
