/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.consumer.dos;

import com.facebook.business.audience.consumer.vos.CustomPublisherStatusConfig;
import com.facebook.business.audience.vos.CustomAudienceConsumerConfig;
import com.facebook.business.audience.vos.MetaAudienceConsumerConfig;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\rH\u00c6\u0003JW\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u00c6\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010&\u001a\u00020'H\u00d6\u0001J\t\u0010(\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012\u00a8\u0006)"}, d2={"Lcom/facebook/business/audience/consumer/dos/AudienceConsumerPublishStatusDO;", "", "ruleId", "", "consumerId", "consumerType", "lastPublishTimestamp", "Ljava/time/Instant;", "customAudienceConsumerConfig", "Lcom/facebook/business/audience/vos/CustomAudienceConsumerConfig;", "metaAudienceConsumerConfig", "Lcom/facebook/business/audience/vos/MetaAudienceConsumerConfig;", "audienceConsumerPublisherConfig", "Lcom/facebook/business/audience/consumer/vos/CustomPublisherStatusConfig;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/Instant;Lcom/facebook/business/audience/vos/CustomAudienceConsumerConfig;Lcom/facebook/business/audience/vos/MetaAudienceConsumerConfig;Lcom/facebook/business/audience/consumer/vos/CustomPublisherStatusConfig;)V", "getAudienceConsumerPublisherConfig", "()Lcom/facebook/business/audience/consumer/vos/CustomPublisherStatusConfig;", "getConsumerId", "()Ljava/lang/String;", "getConsumerType", "getCustomAudienceConsumerConfig", "()Lcom/facebook/business/audience/vos/CustomAudienceConsumerConfig;", "getLastPublishTimestamp", "()Ljava/time/Instant;", "getMetaAudienceConsumerConfig", "()Lcom/facebook/business/audience/vos/MetaAudienceConsumerConfig;", "getRuleId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceConsumerPublishStatusDO {
    @NotNull
    private final String ruleId;
    @NotNull
    private final String consumerId;
    @NotNull
    private final String consumerType;
    @Nullable
    private final Instant lastPublishTimestamp;
    @Nullable
    private final CustomAudienceConsumerConfig customAudienceConsumerConfig;
    @Nullable
    private final MetaAudienceConsumerConfig metaAudienceConsumerConfig;
    @Nullable
    private final CustomPublisherStatusConfig audienceConsumerPublisherConfig;

    public AudienceConsumerPublishStatusDO(@NotNull String ruleId, @NotNull String consumerId, @NotNull String consumerType, @Nullable Instant lastPublishTimestamp, @Nullable CustomAudienceConsumerConfig customAudienceConsumerConfig, @Nullable MetaAudienceConsumerConfig metaAudienceConsumerConfig, @Nullable CustomPublisherStatusConfig audienceConsumerPublisherConfig) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        Intrinsics.checkNotNullParameter((Object)consumerType, (String)"consumerType");
        this.ruleId = ruleId;
        this.consumerId = consumerId;
        this.consumerType = consumerType;
        this.lastPublishTimestamp = lastPublishTimestamp;
        this.customAudienceConsumerConfig = customAudienceConsumerConfig;
        this.metaAudienceConsumerConfig = metaAudienceConsumerConfig;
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

    @NotNull
    public final String getConsumerType() {
        return this.consumerType;
    }

    @Nullable
    public final Instant getLastPublishTimestamp() {
        return this.lastPublishTimestamp;
    }

    @Nullable
    public final CustomAudienceConsumerConfig getCustomAudienceConsumerConfig() {
        return this.customAudienceConsumerConfig;
    }

    @Nullable
    public final MetaAudienceConsumerConfig getMetaAudienceConsumerConfig() {
        return this.metaAudienceConsumerConfig;
    }

    @Nullable
    public final CustomPublisherStatusConfig getAudienceConsumerPublisherConfig() {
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

    @NotNull
    public final String component3() {
        return this.consumerType;
    }

    @Nullable
    public final Instant component4() {
        return this.lastPublishTimestamp;
    }

    @Nullable
    public final CustomAudienceConsumerConfig component5() {
        return this.customAudienceConsumerConfig;
    }

    @Nullable
    public final MetaAudienceConsumerConfig component6() {
        return this.metaAudienceConsumerConfig;
    }

    @Nullable
    public final CustomPublisherStatusConfig component7() {
        return this.audienceConsumerPublisherConfig;
    }

    @NotNull
    public final AudienceConsumerPublishStatusDO copy(@NotNull String ruleId, @NotNull String consumerId, @NotNull String consumerType, @Nullable Instant lastPublishTimestamp, @Nullable CustomAudienceConsumerConfig customAudienceConsumerConfig, @Nullable MetaAudienceConsumerConfig metaAudienceConsumerConfig, @Nullable CustomPublisherStatusConfig audienceConsumerPublisherConfig) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        Intrinsics.checkNotNullParameter((Object)consumerType, (String)"consumerType");
        return new AudienceConsumerPublishStatusDO(ruleId, consumerId, consumerType, lastPublishTimestamp, customAudienceConsumerConfig, metaAudienceConsumerConfig, audienceConsumerPublisherConfig);
    }

    public static /* synthetic */ AudienceConsumerPublishStatusDO copy$default(AudienceConsumerPublishStatusDO audienceConsumerPublishStatusDO, String string, String string2, String string3, Instant instant, CustomAudienceConsumerConfig customAudienceConsumerConfig, MetaAudienceConsumerConfig metaAudienceConsumerConfig, CustomPublisherStatusConfig customPublisherStatusConfig, int n, Object object) {
        if ((n & 1) != 0) {
            string = audienceConsumerPublishStatusDO.ruleId;
        }
        if ((n & 2) != 0) {
            string2 = audienceConsumerPublishStatusDO.consumerId;
        }
        if ((n & 4) != 0) {
            string3 = audienceConsumerPublishStatusDO.consumerType;
        }
        if ((n & 8) != 0) {
            instant = audienceConsumerPublishStatusDO.lastPublishTimestamp;
        }
        if ((n & 0x10) != 0) {
            customAudienceConsumerConfig = audienceConsumerPublishStatusDO.customAudienceConsumerConfig;
        }
        if ((n & 0x20) != 0) {
            metaAudienceConsumerConfig = audienceConsumerPublishStatusDO.metaAudienceConsumerConfig;
        }
        if ((n & 0x40) != 0) {
            customPublisherStatusConfig = audienceConsumerPublishStatusDO.audienceConsumerPublisherConfig;
        }
        return audienceConsumerPublishStatusDO.copy(string, string2, string3, instant, customAudienceConsumerConfig, metaAudienceConsumerConfig, customPublisherStatusConfig);
    }

    @NotNull
    public String toString() {
        return "AudienceConsumerPublishStatusDO(ruleId=" + this.ruleId + ", consumerId=" + this.consumerId + ", consumerType=" + this.consumerType + ", lastPublishTimestamp=" + this.lastPublishTimestamp + ", customAudienceConsumerConfig=" + this.customAudienceConsumerConfig + ", metaAudienceConsumerConfig=" + this.metaAudienceConsumerConfig + ", audienceConsumerPublisherConfig=" + this.audienceConsumerPublisherConfig + ")";
    }

    public int hashCode() {
        int result = this.ruleId.hashCode();
        result = result * 31 + this.consumerId.hashCode();
        result = result * 31 + this.consumerType.hashCode();
        result = result * 31 + (this.lastPublishTimestamp == null ? 0 : this.lastPublishTimestamp.hashCode());
        result = result * 31 + (this.customAudienceConsumerConfig == null ? 0 : this.customAudienceConsumerConfig.hashCode());
        result = result * 31 + (this.metaAudienceConsumerConfig == null ? 0 : this.metaAudienceConsumerConfig.hashCode());
        result = result * 31 + (this.audienceConsumerPublisherConfig == null ? 0 : this.audienceConsumerPublisherConfig.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudienceConsumerPublishStatusDO)) {
            return false;
        }
        AudienceConsumerPublishStatusDO audienceConsumerPublishStatusDO = (AudienceConsumerPublishStatusDO)other;
        if (!Intrinsics.areEqual((Object)this.ruleId, (Object)audienceConsumerPublishStatusDO.ruleId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.consumerId, (Object)audienceConsumerPublishStatusDO.consumerId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.consumerType, (Object)audienceConsumerPublishStatusDO.consumerType)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastPublishTimestamp, (Object)audienceConsumerPublishStatusDO.lastPublishTimestamp)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.customAudienceConsumerConfig, (Object)audienceConsumerPublishStatusDO.customAudienceConsumerConfig)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.metaAudienceConsumerConfig, (Object)audienceConsumerPublishStatusDO.metaAudienceConsumerConfig)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.audienceConsumerPublisherConfig, (Object)audienceConsumerPublishStatusDO.audienceConsumerPublisherConfig);
    }
}

