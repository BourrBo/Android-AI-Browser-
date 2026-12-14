package com.aibrowser.runtime;

import android.app.PictureInPictureUiState;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class kl7 {
    public static final mv0 a = new mv0(879463448, false, new nv0((byte) 10));
    public static final mv0 b = new mv0(1383597728, false, new nv0((byte) 11));
    public static final mv0 c = new mv0(-1859715026, false, new qv0((byte) 1));

    public static qe0 a(PictureInPictureUiState pictureInPictureUiState) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            pictureInPictureUiState.isStashed();
            pictureInPictureUiState.isTransitioningToPip();
            return new qe0((byte) 28);
        }
        if (i < 31) {
            return new qe0((byte) 28);
        }
        pictureInPictureUiState.isStashed();
        return new qe0((byte) 28);
    }
}
