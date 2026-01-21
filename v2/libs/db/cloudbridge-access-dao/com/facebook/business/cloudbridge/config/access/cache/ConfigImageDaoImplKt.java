/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.DataDestinationConfigKey
 *  com.facebook.business.cloudbridge.config.access.DataSourceConfigKey
 *  com.facebook.business.cloudbridge.config.access.PipelineConfigKey
 *  com.facebook.business.cloudbridge.dao.cache.ConfigImage
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  io.vertx.core.json.Json
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.facebook.business.cloudbridge.config.access.cache;

import com.facebook.business.cloudbridge.config.access.DataDestinationConfigKey;
import com.facebook.business.cloudbridge.config.access.DataSourceConfigKey;
import com.facebook.business.cloudbridge.config.access.PipelineConfigKey;
import com.facebook.business.cloudbridge.dao.cache.ConfigImage;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import io.vertx.core.json.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a$\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002\u001a&\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002\u001a\u001c\u0010\b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a8\u0006\t"}, d2={"addOrUpdateConfigEntry", "", "Lcom/facebook/business/cloudbridge/dao/cache/ConfigImage;", "pk", "", "sk", "jsonValue", "applyConfigChange", "removeConfigEntry", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
public final class ConfigImageDaoImplKt {
    private static final void applyConfigChange(ConfigImage $this$applyConfigChange, String pk, String sk, String jsonValue) {
        if (jsonValue != null) {
            ConfigImageDaoImplKt.addOrUpdateConfigEntry($this$applyConfigChange, pk, sk, jsonValue);
        } else {
            ConfigImageDaoImplKt.removeConfigEntry($this$applyConfigChange, pk, sk);
        }
    }

    private static final void addOrUpdateConfigEntry(ConfigImage $this$addOrUpdateConfigEntry, String pk, String sk, String jsonValue) {
        if (DataSourceConfigKey.Companion.matches(pk, sk)) {
            DataSourceConfigKey key = DataSourceConfigKey.Companion.parse(pk, sk);
            DataSourceConfig value = (DataSourceConfig)Json.CODEC.fromString(jsonValue, DataSourceConfig.class);
            String string = key.getTenantId();
            Intrinsics.checkNotNull((Object)value);
            $this$addOrUpdateConfigEntry.addDataSource(string, value);
        } else if (DataDestinationConfigKey.Companion.matches(pk, sk)) {
            DataDestinationConfigKey key = DataDestinationConfigKey.Companion.parse(pk, sk);
            DataDestinationConfig value = (DataDestinationConfig)Json.CODEC.fromString(jsonValue, DataDestinationConfig.class);
            String string = key.getTenantId();
            Intrinsics.checkNotNull((Object)value);
            $this$addOrUpdateConfigEntry.addDataDestination(string, value);
        } else if (PipelineConfigKey.Companion.matches(pk, sk)) {
            PipelineConfigKey key = PipelineConfigKey.Companion.parse(pk, sk);
            PipelineConfig value = (PipelineConfig)Json.CODEC.fromString(jsonValue, PipelineConfig.class);
            String string = key.getTenantId();
            Intrinsics.checkNotNull((Object)value);
            $this$addOrUpdateConfigEntry.addPipeline(string, value);
        }
    }

    private static final void removeConfigEntry(ConfigImage $this$removeConfigEntry, String pk, String sk) {
        if (DataSourceConfigKey.Companion.matches(pk, sk)) {
            DataSourceConfigKey key = DataSourceConfigKey.Companion.parse(pk, sk);
            $this$removeConfigEntry.removeDataSource(key.getTenantId(), key.getDataSourceId());
        } else if (DataDestinationConfigKey.Companion.matches(pk, sk)) {
            DataDestinationConfigKey key = DataDestinationConfigKey.Companion.parse(pk, sk);
            $this$removeConfigEntry.removeDataDestination(key.getTenantId(), key.getDataDestinationId());
        } else if (PipelineConfigKey.Companion.matches(pk, sk)) {
            PipelineConfigKey key = PipelineConfigKey.Companion.parse(pk, sk);
            $this$removeConfigEntry.removePipeline(key.getTenantId(), key.getPipelineId());
        }
    }

    public static final /* synthetic */ void access$applyConfigChange(ConfigImage $receiver, String pk, String sk, String jsonValue) {
        ConfigImageDaoImplKt.applyConfigChange($receiver, pk, sk, jsonValue);
    }
}

