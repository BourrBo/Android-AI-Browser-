package com.aibrowser.runtime;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e8 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ ku3 l;

    public /* synthetic */ e8(ku3 ku3Var, byte b) {
        this.k = b;
        this.l = ku3Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        ArrayList<String> stringArrayListExtra;
        String str;
        byte b = this.k;
        String string = null;
        nm6 nm6Var = nm6.a;
        ku3 ku3Var = this.l;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                str2.getClass();
                ku3Var.setValue(str2);
                break;
            case 1:
                ku3Var.setValue((o53) obj);
                break;
            case 2:
                s32 s32Var = (s32) obj;
                s32Var.getClass();
                ku3Var.setValue(Boolean.valueOf(s32Var.b()));
                break;
            case 3:
                hi3 hi3Var = (hi3) obj;
                hi3Var.getClass();
                ku3Var.setValue(hi3Var);
                break;
            case 4:
                xu xuVar = (xu) obj;
                xuVar.getClass();
                ku3Var.setValue(xuVar);
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ku3Var.setValue(bool);
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ku3Var.setValue((o53) obj);
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                z72 z72Var = (z72) obj;
                z72Var.getClass();
                ku3Var.setValue(Boolean.FALSE);
                z72Var.a();
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                List listE1 = (List) obj;
                listE1.getClass();
                gh4 gh4Var = (gh4) ku3Var.getValue();
                ku3Var.setValue(null);
                if (gh4Var != null) {
                    uk ukVar = (uk) gh4Var.k;
                    v90 v90Var = (v90) gh4Var.l;
                    if (!v90Var.c) {
                        listE1 = is0.e1(listE1, 1);
                    }
                    String str3 = v90Var.a;
                    ArrayList arrayList = new ArrayList(js0.p0(listE1, 10));
                    Iterator it = listE1.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Uri) it.next()).toString());
                    }
                    ukVar.l(str3, arrayList);
                }
                break;
            case lo8.a /* 9 */:
                String str4 = (String) obj;
                str4.getClass();
                ku3Var.setValue(str4);
                break;
            case lo8.b /* 10 */:
                s80 s80Var = (s80) obj;
                s80Var.getClass();
                ku3Var.setValue(s80Var);
                break;
            case 11:
                x4 x4Var = (x4) obj;
                x4Var.getClass();
                Intent intent = x4Var.l;
                if (intent != null && (stringArrayListExtra = intent.getStringArrayListExtra("android.speech.extra.RESULTS")) != null && (str = (String) is0.F0(stringArrayListExtra)) != null) {
                    string = j06.K0(str).toString();
                }
                if (x4Var.k == -1 && string != null && string.length() != 0) {
                    ((k82) ku3Var.getValue()).A(string);
                }
                break;
            case lo8.c /* 12 */:
                gg4 gg4Var = (gg4) obj;
                gg4Var.getClass();
                ((k82) ku3Var.getValue()).A(gg4Var);
                break;
            case 13:
                String str5 = (String) obj;
                str5.getClass();
                ku3Var.setValue(str5);
                break;
            case 14:
                String str6 = (String) obj;
                str6.getClass();
                ku3Var.setValue(str6);
                break;
            case xb8.e /* 15 */:
                String str7 = (String) obj;
                str7.getClass();
                ku3Var.setValue(str7);
                break;
            case 16:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    ku3Var.setValue(new sl4(k10.k, uri));
                }
                break;
            case 17:
                String str8 = (String) obj;
                str8.getClass();
                ku3Var.setValue(j06.J0(256, str8));
                break;
            case 18:
                String str9 = (String) obj;
                str9.getClass();
                ku3Var.setValue(j06.J0(256, str9));
                break;
            case 19:
                Uri uri2 = (Uri) obj;
                if (uri2 != null) {
                    ku3Var.setValue(new sl4(k10.l, uri2));
                }
                break;
            case 20:
                ku3Var.setValue(cd0.a((cd0) ku3Var.getValue(), ((Boolean) obj).booleanValue(), false, false, 6));
                break;
            case 21:
                ku3Var.setValue(cd0.a((cd0) ku3Var.getValue(), false, ((Boolean) obj).booleanValue(), false, 5));
                break;
            case 22:
                ku3Var.setValue(cd0.a((cd0) ku3Var.getValue(), false, false, ((Boolean) obj).booleanValue(), 3));
                break;
            case 23:
                String str10 = (String) obj;
                str10.getClass();
                ku3Var.setValue(j06.J0(512, str10));
                break;
            case 24:
                ((k82) ku3Var.getValue()).A((c34) obj);
                break;
            default:
                ku3Var.setValue((o53) obj);
                break;
        }
        return nm6Var;
    }
}
