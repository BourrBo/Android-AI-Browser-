package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class xa1 implements ld3 {
    public final /* synthetic */ byte k = 0;
    public final Object l;
    public final Object m;

    public xa1(va1 va1Var, ld3 ld3Var) {
        this.l = va1Var;
        this.m = ld3Var;
    }

    @Override // com.aibrowser.runtime.ld3
    public final void b(od3 od3Var, bd3 bd3Var) {
        byte b = this.k;
        Object obj = this.m;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                va1 va1Var = (va1) obj2;
                switch (wa1.a[bd3Var.ordinal()]) {
                    case 1:
                        va1Var.onCreate(od3Var);
                        break;
                    case 2:
                        va1Var.onStart(od3Var);
                        break;
                    case 3:
                        va1Var.onResume(od3Var);
                        break;
                    case 4:
                        va1Var.onPause(od3Var);
                        break;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        va1Var.onStop(od3Var);
                        break;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        va1Var.onDestroy(od3Var);
                        break;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        lw.n("ON_ANY must not been send by anybody");
                        break;
                    default:
                        lw.q();
                        break;
                }
                ld3 ld3Var = (ld3) obj;
                if (ld3Var != null) {
                    ld3Var.b(od3Var, bd3Var);
                }
                break;
            default:
                y34 y34Var = (y34) obj2;
                int i = e44.a[bd3Var.ordinal()];
                if (i == 1) {
                    y34Var.g(true);
                    break;
                } else if (i == 2) {
                    y34Var.g(false);
                    break;
                } else if (i == 3) {
                    y34Var.e();
                    ((rd3) obj).f(this);
                    break;
                }
                break;
        }
    }

    public xa1(y34 y34Var, f44 f44Var, rd3 rd3Var) {
        this.l = y34Var;
        this.m = rd3Var;
    }
}
