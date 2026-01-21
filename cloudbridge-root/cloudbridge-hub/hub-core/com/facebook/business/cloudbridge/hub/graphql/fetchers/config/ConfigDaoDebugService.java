/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.serialization.JsonOps
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  com.facebook.business.cloudbridge.storage.config.TenantSpecificConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.TenantSpecificConfigObject
 *  io.vertx.core.json.JsonObject
 *  io.vertx.core.json.pointer.JsonPointer
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.reflect.KClass
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.config;

import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.config.ConfigDaoDebugService;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.config.ConfigObjectConstants;
import com.facebook.business.cloudbridge.serialization.JsonOps;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import com.facebook.business.cloudbridge.storage.config.TenantSpecificConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject;
import com.facebook.business.cloudbridge.storage.config.dataobjects.TenantSpecificConfigObject;
import io.vertx.core.json.JsonObject;
import io.vertx.core.json.pointer.JsonPointer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0010J&\u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0013J\u0018\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\b2\u0006\u0010\n\u001a\u00020\u000bH\u0002J/\u0010\u0016\u001a\u0002H\u0017\"\b\b\u0000\u0010\u0017*\u00020\u00182\u0006\u0010\u0019\u001a\u0002H\u00172\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0002\u0010\u001dJ&\u0010\u001e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\u001fJ.\u0010 \u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010!R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\""}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/config/ConfigDaoDebugService;", "", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;", "(Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;)V", "getConfigDao", "()Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;", "globalConfigClass", "Lkotlin/reflect/KClass;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "configName", "", "readPartnerConfig", "Lio/vertx/core/json/JsonObject;", "readFast", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readTenantConfig", "tenantId", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tenantConfigClass", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantSpecificConfigObject;", "updateConfig", "T", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BaseConfigObject;", "config", "jsonPointer", "Lio/vertx/core/json/pointer/JsonPointer;", "newValue", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BaseConfigObject;Lio/vertx/core/json/pointer/JsonPointer;Ljava/lang/String;)Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BaseConfigObject;", "updatePartnerConfig", "(Ljava/lang/String;Lio/vertx/core/json/pointer/JsonPointer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTenantConfig", "(Ljava/lang/String;Ljava/lang/String;Lio/vertx/core/json/pointer/JsonPointer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class ConfigDaoDebugService {
    @NotNull
    private final TenantAwareConfigDao configDao;

    @Inject
    public ConfigDaoDebugService(@NotNull TenantAwareConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.configDao = configDao;
    }

    @NotNull
    public final TenantAwareConfigDao getConfigDao() {
        return this.configDao;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object readPartnerConfig(@NotNull String var1_1, boolean var2_2, @NotNull Continuation<? super JsonObject> $completion) {
        if (!($completion instanceof readPartnerConfig.1)) ** GOTO lbl-1000
        var7_4 = $completion;
        if ((var7_4.label & -2147483648) != 0) {
            var7_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ ConfigDaoDebugService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.readPartnerConfig(null, false, (Continuation<? super JsonObject>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                configKlass = this.globalConfigClass((String)configName);
                if (readFast == false) break;
                $continuation.label = 1;
                v0 = this.configDao.readConfigFast(configKlass, (Continuation)$continuation);
                if (v0 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl22
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                v1 = (ConfigObject)v0;
                ** GOTO lbl33
            }
        }
        $continuation.label = 2;
        v2 = this.configDao.readConfig(configKlass, (Continuation)$continuation);
        if (v2 == var8_6) {
            return var8_6;
        }
        ** GOTO lbl32
        {
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl32:
                // 2 sources

                v1 = (ConfigObject)v2;
lbl33:
                // 2 sources

                configObject = v1;
                return configObject.toJsonConfigRead();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object readTenantConfig(@NotNull String var1_1, @NotNull String var2_2, boolean var3_3, @NotNull Continuation<? super JsonObject> $completion) {
        if (!($completion instanceof readTenantConfig.1)) ** GOTO lbl-1000
        var9_5 = $completion;
        if ((var9_5.label & -2147483648) != 0) {
            var9_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ ConfigDaoDebugService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.readTenantConfig(null, null, false, (Continuation<? super JsonObject>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                configKlass = this.tenantConfigClass((String)configName);
                tenantConfigDao = this.configDao.forTenant((String)tenantId);
                if (readFast == false) break;
                $continuation.label = 1;
                v0 = tenantConfigDao.readConfigFast(configKlass, (Continuation)$continuation);
                if (v0 == var10_7) {
                    return var10_7;
                }
                ** GOTO lbl23
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                v1 = (TenantSpecificConfigObject)v0;
                ** GOTO lbl34
            }
        }
        $continuation.label = 2;
        v2 = tenantConfigDao.readConfig(configKlass, (Continuation)$continuation);
        if (v2 == var10_7) {
            return var10_7;
        }
        ** GOTO lbl33
        {
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl33:
                // 2 sources

                v1 = (TenantSpecificConfigObject)v2;
lbl34:
                // 2 sources

                configObject = v1;
                return configObject.toJsonConfigRead();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updatePartnerConfig(@NotNull String var1_1, @NotNull JsonPointer var2_2, @NotNull String var3_3, @NotNull Continuation<? super JsonObject> $completion) {
        if (!($completion instanceof updatePartnerConfig.1)) ** GOTO lbl-1000
        var8_5 = $completion;
        if ((var8_5.label & -2147483648) != 0) {
            var8_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigDaoDebugService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updatePartnerConfig(null, null, null, (Continuation<? super JsonObject>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                klass = this.globalConfigClass((String)configName);
                $continuation.L$0 = this;
                $continuation.L$1 = klass;
                $continuation.label = 1;
                v0 = this.configDao.mutateConfig(klass, (Function1)new Function1<ConfigObject, ConfigObject>(this, (JsonPointer)jsonPointer, (String)newValue){
                    final /* synthetic */ ConfigDaoDebugService this$0;
                    final /* synthetic */ JsonPointer $jsonPointer;
                    final /* synthetic */ String $newValue;
                    {
                        this.this$0 = $receiver;
                        this.$jsonPointer = $jsonPointer;
                        this.$newValue = $newValue;
                        super(1);
                    }

                    public final ConfigObject invoke(ConfigObject it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return (ConfigObject)ConfigDaoDebugService.access$updateConfig(this.this$0, (BaseConfigObject)it, this.$jsonPointer, this.$newValue);
                    }
                }, (Continuation)$continuation);
                if (v0 == var9_7) {
                    return var9_7;
                }
                ** GOTO lbl25
            }
            case 1: {
                klass = (KClass<? extends ConfigObject>)$continuation.L$1;
                this = (ConfigDaoDebugService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.configDao.readConfig(klass, (Continuation)$continuation);
                if (v1 == var9_7) {
                    return var9_7;
                }
                ** GOTO lbl35
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl35:
                // 2 sources

                updatedConfig = (ConfigObject)v1;
                return updatedConfig.toJson();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateTenantConfig(@NotNull String var1_1, @NotNull String var2_2, @NotNull JsonPointer var3_3, @NotNull String var4_4, @NotNull Continuation<? super JsonObject> $completion) {
        if (!($completion instanceof updateTenantConfig.1)) ** GOTO lbl-1000
        var10_6 = $completion;
        if ((var10_6.label & -2147483648) != 0) {
            var10_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigDaoDebugService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateTenantConfig(null, null, null, null, (Continuation<? super JsonObject>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                klass = this.tenantConfigClass((String)configName);
                tenantConfigDao = this.configDao.forTenant((String)tenantId);
                $continuation.L$0 = klass;
                $continuation.L$1 = tenantConfigDao;
                $continuation.label = 1;
                v0 = tenantConfigDao.mutateConfig(klass, (Function1)new Function1<TenantSpecificConfigObject, TenantSpecificConfigObject>(this, (JsonPointer)jsonPointer, (String)newValue){
                    final /* synthetic */ ConfigDaoDebugService this$0;
                    final /* synthetic */ JsonPointer $jsonPointer;
                    final /* synthetic */ String $newValue;
                    {
                        this.this$0 = $receiver;
                        this.$jsonPointer = $jsonPointer;
                        this.$newValue = $newValue;
                        super(1);
                    }

                    public final TenantSpecificConfigObject invoke(TenantSpecificConfigObject it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return (TenantSpecificConfigObject)ConfigDaoDebugService.access$updateConfig(this.this$0, (BaseConfigObject)it, this.$jsonPointer, this.$newValue);
                    }
                }, (Continuation)$continuation);
                if (v0 == var11_8) {
                    return var11_8;
                }
                ** GOTO lbl26
            }
            case 1: {
                tenantConfigDao = (TenantSpecificConfigDao)$continuation.L$1;
                klass = (KClass)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = tenantConfigDao.readConfig(klass, (Continuation)$continuation);
                if (v1 == var11_8) {
                    return var11_8;
                }
                ** GOTO lbl36
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl36:
                // 2 sources

                updatedConfig = (TenantSpecificConfigObject)v1;
                return updatedConfig.toJson();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final <T extends BaseConfigObject> T updateConfig(T config, JsonPointer jsonPointer, String newValue) {
        JsonObject currentConfigJson = config.toJson();
        try {
            config.validateConfig(jsonPointer, newValue);
            JsonOps.INSTANCE.updateInPlace(currentConfigJson, jsonPointer, newValue, false);
        }
        catch (Exception e) {
            String string = e.getMessage();
            if (string == null) {
                string = "Update failed - check jsonPointer";
            }
            throw new BadRequestSGException(string, null, 2, null);
        }
        Object object = currentConfigJson.mapTo(config.getClass());
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"mapTo(...)");
        return (T)((BaseConfigObject)object);
    }

    private final KClass<? extends ConfigObject> globalConfigClass(String configName) {
        KClass<? extends ConfigObject> kClass = ConfigObjectConstants.INSTANCE.getConfigClass(configName);
        if (kClass == null) {
            throw new BadRequestSGException(configName + " is not a valid config type.", null, 2, null);
        }
        return kClass;
    }

    private final KClass<? extends TenantSpecificConfigObject> tenantConfigClass(String configName) {
        KClass<? extends TenantSpecificConfigObject> kClass = ConfigObjectConstants.INSTANCE.getTenantConfigClass(configName);
        if (kClass == null) {
            throw new BadRequestSGException(configName + " is not a valid tenant config type.", null, 2, null);
        }
        return kClass;
    }

    public static final /* synthetic */ BaseConfigObject access$updateConfig(ConfigDaoDebugService $this, BaseConfigObject config, JsonPointer jsonPointer, String newValue) {
        return $this.updateConfig(config, jsonPointer, newValue);
    }
}

