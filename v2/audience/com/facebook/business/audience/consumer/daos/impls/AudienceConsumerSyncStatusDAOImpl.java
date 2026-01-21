/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.AudienceBaseAccessPatterns$Entry
 *  com.facebook.business.cloudbridge.config.access.AudienceConsumerSyncStatus
 *  com.facebook.business.cloudbridge.config.access.AudienceConsumerSyncStatusAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.AudienceConsumerSyncStatusKey
 *  com.facebook.business.cloudbridge.config.access.ConfigKey
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.consumer.daos.impls;

import com.facebook.business.audience.consumer.daos.interfaces.AudienceConsumerSyncStatusDAO;
import com.facebook.business.audience.consumer.dos.AudienceRuleSyncStatusDO;
import com.facebook.business.cloudbridge.config.access.AudienceBaseAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AudienceConsumerSyncStatus;
import com.facebook.business.cloudbridge.config.access.AudienceConsumerSyncStatusAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AudienceConsumerSyncStatusKey;
import com.facebook.business.cloudbridge.config.access.ConfigKey;
import com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject;
import java.time.Instant;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/audience/consumer/daos/impls/AudienceConsumerSyncStatusDAOImpl;", "Lcom/facebook/business/audience/consumer/daos/interfaces/AudienceConsumerSyncStatusDAO;", "accessPatterns", "Lcom/facebook/business/cloudbridge/config/access/AudienceConsumerSyncStatusAccessPatterns;", "(Lcom/facebook/business/cloudbridge/config/access/AudienceConsumerSyncStatusAccessPatterns;)V", "getById", "Lcom/facebook/business/audience/consumer/dos/AudienceRuleSyncStatusDO;", "ruleId", "", "consumerId", "remove", "", "saveOrUpdate", "audienceRuleSyncStatusDO", "Companion", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceConsumerSyncStatusDAOImpl
implements AudienceConsumerSyncStatusDAO {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AudienceConsumerSyncStatusAccessPatterns accessPatterns;

    @Inject
    public AudienceConsumerSyncStatusDAOImpl(@NotNull AudienceConsumerSyncStatusAccessPatterns accessPatterns) {
        Intrinsics.checkNotNullParameter((Object)accessPatterns, (String)"accessPatterns");
        this.accessPatterns = accessPatterns;
    }

    @Override
    @NotNull
    public AudienceRuleSyncStatusDO saveOrUpdate(@NotNull AudienceRuleSyncStatusDO audienceRuleSyncStatusDO) {
        Intrinsics.checkNotNullParameter((Object)audienceRuleSyncStatusDO, (String)"audienceRuleSyncStatusDO");
        AudienceBaseAccessPatterns.Entry<AudienceConsumerSyncStatusKey, AudienceConsumerSyncStatus> entry = Companion.convertDOToEntry(audienceRuleSyncStatusDO);
        return Companion.convertEntryToDO((AudienceBaseAccessPatterns.Entry<AudienceConsumerSyncStatusKey, AudienceConsumerSyncStatus>)this.accessPatterns.save((ConfigKey)entry.getKey(), (BaseConfigObject)entry.getData()));
    }

    @Override
    @Nullable
    public AudienceRuleSyncStatusDO getById(@NotNull String ruleId, @NotNull String consumerId) {
        AudienceRuleSyncStatusDO audienceRuleSyncStatusDO;
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        AudienceBaseAccessPatterns.Entry entry = this.accessPatterns.get((ConfigKey)new AudienceConsumerSyncStatusKey(consumerId, ruleId));
        if (entry != null) {
            AudienceBaseAccessPatterns.Entry it = entry;
            boolean bl = false;
            audienceRuleSyncStatusDO = Companion.convertEntryToDO((AudienceBaseAccessPatterns.Entry<AudienceConsumerSyncStatusKey, AudienceConsumerSyncStatus>)it);
        } else {
            audienceRuleSyncStatusDO = null;
        }
        return audienceRuleSyncStatusDO;
    }

    @Override
    public void remove(@NotNull String ruleId, @NotNull String consumerId) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        this.accessPatterns.delete((ConfigKey)new AudienceConsumerSyncStatusKey(consumerId, ruleId));
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00072\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\n\u001a\u00020\t2\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007\u00a8\u0006\f"}, d2={"Lcom/facebook/business/audience/consumer/daos/impls/AudienceConsumerSyncStatusDAOImpl$Companion;", "", "()V", "convertDOToEntry", "Lcom/facebook/business/cloudbridge/config/access/AudienceBaseAccessPatterns$Entry;", "Lcom/facebook/business/cloudbridge/config/access/AudienceConsumerSyncStatusKey;", "Lcom/facebook/business/cloudbridge/config/access/AudienceConsumerSyncStatus;", "Lcom/facebook/business/cloudbridge/config/access/AudienceConsumerSyncStatusEntry;", "status", "Lcom/facebook/business/audience/consumer/dos/AudienceRuleSyncStatusDO;", "convertEntryToDO", "entry", "signals.cloudbridge.v2.audience.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final AudienceRuleSyncStatusDO convertEntryToDO(@NotNull AudienceBaseAccessPatterns.Entry<AudienceConsumerSyncStatusKey, AudienceConsumerSyncStatus> entry) {
            Intrinsics.checkNotNullParameter(entry, (String)"entry");
            String string = ((AudienceConsumerSyncStatusKey)entry.getKey()).getConsumerId();
            String string2 = ((AudienceConsumerSyncStatusKey)entry.getKey()).getRuleId();
            Instant instant = ((AudienceConsumerSyncStatus)entry.getData()).getLastSyncTimestamp();
            Instant instant2 = ((AudienceConsumerSyncStatus)entry.getData()).getBatchStartTimeStamp();
            Instant instant3 = ((AudienceConsumerSyncStatus)entry.getData()).getBatchEndTimeStamp();
            String string3 = ((AudienceConsumerSyncStatus)entry.getData()).getPageToken();
            String string4 = ((AudienceConsumerSyncStatus)entry.getData()).getLastPageToken();
            long l = ((AudienceConsumerSyncStatus)entry.getData()).getPageSize();
            String string5 = ((AudienceConsumerSyncStatus)entry.getData()).getJobStatus();
            return new AudienceRuleSyncStatusDO(string2, string, instant, instant2, instant3, string3, string4, l, string5);
        }

        @NotNull
        public final AudienceBaseAccessPatterns.Entry<AudienceConsumerSyncStatusKey, AudienceConsumerSyncStatus> convertDOToEntry(@NotNull AudienceRuleSyncStatusDO status) {
            Intrinsics.checkNotNullParameter((Object)status, (String)"status");
            return new AudienceBaseAccessPatterns.Entry((Object)new AudienceConsumerSyncStatusKey(status.getConsumerId(), status.getRuleId()), (Object)new AudienceConsumerSyncStatus(status.getLastSyncTimestamp(), status.getBatchStartTimeStamp(), status.getBatchEndTimeStamp(), status.getPageToken(), status.getLastPageToken(), status.getPageSize(), status.getJobStatus()));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

