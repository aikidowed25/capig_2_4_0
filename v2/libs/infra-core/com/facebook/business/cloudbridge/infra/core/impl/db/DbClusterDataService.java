/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.ConfigEntry
 *  com.facebook.business.cloudbridge.config.access.ConfigKey
 *  com.facebook.business.cloudbridge.config.access.ConfigRepository
 *  com.facebook.business.cloudbridge.config.access.core.ConfigMapConfigKey
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService$DefaultImpls
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core.impl.db;

import com.facebook.business.cloudbridge.config.access.ConfigEntry;
import com.facebook.business.cloudbridge.config.access.ConfigKey;
import com.facebook.business.cloudbridge.config.access.ConfigRepository;
import com.facebook.business.cloudbridge.config.access.core.ConfigMapConfigKey;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.infra.core.impl.db.DbClusterDataService;
import com.facebook.business.cloudbridge.infra.core.impl.lcs.utils.UtilityFunctions;
import io.vertx.core.json.JsonObject;
import java.util.Map;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J*\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\"\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\rJ\u001e\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/db/DbClusterDataService;", "Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;", "configRepository", "Lcom/facebook/business/cloudbridge/config/access/ConfigRepository;", "(Lcom/facebook/business/cloudbridge/config/access/ConfigRepository;)V", "createOrReplaceDataEntry", "", "name", "", "values", "", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDataEntry", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDataValue", "key", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isDataEntryAvailable", "", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
public final class DbClusterDataService
implements ClusterDataService {
    @NotNull
    private final ConfigRepository configRepository;

    @Inject
    public DbClusterDataService(@NotNull ConfigRepository configRepository) {
        Intrinsics.checkNotNullParameter((Object)configRepository, (String)"configRepository");
        this.configRepository = configRepository;
    }

    @Nullable
    public Object getDataEntry(@NotNull String name, @NotNull Continuation<? super Map<String, String>> $completion) {
        ConfigMapConfigKey key = new ConfigMapConfigKey(name);
        ConfigEntry configEntry = this.configRepository.get((ConfigKey)key, true);
        if (configEntry == null) {
            throw new NoSuchElementException("dataEntry " + name + " is not found");
        }
        ConfigEntry configEntry2 = configEntry;
        JsonObject configValJson = new JsonObject(configEntry2.getValue());
        return UtilityFunctions.INSTANCE.convertJsonToStringMap(configValJson);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getDataValue(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getDataValue.1)) ** GOTO lbl-1000
        var5_4 = $completion;
        if ((var5_4.label & -2147483648) != 0) {
            var5_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ DbClusterDataService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getDataValue(null, null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = key;
                $continuation.label = 1;
                v0 = this.getDataEntry((String)name, (Continuation<? super Map<String, String>>)$continuation);
                if (v0 == var6_6) {
                    return var6_6;
                }
                ** GOTO lbl22
            }
            case 1: {
                key = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                v1 = (String)((Map)v0).get(key);
                if (v1 == null) {
                    throw new IndexOutOfBoundsException("key " + key + " does not exist");
                }
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object isDataEntryAvailable(@NotNull String name, @NotNull Continuation<? super Boolean> $completion) {
        ConfigMapConfigKey key = new ConfigMapConfigKey(name);
        ConfigEntry configValue = this.configRepository.get((ConfigKey)key, true);
        return Boxing.boxBoolean((configValue != null ? 1 : 0) != 0);
    }

    @Nullable
    public Object createOrReplaceDataEntry(@NotNull String name, @NotNull Map<String, String> values, @NotNull Continuation<? super Unit> $completion) {
        String configValue = UtilityFunctions.INSTANCE.convertStringMapToJson(values).encode();
        ConfigMapConfigKey key = new ConfigMapConfigKey(name);
        String string = key.partitionKey();
        String string2 = key.sortKey();
        Intrinsics.checkNotNull((Object)configValue);
        this.configRepository.save(new ConfigEntry(string, string2, configValue, null, 8, null));
        return Unit.INSTANCE;
    }

    @Nullable
    public Object getDataValueAsBoolean(@NotNull String name, @NotNull String key, @NotNull Continuation<? super Boolean> $completion) {
        return ClusterDataService.DefaultImpls.getDataValueAsBoolean((ClusterDataService)this, (String)name, (String)key, $completion);
    }

    @Nullable
    public Object getDataValueAsInt(@NotNull String name, @NotNull String key, @NotNull Continuation<? super Integer> $completion) {
        return ClusterDataService.DefaultImpls.getDataValueAsInt((ClusterDataService)this, (String)name, (String)key, $completion);
    }

    @Nullable
    public Object getDataValueAsLong(@NotNull String name, @NotNull String key, @NotNull Continuation<? super Long> $completion) {
        return ClusterDataService.DefaultImpls.getDataValueAsLong((ClusterDataService)this, (String)name, (String)key, $completion);
    }
}

