package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dd8 {
    public static hj2 a;

    public static final hj2 a() {
        hj2 hj2Var = a;
        if (hj2Var != null) {
            return hj2Var;
        }
        gj2 gj2Var = new gj2("Outlined.Close", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = dq6.a;
        lw5 lw5Var = new lw5(ps0.b);
        zv zvVar = new zv((byte) 2);
        zvVar.i(19.0f, 6.41f);
        zvVar.g(17.59f, 5.0f);
        zvVar.g(12.0f, 10.59f);
        zvVar.g(6.41f, 5.0f);
        zvVar.g(5.0f, 6.41f);
        zvVar.g(10.59f, 12.0f);
        zvVar.g(5.0f, 17.59f);
        zvVar.g(6.41f, 19.0f);
        zvVar.g(12.0f, 13.41f);
        zvVar.g(17.59f, 19.0f);
        zvVar.g(19.0f, 17.59f);
        zvVar.g(13.41f, 12.0f);
        zvVar.g(19.0f, 6.41f);
        zvVar.b();
        gj2.a(gj2Var, zvVar.a, lw5Var);
        hj2 hj2VarB = gj2Var.b();
        a = hj2VarB;
        return hj2VarB;
    }

    public static String b(vf7 vf7Var) {
        StringBuilder sb = new StringBuilder(vf7Var.c());
        for (int i = 0; i < vf7Var.c(); i++) {
            byte bA = vf7Var.a(i);
            if (bA == 34) {
                sb.append("\\\"");
            } else if (bA == 39) {
                sb.append("\\'");
            } else if (bA != 92) {
                switch (bA) {
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        sb.append("\\a");
                        break;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        sb.append("\\b");
                        break;
                    case lo8.a /* 9 */:
                        sb.append("\\t");
                        break;
                    case lo8.b /* 10 */:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case lo8.c /* 12 */:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bA < 32 || bA > 126) {
                            sb.append('\\');
                            sb.append((char) (((bA >>> 6) & 3) + 48));
                            sb.append((char) (((bA >>> 3) & 7) + 48));
                            sb.append((char) ((bA & 7) + 48));
                        } else {
                            sb.append((char) bA);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }
}
