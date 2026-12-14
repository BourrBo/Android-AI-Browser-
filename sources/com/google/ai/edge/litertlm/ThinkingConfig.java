package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.ea1;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u001a\u0002\b\b¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/google/ai/edge/litertlm/ThinkingConfig;", "", "enableThinking", "", "thinkingTokenBudget", "", "<init>", "(ZI)V", "Lkotlin/jvm/JvmOverloads;", "getEnableThinking", "()Z", "getThinkingTokenBudget", "()I", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ThinkingConfig {
    private final boolean enableThinking;
    private final int thinkingTokenBudget;

    public /* synthetic */ ThinkingConfig(boolean z, int i, int i2, ea1 ea1Var) {
        this((i2 & 1) != 0 ? true : z, (i2 & 2) != 0 ? -1 : i);
    }

    public static /* synthetic */ ThinkingConfig copy$default(ThinkingConfig thinkingConfig, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = thinkingConfig.enableThinking;
        }
        if ((i2 & 2) != 0) {
            i = thinkingConfig.thinkingTokenBudget;
        }
        return thinkingConfig.copy(z, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnableThinking() {
        return this.enableThinking;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getThinkingTokenBudget() {
        return this.thinkingTokenBudget;
    }

    public final ThinkingConfig copy(boolean enableThinking, int thinkingTokenBudget) {
        return new ThinkingConfig(enableThinking, thinkingTokenBudget);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThinkingConfig)) {
            return false;
        }
        ThinkingConfig thinkingConfig = (ThinkingConfig) other;
        return this.enableThinking == thinkingConfig.enableThinking && this.thinkingTokenBudget == thinkingConfig.thinkingTokenBudget;
    }

    public final boolean getEnableThinking() {
        return this.enableThinking;
    }

    public final int getThinkingTokenBudget() {
        return this.thinkingTokenBudget;
    }

    public int hashCode() {
        return Integer.hashCode(this.thinkingTokenBudget) + (Boolean.hashCode(this.enableThinking) * 31);
    }

    public String toString() {
        return "ThinkingConfig(enableThinking=" + this.enableThinking + ", thinkingTokenBudget=" + this.thinkingTokenBudget + ")";
    }

    public ThinkingConfig(boolean z) {
        this(z, 0, 2, null);
    }

    public ThinkingConfig(boolean z, int i) {
        this.enableThinking = z;
        this.thinkingTokenBudget = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ThinkingConfig() {
        this(false, 0 == true ? 1 : 0, 3, null);
    }
}
