package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class om7 {
    public static final void a(r90 r90Var, boolean z, boolean z2, k82 k82Var, z92 z92Var, int i) {
        z92 z92Var2;
        z92Var.X(-1173099623);
        int i2 = (z92Var.h(r90Var) ? 4 : 2) | i | (z92Var.g(z) ? 32 : 16) | (z92Var.g(z2) ? 256 : 128) | (z92Var.h(k82Var) ? 2048 : 1024);
        if (z92Var.N(i2 & 1, (i2 & 1171) != 1170)) {
            z92Var2 = z92Var;
            b91.e(qt5.a, null, null, null, ds3.e0(-2032924789, new sw1(z, k82Var, z2, r90Var), z92Var), z92Var2, 196614, 30);
        } else {
            z92Var2 = z92Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new tw1(r90Var, z, z2, k82Var, i);
        }
    }

    public static final void b(z72 z72Var, zw1 zw1Var, z92 z92Var, int i) {
        z72Var.getClass();
        z92Var.X(1608051632);
        int i2 = (z92Var.h(z72Var) ? 4 : 2) | i | 16;
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            z92Var.S();
            if ((i & 1) == 0 || z92Var.x()) {
                ns6 ns6VarA = oh3.a(z92Var);
                if (ns6VarA == null) {
                    lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                zw1Var = (zw1) vp2.B(f35.a.b(zw1.class), ns6VarA, ds3.f0(hq2.z(ns6VarA), z92Var), hq2.y(ns6VarA), z92Var);
            } else {
                z92Var.Q();
            }
            int i3 = i2 & (-113);
            zw1 zw1Var2 = zw1Var;
            z92Var.q();
            ww1 ww1Var = (ww1) qp2.y(zw1Var2.d, z92Var).getValue();
            boolean zH = z92Var.h(zw1Var2);
            Object objK = z92Var.K();
            if (zH || objK == dx0.a) {
                uw1 uw1Var = new uw1(2, zw1Var2, zw1.class, "setEnabled", "setEnabled(Ljava/lang/String;Z)V", 0, (byte) 0);
                z92Var.g0(uw1Var);
                objK = uw1Var;
            }
            c(ww1Var, z72Var, (o82) ((zy2) objK), z92Var, (i3 << 3) & 112);
            zw1Var = zw1Var2;
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new wa0((byte) 23, i, z72Var, zw1Var);
        }
    }

    public static final void c(ww1 ww1Var, z72 z72Var, o82 o82Var, z92 z92Var, int i) {
        int i2;
        ww1Var.getClass();
        z72Var.getClass();
        o82Var.getClass();
        z92Var.X(-1452950238);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? z92Var.f(ww1Var) : z92Var.h(ww1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.h(z72Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.h(o82Var) ? 256 : 128;
        }
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            zy1 zy1Var = qt5.c;
            ue4 ue4Var = new ue4(16.0f, 16.0f, 16.0f, 16.0f);
            pw pwVar = new pw(12.0f, new lw((byte) 0));
            boolean z = ((i2 & 14) == 4 || ((i2 & 8) != 0 && z92Var.h(ww1Var))) | ((i2 & 112) == 32) | ((i2 & 896) == 256);
            Object objK = z92Var.K();
            if (z || objK == dx0.a) {
                objK = new p6(ww1Var, z72Var, o82Var, (byte) 17);
                z92Var.g0(objK);
            }
            qu2.b(zy1Var, null, ue4Var, pwVar, null, null, false, null, (k82) objK, z92Var, 24966, 490);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new sa(ww1Var, z72Var, o82Var, i, (byte) 11);
        }
    }

    public static final String d(ev3 ev3Var, int i) {
        ev3Var.getClass();
        String strA = ev3Var.a(i);
        return ev3Var.b(i) ? ".".concat(strA) : strA;
    }

    public static final e13 e(gv4 gv4Var, ev3 ev3Var) {
        gv4Var.getClass();
        ev3Var.getClass();
        String strD = d(ev3Var, gv4Var.m);
        List<ev4> list = gv4Var.n;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (ev4 ev4Var : list) {
            dv4 dv4Var = ev4Var.n;
            dv4Var.getClass();
            y13 y13VarF = f(dv4Var, ev3Var);
            gh4 gh4Var = y13VarF != null ? new gh4(ev3Var.getString(ev4Var.m), y13VarF) : null;
            if (gh4Var != null) {
                arrayList.add(gh4Var);
            }
        }
        return new e13(strD, il3.X(arrayList));
    }

    public static final y13 f(dv4 dv4Var, ev3 ev3Var) {
        dv4Var.getClass();
        ev3Var.getClass();
        boolean zBooleanValue = d02.S.d(dv4Var.w).booleanValue();
        cv4 cv4Var = dv4Var.m;
        if (zBooleanValue) {
            int i = cv4Var != null ? fz4.a[cv4Var.ordinal()] : -1;
            if (i == 1) {
                return new u13((byte) dv4Var.n);
            }
            if (i == 2) {
                return new x13((short) dv4Var.n);
            }
            if (i == 3) {
                return new v13((int) dv4Var.n);
            }
            if (i == 4) {
                return new w13(dv4Var.n);
            }
            zu3.s("Cannot read value of unsigned type: ", dv4Var.m);
            return null;
        }
        switch (cv4Var != null ? fz4.a[cv4Var.ordinal()] : -1) {
            case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                return null;
            case 0:
            default:
                bv1.p();
                return null;
            case 1:
                return new j13((byte) dv4Var.n);
            case 2:
                return new s13((short) dv4Var.n);
            case 3:
                return new o13((int) dv4Var.n);
            case 4:
                return new r13(dv4Var.n);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return new k13((char) dv4Var.n);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new n13(dv4Var.o);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return new l13(dv4Var.p);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return new i13(dv4Var.n != 0);
            case lo8.a /* 9 */:
                return new t13(ev3Var.getString(dv4Var.q));
            case lo8.b /* 10 */:
                String strD = d(ev3Var, dv4Var.r);
                int i2 = dv4Var.v;
                return i2 == 0 ? new p13(strD) : new g13(i2, strD);
            case 11:
                return new m13(d(ev3Var, dv4Var.r), ev3Var.getString(dv4Var.s));
            case lo8.c /* 12 */:
                gv4 gv4Var = dv4Var.t;
                gv4Var.getClass();
                return new f13(e(gv4Var, ev3Var));
            case 13:
                List<dv4> list = dv4Var.u;
                list.getClass();
                ArrayList arrayList = new ArrayList();
                for (dv4 dv4Var2 : list) {
                    dv4Var2.getClass();
                    y13 y13VarF = f(dv4Var2, ev3Var);
                    if (y13VarF != null) {
                        arrayList.add(y13VarF);
                    }
                }
                return new h13(arrayList);
        }
    }
}
