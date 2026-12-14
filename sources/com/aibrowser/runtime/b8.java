package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b8 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ ku3 l;

    public /* synthetic */ b8(ku3 ku3Var, byte b) {
        this.k = b;
        this.l = ku3Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        ku3 ku3Var = this.l;
        switch (b) {
            case 0:
                ku3Var.setValue(Boolean.valueOf(!((Boolean) ku3Var.getValue()).booleanValue()));
                return nm6Var;
            case 1:
                o53 o53Var = (o53) ku3Var.getValue();
                if (o53Var != null) {
                    return o53Var;
                }
                ul2.d("Required value was null.");
                bv1.t();
                return null;
            case 2:
                Character ch = (Character) ku3Var.getValue();
                ch.getClass();
                return ch;
            case 3:
                return (wb6) ku3Var.getValue();
            case 4:
                return (ox5) ku3Var.getValue();
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                o53 o53Var2 = (o53) ku3Var.getValue();
                if (o53Var2 != null) {
                    return o53Var2;
                }
                ul2.d("Required value was null.");
                bv1.t();
                return null;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ku3Var.setValue(null);
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ku3Var.setValue(Boolean.TRUE);
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                ku3Var.setValue(Boolean.FALSE);
                return nm6Var;
            case lo8.a /* 9 */:
                ku3Var.setValue(Boolean.TRUE);
                return nm6Var;
            case lo8.b /* 10 */:
                ku3Var.setValue(Boolean.TRUE);
                return nm6Var;
            case 11:
                ku3Var.setValue(Boolean.TRUE);
                return nm6Var;
            case lo8.c /* 12 */:
                ku3Var.setValue(Boolean.TRUE);
                return nm6Var;
            case 13:
                ku3Var.setValue(Boolean.FALSE);
                return nm6Var;
            case 14:
                ku3Var.setValue(Boolean.FALSE);
                return nm6Var;
            case xb8.e /* 15 */:
                ku3Var.setValue(Boolean.TRUE);
                return nm6Var;
            case 16:
                ku3Var.setValue(Boolean.TRUE);
                return nm6Var;
            case 17:
                ku3Var.setValue(null);
                return nm6Var;
            case 18:
                ku3Var.setValue(null);
                return nm6Var;
            case 19:
                return new k73((k82) ku3Var.getValue());
            case 20:
                ku3Var.setValue(Boolean.valueOf(!((Boolean) ku3Var.getValue()).booleanValue()));
                return nm6Var;
            case 21:
                ku3Var.setValue(Boolean.valueOf(!((Boolean) ku3Var.getValue()).booleanValue()));
                return nm6Var;
            case 22:
                ku3Var.setValue(Boolean.valueOf(!((Boolean) ku3Var.getValue()).booleanValue()));
                return nm6Var;
            case 23:
                ku3Var.setValue(Boolean.TRUE);
                return nm6Var;
            case 24:
                ku3Var.setValue(Boolean.TRUE);
                return nm6Var;
            case 25:
                ku3Var.setValue(null);
                return nm6Var;
            default:
                return (o53) ku3Var.getValue();
        }
    }
}
