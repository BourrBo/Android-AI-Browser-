package com.aibrowser.runtime;

import android.speech.tts.Voice;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ix1 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ix1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Class<?> cls;
        String name;
        String name2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                String str = (String) obj3;
                vy2 vy2VarJ = ((a03) obj).J();
                if (vy2VarJ == null) {
                    zu3.u("Upper bounds are always denotable. Upper bounds appear non-denotable for member: '", str);
                    return 0;
                }
                if (!(vy2VarJ instanceof gy2)) {
                    if (vy2VarJ instanceof c03) {
                        name = ((c03) vy2VarJ).m;
                    } else {
                        cls = vy2VarJ.getClass();
                    }
                    zu3.s("Unknown upper bound classifier: ", f35.a.b(cls));
                    return 0;
                }
                name = hw2.m((gy2) vy2VarJ).getName();
                vy2 vy2VarJ2 = ((a03) obj2).J();
                if (vy2VarJ2 == null) {
                    zu3.u("Upper bounds are always denotable. Upper bounds appear non-denotable for member: '", str);
                    return 0;
                }
                if (vy2VarJ2 instanceof gy2) {
                    name2 = hw2.m((gy2) vy2VarJ2).getName();
                } else {
                    if (!(vy2VarJ2 instanceof c03)) {
                        cls = vy2VarJ2.getClass();
                        zu3.s("Unknown upper bound classifier: ", f35.a.b(cls));
                        return 0;
                    }
                    name2 = ((c03) vy2VarJ2).m;
                }
                return b91.q(name, name2);
            case 1:
                List list = (List) obj3;
                int iIndexOf = list.indexOf(((yb2) obj).a);
                int iIndexOf2 = list.indexOf(((yb2) obj2).a);
                if (iIndexOf < iIndexOf2) {
                    return -1;
                }
                return iIndexOf == iIndexOf2 ? 0 : 1;
            case 2:
                s43 s43Var = (s43) obj;
                k82 k82Var = (k82) obj3;
                s43Var.getClass();
                String string = k82Var.A(s43Var).toString();
                s43 s43Var2 = (s43) obj2;
                s43Var2.getClass();
                return b91.q(string, k82Var.A(s43Var2).toString());
            case 3:
                Locale locale = (Locale) obj3;
                return Boolean.valueOf(qp2.o(((Voice) obj2).getLocale().getLanguage(), locale.getLanguage())).compareTo(Boolean.valueOf(qp2.o(((Voice) obj).getLocale().getLanguage(), locale.getLanguage())));
            case 4:
                int iCompare = ((ix1) obj3).compare(obj, obj2);
                return iCompare != 0 ? iCompare : b91.q(((Voice) obj).getName(), ((Voice) obj2).getName());
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                int iCompare2 = ((ix1) obj3).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : Integer.valueOf(((Voice) obj2).getQuality()).compareTo(Integer.valueOf(((Voice) obj).getQuality()));
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                int iCompare3 = ((j31) obj3).compare(obj, obj2);
                return iCompare3 != 0 ? iCompare3 : Long.valueOf(((wc0) ((gh4) obj2).k).i).compareTo(Long.valueOf(((wc0) ((gh4) obj).k).i));
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                jt3 jt3Var = (jt3) obj3;
                return Integer.valueOf(jt3Var.c(((Number) obj).longValue())).compareTo(Integer.valueOf(jt3Var.c(((Number) obj2).longValue())));
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                int iCompare4 = ((Comparator) obj3).compare(obj, obj2);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                i63 i63Var = ((nm5) obj).c;
                i63 i63Var2 = ((nm5) obj2).c;
                return i63Var.x() == i63Var2.x() ? qp2.A(i63Var.v(), i63Var2.v()) : Float.compare(i63Var.x(), i63Var2.x());
            default:
                int iCompare5 = ((ix1) obj3).compare(obj, obj2);
                return iCompare5 != 0 ? iCompare5 : Integer.valueOf(((nm5) obj).f).compareTo(Integer.valueOf(((nm5) obj2).f));
        }
    }
}
