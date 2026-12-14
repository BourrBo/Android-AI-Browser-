package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.gt2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/google/ai/edge/litertlm/SupportedModalities;", "", "text", "", "vision", "audio", "video", "<init>", "(ZZZZ)V", "getText", "()Z", "getVision", "getAudio", "getVideo", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class SupportedModalities {
    private final boolean audio;
    private final boolean text;
    private final boolean video;
    private final boolean vision;

    public SupportedModalities(boolean z, boolean z2, boolean z3, boolean z4) {
        this.text = z;
        this.vision = z2;
        this.audio = z3;
        this.video = z4;
    }

    public static /* synthetic */ SupportedModalities copy$default(SupportedModalities supportedModalities, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            z = supportedModalities.text;
        }
        if ((i & 2) != 0) {
            z2 = supportedModalities.vision;
        }
        if ((i & 4) != 0) {
            z3 = supportedModalities.audio;
        }
        if ((i & 8) != 0) {
            z4 = supportedModalities.video;
        }
        return supportedModalities.copy(z, z2, z3, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getVision() {
        return this.vision;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAudio() {
        return this.audio;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getVideo() {
        return this.video;
    }

    public final SupportedModalities copy(boolean text, boolean vision, boolean audio, boolean video) {
        return new SupportedModalities(text, vision, audio, video);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SupportedModalities)) {
            return false;
        }
        SupportedModalities supportedModalities = (SupportedModalities) other;
        return this.text == supportedModalities.text && this.vision == supportedModalities.vision && this.audio == supportedModalities.audio && this.video == supportedModalities.video;
    }

    public final boolean getAudio() {
        return this.audio;
    }

    public final boolean getText() {
        return this.text;
    }

    public final boolean getVideo() {
        return this.video;
    }

    public final boolean getVision() {
        return this.vision;
    }

    public int hashCode() {
        return Boolean.hashCode(this.video) + gt2.f(gt2.f(Boolean.hashCode(this.text) * 31, 31, this.vision), 31, this.audio);
    }

    public String toString() {
        return "SupportedModalities(text=" + this.text + ", vision=" + this.vision + ", audio=" + this.audio + ", video=" + this.video + ")";
    }
}
