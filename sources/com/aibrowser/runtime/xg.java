package com.aibrowser.runtime;

import android.content.Context;
import android.speech.tts.TextToSpeech;
import android.speech.tts.Voice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xg {
    public final e8 a;
    public TextToSpeech b;
    public boolean c;
    public boolean d;
    public String e;

    public xg(Context context, e8 e8Var) {
        this.a = e8Var;
        this.b = new TextToSpeech(context, new TextToSpeech.OnInitListener() { // from class: com.aibrowser.runtime.wg
            @Override // android.speech.tts.TextToSpeech.OnInitListener
            public final void onInit(int i) {
                xg xgVar = this.a;
                e8 e8Var2 = xgVar.a;
                if (xgVar.d) {
                    return;
                }
                TextToSpeech textToSpeech = xgVar.b;
                if (i != 0 || textToSpeech == null) {
                    e8Var2.A(gg4.l);
                    return;
                }
                Set<Voice> voices = textToSpeech.getVoices();
                if (voices == null) {
                    voices = sq1.k;
                }
                Locale locale = Locale.getDefault();
                locale.getClass();
                fz1 fz1Var = new fz1(new os0(voices, (byte) 0), false, r24.r);
                ix1 ix1Var = new ix1(new ix1(new ix1(locale, (byte) 3), (byte) 5), (byte) 4);
                ArrayList arrayList = new ArrayList();
                Iterator it = fz1Var.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
                ms0.r0(arrayList, ix1Var);
                Iterator it2 = arrayList.iterator();
                Voice voice = (Voice) (!it2.hasNext() ? null : it2.next());
                if (voice == null || textToSpeech.setVoice(voice) == -1) {
                    e8Var2.A(gg4.m);
                    return;
                }
                xgVar.c = true;
                String str = xgVar.e;
                if (str != null) {
                    xgVar.b(str);
                }
                xgVar.e = null;
            }
        });
    }

    public final void a(String str) {
        str.getClass();
        String strJ0 = j06.J0(100000, j06.K0(str).toString());
        if (strJ0.length() == 0) {
            this.a.A(gg4.k);
        } else if (this.c) {
            b(strJ0);
        } else {
            this.e = strJ0;
        }
    }

    public final void b(String str) {
        Iterable iterable;
        TextToSpeech textToSpeech = this.b;
        if (textToSpeech == null) {
            return;
        }
        str.getClass();
        Pattern patternCompile = Pattern.compile("\\s+");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(str).replaceAll(" ");
        strReplaceAll.getClass();
        String string = j06.K0(strReplaceAll).toString();
        if (string.length() == 0) {
            iterable = lq1.k;
        } else {
            ArrayList arrayList = new ArrayList();
            while (string.length() > 0) {
                int iIntValue = 3000;
                if (string.length() <= 3000) {
                    arrayList.add(string);
                    break;
                }
                int iS0 = j06.s0(string, new char[]{'.', '!', '?', ';', ' '}, 3000);
                Integer numValueOf = Integer.valueOf(iS0);
                if (iS0 < 1500) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                }
                int i = iIntValue + 1;
                arrayList.add(j06.K0(string.substring(0, i)).toString());
                string = j06.M0(string.substring(i)).toString();
            }
            iterable = arrayList;
        }
        int i2 = 0;
        for (Object obj : iterable) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                qp2.l0();
                throw null;
            }
            if (textToSpeech.speak((String) obj, i2 == 0 ? 0 : 1, null, ps4.h(i2, "ai-browser-page-")) == -1) {
                this.a.A(gg4.n);
                return;
            }
            i2 = i3;
        }
    }
}
