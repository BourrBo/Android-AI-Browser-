package com.aibrowser.runtime;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uc6 {
    public static final us0 a = ws0.f(rl3.d(4278218103L), ps0.c, rl3.d(4288606453L), rl3.d(4278198306L), 0, rl3.d(4284373885L), 0, rl3.d(4293189631L), 0, rl3.d(4286271099L), 0, 0, 0, rl3.d(4294441722L), 0, rl3.d(4294441722L), 0, rl3.d(4292535781L), 0, 0, 0, 0, rl3.d(4285495673L), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -67281584, 65535);
    public static final us0 b = ws0.c(rl3.d(4286763993L), rl3.d(4278203963L), rl3.d(4278210390L), rl3.d(4288606453L), 0, rl3.d(4291281642L), 0, rl3.d(4282794852L), 0, rl3.d(4293571816L), 0, 0, 0, rl3.d(4279112725L), 0, rl3.d(4279112725L), 0, rl3.d(4282337609L), 0, 0, 0, 0, rl3.d(4287206291L), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -67281584, 65535);

    public static final void a(final vc6 vc6Var, final boolean z, final boolean z2, final mv0 mv0Var, z92 z92Var, final int i) {
        int i2;
        boolean z3;
        us0 us0VarF;
        int i3;
        int i4;
        z92Var.X(1996377086);
        if ((i & 6) == 0) {
            i2 = (z92Var.d(vc6Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.g(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var.h(mv0Var) ? 2048 : 1024;
        }
        if (z92Var.N(i2 & 1, (i2 & 1171) != 1170)) {
            int iOrdinal = vc6Var.ordinal();
            if (iOrdinal == 0) {
                z92Var.W(-1331993933);
                z3 = (((Configuration) z92Var.j(ie.a)).uiMode & 48) == 32;
                z92Var.p(false);
            } else if (iOrdinal == 1) {
                z92Var.W(1657910386);
                z92Var.p(false);
                z3 = false;
            } else if (iOrdinal != 2) {
                z92Var.W(-1331995320);
                z92Var.p(false);
                lw.q();
                return;
            } else {
                z92Var.W(1657942093);
                z92Var.p(false);
                z3 = true;
            }
            Context context = (Context) z92Var.j(ie.b);
            if (z && (i4 = Build.VERSION.SDK_INT) >= 31 && z3) {
                if (i4 >= 34) {
                    us0VarF = ws0.c(y75.A(context, R.color.system_primary_dark), y75.A(context, R.color.system_on_primary_dark), y75.A(context, R.color.system_primary_container_dark), y75.A(context, R.color.system_on_primary_container_dark), y75.A(context, R.color.system_primary_light), y75.A(context, R.color.system_secondary_dark), y75.A(context, R.color.system_on_secondary_dark), y75.A(context, R.color.system_secondary_container_dark), y75.A(context, R.color.system_on_secondary_container_dark), y75.A(context, R.color.system_tertiary_dark), y75.A(context, R.color.system_on_tertiary_dark), y75.A(context, R.color.system_tertiary_container_dark), y75.A(context, R.color.system_on_tertiary_container_dark), y75.A(context, R.color.system_background_dark), y75.A(context, R.color.system_on_background_dark), y75.A(context, R.color.system_surface_dark), y75.A(context, R.color.system_on_surface_dark), y75.A(context, R.color.system_surface_variant_dark), y75.A(context, R.color.system_on_surface_variant_dark), y75.A(context, R.color.system_primary_dark), y75.A(context, R.color.system_surface_light), y75.A(context, R.color.system_on_surface_light), y75.A(context, R.color.system_outline_dark), y75.A(context, R.color.system_outline_variant_dark), 0L, y75.A(context, R.color.system_surface_bright_dark), y75.A(context, R.color.system_surface_container_dark), y75.A(context, R.color.system_surface_container_high_dark), y75.A(context, R.color.system_surface_container_highest_dark), y75.A(context, R.color.system_surface_container_low_dark), y75.A(context, R.color.system_surface_container_lowest_dark), y75.A(context, R.color.system_surface_dim_dark), y75.A(context, R.color.system_primary_fixed), y75.A(context, R.color.system_primary_fixed_dim), y75.A(context, R.color.system_on_primary_fixed), y75.A(context, R.color.system_on_primary_fixed_variant), y75.A(context, R.color.system_secondary_fixed), y75.A(context, R.color.system_secondary_fixed_dim), y75.A(context, R.color.system_on_secondary_fixed), y75.A(context, R.color.system_on_secondary_fixed_variant), y75.A(context, R.color.system_tertiary_fixed), y75.A(context, R.color.system_tertiary_fixed_dim), y75.A(context, R.color.system_on_tertiary_fixed), y75.A(context, R.color.system_on_tertiary_fixed_variant), 331350016, 0);
                } else {
                    me6 me6VarR = b91.r(context);
                    us0VarF = ws0.c(me6VarR.A(), me6VarR.x(), me6VarR.y(), me6VarR.B(), me6VarR.z(), me6VarR.H(), me6VarR.E(), me6VarR.F(), me6VarR.I(), me6VarR.O(), me6VarR.L(), me6VarR.M(), me6VarR.P(), me6VarR.l(), me6VarR.p(), me6VarR.l(), me6VarR.p(), me6VarR.i(), me6VarR.n(), me6VarR.A(), me6VarR.p(), me6VarR.f(), me6VarR.m(), me6VarR.i(), me6VarR.a(), me6VarR.h(), me6VarR.d(), me6VarR.e(), me6VarR.g(), me6VarR.b(), me6VarR.j(), me6VarR.l(), me6VarR.B(), me6VarR.A(), me6VarR.v(), me6VarR.y(), me6VarR.I(), me6VarR.H(), me6VarR.C(), me6VarR.F(), me6VarR.P(), me6VarR.O(), me6VarR.J(), me6VarR.M(), 62914560, 0);
                }
            } else if (!z || (i3 = Build.VERSION.SDK_INT) < 31) {
                us0VarF = z3 ? b : a;
            } else if (i3 >= 34) {
                us0VarF = ws0.f(y75.A(context, R.color.system_primary_light), y75.A(context, R.color.system_on_primary_light), y75.A(context, R.color.system_primary_container_light), y75.A(context, R.color.system_on_primary_container_light), y75.A(context, R.color.system_primary_dark), y75.A(context, R.color.system_secondary_light), y75.A(context, R.color.system_on_secondary_light), y75.A(context, R.color.system_secondary_container_light), y75.A(context, R.color.system_on_secondary_container_light), y75.A(context, R.color.system_tertiary_light), y75.A(context, R.color.system_on_tertiary_light), y75.A(context, R.color.system_tertiary_container_light), y75.A(context, R.color.system_on_tertiary_container_light), y75.A(context, R.color.system_background_light), y75.A(context, R.color.system_on_background_light), y75.A(context, R.color.system_surface_light), y75.A(context, R.color.system_on_surface_light), y75.A(context, R.color.system_surface_variant_light), y75.A(context, R.color.system_on_surface_variant_light), y75.A(context, R.color.system_primary_light), y75.A(context, R.color.system_surface_dark), y75.A(context, R.color.system_on_surface_dark), y75.A(context, R.color.system_outline_light), y75.A(context, R.color.system_outline_variant_light), 0L, y75.A(context, R.color.system_surface_bright_light), y75.A(context, R.color.system_surface_container_light), y75.A(context, R.color.system_surface_container_high_light), y75.A(context, R.color.system_surface_container_highest_light), y75.A(context, R.color.system_surface_container_low_light), y75.A(context, R.color.system_surface_container_lowest_light), y75.A(context, R.color.system_surface_dim_light), y75.A(context, R.color.system_primary_fixed), y75.A(context, R.color.system_primary_fixed_dim), y75.A(context, R.color.system_on_primary_fixed), y75.A(context, R.color.system_on_primary_fixed_variant), y75.A(context, R.color.system_secondary_fixed), y75.A(context, R.color.system_secondary_fixed_dim), y75.A(context, R.color.system_on_secondary_fixed), y75.A(context, R.color.system_on_secondary_fixed_variant), y75.A(context, R.color.system_tertiary_fixed), y75.A(context, R.color.system_tertiary_fixed_dim), y75.A(context, R.color.system_on_tertiary_fixed), y75.A(context, R.color.system_on_tertiary_fixed_variant), 331350016, 0);
            } else {
                me6 me6VarR2 = b91.r(context);
                us0VarF = ws0.f(me6VarR2.z(), me6VarR2.w(), me6VarR2.B(), me6VarR2.v(), me6VarR2.A(), me6VarR2.G(), me6VarR2.D(), me6VarR2.I(), me6VarR2.C(), me6VarR2.N(), me6VarR2.K(), me6VarR2.P(), me6VarR2.J(), me6VarR2.u(), me6VarR2.b(), me6VarR2.u(), me6VarR2.b(), me6VarR2.p(), me6VarR2.i(), me6VarR2.z(), me6VarR2.f(), me6VarR2.s(), me6VarR2.k(), me6VarR2.n(), me6VarR2.a(), me6VarR2.u(), me6VarR2.r(), me6VarR2.q(), me6VarR2.p(), me6VarR2.t(), me6VarR2.c(), me6VarR2.o(), me6VarR2.B(), me6VarR2.A(), me6VarR2.v(), me6VarR2.y(), me6VarR2.I(), me6VarR2.H(), me6VarR2.C(), me6VarR2.F(), me6VarR2.P(), me6VarR2.O(), me6VarR2.J(), me6VarR2.M(), 62914560, 0);
            }
            if (z2) {
                long j = z3 ? ps0.c : ps0.b;
                us0VarF = new us0(us0VarF.a, us0VarF.b, us0VarF.c, us0VarF.d, us0VarF.e, us0VarF.f, us0VarF.g, us0VarF.h, us0VarF.i, us0VarF.j, us0VarF.k, us0VarF.l, us0VarF.m, us0VarF.n, j, us0VarF.p, j, us0VarF.r, j, us0VarF.t, us0VarF.u, us0VarF.v, us0VarF.w, us0VarF.x, us0VarF.y, us0VarF.z, j, us0VarF.B, us0VarF.C, us0VarF.D, us0VarF.E, us0VarF.F, us0VarF.G, us0VarF.H, us0VarF.I, us0VarF.J, us0VarF.K, us0VarF.L, us0VarF.M, us0VarF.N, us0VarF.O, us0VarF.P, us0VarF.Q, us0VarF.R, us0VarF.S, us0VarF.T, us0VarF.U, us0VarF.V);
            }
            View view = (View) z92Var.j(ie.f);
            if (view.isInEditMode()) {
                z92Var.W(1658793860);
                z92Var.p(false);
            } else {
                z92Var.W(1658509404);
                boolean zH = z92Var.h(view) | z92Var.g(z3);
                Object objK = z92Var.K();
                if (zH || objK == dx0.a) {
                    objK = new e21(view, z3, (byte) 1);
                    z92Var.g0(objK);
                }
                rl3.n((z72) objK, z92Var);
                z92Var.p(false);
            }
            ql3.b(us0VarF, eq5.a, qj6.a, mv0Var, z92Var, i2 & 7168);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.tc6
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    uc6.a(vc6Var, z, z2, mv0Var, (z92) obj, hw2.z(i | 1));
                    return nm6.a;
                }
            };
        }
    }
}
