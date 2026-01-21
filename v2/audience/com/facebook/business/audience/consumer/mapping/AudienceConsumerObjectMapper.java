/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.consumer.mapping;

import com.facebook.business.audience.consumer.dos.AudienceConsumerDO;
import com.facebook.business.audience.consumer.dos.AudienceConsumerPublishStatusDO;
import com.facebook.business.audience.consumer.vos.AudienceConsumerPublishStatusVO;
import com.facebook.business.audience.consumer.vos.AudienceConsumerTypeVO;
import com.facebook.business.audience.consumer.vos.AudienceConsumerVO;
import com.facebook.business.audience.consumer.vos.CustomPublisherStatusConfig;
import com.facebook.business.audience.vos.AudienceConsumerConfig;
import com.facebook.business.audience.vos.CustomAudienceConsumerConfig;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u000b\u00a8\u0006\f"}, d2={"Lcom/facebook/business/audience/consumer/mapping/AudienceConsumerObjectMapper;", "", "()V", "fromPersistenceEntity", "Lcom/facebook/business/audience/consumer/vos/AudienceConsumerVO;", "from", "Lcom/facebook/business/audience/consumer/dos/AudienceConsumerDO;", "fromPersistenceEntityList", "", "fromPublishStatusPersistenceEntity", "Lcom/facebook/business/audience/consumer/vos/AudienceConsumerPublishStatusVO;", "Lcom/facebook/business/audience/consumer/dos/AudienceConsumerPublishStatusDO;", "signals.cloudbridge.v2.audience.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceConsumerObjectMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceConsumerObjectMapper.kt\ncom/facebook/business/audience/consumer/mapping/AudienceConsumerObjectMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,47:1\n1557#2:48\n1628#2,3:49\n*S KotlinDebug\n*F\n+ 1 AudienceConsumerObjectMapper.kt\ncom/facebook/business/audience/consumer/mapping/AudienceConsumerObjectMapper\n*L\n29#1:48\n29#1:49,3\n*E\n"})
public final class AudienceConsumerObjectMapper {
    @Inject
    public AudienceConsumerObjectMapper() {
    }

    @NotNull
    public final AudienceConsumerVO fromPersistenceEntity(@NotNull AudienceConsumerDO from) {
        Intrinsics.checkNotNullParameter((Object)from, (String)"from");
        CharSequence charSequence = from.getId();
        if (charSequence == null || StringsKt.isBlank((CharSequence)charSequence)) {
            throw new IllegalArgumentException("No ID for the consumer");
        }
        return new AudienceConsumerVO(from.getId(), from.getName(), from.getTenantId(), from.getRuleIds(), AudienceConsumerTypeVO.valueOf(from.getConsumerType()));
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final List<AudienceConsumerVO> fromPersistenceEntityList(@NotNull List<AudienceConsumerDO> from) {
        void $this$mapTo$iv$iv;
        Intrinsics.checkNotNullParameter(from, (String)"from");
        Iterable $this$map$iv = from;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            AudienceConsumerDO audienceConsumerDO = (AudienceConsumerDO)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.fromPersistenceEntity((AudienceConsumerDO)it));
        }
        return (List)destination$iv$iv;
    }

    @NotNull
    public final AudienceConsumerPublishStatusVO fromPublishStatusPersistenceEntity(@NotNull AudienceConsumerPublishStatusDO from) {
        Intrinsics.checkNotNullParameter((Object)from, (String)"from");
        CustomAudienceConsumerConfig customAudienceConsumerConfig = from.getCustomAudienceConsumerConfig();
        AudienceConsumerConfig audienceConsumerConfig = customAudienceConsumerConfig != null ? (AudienceConsumerConfig)customAudienceConsumerConfig : (AudienceConsumerConfig)from.getMetaAudienceConsumerConfig();
        String string = from.getRuleId();
        String string2 = from.getConsumerId();
        Instant instant = from.getLastPublishTimestamp();
        AudienceConsumerTypeVO audienceConsumerTypeVO = AudienceConsumerTypeVO.valueOf(from.getConsumerType());
        CustomPublisherStatusConfig customPublisherStatusConfig = from.getAudienceConsumerPublisherConfig();
        return new AudienceConsumerPublishStatusVO(string, string2, audienceConsumerTypeVO, instant, audienceConsumerConfig, customPublisherStatusConfig);
    }
}

