package com.aibrowser.runtime;

import android.speech.tts.Voice;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r24 extends j92 implements k82 {
    public static final r24 r = new r24(1, Voice.class, "isNetworkConnectionRequired", "isNetworkConnectionRequired()Z", 0);

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        Voice voice = (Voice) obj;
        voice.getClass();
        return Boolean.valueOf(voice.isNetworkConnectionRequired());
    }
}
