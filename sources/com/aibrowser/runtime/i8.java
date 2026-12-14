package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i8 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ z72 l;

    public /* synthetic */ i8(z72 z72Var, byte b) {
        this.k = b;
        this.l = z72Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        z72 z72Var = this.l;
        switch (b) {
            case 0:
                ((u03) obj).getClass();
                z72Var.a();
                return nm6Var;
            case 1:
                ((p65) obj).c(((Number) z72Var.a()).floatValue());
                return nm6Var;
            case 2:
                ((z72) obj).getClass();
                Boolean bool = (Boolean) z72Var.a();
                bool.getClass();
                return bool;
            case 3:
                z72Var.a();
                return nm6Var;
            case 4:
                z72Var.a();
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                z72Var.a();
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((u03) obj).getClass();
                z72Var.a();
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                um5 um5Var = (um5) obj;
                Object objA = z72Var.a();
                if (Float.isNaN(((Number) objA).floatValue())) {
                    objA = null;
                }
                Float f = (Float) objA;
                ju4 ju4Var = new ju4(f != null ? f.floatValue() : 0.0f, new or0(1.0f));
                yz2[] yz2VarArr = sm5.a;
                tm5 tm5Var = rm5.c;
                yz2 yz2Var = sm5.a[1];
                tm5Var.getClass();
                um5Var.a(tm5Var, ju4Var);
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return (c34) z72Var.a();
            case lo8.a /* 9 */:
                ((Float) obj).floatValue();
                return Float.valueOf(((Number) z72Var.a()).floatValue());
            default:
                return (c34) z72Var.a();
        }
    }
}
