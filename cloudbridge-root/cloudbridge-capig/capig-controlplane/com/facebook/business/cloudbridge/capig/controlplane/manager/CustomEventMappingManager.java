/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.dao.customEventMapping.CustomEventMappingDbDao
 *  com.facebook.business.cloudbridge.infra.core.impl.cloudrun.OllamaClientService
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CustomEventMappingConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CustomEventMappingFieldMap
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CustomEventMappingStatusType
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.manager;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.CustomEventMappingDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.CustomEventMappingFieldMapDTO;
import com.facebook.business.cloudbridge.capig.controlplane.manager.CustomEventMappingManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.dao.customEventMapping.CustomEventMappingDbDao;
import com.facebook.business.cloudbridge.infra.core.impl.cloudrun.OllamaClientService;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CustomEventMappingConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CustomEventMappingFieldMap;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CustomEventMappingStatusType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002JF\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0015J\u001e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0018J\u001e\u0010\u0019\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0018J\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u001b2\u0006\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u001cJ,\u0010\u001d\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001bH\u0086@\u00a2\u0006\u0002\u0010 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006!"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/manager/CustomEventMappingManager;", "", "customEventMappingDbDao", "Lcom/facebook/business/cloudbridge/dao/customEventMapping/CustomEventMappingDbDao;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lcom/facebook/business/cloudbridge/dao/customEventMapping/CustomEventMappingDbDao;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "convertToCustomEventMappingConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomEventMappingConfig;", "mapping", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/CustomEventMappingDTO;", "convertToCustomEventMappingDTO", "createCustomEventMapping", "tenantId", "", "mappingId", "mappingName", "mappingType", "mapAuthKey", "mapUrl", "examplePayload", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCustomEventMapping", "", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCustomEventMapping", "getCustomEventMappingsForTenant", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCustomEventMappingMap", "newExternalToInternalMap", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/CustomEventMappingFieldMapDTO;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCustomEventMappingManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomEventMappingManager.kt\ncom/facebook/business/cloudbridge/capig/controlplane/manager/CustomEventMappingManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,159:1\n1557#2:160\n1628#2,3:161\n1557#2:164\n1628#2,3:165\n1557#2:168\n1628#2,3:169\n1557#2:172\n1628#2,3:173\n*S KotlinDebug\n*F\n+ 1 CustomEventMappingManager.kt\ncom/facebook/business/cloudbridge/capig/controlplane/manager/CustomEventMappingManager\n*L\n30#1:160\n30#1:161,3\n45#1:164\n45#1:165,3\n63#1:168\n63#1:169,3\n154#1:172\n154#1:173,3\n*E\n"})
public final class CustomEventMappingManager {
    @NotNull
    private final CustomEventMappingDbDao customEventMappingDbDao;
    @NotNull
    private final CloudBridgeScopes scopes;

    @Inject
    public CustomEventMappingManager(@NotNull CustomEventMappingDbDao customEventMappingDbDao, @NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter((Object)customEventMappingDbDao, (String)"customEventMappingDbDao");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        this.customEventMappingDbDao = customEventMappingDbDao;
        this.scopes = scopes;
    }

    /*
     * WARNING - void declaration
     */
    private final CustomEventMappingDTO convertToCustomEventMappingDTO(CustomEventMappingConfig mapping) {
        Collection<CustomEventMappingFieldMapDTO> collection;
        void $this$mapTo$iv$iv;
        void $this$map$iv;
        Iterable iterable = mapping.getExternalToInternalMap();
        String string = mapping.getExamplePayload();
        String string2 = mapping.getStatus();
        String string3 = mapping.getMappingType();
        String string4 = mapping.getMappingName();
        String string5 = mapping.getMappingId();
        boolean $i$f$map = false;
        void var4_9 = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            CustomEventMappingFieldMap customEventMappingFieldMap = (CustomEventMappingFieldMap)item$iv$iv;
            collection = destination$iv$iv;
            boolean bl = false;
            collection.add(new CustomEventMappingFieldMapDTO(it.getExternalField(), it.getInternalField()));
        }
        Collection<CustomEventMappingFieldMapDTO> collection2 = collection = (List)destination$iv$iv;
        String string6 = string;
        String string7 = string2;
        String string8 = string3;
        String string9 = string4;
        String string10 = string5;
        return new CustomEventMappingDTO(string10, string9, string8, string7, string6, (List<CustomEventMappingFieldMapDTO>)collection2);
    }

    /*
     * WARNING - void declaration
     */
    private final CustomEventMappingConfig convertToCustomEventMappingConfig(CustomEventMappingDTO mapping) {
        Collection<CustomEventMappingFieldMap> collection;
        void $this$mapTo$iv$iv;
        void $this$map$iv;
        Iterable iterable = mapping.getExternalToInternalMap();
        String string = mapping.getExamplePayload();
        String string2 = mapping.getStatus();
        String string3 = mapping.getMappingType();
        String string4 = mapping.getMappingName();
        String string5 = mapping.getMappingId();
        boolean $i$f$map = false;
        void var4_9 = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            CustomEventMappingFieldMapDTO customEventMappingFieldMapDTO = (CustomEventMappingFieldMapDTO)item$iv$iv;
            collection = destination$iv$iv;
            boolean bl = false;
            collection.add(new CustomEventMappingFieldMap(it.getExternalField(), it.getInternalField()));
        }
        Collection<CustomEventMappingFieldMap> collection2 = collection = (List)destination$iv$iv;
        String string6 = string;
        String string7 = string2;
        String string8 = string3;
        String string9 = string4;
        String string10 = string5;
        return new CustomEventMappingConfig(string10, string9, string8, string7, string6, collection2);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createCustomEventMapping(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull String var4_4, @NotNull String var5_5, @NotNull String var6_6, @NotNull String var7_7, @NotNull Continuation<? super CustomEventMappingConfig> $completion) {
        if (!($completion instanceof createCustomEventMapping.1)) ** GOTO lbl-1000
        var24_9 = $completion;
        if ((var24_9.label & -2147483648) != 0) {
            var24_9.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                /* synthetic */ Object result;
                final /* synthetic */ CustomEventMappingManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createCustomEventMapping(null, null, null, null, null, null, null, (Continuation<? super CustomEventMappingConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var25_11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                ollamaClientService = new OllamaClientService("Ollama bucket", this.scopes, (String)mapAuthKey, (String)mapUrl);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = mappingId;
                $continuation.L$3 = mappingName;
                $continuation.L$4 = mappingType;
                $continuation.L$5 = examplePayload;
                $continuation.label = 1;
                v0 = ollamaClientService.mapPayload(examplePayload, (Continuation)$continuation);
                if (v0 == var25_11) {
                    return var25_11;
                }
                ** GOTO lbl33
            }
            case 1: {
                examplePayload = (String)$continuation.L$5;
                mappingType = (String)$continuation.L$4;
                mappingName = (String)$continuation.L$3;
                mappingId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (CustomEventMappingManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl33:
                // 2 sources

                $this$map$iv = (Iterable)v0;
                $i$f$map = false;
                var13_15 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var18_20 = (Pair)item$iv$iv;
                    var22_24 = destination$iv$iv;
                    $i$a$-map-CustomEventMappingManager$createCustomEventMapping$externalToInternalMap$1 = false;
                    externalField = (String)var18_20.component1();
                    internalField = (String)var18_20.component2();
                    var22_24.add(new CustomEventMappingFieldMap(externalField, internalField));
                }
                externalToInternalMap = (List)destination$iv$iv;
                customEventMappingConfig = new CustomEventMappingConfig(var2_2, var3_3, mappingType, CustomEventMappingStatusType.ENABLED.toString(), examplePayload, externalToInternalMap);
                $continuation.L$0 = customEventMappingConfig;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.label = 2;
                v1 = this.customEventMappingDbDao.insert(tenantId, customEventMappingConfig, (Continuation)$continuation);
                if (v1 == var25_11) {
                    return var25_11;
                }
                ** GOTO lbl64
            }
            case 2: {
                customEventMappingConfig = (CustomEventMappingConfig)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl64:
                // 2 sources

                return customEventMappingConfig;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getCustomEventMapping(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super CustomEventMappingDTO> $completion) {
        if (!($completion instanceof getCustomEventMapping.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ CustomEventMappingManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getCustomEventMapping(null, null, (Continuation<? super CustomEventMappingDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.customEventMappingDbDao.getById((String)tenantId, (String)mappingId, (Continuation)$continuation);
                if (v0 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (CustomEventMappingManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if ((customEventMappingConfig = (CustomEventMappingConfig)v0) == null) {
                    return new CustomEventMappingDTO(null, null, null, null, null, null, 63, null);
                }
                return this.convertToCustomEventMappingDTO(customEventMappingConfig);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateCustomEventMappingMap(@NotNull String var1_1, @NotNull String var2_2, @NotNull List<CustomEventMappingFieldMapDTO> var3_3, @NotNull Continuation<? super CustomEventMappingDTO> $completion) {
        if (!($completion instanceof updateCustomEventMappingMap.1)) ** GOTO lbl-1000
        var12_5 = $completion;
        if ((var12_5.label & -2147483648) != 0) {
            var12_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ CustomEventMappingManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateCustomEventMappingMap(null, null, null, (Continuation<? super CustomEventMappingDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var13_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = mappingId;
                $continuation.L$3 = newExternalToInternalMap;
                $continuation.label = 1;
                v0 = this.customEventMappingDbDao.getById(tenantId, mappingId, (Continuation)$continuation);
                if (v0 == var13_7) {
                    return var13_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                newExternalToInternalMap = (List)$continuation.L$3;
                mappingId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (CustomEventMappingManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                if ((customEventMappingConfig = (CustomEventMappingConfig)v0) == null) break;
                if (newExternalToInternalMap.isEmpty()) {
                    return this.convertToCustomEventMappingDTO(customEventMappingConfig);
                }
                originalExternalToInternalMap = this.convertToCustomEventMappingDTO(customEventMappingConfig).getExternalToInternalMap();
                combinedExternalToInternalMap = new ArrayList<E>();
                indexInNewMap = 0;
                for (CustomEventMappingFieldMapDTO externalToInternalField : originalExternalToInternalMap) {
                    if (Intrinsics.areEqual((Object)((CustomEventMappingFieldMapDTO)newExternalToInternalMap.get(indexInNewMap)).getExternalField(), (Object)externalToInternalField.getExternalField())) {
                        combinedExternalToInternalMap.add(newExternalToInternalMap.get(indexInNewMap));
                        ++indexInNewMap;
                        continue;
                    }
                    combinedExternalToInternalMap.add(externalToInternalField);
                }
                newCustomEventMappingDTO = new CustomEventMappingDTO(customEventMappingConfig.getMappingId(), customEventMappingConfig.getMappingName(), customEventMappingConfig.getMappingType(), customEventMappingConfig.getStatus(), customEventMappingConfig.getExamplePayload(), CollectionsKt.toList((Iterable)combinedExternalToInternalMap));
                $continuation.L$0 = newCustomEventMappingDTO;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v1 = this.customEventMappingDbDao.update(tenantId, this.convertToCustomEventMappingConfig(newCustomEventMappingDTO), (Continuation)$continuation);
                if (v1 == var13_7) {
                    return var13_7;
                }
                ** GOTO lbl57
            }
            case 2: {
                newCustomEventMappingDTO = (CustomEventMappingDTO)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl57:
                // 2 sources

                return newCustomEventMappingDTO;
            }
        }
        throw new BadRequestSGException("Cannot find mapping " + mappingId + " for tenant " + tenantId, null, 2, null);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object deleteCustomEventMapping(@NotNull String tenantId, @NotNull String mappingId, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.customEventMappingDbDao.delete(tenantId, mappingId, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getCustomEventMappingsForTenant(@NotNull String var1_1, @NotNull Continuation<? super List<CustomEventMappingDTO>> $completion) {
        if (!($completion instanceof getCustomEventMappingsForTenant.1)) ** GOTO lbl-1000
        var14_3 = $completion;
        if ((var14_3.label & -2147483648) != 0) {
            var14_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ CustomEventMappingManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getCustomEventMappingsForTenant(null, (Continuation<? super List<CustomEventMappingDTO>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var15_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.customEventMappingDbDao.getAllForTenant((String)tenantId, (Continuation)$continuation);
                if (v0 == var15_5) {
                    return var15_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (CustomEventMappingManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                $this$map$iv = (Iterable)v0;
                $i$f$map = false;
                var5_8 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var10_13 = (CustomEventMappingConfig)item$iv$iv;
                    var12_15 = destination$iv$iv;
                    $i$a$-map-CustomEventMappingManager$getCustomEventMappingsForTenant$2 = false;
                    var12_15.add(this.convertToCustomEventMappingDTO((CustomEventMappingConfig)it));
                }
                return (List)destination$iv$iv;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

