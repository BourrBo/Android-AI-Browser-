package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.ea1;
import com.aibrowser.runtime.gt2;
import com.aibrowser.runtime.lq1;
import com.aibrowser.runtime.lw;
import com.aibrowser.runtime.mq1;
import com.aibrowser.runtime.qp2;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b(\b\u0086\b\u0018\u00002\u00020\u0001B¯\u0001\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\f\u001a\u0002\b\u001c¢\u0006\u0004\b\u001a\u0010\u001bJ\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u00106\u001a\u00020\fHÆ\u0003J\u0011\u00107\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005HÆ\u0003J\u0015\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u0010HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010:\u001a\u00020\fHÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0002\u0010-J\u000b\u0010<\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\t\u0010=\u001a\u00020\fHÆ\u0003J°\u0001\u0010>\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00052\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u0019\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010?J\u0014\u0010@\u001a\u00020\f2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010B\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010C\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0014\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010%R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u0010.\u001a\u0004\b,\u0010-R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0019\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b1\u0010%¨\u0006D"}, d2 = {"Lcom/google/ai/edge/litertlm/ConversationConfig;", "", "systemInstruction", "Lcom/google/ai/edge/litertlm/Contents;", "initialMessages", "", "Lcom/google/ai/edge/litertlm/Message;", "tools", "Lcom/google/ai/edge/litertlm/ToolProvider;", "samplerConfig", "Lcom/google/ai/edge/litertlm/SamplerConfig;", "automaticToolCalling", "", "channels", "Lcom/google/ai/edge/litertlm/Channel;", "extraContext", "", "", "loraConfig", "Lcom/google/ai/edge/litertlm/LoraConfig;", "prefillPrefaceOnInit", "maxOutputToken", "", "thinkingConfig", "Lcom/google/ai/edge/litertlm/ThinkingConfig;", "enableResponseFormat", "<init>", "(Lcom/google/ai/edge/litertlm/Contents;Ljava/util/List;Ljava/util/List;Lcom/google/ai/edge/litertlm/SamplerConfig;ZLjava/util/List;Ljava/util/Map;Lcom/google/ai/edge/litertlm/LoraConfig;ZLjava/lang/Integer;Lcom/google/ai/edge/litertlm/ThinkingConfig;Z)V", "Lkotlin/jvm/JvmOverloads;", "getSystemInstruction", "()Lcom/google/ai/edge/litertlm/Contents;", "getInitialMessages", "()Ljava/util/List;", "getTools", "getSamplerConfig", "()Lcom/google/ai/edge/litertlm/SamplerConfig;", "getAutomaticToolCalling", "()Z", "getChannels", "getExtraContext", "()Ljava/util/Map;", "getLoraConfig", "()Lcom/google/ai/edge/litertlm/LoraConfig;", "getPrefillPrefaceOnInit", "getMaxOutputToken", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getThinkingConfig", "()Lcom/google/ai/edge/litertlm/ThinkingConfig;", "getEnableResponseFormat", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Lcom/google/ai/edge/litertlm/Contents;Ljava/util/List;Ljava/util/List;Lcom/google/ai/edge/litertlm/SamplerConfig;ZLjava/util/List;Ljava/util/Map;Lcom/google/ai/edge/litertlm/LoraConfig;ZLjava/lang/Integer;Lcom/google/ai/edge/litertlm/ThinkingConfig;Z)Lcom/google/ai/edge/litertlm/ConversationConfig;", "equals", "other", "hashCode", "toString", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ConversationConfig {
    private final boolean automaticToolCalling;
    private final List<Channel> channels;
    private final boolean enableResponseFormat;
    private final Map<String, Object> extraContext;
    private final List<Message> initialMessages;
    private final LoraConfig loraConfig;
    private final Integer maxOutputToken;
    private final boolean prefillPrefaceOnInit;
    private final SamplerConfig samplerConfig;
    private final Contents systemInstruction;
    private final ThinkingConfig thinkingConfig;
    private final List<ToolProvider> tools;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ConversationConfig(Contents contents, List list, List list2, SamplerConfig samplerConfig, boolean z, List list3, Map map, LoraConfig loraConfig, boolean z2, Integer num, ThinkingConfig thinkingConfig, boolean z3, int i, ea1 ea1Var) {
        contents = (i & 1) != 0 ? null : contents;
        int i2 = i & 2;
        List list4 = lq1.k;
        this(contents, i2 != 0 ? list4 : list, (i & 4) == 0 ? list2 : list4, (i & 8) != 0 ? null : samplerConfig, (i & 16) != 0 ? true : z, (i & 32) != 0 ? null : list3, (i & 64) != 0 ? mq1.k : map, (i & 128) != 0 ? null : loraConfig, (i & 256) != 0 ? false : z2, (i & 512) != 0 ? null : num, (i & 1024) == 0 ? thinkingConfig : null, (i & 2048) != 0 ? false : z3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ConversationConfig copy$default(ConversationConfig conversationConfig, Contents contents, List list, List list2, SamplerConfig samplerConfig, boolean z, List list3, Map map, LoraConfig loraConfig, boolean z2, Integer num, ThinkingConfig thinkingConfig, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            contents = conversationConfig.systemInstruction;
        }
        if ((i & 2) != 0) {
            list = conversationConfig.initialMessages;
        }
        if ((i & 4) != 0) {
            list2 = conversationConfig.tools;
        }
        if ((i & 8) != 0) {
            samplerConfig = conversationConfig.samplerConfig;
        }
        if ((i & 16) != 0) {
            z = conversationConfig.automaticToolCalling;
        }
        if ((i & 32) != 0) {
            list3 = conversationConfig.channels;
        }
        if ((i & 64) != 0) {
            map = conversationConfig.extraContext;
        }
        if ((i & 128) != 0) {
            loraConfig = conversationConfig.loraConfig;
        }
        if ((i & 256) != 0) {
            z2 = conversationConfig.prefillPrefaceOnInit;
        }
        if ((i & 512) != 0) {
            num = conversationConfig.maxOutputToken;
        }
        if ((i & 1024) != 0) {
            thinkingConfig = conversationConfig.thinkingConfig;
        }
        if ((i & 2048) != 0) {
            z3 = conversationConfig.enableResponseFormat;
        }
        ThinkingConfig thinkingConfig2 = thinkingConfig;
        boolean z4 = z3;
        boolean z5 = z2;
        Integer num2 = num;
        Map map2 = map;
        LoraConfig loraConfig2 = loraConfig;
        boolean z6 = z;
        List list4 = list3;
        return conversationConfig.copy(contents, list, list2, samplerConfig, z6, list4, map2, loraConfig2, z5, num2, thinkingConfig2, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Contents getSystemInstruction() {
        return this.systemInstruction;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getMaxOutputToken() {
        return this.maxOutputToken;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final ThinkingConfig getThinkingConfig() {
        return this.thinkingConfig;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getEnableResponseFormat() {
        return this.enableResponseFormat;
    }

    public final List<Message> component2() {
        return this.initialMessages;
    }

    public final List<ToolProvider> component3() {
        return this.tools;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SamplerConfig getSamplerConfig() {
        return this.samplerConfig;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getAutomaticToolCalling() {
        return this.automaticToolCalling;
    }

    public final List<Channel> component6() {
        return this.channels;
    }

    public final Map<String, Object> component7() {
        return this.extraContext;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LoraConfig getLoraConfig() {
        return this.loraConfig;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getPrefillPrefaceOnInit() {
        return this.prefillPrefaceOnInit;
    }

    public final ConversationConfig copy(Contents systemInstruction, List<Message> initialMessages, List<? extends ToolProvider> tools, SamplerConfig samplerConfig, boolean automaticToolCalling, List<Channel> channels, Map<String, ? extends Object> extraContext, LoraConfig loraConfig, boolean prefillPrefaceOnInit, Integer maxOutputToken, ThinkingConfig thinkingConfig, boolean enableResponseFormat) {
        initialMessages.getClass();
        tools.getClass();
        extraContext.getClass();
        return new ConversationConfig(systemInstruction, initialMessages, tools, samplerConfig, automaticToolCalling, channels, extraContext, loraConfig, prefillPrefaceOnInit, maxOutputToken, thinkingConfig, enableResponseFormat);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationConfig)) {
            return false;
        }
        ConversationConfig conversationConfig = (ConversationConfig) other;
        return qp2.o(this.systemInstruction, conversationConfig.systemInstruction) && qp2.o(this.initialMessages, conversationConfig.initialMessages) && qp2.o(this.tools, conversationConfig.tools) && qp2.o(this.samplerConfig, conversationConfig.samplerConfig) && this.automaticToolCalling == conversationConfig.automaticToolCalling && qp2.o(this.channels, conversationConfig.channels) && qp2.o(this.extraContext, conversationConfig.extraContext) && qp2.o(this.loraConfig, conversationConfig.loraConfig) && this.prefillPrefaceOnInit == conversationConfig.prefillPrefaceOnInit && qp2.o(this.maxOutputToken, conversationConfig.maxOutputToken) && qp2.o(this.thinkingConfig, conversationConfig.thinkingConfig) && this.enableResponseFormat == conversationConfig.enableResponseFormat;
    }

    public final boolean getAutomaticToolCalling() {
        return this.automaticToolCalling;
    }

    public final List<Channel> getChannels() {
        return this.channels;
    }

    public final boolean getEnableResponseFormat() {
        return this.enableResponseFormat;
    }

    public final Map<String, Object> getExtraContext() {
        return this.extraContext;
    }

    public final List<Message> getInitialMessages() {
        return this.initialMessages;
    }

    public final LoraConfig getLoraConfig() {
        return this.loraConfig;
    }

    public final Integer getMaxOutputToken() {
        return this.maxOutputToken;
    }

    public final boolean getPrefillPrefaceOnInit() {
        return this.prefillPrefaceOnInit;
    }

    public final SamplerConfig getSamplerConfig() {
        return this.samplerConfig;
    }

    public final Contents getSystemInstruction() {
        return this.systemInstruction;
    }

    public final ThinkingConfig getThinkingConfig() {
        return this.thinkingConfig;
    }

    public final List<ToolProvider> getTools() {
        return this.tools;
    }

    public int hashCode() {
        Contents contents = this.systemInstruction;
        int iE = gt2.e(gt2.e((contents == null ? 0 : contents.hashCode()) * 31, 31, this.initialMessages), 31, this.tools);
        SamplerConfig samplerConfig = this.samplerConfig;
        int iF = gt2.f((iE + (samplerConfig == null ? 0 : samplerConfig.hashCode())) * 31, 31, this.automaticToolCalling);
        List<Channel> list = this.channels;
        int iHashCode = (this.extraContext.hashCode() + ((iF + (list == null ? 0 : list.hashCode())) * 31)) * 31;
        LoraConfig loraConfig = this.loraConfig;
        int iF2 = gt2.f((iHashCode + (loraConfig == null ? 0 : loraConfig.hashCode())) * 31, 31, this.prefillPrefaceOnInit);
        Integer num = this.maxOutputToken;
        int iHashCode2 = (iF2 + (num == null ? 0 : num.hashCode())) * 31;
        ThinkingConfig thinkingConfig = this.thinkingConfig;
        return Boolean.hashCode(this.enableResponseFormat) + ((iHashCode2 + (thinkingConfig != null ? thinkingConfig.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "ConversationConfig(systemInstruction=" + this.systemInstruction + ", initialMessages=" + this.initialMessages + ", tools=" + this.tools + ", samplerConfig=" + this.samplerConfig + ", automaticToolCalling=" + this.automaticToolCalling + ", channels=" + this.channels + ", extraContext=" + this.extraContext + ", loraConfig=" + this.loraConfig + ", prefillPrefaceOnInit=" + this.prefillPrefaceOnInit + ", maxOutputToken=" + this.maxOutputToken + ", thinkingConfig=" + this.thinkingConfig + ", enableResponseFormat=" + this.enableResponseFormat + ")";
    }

    public ConversationConfig(Contents contents) {
        this(contents, null, null, null, false, null, null, null, false, null, null, false, 4094, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConversationConfig(Contents contents, List<Message> list) {
        this(contents, list, null, null, false, null, null, null, false, null, null, false, 4092, null);
        list.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConversationConfig(Contents contents, List<Message> list, List<? extends ToolProvider> list2) {
        this(contents, list, list2, null, false, null, null, null, false, null, null, false, 4088, null);
        list.getClass();
        list2.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConversationConfig(Contents contents, List<Message> list, List<? extends ToolProvider> list2, SamplerConfig samplerConfig) {
        this(contents, list, list2, samplerConfig, false, null, null, null, false, null, null, false, 4080, null);
        list.getClass();
        list2.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConversationConfig(Contents contents, List<Message> list, List<? extends ToolProvider> list2, SamplerConfig samplerConfig, boolean z) {
        this(contents, list, list2, samplerConfig, z, null, null, null, false, null, null, false, 4064, null);
        list.getClass();
        list2.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConversationConfig(Contents contents, List<Message> list, List<? extends ToolProvider> list2, SamplerConfig samplerConfig, boolean z, List<Channel> list3) {
        this(contents, list, list2, samplerConfig, z, list3, null, null, false, null, null, false, 4032, null);
        list.getClass();
        list2.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConversationConfig(Contents contents, List<Message> list, List<? extends ToolProvider> list2, SamplerConfig samplerConfig, boolean z, List<Channel> list3, Map<String, ? extends Object> map) {
        this(contents, list, list2, samplerConfig, z, list3, map, null, false, null, null, false, 3968, null);
        list.getClass();
        list2.getClass();
        map.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConversationConfig(Contents contents, List<Message> list, List<? extends ToolProvider> list2, SamplerConfig samplerConfig, boolean z, List<Channel> list3, Map<String, ? extends Object> map, LoraConfig loraConfig) {
        this(contents, list, list2, samplerConfig, z, list3, map, loraConfig, false, null, null, false, 3840, null);
        list.getClass();
        list2.getClass();
        map.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConversationConfig(Contents contents, List<Message> list, List<? extends ToolProvider> list2, SamplerConfig samplerConfig, boolean z, List<Channel> list3, Map<String, ? extends Object> map, LoraConfig loraConfig, boolean z2) {
        this(contents, list, list2, samplerConfig, z, list3, map, loraConfig, z2, null, null, false, 3584, null);
        list.getClass();
        list2.getClass();
        map.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConversationConfig(Contents contents, List<Message> list, List<? extends ToolProvider> list2, SamplerConfig samplerConfig, boolean z, List<Channel> list3, Map<String, ? extends Object> map, LoraConfig loraConfig, boolean z2, Integer num) {
        this(contents, list, list2, samplerConfig, z, list3, map, loraConfig, z2, num, null, false, 3072, null);
        list.getClass();
        list2.getClass();
        map.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConversationConfig(Contents contents, List<Message> list, List<? extends ToolProvider> list2, SamplerConfig samplerConfig, boolean z, List<Channel> list3, Map<String, ? extends Object> map, LoraConfig loraConfig, boolean z2, Integer num, ThinkingConfig thinkingConfig) {
        this(contents, list, list2, samplerConfig, z, list3, map, loraConfig, z2, num, thinkingConfig, false, 2048, null);
        list.getClass();
        list2.getClass();
        map.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ConversationConfig(Contents contents, List<Message> list, List<? extends ToolProvider> list2, SamplerConfig samplerConfig, boolean z, List<Channel> list3, Map<String, ? extends Object> map, LoraConfig loraConfig, boolean z2, Integer num, ThinkingConfig thinkingConfig, boolean z3) {
        list.getClass();
        list2.getClass();
        map.getClass();
        this.systemInstruction = contents;
        this.initialMessages = list;
        this.tools = list2;
        this.samplerConfig = samplerConfig;
        this.automaticToolCalling = z;
        this.channels = list3;
        this.extraContext = map;
        this.loraConfig = loraConfig;
        this.prefillPrefaceOnInit = z2;
        this.maxOutputToken = num;
        this.thinkingConfig = thinkingConfig;
        this.enableResponseFormat = z3;
        if (num == null || num.intValue() > 0) {
            return;
        }
        lw.n("maxOutputToken must be positive or null (use the default from model or engine).");
        throw null;
    }

    public ConversationConfig() {
        this(null, null, null, null, false, null, null, null, false, null, null, false, 4095, null);
    }
}
