package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vk7 {
    public static final float[][] a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] c = {95.047f, 100.0f, 108.883f};
    public static final double[][] d = {new double[]{0.41233895d, 0.35762064d, 0.18051042d}, new double[]{0.2126d, 0.7152d, 0.0722d}, new double[]{0.01932141d, 0.11916382d, 0.95034478d}};
    public static final double[][] e = {new double[]{3.2413774792388685d, -1.5376652402851851d, -0.49885366846268053d}, new double[]{-0.9691452513005321d, 1.8758853451067872d, 0.04156585616912061d}, new double[]{0.05562093689691305d, -0.20395524564742123d, 1.0571799111220335d}};

    public static int a(double d2) {
        double d3 = (d2 + 16.0d) / 116.0d;
        double d4 = d2 > 8.0d ? d3 * d3 * d3 : d2 / 903.2962962962963d;
        double d5 = d3 * d3 * d3;
        boolean z = d5 > 0.008856451679035631d;
        double d6 = z ? d5 : d2 / 903.2962962962963d;
        if (!z) {
            d5 = d2 / 903.2962962962963d;
        }
        float[] fArr = c;
        double d7 = d6 * ((double) fArr[0]);
        double d8 = d4 * ((double) fArr[1]);
        double d9 = d5 * ((double) fArr[2]);
        double[][] dArr = e;
        double[] dArr2 = dArr[0];
        double d10 = (dArr2[2] * d9) + (dArr2[1] * d8) + (dArr2[0] * d7);
        double[] dArr3 = dArr[1];
        double d11 = (dArr3[2] * d9) + (dArr3[1] * d8) + (dArr3[0] * d7);
        double[] dArr4 = dArr[2];
        return ((b(d10) & 255) << 16) | (-16777216) | ((b(d11) & 255) << 8) | (b((dArr4[2] * d9) + (dArr4[1] * d8) + (dArr4[0] * d7)) & 255);
    }

    public static int b(double d2) {
        double d3 = d2 / 100.0d;
        int iRound = (int) Math.round((d3 <= 0.0031308d ? d3 * 12.92d : (Math.pow(d3, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d);
        if (iRound < 0) {
            return 0;
        }
        if (iRound > 255) {
            return 255;
        }
        return iRound;
    }

    public static int c(float f) {
        if (f < 1.0f) {
            return -16777216;
        }
        if (f > 99.0f) {
            return -1;
        }
        float f2 = (f + 16.0f) / 116.0f;
        float f3 = f > 8.0f ? f2 * f2 * f2 : f / 903.2963f;
        float f4 = f2 * f2 * f2;
        boolean z = f4 > 0.008856452f;
        float f5 = z ? f4 : ((f2 * 116.0f) - 16.0f) / 903.2963f;
        if (!z) {
            f4 = ((f2 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = c;
        return dt0.a(f5 * fArr[0], f3 * fArr[1], f4 * fArr[2]);
    }

    public static float d(int i) {
        float f = i / 255.0f;
        return (f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static s11 e(qi4 qi4Var, CharSequence charSequence, s11 s11Var) throws mi4, IOException {
        String string;
        charSequence.getClass();
        s11Var.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListY = qp2.Y(new ni4(s11Var, qi4Var, 0));
        while (true) {
            ni4 ni4Var = (ni4) ns0.w0(arrayListY);
            if (ni4Var != null) {
                s11 s11Var2 = (s11) ((s11) ni4Var.a).a();
                int iIntValue = ni4Var.c;
                qi4 qi4Var2 = ni4Var.b;
                List list = qi4Var2.a;
                List list2 = qi4Var2.b;
                int size = list.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        if (!list2.isEmpty()) {
                            int size2 = list2.size() - 1;
                            if (size2 < 0) {
                                break;
                            }
                            while (true) {
                                int i2 = size2 - 1;
                                arrayListY.add(new ni4(s11Var2, (qi4) list2.get(size2), iIntValue));
                                if (i2 < 0) {
                                    break;
                                }
                                size2 = i2;
                            }
                        } else {
                            if (iIntValue != charSequence.length()) {
                                arrayList.add(new li4(iIntValue, ke0.v));
                                break;
                            }
                            return s11Var2;
                        }
                    } else {
                        Object objA = ((pi4) qi4Var2.a.get(i)).a(s11Var2, charSequence, iIntValue);
                        if (!(objA instanceof Integer)) {
                            if (objA instanceof li4) {
                                arrayList.add((li4) objA);
                                break;
                            }
                            lw.i("Unexpected parse result: ", objA);
                            return null;
                        }
                        iIntValue = ((Number) objA).intValue();
                        i++;
                    }
                }
            } else {
                if (arrayList.size() > 1) {
                    ms0.r0(arrayList, new j31((byte) 18));
                }
                if (arrayList.size() == 1) {
                    string = "Position " + ((li4) arrayList.get(0)).a + ": " + ((String) ((li4) arrayList.get(0)).b.a());
                } else {
                    StringBuilder sb = new StringBuilder(arrayList.size() * 33);
                    is0.K0(arrayList, sb, ", ", "Errors: ", null, new ov3((byte) 15), 56);
                    string = sb.toString();
                }
                throw new mi4(string);
            }
        }
    }
}
