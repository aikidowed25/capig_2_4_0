/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AHPixelStorageConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.ahPixel;

import com.facebook.business.cloudbridge.pipeline.source.ahPixel.SourceAndStorageConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AHPixelStorageConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\tJ&\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u00a6@\u00a2\u0006\u0002\u0010\u0010\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelConfigDbManager;", "", "loadSourceAndStorageConfig", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/SourceAndStorageConfig;", "tenantId", "", "dataSourceId", "loadForMigration", "", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "persistSourceAndStorageConfig", "", "source", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceConfig;", "config", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AHPixelStorageConfig;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceConfig;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AHPixelStorageConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public interface AhPixelConfigDbManager {
    @Nullable
    public Object loadSourceAndStorageConfig(@NotNull String var1, @NotNull String var2, boolean var3, @NotNull Continuation<? super SourceAndStorageConfig> var4);

    @Nullable
    public Object persistSourceAndStorageConfig(@NotNull String var1, @NotNull DataSourceConfig var2, @NotNull AHPixelStorageConfig var3, @NotNull Continuation<? super Unit> var4);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object loadSourceAndStorageConfig$default(AhPixelConfigDbManager ahPixelConfigDbManager, String string, String string2, boolean bl, Continuation continuation, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadSourceAndStorageConfig");
            }
            if ((n & 4) != 0) {
                bl = false;
            }
            return ahPixelConfigDbManager.loadSourceAndStorageConfig(string, string2, bl, (Continuation<? super SourceAndStorageConfig>)continuation);
        }
    }
}

