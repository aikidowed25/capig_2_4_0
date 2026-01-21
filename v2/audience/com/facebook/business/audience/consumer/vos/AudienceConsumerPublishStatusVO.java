/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.consumer.vos;

import com.facebook.business.audience.consumer.vos.AudienceConsumerPublisherConfig;
import com.facebook.business.audience.consumer.vos.AudienceConsumerTypeVO;
import com.facebook.business.audience.vos.AudienceConsumerConfig;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\fH\u00c6\u0003JM\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00c6\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010#\u001a\u00020$H\u00d6\u0001J\t\u0010%\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013\u00a8\u0006&"}, d2={"Lcom/facebook/business/audience/consumer/vos/AudienceConsumerPublishStatusVO;", "", "ruleId", "", "consumerId", "consumerTypeVO", "Lcom/facebook/business/audience/consumer/vos/AudienceConsumerTypeVO;", "lastPublishTimestamp", "Ljava/time/Instant;", "audienceConsumerConfig", "Lcom/facebook/business/audience/vos/AudienceConsumerConfig;", "audienceConsumerPublisherConfig", "Lcom/facebook/business/audience/consumer/vos/AudienceConsumerPublisherConfig;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/audience/consumer/vos/AudienceConsumerTypeVO;Ljava/time/Instant;Lcom/facebook/business/audience/vos/AudienceConsumerConfig;Lcom/facebook/business/audience/consumer/vos/AudienceConsumerPublisherConfig;)V", "getAudienceConsumerConfig", "()Lcom/facebook/business/audience/vos/AudienceConsumerConfig;", "getAudienceConsumerPublisherConfig", "()Lcom/facebook/business/audience/consumer/vos/AudienceConsumerPublisherConfig;", "getConsumerId", "()Ljava/lang/String;", "getConsumerTypeVO", "()Lcom/facebook/business/audience/consumer/vos/AudienceConsumerTypeVO;", "getLastPublishTimestamp", "()Ljava/time/Instant;", "getRuleId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceConsumerPublishStatusVO {
    @NotNull
    private final String ruleId;
    @NotNull
    private final String consumerId;
    @Nullable
    private final AudienceConsumerTypeVO consumerTypeVO;
    @Nullable
    private final Instant lastPublishTimestamp;
    @Nullable
    private final AudienceConsumerConfig audienceConsumerConfig;
    @Nullable
    private final AudienceConsumerPublisherConfig audienceConsumerPublisherConfig;

    public AudienceConsumerPublishStatusVO(@NotNull String ruleId, @NotNull String consumerId, @Nullable AudienceConsumerTypeVO consumerTypeVO, @Nullable Instant lastPublishTimestamp, @Nullable AudienceConsumerConfig audienceConsumerConfig, @Nullable AudienceConsumerPublisherConfig audienceConsumerPublisherConfig) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        this.ruleId = ruleId;
        this.consumerId = consumerId;
        this.consumerTypeVO = consumerTypeVO;
        this.lastPublishTimestamp = lastPublishTimestamp;
        this.audienceConsumerConfig = audienceConsumerConfig;
        this.audienceConsumerPublisherConfig = audienceConsumerPublisherConfig;
    }

    @NotNull
    public final String getRuleId() {
        return this.ruleId;
    }

    @NotNull
    public final String getConsumerId() {
        return this.consumerId;
    }

    @Nullable
    public final AudienceConsumerTypeVO getConsumerTypeVO() {
        return this.consumerTypeVO;
    }

    @Nullable
    public final Instant getLastPublishTimestamp() {
        return this.lastPublishTimestamp;
    }

    @Nullable
    public final AudienceConsumerConfig getAudienceConsumerConfig() {
        return this.audienceConsumerConfig;
    }

    @Nullable
    public final AudienceConsumerPublisherConfig getAudienceConsumerPublisherConfig() {
        return this.audienceConsumerPublisherConfig;
    }

    @NotNull
    public final String component1() {
        return this.ruleId;
    }

    @NotNull
    public final String component2() {
        return this.consumerId;
    }

    @Nullable
    public final AudienceConsumerTypeVO component3() {
        return this.consumerTypeVO;
    }

    @Nullable
    public final Instant component4() {
        return this.lastPublishTimestamp;
    }

    @Nullable
    public final AudienceConsumerConfig component5() {
        return this.audienceConsumerConfig;
    }

    @Nullable
    public final AudienceConsumerPublisherConfig component6() {
        return this.audienceConsumerPublisherConfig;
    }

    @NotNull
    public final AudienceConsumerPublishStatusVO copy(@NotNull String ruleId, @NotNull String consumerId, @Nullable AudienceConsumerTypeVO consumerTypeVO, @Nullable Instant lastPublishTimestamp, @Nullable AudienceConsumerConfig audienceConsumerConfig, @Nullable AudienceConsumerPublisherConfig audienceConsumerPublisherConfig) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        return new AudienceConsumerPublishStatusVO(ruleId, consumerId, consumerTypeVO, lastPublishTimestamp, audienceConsumerConfig, audienceConsumerPublisherConfig);
    }

    public static /* synthetic */ AudienceConsumerPublishStatusVO copy$default(AudienceConsumerPublishStatusVO audienceConsumerPublishStatusVO, String string, String string2, AudienceConsumerTypeVO audienceConsumerTypeVO, Instant instant, AudienceConsumerConfig audienceConsumerConfig, AudienceConsumerPublisherConfig audienceConsumerPublisherConfig, int n, Object object) {
        if ((n & 1) != 0) {
            string = audienceConsumerPublishStatusVO.ruleId;
        }
        if ((n & 2) != 0) {
            string2 = audienceConsumerPublishStatusVO.consumerId;
        }
        if ((n & 4) != 0) {
            audienceConsumerTypeVO = audienceConsumerPublishStatusVO.consumerTypeVO;
        }
        if ((n & 8) != 0) {
            instant = audienceConsumerPublishStatusVO.lastPublishTimestamp;
        }
        if ((n & 0x10) != 0) {
            audienceConsumerConfig = audienceConsumerPublishStatusVO.audienceConsumerConfig;
        }
        if ((n & 0x20) != 0) {
            audienceConsumerPublisherConfig = audienceConsumerPublishStatusVO.audienceConsumerPublisherConfig;
        }
        return audienceConsumerPublishStatusVO.copy(string, string2, audienceConsumerTypeVO, instant, audienceConsumerConfig, audienceConsumerPublisherConfig);
    }

    @NotNull
    public String toString() {
        return "AudienceConsumerPublishStatusVO(ruleId=" + this.ruleId + ", consumerId=" + this.consumerId + ", consumerTypeVO=" + this.consumerTypeVO + ", lastPublishTimestamp=" + this.lastPublishTimestamp + ", audienceConsumerConfig=" + this.audienceConsumerConfig + ", audienceConsumerPublisherConfig=" + this.audienceConsumerPublisherConfig + ")";
    }

    public int hashCode() {
        int result = this.ruleId.hashCode();
        result = result * 31 + this.consumerId.hashCode();
        result = result * 31 + (this.consumerTypeVO == null ? 0 : this.consumerTypeVO.hashCode());
        result = result * 31 + (this.lastPublishTimestamp == null ? 0 : this.lastPublishTimestamp.hashCode());
        result = result * 31 + (this.audienceConsumerConfig == null ? 0 : this.audienceConsumerConfig.hashCode());
        result = result * 31 + (this.audienceConsumerPublisherConfig == null ? 0 : this.audienceConsumerPublisherConfig.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudienceConsumerPublishStatusVO)) {
            return false;
        }
        AudienceConsumerPublishStatusVO audienceConsumerPublishStatusVO = (AudienceConsumerPublishStatusVO)other;
        if (!Intrinsics.areEqual((Object)this.ruleId, (Object)audienceConsumerPublishStatusVO.ruleId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.consumerId, (Object)audienceConsumerPublishStatusVO.consumerId)) {
            return false;
        }
        if (this.consumerTypeVO != audienceConsumerPublishStatusVO.consumerTypeVO) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastPublishTimestamp, (Object)audienceConsumerPublishStatusVO.lastPublishTimestamp)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.audienceConsumerConfig, (Object)audienceConsumerPublishStatusVO.audienceConsumerConfig)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.audienceConsumerPublisherConfig, (Object)audienceConsumerPublishStatusVO.audienceConsumerPublisherConfig);
    }
}

