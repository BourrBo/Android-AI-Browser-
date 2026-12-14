package com.aibrowser.runtime;

import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class qh0 implements vs8 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final Object c;

    public qh0() {
        this.a = (byte) 0;
        this.c = new byte[512];
        this.b = false;
    }

    public static void b(ph0 ph0Var, String str, String str2) throws IOException {
        String str3 = ph0Var.a;
        if (str3.equals(str)) {
            return;
        }
        bv1.v("Error : ~", str2, " contains an unexpected operator : ", str3);
    }

    public static int c(byte[] bArr) {
        int i = bArr[0] & 255;
        return bArr.length == 2 ? (i << 8) + (bArr[1] & 255) : i;
    }

    public static BufferedInputStream d(String str) throws IOException {
        if (pp2.b()) {
            return new BufferedInputStream(pp2.a("com/tom_roush/fontbox/resources/cmap/" + str));
        }
        InputStream resourceAsStream = qh0.class.getResourceAsStream("/com/tom_roush/fontbox/resources/cmap/" + str);
        if (resourceAsStream != null) {
            return new BufferedInputStream(resourceAsStream);
        }
        lw.u(ps4.k("Error: Could not find referenced cmap stream ", str));
        return null;
    }

    public static boolean e(int i, boolean z, byte[] bArr) {
        if (i <= 0 || (bArr[i] & 255) != 255) {
            bArr[i] = (byte) (bArr[i] + 1);
            return true;
        }
        if (z) {
            return false;
        }
        bArr[i] = 0;
        e(i - 1, z, bArr);
        return true;
    }

    public static boolean f(int i) {
        return i == 37 || i == 47 || i == 60 || i == 62 || i == 91 || i == 93 || i == 123 || i == 125 || i == 40 || i == 41;
    }

    public static boolean g(int i) {
        return i == -1 || i == 32 || i == 13 || i == 10;
    }

    public void a(mh0 mh0Var, byte[] bArr, int i, byte[] bArr2) {
        for (int i2 = 0; i2 < i; i2++) {
            mh0Var.a(new String(bArr2, bArr2.length == 1 ? io0.a : io0.c), bArr);
            if (!e(bArr2.length - 1, this.b, bArr2)) {
                return;
            }
            e(bArr.length - 1, false, bArr);
        }
    }

    /* JADX WARN: Code duplicated, block: B:162:0x02df  */
    /* JADX WARN: Multi-variable type inference failed */
    public mh0 h(FilterInputStream filterInputStream) throws IOException {
        mh0 mh0Var;
        kh0 kh0Var;
        kh0 kh0Var2;
        PushbackInputStream pushbackInputStream = new PushbackInputStream(filterInputStream);
        mh0 mh0Var2 = new mh0();
        mh0 mh0Var3 = null;
        Object obj = null;
        while (true) {
            Object objI = i(pushbackInputStream);
            if (objI == null) {
                break;
            }
            if (objI instanceof ph0) {
                String str = ((ph0) objI).a;
                if (str.equals("endcmap")) {
                    break;
                }
                if (obj != null) {
                    boolean zEquals = str.equals("usecmap");
                    ArrayList arrayList = mh0Var2.g;
                    HashMap map = mh0Var2.j;
                    ArrayList arrayList2 = mh0Var2.k;
                    if (zEquals && (obj instanceof oh0)) {
                        mh0 mh0VarH = h(d(((oh0) obj).a));
                        for (ds0 ds0Var : mh0VarH.g) {
                            arrayList.add(ds0Var);
                            mh0Var2.f = Math.max(mh0Var2.f, ds0Var.c);
                            mh0Var2.e = Math.min(mh0Var2.e, ds0Var.c);
                        }
                        mh0Var2.h.putAll(mh0VarH.h);
                        map.putAll(mh0VarH.j);
                        arrayList2.addAll(mh0VarH.k);
                    } else if (obj instanceof Number) {
                        int i = 0;
                        if (str.equals("begincodespacerange")) {
                            Number number = (Number) obj;
                            while (i < number.intValue()) {
                                Object objI2 = i(pushbackInputStream);
                                if (objI2 instanceof ph0) {
                                    b((ph0) objI2, "endcodespacerange", "codespacerange");
                                    break;
                                }
                                if (!(objI2 instanceof byte[])) {
                                    lw.u("start range missing");
                                    return mh0Var3;
                                }
                                try {
                                    ds0 ds0Var2 = new ds0((byte[]) objI2, (byte[]) i(pushbackInputStream));
                                    int i2 = ds0Var2.c;
                                    arrayList.add(ds0Var2);
                                    mh0Var2.f = Math.max(mh0Var2.f, i2);
                                    mh0Var2.e = Math.min(mh0Var2.e, i2);
                                    i++;
                                } catch (IllegalArgumentException e) {
                                    throw new IOException(e);
                                }
                            }
                        } else if (str.equals("beginbfchar")) {
                            Number number2 = (Number) obj;
                            while (i < number2.intValue()) {
                                Object objI3 = i(pushbackInputStream);
                                if (objI3 instanceof ph0) {
                                    b((ph0) objI3, "endbfchar", "bfchar");
                                    break;
                                }
                                if (!(objI3 instanceof byte[])) {
                                    lw.u("input code missing");
                                    return mh0Var3;
                                }
                                byte[] bArr = (byte[]) objI3;
                                Object objI4 = i(pushbackInputStream);
                                if (objI4 instanceof byte[]) {
                                    byte[] bArr2 = (byte[]) objI4;
                                    mh0Var2.a(new String(bArr2, bArr2.length == 1 ? io0.a : io0.c), bArr);
                                } else {
                                    if (!(objI4 instanceof oh0)) {
                                        zu3.w("Error parsing CMap beginbfchar, expected{COSString or COSName} and not ", objI4);
                                        return mh0Var3;
                                    }
                                    mh0Var2.a(((oh0) objI4).a, bArr);
                                }
                                i++;
                            }
                        } else if (str.equals("beginbfrange")) {
                            Number number3 = (Number) obj;
                            for (int i3 = 0; i3 < number3.intValue(); i3++) {
                                Object objI5 = i(pushbackInputStream);
                                if (objI5 instanceof ph0) {
                                    b((ph0) objI5, "endbfrange", "bfrange");
                                    break;
                                }
                                if (!(objI5 instanceof byte[])) {
                                    lw.u("start code missing");
                                    return mh0Var3;
                                }
                                byte[] bArr3 = (byte[]) objI5;
                                Object objI6 = i(pushbackInputStream);
                                if (objI6 instanceof ph0) {
                                    b((ph0) objI6, "endbfrange", "bfrange");
                                    break;
                                }
                                if (!(objI6 instanceof byte[])) {
                                    lw.u("end code missing");
                                    return mh0Var3;
                                }
                                byte[] bArr4 = (byte[]) objI6;
                                int iC = mh0.c(bArr3.length, bArr3);
                                int iC2 = mh0.c(bArr4.length, bArr4);
                                if (iC2 < iC) {
                                    break;
                                }
                                Object objI7 = i(pushbackInputStream);
                                if (objI7 instanceof List) {
                                    List<byte[]> list = (List) objI7;
                                    if (!list.isEmpty() && list.size() >= iC2 - iC) {
                                        for (byte[] bArr5 : list) {
                                            mh0Var2.a(new String(bArr5, bArr5.length == 1 ? io0.a : io0.c), bArr3);
                                            e(bArr3.length - 1, false, bArr3);
                                        }
                                    }
                                } else if (objI7 instanceof byte[]) {
                                    byte[] bArr6 = (byte[]) objI7;
                                    if (bArr6.length > 0) {
                                        if (bArr6.length == 2 && iC == 0 && iC2 == 65535 && bArr6[0] == 0 && bArr6[1] == 0) {
                                            for (int i4 = 0; i4 < 256; i4++) {
                                                byte b = (byte) i4;
                                                bArr3[0] = b;
                                                bArr3[1] = 0;
                                                bArr6[0] = b;
                                                bArr6[1] = 0;
                                                a(mh0Var2, bArr3, 256, bArr6);
                                            }
                                        } else {
                                            a(mh0Var2, bArr3, (iC2 - iC) + 1, bArr6);
                                        }
                                    }
                                }
                            }
                        } else if (str.equals("begincidchar")) {
                            Number number4 = (Number) obj;
                            while (i < number4.intValue()) {
                                Object objI8 = i(pushbackInputStream);
                                if (objI8 instanceof ph0) {
                                    b((ph0) objI8, "endcidchar", "cidchar");
                                    break;
                                }
                                if (!(objI8 instanceof byte[])) {
                                    lw.u("start code missing");
                                    return mh0Var3;
                                }
                                Integer num = (Integer) i(pushbackInputStream);
                                num.getClass();
                                map.put(Integer.valueOf(c((byte[]) objI8)), num);
                                i++;
                            }
                        } else if (str.equals("begincidrange") && (obj instanceof Integer)) {
                            int iIntValue = ((Integer) obj).intValue();
                            int i5 = 0;
                            while (i5 < iIntValue) {
                                Object objI9 = i(pushbackInputStream);
                                if (objI9 instanceof ph0) {
                                    b((ph0) objI9, "endcidrange", "cidrange");
                                    break;
                                }
                                if (!(objI9 instanceof byte[])) {
                                    mh0 mh0Var4 = mh0Var3;
                                    lw.u("start range missing");
                                    return mh0Var4;
                                }
                                byte[] bArr7 = (byte[]) objI9;
                                int iC3 = c(bArr7);
                                byte[] bArr8 = (byte[]) i(pushbackInputStream);
                                mh0 mh0Var5 = mh0Var3;
                                int iC4 = c(bArr8);
                                Integer num2 = (Integer) i(pushbackInputStream);
                                int iIntValue2 = num2.intValue();
                                int i6 = iIntValue;
                                if (bArr7.length > 2 || bArr8.length > 2) {
                                    int i7 = (iC4 + iIntValue2) - iC3;
                                    while (iIntValue2 <= i7) {
                                        map.put(Integer.valueOf(c(bArr7)), Integer.valueOf(iIntValue2));
                                        e(bArr7.length - 1, false, bArr7);
                                        iIntValue2++;
                                    }
                                } else if (iC4 == iC3) {
                                    map.put(Integer.valueOf(iC3), num2);
                                } else {
                                    char c = (char) iC3;
                                    char c2 = (char) iC4;
                                    if (arrayList2.isEmpty()) {
                                        kh0Var = mh0Var5;
                                    } else {
                                        kh0Var2 = (kh0) ps4.e(1, arrayList2);
                                    }
                                    if (kh0Var != 0) {
                                        char c3 = kh0Var.b;
                                        if (c == c3 + 1 && iIntValue2 == ((kh0Var.c + c3) - kh0Var.a) + 1) {
                                            kh0Var = kh0Var2;
                                            kh0Var.b = c2;
                                        } else {
                                            kh0Var = kh0Var2;
                                            kh0Var = kh0Var2;
                                            kh0Var = kh0Var2;
                                            arrayList2.add(new kh0(c, c2, iIntValue2));
                                        }
                                    } else {
                                        kh0Var = kh0Var2;
                                        kh0Var = kh0Var2;
                                        kh0Var = kh0Var2;
                                        arrayList2.add(new kh0(c, c2, iIntValue2));
                                    }
                                }
                                i5++;
                                mh0Var3 = mh0Var5;
                                iIntValue = i6;
                            }
                        }
                    }
                }
                mh0Var = mh0Var3;
            } else {
                mh0Var = mh0Var3;
                if (objI instanceof oh0) {
                    String str2 = ((oh0) objI).a;
                    if ("WMode".equals(str2)) {
                        Object objI10 = i(pushbackInputStream);
                        if (objI10 instanceof Integer) {
                            mh0Var2.a = ((Integer) objI10).intValue();
                        }
                    } else if ("CMapName".equals(str2)) {
                        Object objI11 = i(pushbackInputStream);
                        if (objI11 instanceof oh0) {
                            mh0Var2.b = ((oh0) objI11).a;
                        }
                    } else if ("CMapVersion".equals(str2)) {
                        Object objI12 = i(pushbackInputStream);
                        if (objI12 instanceof Number) {
                            objI12.toString();
                        } else {
                            boolean z = objI12 instanceof String;
                        }
                    } else if ("CMapType".equals(str2)) {
                        boolean z2 = i(pushbackInputStream) instanceof Integer;
                    } else if ("Registry".equals(str2)) {
                        Object objI13 = i(pushbackInputStream);
                        if (objI13 instanceof String) {
                            mh0Var2.c = (String) objI13;
                        }
                    } else if ("Ordering".equals(str2)) {
                        Object objI14 = i(pushbackInputStream);
                        if (objI14 instanceof String) {
                            mh0Var2.d = (String) objI14;
                        }
                    } else if ("Supplement".equals(str2)) {
                        boolean z3 = i(pushbackInputStream) instanceof Integer;
                    }
                }
            }
            mh0Var3 = mh0Var;
            obj = objI;
        }
        return mh0Var2;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00b3 A[Catch: NumberFormatException -> 0x00b8, TryCatch #0 {NumberFormatException -> 0x00b8, blocks: (B:49:0x00ad, B:51:0x00b3, B:55:0x00ba), top: B:142:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00ba A[Catch: NumberFormatException -> 0x00b8, TRY_LEAVE, TryCatch #0 {NumberFormatException -> 0x00b8, blocks: (B:49:0x00ad, B:51:0x00b3, B:55:0x00ba), top: B:142:0x00ad }] */
    public Object i(PushbackInputStream pushbackInputStream) throws IOException {
        int i;
        String string;
        byte[] bArr = (byte[]) this.c;
        int i2 = pushbackInputStream.read();
        while (true) {
            if (i2 != 9 && i2 != 32 && i2 != 13 && i2 != 10) {
                break;
            }
            i2 = pushbackInputStream.read();
        }
        if (i2 == -1) {
            return null;
        }
        if (i2 == 37) {
            StringBuilder sb = new StringBuilder();
            sb.append((char) i2);
            int i3 = pushbackInputStream.read();
            while (i3 != -1 && i3 != 13 && i3 != 10) {
                sb.append((char) i3);
                i3 = pushbackInputStream.read();
            }
            return sb.toString();
        }
        if (i2 == 40) {
            StringBuilder sb2 = new StringBuilder();
            int i4 = pushbackInputStream.read();
            while (i4 != -1 && i4 != 41) {
                sb2.append((char) i4);
                i4 = pushbackInputStream.read();
            }
            return sb2.toString();
        }
        if (i2 == 60) {
            int i5 = pushbackInputStream.read();
            if (i5 == 60) {
                HashMap map = new HashMap();
                Object objI = i(pushbackInputStream);
                while ((objI instanceof oh0) && !">>".equals(objI)) {
                    map.put(((oh0) objI).a, i(pushbackInputStream));
                    objI = i(pushbackInputStream);
                }
                return map;
            }
            int i6 = 16;
            int i7 = -1;
            while (i5 != -1 && i5 != 62) {
                if (i5 >= 48 && i5 <= 57) {
                    i = i5 - 48;
                } else if (i5 >= 65 && i5 <= 70) {
                    i = i5 - 55;
                } else if (i5 >= 97 && i5 <= 102) {
                    i = i5 - 87;
                } else {
                    if (!g(i5)) {
                        throw new IOException("Error: expected hex character and not " + ((char) i5) + ":" + i5);
                    }
                    i5 = pushbackInputStream.read();
                }
                int i8 = i * i6;
                if (i6 == 16) {
                    i7++;
                    if (i7 >= bArr.length) {
                        throw new IOException("cmap token ist larger than buffer size " + bArr.length);
                    }
                    bArr[i7] = 0;
                    i6 = 1;
                } else {
                    i6 = 16;
                }
                bArr[i7] = (byte) (bArr[i7] + i8);
                i5 = pushbackInputStream.read();
            }
            int i9 = i7 + 1;
            byte[] bArr2 = new byte[i9];
            System.arraycopy(bArr, 0, bArr2, 0, i9);
            return bArr2;
        }
        if (i2 == 62) {
            if (pushbackInputStream.read() == 62) {
                return ">>";
            }
            lw.u("Error: expected the end of a dictionary.");
            return null;
        }
        if (i2 == 91) {
            ArrayList arrayList = new ArrayList();
            Object objI2 = i(pushbackInputStream);
            while (objI2 != null && !"]".equals(objI2)) {
                arrayList.add(objI2);
                objI2 = i(pushbackInputStream);
            }
            return arrayList;
        }
        if (i2 == 93) {
            return "]";
        }
        switch (i2) {
            case 47:
                StringBuilder sb3 = new StringBuilder();
                int i10 = pushbackInputStream.read();
                while (!g(i10) && !f(i10)) {
                    sb3.append((char) i10);
                    i10 = pushbackInputStream.read();
                }
                if (f(i10)) {
                    pushbackInputStream.unread(i10);
                }
                String string2 = sb3.toString();
                oh0 oh0Var = new oh0();
                oh0Var.a = string2;
                return oh0Var;
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
                StringBuilder sb4 = new StringBuilder();
                sb4.append((char) i2);
                int i11 = pushbackInputStream.read();
                try {
                    while (!g(i11)) {
                        char c = (char) i11;
                        if (!Character.isDigit(c) && i11 != 46) {
                            pushbackInputStream.unread(i11);
                            string = sb4.toString();
                            return string.indexOf(46) >= 0 ? Double.valueOf(string) : Integer.valueOf(string);
                        }
                        sb4.append(c);
                        i11 = pushbackInputStream.read();
                    }
                    if (string.indexOf(46) >= 0) {
                    }
                } catch (NumberFormatException e) {
                    throw new IOException(ps4.l("Invalid number '", string, "'"), e);
                }
                pushbackInputStream.unread(i11);
                string = sb4.toString();
                break;
            default:
                StringBuilder sb5 = new StringBuilder();
                sb5.append((char) i2);
                int i12 = pushbackInputStream.read();
                while (!g(i12) && !f(i12) && !Character.isDigit(i12)) {
                    sb5.append((char) i12);
                    i12 = pushbackInputStream.read();
                }
                if (f(i12) || Character.isDigit(i12)) {
                    pushbackInputStream.unread(i12);
                }
                String string3 = sb5.toString();
                ph0 ph0Var = new ph0();
                ph0Var.a = string3;
                return ph0Var;
        }
    }

    public String toString() {
        switch (this.a) {
            case 4:
                return this.b ? "FALL_THROUGH" : String.valueOf(this.c);
            default:
                return super.toString();
        }
    }

    @Override // com.aibrowser.runtime.vs8
    public xk zza() {
        lc lcVar = new lc();
        en8 en8Var = this.b ? en8.TYPE_THICK : en8.TYPE_THIN;
        gn8 gn8Var = (gn8) this.c;
        lcVar.m = en8Var;
        ln3 ln3Var = new ln3((byte) 28, false);
        ln3Var.l = gn8Var;
        lcVar.o = new vq8(ln3Var);
        return new xk(lcVar, 0);
    }

    public /* synthetic */ qh0(boolean z, gn8 gn8Var) {
        this.a = (byte) 6;
        this.b = z;
        this.c = gn8Var;
    }

    public /* synthetic */ qh0(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public qh0(int i) {
        this.a = (byte) 0;
        this.c = new byte[512];
        this.b = true;
    }

    public qh0(fr0 fr0Var) {
        this.a = (byte) 1;
        this.c = fr0Var;
    }
}
