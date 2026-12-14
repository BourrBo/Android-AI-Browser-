package com.aibrowser.runtime;

import android.app.RemoteAction;
import android.content.Context;
import android.view.textclassifier.TextClassification;
import com.google.ai.edge.litertlm.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class aq4 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ aq4(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        List listV;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long jT;
        long jFloatToRawIntBits;
        long jFloatToRawIntBits2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        byte b = this.k;
        Object obj3 = null;
        nm6 nm6Var = nm6.a;
        Object obj4 = this.l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ((cq4) obj4).a(hw2.z(1), (z92) obj);
                return nm6Var;
            case 1:
                Set set = (Set) obj4;
                int iIntValue = ((Integer) obj).intValue();
                t7 t7Var = (t7) obj2;
                t7Var.getClass();
                int i14 = iIntValue + 1;
                String str = t7Var.a;
                String str2 = t7Var.b;
                Set set2 = ih5.a;
                String str3 = t7Var.c;
                Pattern patternCompile = Pattern.compile("(?<=[.!?])\\s+");
                patternCompile.getClass();
                j06.y0(0);
                Matcher matcher = patternCompile.matcher(str3);
                if (matcher.find()) {
                    ArrayList arrayList = new ArrayList(10);
                    int iEnd = 0;
                    do {
                        arrayList.add(str3.subSequence(iEnd, matcher.start()).toString());
                        iEnd = matcher.end();
                    } while (matcher.find());
                    arrayList.add(str3.subSequence(iEnd, str3.length()).toString());
                    listV = arrayList;
                } else {
                    listV = qp2.V(str3.toString());
                }
                ArrayList arrayList2 = new ArrayList(js0.p0(listV, 10));
                Iterator it = listV.iterator();
                while (it.hasNext()) {
                    arrayList2.add(j06.K0((String) it.next()).toString());
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj5 : arrayList2) {
                    if (((String) obj5).length() >= 24) {
                        arrayList3.add(obj5);
                    }
                }
                Iterator it2 = arrayList3.iterator();
                if (it2.hasNext()) {
                    Object next = it2.next();
                    if (it2.hasNext()) {
                        Set setA = ih5.a((String) next);
                        if ((setA instanceof Collection) && setA.isEmpty()) {
                            i = 0;
                        } else {
                            Iterator it3 = setA.iterator();
                            i = 0;
                            while (it3.hasNext()) {
                                if (set.contains((String) it3.next()) && (i = i + 1) < 0) {
                                    qp2.k0();
                                    throw null;
                                }
                            }
                        }
                        do {
                            Object next2 = it2.next();
                            Set setA2 = ih5.a((String) next2);
                            if ((setA2 instanceof Collection) && setA2.isEmpty()) {
                                i2 = 0;
                            } else {
                                Iterator it4 = setA2.iterator();
                                i2 = 0;
                                while (it4.hasNext()) {
                                    if (set.contains((String) it4.next()) && (i2 = i2 + 1) < 0) {
                                        qp2.k0();
                                        throw null;
                                    }
                                }
                            }
                            if (i < i2) {
                                next = next2;
                                i = i2;
                            }
                        } while (it2.hasNext());
                    }
                    obj3 = next;
                }
                String str4 = (String) obj3;
                if (str4 != null) {
                    str3 = str4;
                }
                return new nf5(i14, str, str2, j06.K0(j06.J0(320, str3)).toString());
            case 2:
                mf5 mf5Var = (mf5) obj4;
                z92 z92Var = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (z92Var.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    mb6.b(bt7.L(mf5Var, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                } else {
                    z92Var.Q();
                }
                return nm6Var;
            case 3:
                String str5 = (String) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                str5.getClass();
                ((bj5) obj4).i(new uf5(str5, zBooleanValue));
                return nm6Var;
            case 4:
                lf5 lf5Var = (lf5) obj4;
                z92 z92Var2 = (z92) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (z92Var2.N(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    y75.l(lf5Var.e, null, false, null, null, null, am7.x, z92Var2, 805306368, 510);
                } else {
                    z92Var2.Q();
                }
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ji5 ji5Var = (ji5) obj4;
                z92 z92Var3 = (z92) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (z92Var3.N(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    int iOrdinal = ji5Var.ordinal();
                    if (iOrdinal == 0) {
                        i3 = R.string.search_time_any;
                    } else if (iOrdinal == 1) {
                        i3 = R.string.search_time_day;
                    } else if (iOrdinal == 2) {
                        i3 = R.string.search_time_week;
                    } else if (iOrdinal == 3) {
                        i3 = R.string.search_time_month;
                    } else {
                        if (iOrdinal != 4) {
                            bv1.p();
                            return null;
                        }
                        i3 = R.string.search_time_year;
                    }
                    mb6.b(ao2.B(i3, z92Var3), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var3, 0, 0, 262142);
                } else {
                    z92Var3.Q();
                }
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                yg5 yg5Var = (yg5) obj4;
                z92 z92Var4 = (z92) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (z92Var4.N(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    switch (yg5Var.ordinal()) {
                        case 0:
                            i4 = R.string.search_language_auto;
                            break;
                        case 1:
                            i4 = R.string.search_language_all;
                            break;
                        case 2:
                            i4 = R.string.search_language_english;
                            break;
                        case 3:
                            i4 = R.string.search_language_hindi;
                            break;
                        case 4:
                            i4 = R.string.search_language_spanish;
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            i4 = R.string.search_language_french;
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            i4 = R.string.search_language_german;
                            break;
                        case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            i4 = R.string.search_language_portuguese;
                            break;
                        default:
                            bv1.p();
                            return null;
                    }
                    mb6.b(ao2.B(i4, z92Var4), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var4, 0, 0, 262142);
                } else {
                    z92Var4.Q();
                }
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ob5 ob5Var = (ob5) obj4;
                z92 z92Var5 = (z92) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (z92Var5.N(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    int iOrdinal2 = ob5Var.ordinal();
                    if (iOrdinal2 == 0) {
                        i5 = R.string.search_safe_strict;
                    } else if (iOrdinal2 == 1) {
                        i5 = R.string.search_safe_moderate;
                    } else {
                        if (iOrdinal2 != 2) {
                            bv1.p();
                            return null;
                        }
                        i5 = R.string.search_safe_off;
                    }
                    mb6.b(ao2.B(i5, z92Var5), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var5, 0, 0, 262142);
                } else {
                    z92Var5.Q();
                }
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                ((ap4) obj).a();
                ((l15) obj4).k = ((c34) obj2).a;
                return nm6Var;
            case lo8.a /* 9 */:
                rl5 rl5Var = (rl5) obj4;
                k66 k66Var = (k66) obj;
                Context context = (Context) obj2;
                gh4 gh4VarH = rl5Var.h();
                ho4.a(k66Var, context, false, gh4VarH != null ? (an) gh4VarH.k : null, gh4VarH != null ? (zb6) gh4VarH.l : null, rl5Var.E, new ai5((Object) rl5Var, (Object) context, (byte) 6));
                return nm6Var;
            case lo8.b /* 10 */:
                o53 o53Var = (o53) obj4;
                o53 o53VarC = ((qs3) obj).c();
                o53 o53VarC2 = ((qs3) obj2).c();
                long jT2 = 0;
                if (o53VarC != null) {
                    jT = o53Var.T(o53VarC, 0L);
                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jT & 4294967295L)) + ((int) (o53VarC.p() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jT >> 32)) + ((int) (o53VarC.p() >> 32)))) << 32);
                } else {
                    jT = 0;
                    jFloatToRawIntBits = 0;
                }
                if (o53VarC2 != null) {
                    jT2 = o53Var.T(o53VarC2, 0L);
                    jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jT2 & 4294967295L)) + ((int) (o53VarC2.p() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jT2 >> 32)) + ((int) (o53VarC2.p() >> 32)))) << 32);
                } else {
                    jFloatToRawIntBits2 = 0;
                }
                int i15 = (int) (jFloatToRawIntBits & 4294967295L);
                int i16 = (int) (jT & 4294967295L);
                float fIntBitsToFloat = Float.intBitsToFloat(i15) - Float.intBitsToFloat(i16);
                int i17 = (int) (jFloatToRawIntBits >> 32);
                int i18 = (int) (jT >> 32);
                float fIntBitsToFloat2 = Float.intBitsToFloat(i17) - Float.intBitsToFloat(i18);
                int i19 = (int) (jFloatToRawIntBits2 & 4294967295L);
                int i20 = (int) (jT2 & 4294967295L);
                float fIntBitsToFloat3 = Float.intBitsToFloat(i19) - Float.intBitsToFloat(i20);
                int i21 = (int) (jFloatToRawIntBits2 >> 32);
                int i22 = (int) (jT2 >> 32);
                float fIntBitsToFloat4 = Float.intBitsToFloat(i21) - Float.intBitsToFloat(i22);
                float fMax = Math.max(0.0f, Math.min(Float.intBitsToFloat(i15), Float.intBitsToFloat(i19)) - Math.max(Float.intBitsToFloat(i16), Float.intBitsToFloat(i20)));
                float fMax2 = Math.max(0.0f, Math.min(Float.intBitsToFloat(i17), Float.intBitsToFloat(i21)) - Math.max(Float.intBitsToFloat(i18), Float.intBitsToFloat(i22)));
                return Integer.valueOf((((fMax > (fIntBitsToFloat * 0.5f) ? 1 : (fMax == (fIntBitsToFloat * 0.5f) ? 0 : -1)) >= 0 || (fMax > (fIntBitsToFloat3 * 0.5f) ? 1 : (fMax == (fIntBitsToFloat3 * 0.5f) ? 0 : -1)) >= 0) && ((fMax2 > (fIntBitsToFloat2 * 0.5f) ? 1 : (fMax2 == (fIntBitsToFloat2 * 0.5f) ? 0 : -1)) < 0 && (fMax2 > (fIntBitsToFloat4 * 0.5f) ? 1 : (fMax2 == (fIntBitsToFloat4 * 0.5f) ? 0 : -1)) < 0)) ? Float.valueOf(Float.intBitsToFloat(i18)).compareTo(Float.valueOf(Float.intBitsToFloat(i22))) : Float.valueOf(Float.intBitsToFloat(i16)).compareTo(Float.valueOf(Float.intBitsToFloat(i20))));
            case 11:
                ((Integer) obj2).getClass();
                ds3.o((sa5) obj4, (z92) obj, hw2.z(1));
                return nm6Var;
            case lo8.c /* 12 */:
                vv vvVar = (vv) obj4;
                z92 z92Var6 = (z92) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (z92Var6.N(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    int iOrdinal3 = vvVar.ordinal();
                    if (iOrdinal3 == 0) {
                        i6 = 742375638;
                        i7 = R.string.settings_theme_system;
                    } else if (iOrdinal3 == 1) {
                        i6 = 742378165;
                        i7 = R.string.settings_theme_light;
                    } else {
                        if (iOrdinal3 != 2) {
                            z92Var6.W(742374306);
                            z92Var6.p(false);
                            bv1.p();
                            return null;
                        }
                        i6 = 742380628;
                        i7 = R.string.settings_theme_dark;
                    }
                    mb6.b(l8.h(z92Var6, i6, i7, z92Var6, false), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var6, 0, 0, 262142);
                } else {
                    z92Var6.Q();
                }
                return nm6Var;
            case 13:
                mr mrVar = (mr) obj4;
                z92 z92Var7 = (z92) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (z92Var7.N(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    int iOrdinal4 = mrVar.ordinal();
                    if (iOrdinal4 == 0) {
                        i8 = -1522102383;
                        i9 = R.string.settings_language_system;
                    } else if (iOrdinal4 == 1) {
                        i8 = -1522099598;
                        i9 = R.string.settings_language_english;
                    } else {
                        if (iOrdinal4 != 2) {
                            z92Var7.W(-1522103883);
                            z92Var7.p(false);
                            bv1.p();
                            return null;
                        }
                        i8 = -1522096848;
                        i9 = R.string.settings_language_hindi;
                    }
                    mb6.b(l8.h(z92Var7, i8, i9, z92Var7, false), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var7, 0, 0, 262142);
                } else {
                    z92Var7.Q();
                }
                return nm6Var;
            case 14:
                ue6 ue6Var = (ue6) obj4;
                z92 z92Var8 = (z92) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (z92Var8.N(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    int iOrdinal5 = ue6Var.ordinal();
                    if (iOrdinal5 == 0) {
                        i10 = -1580545892;
                        i11 = R.string.settings_toolbar_top;
                    } else {
                        if (iOrdinal5 != 1) {
                            z92Var8.W(-1580547267);
                            z92Var8.p(false);
                            bv1.p();
                            return null;
                        }
                        i10 = -1580543425;
                        i11 = R.string.settings_toolbar_bottom;
                    }
                    mb6.b(l8.h(z92Var8, i10, i11, z92Var8, false), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var8, 0, 0, 262142);
                } else {
                    z92Var8.Q();
                }
                return nm6Var;
            case xb8.e /* 15 */:
                p11 p11Var = (p11) obj4;
                z92 z92Var9 = (z92) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                if (z92Var9.N(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    int iOrdinal6 = p11Var.ordinal();
                    if (iOrdinal6 == 0) {
                        i12 = 1953582161;
                        i13 = R.string.settings_cookies_allow_all;
                    } else if (iOrdinal6 == 1) {
                        i12 = 1953585049;
                        i13 = R.string.settings_cookies_block_third_party;
                    } else {
                        if (iOrdinal6 != 2) {
                            z92Var9.W(1953580917);
                            z92Var9.p(false);
                            bv1.p();
                            return null;
                        }
                        i12 = 1953587921;
                        i13 = R.string.settings_cookies_block_all;
                    }
                    mb6.b(l8.h(z92Var9, i12, i13, z92Var9, false), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var9, 0, 0, 262142);
                } else {
                    z92Var9.Q();
                }
                return nm6Var;
            case 16:
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                for (g34 g34Var : ((rr5) obj4).b) {
                    g34Var.a.o(obj, Boolean.valueOf(zBooleanValue2 != qp2.o(g34Var.a.k.get(obj), Boolean.TRUE)));
                }
                return nm6Var;
            case 17:
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                charSequence.getClass();
                int iN0 = j06.n0(charSequence, (char[]) obj4, iIntValue11, false);
                if (iN0 < 0) {
                    return null;
                }
                return new gh4(Integer.valueOf(iN0), 1);
            case 18:
                z92 z92Var10 = (z92) obj;
                ((Integer) obj2).getClass();
                z92Var10.W(950061013);
                String strValueOf = String.valueOf(((TextClassification) obj4).getLabel());
                z92Var10.p(false);
                return strValueOf;
            default:
                z92 z92Var11 = (z92) obj;
                ((Integer) obj2).intValue();
                z92Var11.W(-1376593684);
                String string = ((RemoteAction) obj4).getTitle().toString();
                z92Var11.p(false);
                return string;
        }
    }

    public /* synthetic */ aq4(Object obj, int i, byte b) {
        this.k = b;
        this.l = obj;
    }
}
