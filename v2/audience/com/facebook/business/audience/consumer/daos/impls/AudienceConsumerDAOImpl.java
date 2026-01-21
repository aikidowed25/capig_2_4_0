/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.AudienceBaseAccessPatterns$Entry
 *  com.facebook.business.cloudbridge.config.access.AudienceConsumer
 *  com.facebook.business.cloudbridge.config.access.AudienceConsumerAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.AudienceConsumerKey
 *  com.facebook.business.cloudbridge.config.access.ConfigKey
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.consumer.daos.impls;

import com.facebook.business.audience.consumer.daos.interfaces.AudienceConsumerDAO;
import com.facebook.business.audience.consumer.dos.AudienceConsumerDO;
import com.facebook.business.cloudbridge.config.access.AudienceBaseAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AudienceConsumer;
import com.facebook.business.cloudbridge.config.access.AudienceConsumerAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AudienceConsumerKey;
import com.facebook.business.cloudbridge.config.access.ConfigKey;
import com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010\u0011\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/audience/consumer/daos/impls/AudienceConsumerDAOImpl;", "Lcom/facebook/business/audience/consumer/daos/interfaces/AudienceConsumerDAO;", "accessPatterns", "Lcom/facebook/business/cloudbridge/config/access/AudienceConsumerAccessPatterns;", "(Lcom/facebook/business/cloudbridge/config/access/AudienceConsumerAccessPatterns;)V", "createOrUpdate", "Lcom/facebook/business/audience/consumer/dos/AudienceConsumerDO;", "audienceConsumerDO", "delete", "", "consumerId", "", "exist", "", "getById", "getByTenantId", "", "tenantId", "Companion", "signals.cloudbridge.v2.audience.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceConsumerDAOImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceConsumerDAOImpl.kt\ncom/facebook/business/audience/consumer/daos/impls/AudienceConsumerDAOImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n1#2:59\n1557#3:60\n1628#3,3:61\n*S KotlinDebug\n*F\n+ 1 AudienceConsumerDAOImpl.kt\ncom/facebook/business/audience/consumer/daos/impls/AudienceConsumerDAOImpl\n*L\n51#1:60\n51#1:61,3\n*E\n"})
public final class AudienceConsumerDAOImpl
implements AudienceConsumerDAO {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AudienceConsumerAccessPatterns accessPatterns;

    @Inject
    public AudienceConsumerDAOImpl(@NotNull AudienceConsumerAccessPatterns accessPatterns) {
        Intrinsics.checkNotNullParameter((Object)accessPatterns, (String)"accessPatterns");
        this.accessPatterns = accessPatterns;
    }

    @Override
    @NotNull
    public AudienceConsumerDO createOrUpdate(@NotNull AudienceConsumerDO audienceConsumerDO) {
        Intrinsics.checkNotNullParameter((Object)audienceConsumerDO, (String)"audienceConsumerDO");
        AudienceBaseAccessPatterns.Entry<AudienceConsumerKey, AudienceConsumer> entry = Companion.convertDOToEntry(audienceConsumerDO);
        return Companion.convertEntryToDO((AudienceBaseAccessPatterns.Entry<AudienceConsumerKey, AudienceConsumer>)this.accessPatterns.save((ConfigKey)entry.getKey(), (BaseConfigObject)entry.getData()));
    }

    @Override
    public void delete(@NotNull String consumerId) {
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        this.accessPatterns.delete((ConfigKey)new AudienceConsumerKey(consumerId));
    }

    @Override
    @Nullable
    public AudienceConsumerDO getById(@NotNull String consumerId) {
        AudienceConsumerDO audienceConsumerDO;
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        AudienceBaseAccessPatterns.Entry entry = this.accessPatterns.get((ConfigKey)new AudienceConsumerKey(consumerId));
        if (entry != null) {
            AudienceBaseAccessPatterns.Entry it = entry;
            boolean bl = false;
            audienceConsumerDO = Companion.convertEntryToDO((AudienceBaseAccessPatterns.Entry<AudienceConsumerKey, AudienceConsumer>)it);
        } else {
            audienceConsumerDO = null;
        }
        return audienceConsumerDO;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    @NotNull
    public List<AudienceConsumerDO> getByTenantId(@NotNull String tenantId) {
        void $this$mapTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Iterable $this$map$iv = this.accessPatterns.getByTenant(tenantId);
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            AudienceBaseAccessPatterns.Entry entry = (AudienceBaseAccessPatterns.Entry)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(Companion.convertEntryToDO((AudienceBaseAccessPatterns.Entry<AudienceConsumerKey, AudienceConsumer>)it));
        }
        return (List)destination$iv$iv;
    }

    @Override
    public boolean exist(@NotNull String consumerId) {
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        return this.accessPatterns.get((ConfigKey)new AudienceConsumerKey(consumerId)) != null;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00072\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\n\u001a\u00020\t2\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007\u00a8\u0006\f"}, d2={"Lcom/facebook/business/audience/consumer/daos/impls/AudienceConsumerDAOImpl$Companion;", "", "()V", "convertDOToEntry", "Lcom/facebook/business/cloudbridge/config/access/AudienceBaseAccessPatterns$Entry;", "Lcom/facebook/business/cloudbridge/config/access/AudienceConsumerKey;", "Lcom/facebook/business/cloudbridge/config/access/AudienceConsumer;", "Lcom/facebook/business/cloudbridge/config/access/AudienceConsumerEntry;", "consumer", "Lcom/facebook/business/audience/consumer/dos/AudienceConsumerDO;", "convertEntryToDO", "entry", "signals.cloudbridge.v2.audience.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final AudienceConsumerDO convertEntryToDO(@NotNull AudienceBaseAccessPatterns.Entry<AudienceConsumerKey, AudienceConsumer> entry) {
            Intrinsics.checkNotNullParameter(entry, (String)"entry");
            return new AudienceConsumerDO(((AudienceConsumerKey)entry.getKey()).getConsumerId(), ((AudienceConsumer)entry.getData()).getName(), ((AudienceConsumerKey)entry.getKey()).tenantId(), ((AudienceConsumer)entry.getData()).getRuleIds(), ((AudienceConsumer)entry.getData()).getConsumerType());
        }

        @NotNull
        public final AudienceBaseAccessPatterns.Entry<AudienceConsumerKey, AudienceConsumer> convertDOToEntry(@NotNull AudienceConsumerDO consumer) {
            Intrinsics.checkNotNullParameter((Object)consumer, (String)"consumer");
            String string = consumer.getId();
            if (string == null) {
                string = AudienceConsumerKey.Companion.createId(consumer.getTenantId());
            }
            String consumerId = string;
            return new AudienceBaseAccessPatterns.Entry((Object)new AudienceConsumerKey(consumerId), (Object)new AudienceConsumer(null, consumer.getRuleIds(), consumer.getConsumerType(), 1, null));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

