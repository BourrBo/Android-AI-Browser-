package com.aibrowser.runtime;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class f36 extends kq3 implements fp4, wc1, ep4 {
    public PointerInputEventHandler A;
    public vx5 B;
    public to4 C = z26.a;
    public final nu3 D;
    public final nu3 E;
    public final nu3 F;
    public to4 G;
    public long H;
    public Object y;
    public Object z;

    public f36(Object obj, Object obj2, PointerInputEventHandler pointerInputEventHandler) {
        this.y = obj;
        this.z = obj2;
        this.A = pointerInputEventHandler;
        nu3 nu3Var = new nu3(0, new d36[16]);
        this.D = nu3Var;
        this.E = nu3Var;
        this.F = new nu3(0, new d36[16]);
        this.H = 0L;
    }

    @Override // com.aibrowser.runtime.ep4
    public final void H0() {
        g1();
    }

    @Override // com.aibrowser.runtime.ep4
    public final void J() {
        to4 to4Var = this.G;
        if (to4Var == null) {
            return;
        }
        List list = to4Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((ap4) list.get(i)).d) {
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ap4 ap4Var = (ap4) list.get(i2);
                    long j = ap4Var.a;
                    long j2 = ap4Var.c;
                    long j3 = ap4Var.b;
                    float f = ap4Var.e;
                    boolean z = ap4Var.d;
                    arrayList.add(new ap4(j, j3, j2, false, f, j3, j2, z, z, ap4Var.i, 0L, 1.0f, 0L));
                }
                to4 to4Var2 = new to4(arrayList, null);
                this.C = to4Var2;
                f1(to4Var2, uo4.k);
                f1(to4Var2, uo4.l);
                f1(to4Var2, uo4.m);
                this.G = null;
                return;
            }
        }
    }

    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
        g1();
    }

    @Override // com.aibrowser.runtime.wc1
    public final float a() {
        return t60.Q(this).I.a();
    }

    @Override // com.aibrowser.runtime.wc1
    public final float e0() {
        return t60.Q(this).I.e0();
    }

    public final Object e1(o82 o82Var, g11 g11Var) {
        jl0 jl0Var = new jl0(1, vp2.n(g11Var));
        jl0Var.t();
        d36 d36Var = new d36(this, jl0Var);
        synchronized (this.E) {
            this.D.b(d36Var);
            new eb5(vp2.n(vp2.g(d36Var, d36Var, o82Var))).resumeWith(nm6.a);
        }
        jl0Var.v(new f80(d36Var, (byte) 2));
        return jl0Var.p();
    }

    @Override // com.aibrowser.runtime.hc1, com.aibrowser.runtime.ep4
    public final void f() {
        g1();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004c A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:6:0x000d, B:13:0x001c, B:14:0x0021, B:17:0x0024, B:20:0x0030, B:22:0x0038, B:24:0x003c, B:25:0x0041, B:26:0x0044, B:28:0x004c, B:30:0x0054, B:32:0x0058), top: B:41:0x000d }] */
    public final void f1(to4 to4Var, uo4 uo4Var) {
        Object[] objArr;
        int i;
        d36 d36Var;
        jl0 jl0Var;
        jl0 jl0Var2;
        synchronized (this.E) {
            nu3 nu3Var = this.F;
            nu3Var.c(nu3Var.m, this.D);
        }
        try {
            int iOrdinal = uo4Var.ordinal();
            if (iOrdinal == 0) {
                nu3 nu3Var2 = this.F;
                objArr = nu3Var2.k;
                i = nu3Var2.m;
                for (int i2 = 0; i2 < i; i2++) {
                    d36Var = (d36) objArr[i2];
                    if (uo4Var != d36Var.n && (jl0Var = d36Var.m) != null) {
                        d36Var.m = null;
                        jl0Var.resumeWith(to4Var);
                    }
                }
            } else if (iOrdinal == 1) {
                nu3 nu3Var3 = this.F;
                int i3 = nu3Var3.m - 1;
                Object[] objArr2 = nu3Var3.k;
                if (i3 < objArr2.length) {
                    while (i3 >= 0) {
                        d36 d36Var2 = (d36) objArr2[i3];
                        if (uo4Var == d36Var2.n && (jl0Var2 = d36Var2.m) != null) {
                            d36Var2.m = null;
                            jl0Var2.resumeWith(to4Var);
                        }
                        i3--;
                    }
                }
            } else {
                if (iOrdinal != 2) {
                    throw new lu0((char) 0);
                }
                nu3 nu3Var4 = this.F;
                objArr = nu3Var4.k;
                i = nu3Var4.m;
                while (i2 < i) {
                    d36Var = (d36) objArr[i2];
                    if (uo4Var != d36Var.n) {
                    }
                }
            }
            this.F.g();
        } catch (Throwable th) {
            this.F.g();
            throw th;
        }
    }

    public final void g1() {
        vx5 vx5Var = this.B;
        if (vx5Var != null) {
            vx5Var.u(new rq3("Pointer input was reset", (byte) 1));
            this.B = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.ep4
    public final void q0(to4 to4Var, uo4 uo4Var, long j) {
        this.H = j;
        if (uo4Var == uo4.k) {
            this.C = to4Var;
        }
        Object[] objArr = 0;
        g11 g11Var = null;
        if (this.B == null) {
            this.B = qp2.U(S0(), null, g31.n, new e36(objArr == true ? 1 : 0, g11Var, this), 1);
        }
        f1(to4Var, uo4Var);
        List list = to4Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!qu2.n((ap4) list.get(i))) {
                this.G = to4Var;
            }
        }
        to4Var = null;
        this.G = to4Var;
    }
}
