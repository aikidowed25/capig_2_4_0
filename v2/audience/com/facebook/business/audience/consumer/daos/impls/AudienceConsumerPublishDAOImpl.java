/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.AudienceBaseAccessPatterns$Entry
 *  com.facebook.business.cloudbridge.config.access.AudienceConsumerPublishStatus
 *  com.facebook.business.cloudbridge.config.access.AudienceConsumerPublishStatusAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.AudienceConsumerPublishStatusKey
 *  com.facebook.business.cloudbridge.config.access.AudiencePublisherStatusConfig
 *  com.facebook.business.cloudbridge.config.access.ConfigKey
 *  com.facebook.business.cloudbridge.config.access.CustomConsumerConfig
 *  com.facebook.business.cloudbridge.config.access.MetaConsumerConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AuthType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject
 *  io.vertx.core.http.HttpMethod
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.consumer.daos.impls;

import com.facebook.business.audience.consumer.daos.interfaces.AudienceConsumerPublishDAO;
import com.facebook.business.audience.consumer.dos.AudienceConsumerPublishStatusDO;
import com.facebook.business.audience.consumer.vos.CustomPublisherStatusConfig;
import com.facebook.business.audience.vos.CustomAudienceConsumerConfig;
import com.facebook.business.audience.vos.MetaAudienceConsumerConfig;
import com.facebook.business.cloudbridge.config.access.AudienceBaseAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AudienceConsumerPublishStatus;
import com.facebook.business.cloudbridge.config.access.AudienceConsumerPublishStatusAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AudienceConsumerPublishStatusKey;
import com.facebook.business.cloudbridge.config.access.AudiencePublisherStatusConfig;
import com.facebook.business.cloudbridge.config.access.ConfigKey;
import com.facebook.business.cloudbridge.config.access.CustomConsumerConfig;
import com.facebook.business.cloudbridge.config.access.MetaConsumerConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AuthType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject;
import io.vertx.core.http.HttpMethod;
import java.time.Instant;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/audience/consumer/daos/impls/AudienceConsumerPublishDAOImpl;", "Lcom/facebook/business/audience/consumer/daos/interfaces/AudienceConsumerPublishDAO;", "accessPatterns", "Lcom/facebook/business/cloudbridge/config/access/AudienceConsumerPublishStatusAccessPatterns;", "(Lcom/facebook/business/cloudbridge/config/access/AudienceConsumerPublishStatusAccessPatterns;)V", "getById", "Lcom/facebook/business/audience/consumer/dos/AudienceConsumerPublishStatusDO;", "ruleId", "", "consumerId", "remove", "", "saveOrUpdate", "audienceConsumerPublishStatusDO", "Companion", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceConsumerPublishDAOImpl
implements AudienceConsumerPublishDAO {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AudienceConsumerPublishStatusAccessPatterns accessPatterns;

    @Inject
    public AudienceConsumerPublishDAOImpl(@NotNull AudienceConsumerPublishStatusAccessPatterns accessPatterns) {
        Intrinsics.checkNotNullParameter((Object)accessPatterns, (String)"accessPatterns");
        this.accessPatterns = accessPatterns;
    }

    @Override
    @NotNull
    public AudienceConsumerPublishStatusDO saveOrUpdate(@NotNull AudienceConsumerPublishStatusDO audienceConsumerPublishStatusDO) {
        Intrinsics.checkNotNullParameter((Object)audienceConsumerPublishStatusDO, (String)"audienceConsumerPublishStatusDO");
        AudienceBaseAccessPatterns.Entry<AudienceConsumerPublishStatusKey, AudienceConsumerPublishStatus> entry = Companion.convertDOToEntry(audienceConsumerPublishStatusDO);
        return Companion.convertEntryToDO((AudienceBaseAccessPatterns.Entry<AudienceConsumerPublishStatusKey, AudienceConsumerPublishStatus>)this.accessPatterns.save((ConfigKey)entry.getKey(), (BaseConfigObject)entry.getData()));
    }

    @Override
    @Nullable
    public AudienceConsumerPublishStatusDO getById(@NotNull String ruleId, @NotNull String consumerId) {
        AudienceConsumerPublishStatusDO audienceConsumerPublishStatusDO;
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        AudienceBaseAccessPatterns.Entry entry = this.accessPatterns.get((ConfigKey)new AudienceConsumerPublishStatusKey(consumerId, ruleId));
        if (entry != null) {
            AudienceBaseAccessPatterns.Entry it = entry;
            boolean bl = false;
            audienceConsumerPublishStatusDO = Companion.convertEntryToDO((AudienceBaseAccessPatterns.Entry<AudienceConsumerPublishStatusKey, AudienceConsumerPublishStatus>)it);
        } else {
            audienceConsumerPublishStatusDO = null;
        }
        return audienceConsumerPublishStatusDO;
    }

    @Override
    public void remove(@NotNull String ruleId, @NotNull String consumerId) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        this.accessPatterns.delete((ConfigKey)new AudienceConsumerPublishStatusKey(consumerId, ruleId));
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00072\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\n\u001a\u00020\t2\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007\u00a8\u0006\f"}, d2={"Lcom/facebook/business/audience/consumer/daos/impls/AudienceConsumerPublishDAOImpl$Companion;", "", "()V", "convertDOToEntry", "Lcom/facebook/business/cloudbridge/config/access/AudienceBaseAccessPatterns$Entry;", "Lcom/facebook/business/cloudbridge/config/access/AudienceConsumerPublishStatusKey;", "Lcom/facebook/business/cloudbridge/config/access/AudienceConsumerPublishStatus;", "Lcom/facebook/business/cloudbridge/config/access/AudienceConsumerPublishStatusEntry;", "status", "Lcom/facebook/business/audience/consumer/dos/AudienceConsumerPublishStatusDO;", "convertEntryToDO", "entry", "signals.cloudbridge.v2.audience.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final AudienceConsumerPublishStatusDO convertEntryToDO(@NotNull AudienceBaseAccessPatterns.Entry<AudienceConsumerPublishStatusKey, AudienceConsumerPublishStatus> entry) {
            CustomPublisherStatusConfig customPublisherStatusConfig;
            MetaAudienceConsumerConfig metaAudienceConsumerConfig;
            CustomAudienceConsumerConfig customAudienceConsumerConfig;
            Intrinsics.checkNotNullParameter(entry, (String)"entry");
            String consumerType = ((AudienceConsumerPublishStatus)entry.getData()).getConsumerType();
            if (((AudienceConsumerPublishStatus)entry.getData()).getCustomAudienceConsumerConfig() != null) {
                CustomConsumerConfig customConsumerConfig = ((AudienceConsumerPublishStatus)entry.getData()).getCustomAudienceConsumerConfig();
                Intrinsics.checkNotNull((Object)customConsumerConfig);
                String string = customConsumerConfig.getAddUserUrl();
                CustomConsumerConfig customConsumerConfig2 = ((AudienceConsumerPublishStatus)entry.getData()).getCustomAudienceConsumerConfig();
                Intrinsics.checkNotNull((Object)customConsumerConfig2);
                HttpMethod httpMethod = HttpMethod.valueOf((String)customConsumerConfig2.getAddUserHttpMethod());
                Intrinsics.checkNotNullExpressionValue((Object)httpMethod, (String)"valueOf(...)");
                CustomConsumerConfig customConsumerConfig3 = ((AudienceConsumerPublishStatus)entry.getData()).getCustomAudienceConsumerConfig();
                Intrinsics.checkNotNull((Object)customConsumerConfig3);
                String string2 = customConsumerConfig3.getDeleteUserUrl();
                CustomConsumerConfig customConsumerConfig4 = ((AudienceConsumerPublishStatus)entry.getData()).getCustomAudienceConsumerConfig();
                Intrinsics.checkNotNull((Object)customConsumerConfig4);
                HttpMethod httpMethod2 = HttpMethod.valueOf((String)customConsumerConfig4.getDeleteUserHttpMethod());
                Intrinsics.checkNotNullExpressionValue((Object)httpMethod2, (String)"valueOf(...)");
                CustomConsumerConfig customConsumerConfig5 = ((AudienceConsumerPublishStatus)entry.getData()).getCustomAudienceConsumerConfig();
                Intrinsics.checkNotNull((Object)customConsumerConfig5);
                String string3 = customConsumerConfig5.getAddUserSchema();
                CustomConsumerConfig customConsumerConfig6 = ((AudienceConsumerPublishStatus)entry.getData()).getCustomAudienceConsumerConfig();
                Intrinsics.checkNotNull((Object)customConsumerConfig6);
                String string4 = customConsumerConfig6.getDeleteUserSchema();
                CustomConsumerConfig customConsumerConfig7 = ((AudienceConsumerPublishStatus)entry.getData()).getCustomAudienceConsumerConfig();
                Intrinsics.checkNotNull((Object)customConsumerConfig7);
                AuthType authType = AuthType.valueOf((String)customConsumerConfig7.getAuthType());
                CustomConsumerConfig customConsumerConfig8 = ((AudienceConsumerPublishStatus)entry.getData()).getCustomAudienceConsumerConfig();
                Intrinsics.checkNotNull((Object)customConsumerConfig8);
                v15 = new CustomAudienceConsumerConfig(string, httpMethod, string2, httpMethod2, string3, string4, authType, customConsumerConfig8.getAuthConfig());
            } else {
                v15 = customAudienceConsumerConfig = null;
            }
            if (((AudienceConsumerPublishStatus)entry.getData()).getMetaAudienceConsumerConfig() != null) {
                MetaConsumerConfig metaConsumerConfig = ((AudienceConsumerPublishStatus)entry.getData()).getMetaAudienceConsumerConfig();
                Intrinsics.checkNotNull((Object)metaConsumerConfig);
                String string = metaConsumerConfig.getAccessToken();
                MetaConsumerConfig metaConsumerConfig2 = ((AudienceConsumerPublishStatus)entry.getData()).getMetaAudienceConsumerConfig();
                Intrinsics.checkNotNull((Object)metaConsumerConfig2);
                String string5 = metaConsumerConfig2.getAdAccountId();
                MetaConsumerConfig metaConsumerConfig3 = ((AudienceConsumerPublishStatus)entry.getData()).getMetaAudienceConsumerConfig();
                Intrinsics.checkNotNull((Object)metaConsumerConfig3);
                v21 = new MetaAudienceConsumerConfig(string, string5, metaConsumerConfig3.getCustomAudienceId());
            } else {
                v21 = metaAudienceConsumerConfig = null;
            }
            if (((AudienceConsumerPublishStatus)entry.getData()).getAudiencePublisherStatusConfig() != null) {
                AudiencePublisherStatusConfig audiencePublisherStatusConfig = ((AudienceConsumerPublishStatus)entry.getData()).getAudiencePublisherStatusConfig();
                AudiencePublisherStatusConfig audiencePublisherStatusConfig2 = ((AudienceConsumerPublishStatus)entry.getData()).getAudiencePublisherStatusConfig();
                AudiencePublisherStatusConfig audiencePublisherStatusConfig3 = ((AudienceConsumerPublishStatus)entry.getData()).getAudiencePublisherStatusConfig();
                customPublisherStatusConfig = new CustomPublisherStatusConfig(audiencePublisherStatusConfig != null ? audiencePublisherStatusConfig.getSessionId() : null, audiencePublisherStatusConfig2 != null ? audiencePublisherStatusConfig2.getBatchSeq() : null, audiencePublisherStatusConfig3 != null ? audiencePublisherStatusConfig3.getLastBatchFlag() : null, null, 8, null);
            } else {
                customPublisherStatusConfig = null;
            }
            CustomPublisherStatusConfig audienceConsumerPublisherConfig = customPublisherStatusConfig;
            String string = ((AudienceConsumerPublishStatusKey)entry.getKey()).getConsumerId();
            String string6 = ((AudienceConsumerPublishStatusKey)entry.getKey()).getRuleId();
            Instant instant = ((AudienceConsumerPublishStatus)entry.getData()).getLastPublishTimestamp();
            return new AudienceConsumerPublishStatusDO(string6, string, consumerType, instant, customAudienceConsumerConfig, metaAudienceConsumerConfig, audienceConsumerPublisherConfig);
        }

        @NotNull
        public final AudienceBaseAccessPatterns.Entry<AudienceConsumerPublishStatusKey, AudienceConsumerPublishStatus> convertDOToEntry(@NotNull AudienceConsumerPublishStatusDO status) {
            CustomConsumerConfig customConsumerConfig;
            Intrinsics.checkNotNullParameter((Object)status, (String)"status");
            if (status.getCustomAudienceConsumerConfig() != null) {
                String string = status.getCustomAudienceConsumerConfig().getAddUserUrl();
                String string2 = status.getCustomAudienceConsumerConfig().getAddUserHttpMethod().toString();
                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toString(...)");
                String string3 = status.getCustomAudienceConsumerConfig().getDeleteUserUrl();
                String string4 = status.getCustomAudienceConsumerConfig().getDeleteUserHttpMethod().toString();
                Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"toString(...)");
                customConsumerConfig = new CustomConsumerConfig(string, string2, string3, string4, status.getCustomAudienceConsumerConfig().getAddUserSchema(), status.getCustomAudienceConsumerConfig().getAddUserSchema(), status.getCustomAudienceConsumerConfig().getAuthType().toString(), status.getCustomAudienceConsumerConfig().getAuthConfig());
            } else {
                customConsumerConfig = null;
            }
            CustomConsumerConfig customAudienceConsumerConfig = customConsumerConfig;
            MetaConsumerConfig metaAudienceConsumerConfig = status.getMetaAudienceConsumerConfig() != null ? new MetaConsumerConfig(status.getMetaAudienceConsumerConfig().getAccessToken(), status.getMetaAudienceConsumerConfig().getAdAccountId(), status.getMetaAudienceConsumerConfig().getCustomAudienceId()) : null;
            AudiencePublisherStatusConfig audiencePublisherStatusConfig = status.getAudienceConsumerPublisherConfig() != null ? new AudiencePublisherStatusConfig(status.getAudienceConsumerPublisherConfig().getSessionId(), status.getAudienceConsumerPublisherConfig().getBatchSeq(), status.getAudienceConsumerPublisherConfig().getLastBatchFlag()) : null;
            return new AudienceBaseAccessPatterns.Entry((Object)new AudienceConsumerPublishStatusKey(status.getConsumerId(), status.getRuleId()), (Object)new AudienceConsumerPublishStatus(status.getConsumerType(), status.getLastPublishTimestamp(), customAudienceConsumerConfig, metaAudienceConsumerConfig, audiencePublisherStatusConfig));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

