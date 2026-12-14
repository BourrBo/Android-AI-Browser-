package com.aibrowser.runtime;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutManager;
import android.net.Uri;
import android.view.textclassifier.TextClassification;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m73 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ m73(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        tx0 tx0Var;
        long j;
        qb6 qb6VarD;
        uc3 uc3Var;
        an anVar;
        byte b = this.k;
        long jB = 9205357640488583168L;
        int i = 2;
        byte b2 = 0;
        int i2 = 0;
        nm6 nm6Var = nm6.a;
        Object obj = this.m;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                d83 d83Var = (d83) obj;
                k73 k73Var = (k73) ((pd1) obj2).getValue();
                return new l73(d83Var, k73Var, new ht3((yn2) ((ea3) d83Var.d.e).getValue(), k73Var));
            case 1:
                ((ga0) obj2).c(((lv) obj).a());
                return nm6Var;
            case 2:
                xq5 xq5Var = (xq5) obj2;
                d31 d31Var = (d31) obj;
                if (((Boolean) xq5Var.c.d.A(yq5.m)).booleanValue()) {
                    qp2.U(d31Var, null, null, new wp3(xq5Var, null, (byte) 7), 3);
                }
                return Boolean.TRUE;
            case 3:
                mw3 mw3Var = (mw3) obj2;
                ku3 ku3Var = (ku3) obj;
                mw3Var.f(((List) ku3Var.getValue()).size() > 1);
                qv3 qv3Var = new qv3((pv3) is0.O0((List) ku3Var.getValue()));
                List listX0 = is0.X0(is0.B0(1, (List) ku3Var.getValue()));
                ArrayList arrayList = new ArrayList(listX0.size());
                int size = listX0.size();
                while (b2 < size) {
                    arrayList.add(new qv3((pv3) listX0.get(b2)));
                    b2++;
                }
                mw3Var.a = qv3Var;
                mw3Var.b = arrayList;
                mw3Var.c = lq1.k;
                u51 u51Var = mw3Var.e;
                if (u51Var != null) {
                    ((lx3) u51Var.l).d(mw3Var);
                }
                return nm6Var;
            case 4:
                return "Only found " + ((k15) obj2).k + " digits in a row, but need to parse " + ((n14) obj).b();
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                j24 j24Var = (j24) obj2;
                z72 z72Var = (z72) obj;
                String str = ((i24) j24Var.d.getValue()).b;
                if (!j06.o0(str)) {
                    p9 p9Var = j24Var.c;
                    p9Var.getClass();
                    p9Var.a.j(null, new o9("OCR document", null, j06.J0(100000, str), true));
                }
                z72Var.a();
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                Object obj3 = ((b65) obj).k;
                et2.M(obj3);
                ((k82) obj2).A(obj3);
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                j84 j84Var = (j84) obj2;
                i84 i84Var = (i84) obj;
                if (j84Var.l == i84Var) {
                    j84Var.l = null;
                }
                j84.j(i84Var);
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                g84 g84Var = (g84) obj2;
                Context context = (Context) obj;
                try {
                    Intent intent = new Intent("android.settings.REQUEST_SET_AUTOFILL_SERVICE");
                    Uri uri = Uri.parse("package:" + context.getPackageName());
                    uri.getClass();
                    intent.setData(uri);
                    g84Var.a(intent);
                    break;
                } catch (Throwable unused) {
                }
                return nm6Var;
            case lo8.a /* 9 */:
                return hq2.k((String) obj2, lp4.c, new nn5[0], new jf5((kf5) obj, b2));
            case lo8.b /* 10 */:
                ((k82) obj2).A((mf5) obj);
                return nm6Var;
            case 11:
                ((p6) obj2).A((kg5) obj);
                return nm6Var;
            case lo8.c /* 12 */:
                ((k82) obj2).A(((c54) obj).c);
                return nm6Var;
            case 13:
                k82 k82Var = ((lf5) obj2).u;
                String str2 = ((ki5) obj).g;
                if (str2 == null) {
                    str2 = "";
                }
                k82Var.A(str2);
                return nm6Var;
            case 14:
                ((k82) obj2).A(((nf5) obj).c);
                return nm6Var;
            case xb8.e /* 15 */:
                ((k82) obj2).A((ji5) obj);
                return nm6Var;
            case 16:
                ((k82) obj2).A((yg5) obj);
                return nm6Var;
            case 17:
                ((k82) obj2).A((ob5) obj);
                return nm6Var;
            case 18:
                ((m15) obj2).k = t60.s((nk5) obj, sm4.a);
                return nm6Var;
            case 19:
                rl5 rl5Var = (rl5) obj2;
                long j2 = ((eo2) ((ku3) obj).getValue()).a;
                qk5 qk5VarJ = rl5Var.j();
                if (qk5VarJ != null) {
                    kd2 kd2VarI = rl5Var.i();
                    int i3 = kd2VarI == null ? -1 : sl5.a[kd2VarI.ordinal()];
                    if (i3 != -1) {
                        if (i3 == 1) {
                            jB = ht7.b(rl5Var, j2, qk5VarJ.a);
                        } else {
                            if (i3 != 2) {
                                if (i3 != 3) {
                                    bv1.p();
                                    return null;
                                }
                                lw.r("SelectionContainer does not support cursor");
                                return null;
                            }
                            jB = ht7.b(rl5Var, j2, qk5VarJ.b);
                        }
                    }
                }
                return new c34(jB);
            case 20:
                xu5 xu5Var = (xu5) obj2;
                fx1 fx1Var = (fx1) obj;
                if (!qp2.o(xu5Var, fx1Var.a)) {
                    ns0.t0(fx1Var.b, new cl5(xu5Var, (byte) 3));
                    s05 s05Var = fx1Var.c;
                    if (s05Var != null && (tx0Var = s05Var.a) != null) {
                        tx0Var.s(s05Var, null);
                    }
                }
                return nm6Var;
            case 21:
                Context context2 = (Context) obj2;
                TextClassification textClassification = (TextClassification) obj;
                String text = textClassification.getText();
                s58.b(PendingIntent.getActivity(context2, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592));
                return nm6Var;
            case 22:
                r76 r76Var = (r76) obj2;
                k15 k15Var = (k15) obj;
                r76Var.D.d();
                if (r76Var.x && ((hc3) ((hv6) t60.s(r76Var, ay0.u))).a()) {
                    i = 1;
                }
                int i4 = k15Var.k;
                int i5 = i * i4;
                k15Var.k = i4 * (-1);
                return Integer.valueOf(i5);
            case 23:
                d86 d86Var = (d86) obj;
                if (!((ra6) obj2).i) {
                    b42 b42Var = d86Var.L;
                    if (b42Var.x) {
                        b42Var.F.l1(7);
                    }
                }
                return nm6Var;
            case 24:
                y96 y96Var = (y96) obj2;
                long j3 = ((eo2) ((ku3) obj).getValue()).a;
                c34 c34VarG = y96Var.g();
                if (c34VarG != null) {
                    long j4 = c34VarG.a;
                    an anVarK = y96Var.k();
                    if (anVarK != null && anVarK.l.length() != 0) {
                        kd2 kd2Var = (kd2) y96Var.r.getValue();
                        int i6 = kd2Var == null ? -1 : aa6.a[kd2Var.ordinal()];
                        if (i6 != -1) {
                            if (i6 == 1 || i6 == 2) {
                                long j5 = y96Var.l().b;
                                int i7 = zb6.c;
                                j = j5 >> 32;
                            } else {
                                if (i6 != 3) {
                                    bv1.p();
                                    return null;
                                }
                                long j6 = y96Var.l().b;
                                int i8 = zb6.c;
                                j = j6 & 4294967295L;
                            }
                            int i9 = (int) j;
                            uc3 uc3Var2 = y96Var.d;
                            if (uc3Var2 != null && (qb6VarD = uc3Var2.d()) != null && (uc3Var = y96Var.d) != null && (anVar = uc3Var.a.a) != null) {
                                int iO = et2.o(y96Var.b.i(i9), 0, anVar.l.length());
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (qb6VarD.d(j4) >> 32));
                                pb6 pb6Var = qb6VarD.a;
                                hs3 hs3Var = pb6Var.b;
                                int iD = hs3Var.d(iO);
                                float f = pb6Var.f(iD);
                                float fG = pb6Var.g(iD);
                                float fN = et2.n(fIntBitsToFloat, Math.min(f, fG), Math.max(f, fG));
                                if (eo2.a(j3, 0L) || Math.abs(fIntBitsToFloat - fN) <= ((int) (j3 >> 32)) / 2) {
                                    float f2 = hs3Var.f(iD);
                                    jB = (((long) Float.floatToRawIntBits(((hs3Var.b(iD) - f2) / 2.0f) + f2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fN)) << 32);
                                }
                            }
                        }
                    }
                }
                return new c34(jB);
            case 25:
                bg6 bg6Var = (bg6) obj2;
                cs0 cs0Var = (cs0) obj;
                l76 l76VarD = bg6Var.a.d();
                fm5 fm5Var = (fm5) bg6Var.e.getValue();
                go2 go2Var = new go2();
                go2Var.a = new int[30];
                StringBuilder sb = new StringBuilder();
                boolean z = false;
                int i10 = 0;
                while (i2 < l76VarD.m.length()) {
                    int iCodePointAt = Character.codePointAt(l76VarD, i2);
                    int iA = cs0Var.a(i10, iCodePointAt);
                    int iCharCount = Character.charCount(iCodePointAt);
                    if (iA != iCodePointAt) {
                        go2Var.f(sb.length(), sb.length() + iCharCount, Character.charCount(iA));
                        z = true;
                    }
                    sb.appendCodePoint(iA);
                    i2 += iCharCount;
                    i10++;
                    z = z;
                }
                CharSequence string = z ? sb.toString() : l76VarD;
                if (string == l76VarD) {
                    return null;
                }
                long jB2 = u88.b(l76VarD.n, go2Var, fm5Var);
                zb6 zb6Var = l76VarD.o;
                return new zf6(new l76(string, jB2, zb6Var != null ? new zb6(u88.b(zb6Var.a, go2Var, fm5Var)) : null, null, null, null, null, 120), go2Var);
            case 26:
                ((k0) obj2).removeOnAttachStateChangeListener((yr6) obj);
                return nm6Var;
            case 27:
                ((rd3) obj2).f((kc) obj);
                return nm6Var;
            default:
                return Boolean.valueOf(((ShortcutManager) ((iu6) obj2).a.getSystemService(ShortcutManager.class)).requestPinShortcut(((dr5) obj).a(), null));
        }
    }
}
