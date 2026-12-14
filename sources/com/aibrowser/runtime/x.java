package com.aibrowser.runtime;

import android.view.KeyEvent;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x extends j92 implements k82 {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.r = b;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0052  */
    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) throws IOException {
        Object[] objArr;
        Integer numA;
        n03 n03VarM;
        byte b = this.r;
        boolean z = true;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                zq0 zq0Var = (zq0) obj2;
                lt3 lt3Var = zq0Var.O;
                if (zBooleanValue) {
                    zq0Var.m1();
                } else {
                    if (zq0Var.A != null) {
                        Object[] objArr2 = lt3Var.c;
                        long[] jArr = lt3Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                long j = jArr[i];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i2 = 8;
                                    int i3 = 8 - ((~(i - length)) >>> 31);
                                    int i4 = 0;
                                    while (i4 < i3) {
                                        if ((j & 255) < 128) {
                                            qp2.U(zq0Var.S0(), null, null, new d0(zq0Var, (at4) objArr2[(i << 3) + i4], null, (byte) 0), 3);
                                        }
                                        j >>= i2;
                                        i4++;
                                        i2 = i2;
                                        objArr2 = objArr2;
                                    }
                                    objArr = objArr2;
                                    if (i3 == i2) {
                                    }
                                } else {
                                    objArr = objArr2;
                                }
                                if (i != length) {
                                    i++;
                                    objArr2 = objArr;
                                }
                            }
                        }
                        at4 at4Var = zq0Var.Q;
                        if (at4Var != null) {
                            qp2.U(zq0Var.S0(), null, null, new d0(zq0Var, at4Var, null, (byte) 1), 3);
                        }
                    }
                    lt3Var.a();
                    zq0Var.Q = null;
                }
                return nm6Var;
            case 1:
                String str = (String) obj;
                str.getClass();
                cg2 cg2Var = (cg2) obj2;
                cg2Var.getClass();
                cg2Var.b.c("home_address", str);
                return nm6Var;
            case 2:
                Set set = (Set) obj;
                set.getClass();
                gq2 gq2Var = (gq2) obj2;
                ReentrantLock reentrantLock = gq2Var.d;
                reentrantLock.lock();
                try {
                    List listJ1 = is0.j1(gq2Var.c.values());
                    reentrantLock.unlock();
                    Iterator it = listJ1.iterator();
                    while (it.hasNext()) {
                        ((f24) it.next()).a(set);
                    }
                    return nm6Var;
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            case 3:
                z72 z72Var = (z72) obj;
                o45 o45Var = (o45) obj2;
                i15 i15Var = new i15();
                o45Var.m.d(z72Var, o45Var.n, new bl(i15Var, z72Var, (byte) 14));
                if (i15Var.k) {
                    o45Var.d();
                }
                return nm6Var;
            default:
                KeyEvent keyEventB = ((o03) obj).b();
                v86 v86Var = (v86) obj2;
                yb6 yb6Var = v86Var.f;
                boolean z2 = v86Var.d;
                pt0 pt0Var = (o68.b(keyEventB) && (numA = v86Var.i.a(keyEventB)) != null) ? new pt0(1, r48.a(numA.intValue(), new StringBuilder()).toString()) : null;
                if (pt0Var != null) {
                    if (z2) {
                        v86Var.a(qp2.V(pt0Var));
                        yb6Var.a = null;
                    } else {
                        z = false;
                    }
                } else if (jo8.a(ko8.b(keyEventB), 2) && (n03VarM = rl3.f.m(keyEventB)) != null && (!n03VarM.a() || z2)) {
                    i15 i15Var2 = new i15();
                    i15Var2.k = true;
                    vq5 vq5Var = new vq5(n03VarM, v86Var, i15Var2, (byte) 3);
                    bb6 bb6Var = v86Var.c;
                    i96 i96Var = new i96(bb6Var, v86Var.g, v86Var.a.d(), yb6Var);
                    vq5Var.A(i96Var);
                    if (!zb6.c(i96Var.h(), bb6Var.b) || !qp2.o(i96Var.b(), bb6Var.a)) {
                        v86Var.j.A(i96Var.i());
                    }
                    v86Var.h.e = true;
                    z = i15Var2.k;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
