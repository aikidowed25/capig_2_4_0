/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$UserData
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeConfig
 *  com.facebook.business.pipeline.api.PipelineProcessor
 *  com.facebook.business.pipeline.api.PipelineProcessor$DefaultImpls
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$BooleanRef
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.processors;

import com.facebook.business.cloudbridge.dataplane.processors.RemoveInvalidFieldsPipelineProcessor;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeConfig;
import com.facebook.business.pipeline.api.PipelineProcessor;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001f\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002\u00a2\u0006\u0002\u0010\u000fJ\u0012\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\u0012\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012H\u0002J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0002J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0096@\u00a2\u0006\u0002\u0010\u001bJ(\u0010\u001c\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00122\u0014\u0010\u001d\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u000e0\u001eH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/processors/RemoveInvalidFieldsPipelineProcessor;", "Lcom/facebook/business/pipeline/api/PipelineProcessor;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigAccessor;", "(Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigAccessor;)V", "clickIdPattern", "Ljava/util/regex/Pattern;", "fbpPattern", "logger", "Lmu/KLogger;", "cleanInvalidFields", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "event", "fbLoginIDFlag", "", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;Ljava/lang/Boolean;)Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "isValidClickId", "clickId", "", "isValidFbpData", "fbpData", "logInvalidField", "", "field", "process", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "data", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateField", "validationFn", "Lkotlin/Function1;", "signals.cloudbridge.v2.pipeline.processors.invalid-field-processor.jar-java17"})
@SourceDebugExtension(value={"SMAP\nRemoveInvalidFieldsPipelineProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoveInvalidFieldsPipelineProcessor.kt\ncom/facebook/business/cloudbridge/dataplane/processors/RemoveInvalidFieldsPipelineProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n1557#2:73\n1628#2,3:74\n1#3:77\n*S KotlinDebug\n*F\n+ 1 RemoveInvalidFieldsPipelineProcessor.kt\ncom/facebook/business/cloudbridge/dataplane/processors/RemoveInvalidFieldsPipelineProcessor\n*L\n34#1:73\n34#1:74,3\n*E\n"})
public final class RemoveInvalidFieldsPipelineProcessor
implements PipelineProcessor {
    @NotNull
    private final TenantAwareConfigAccessor configAccessor;
    @NotNull
    private final KLogger logger;
    @NotNull
    private final Pattern clickIdPattern;
    @NotNull
    private final Pattern fbpPattern;

    @Inject
    public RemoveInvalidFieldsPipelineProcessor(@NotNull TenantAwareConfigAccessor configAccessor) {
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        this.configAccessor = configAccessor;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
        Pattern pattern = Pattern.compile("fb\\.\\d+\\.\\d+\\.\\S+");
        Intrinsics.checkNotNullExpressionValue((Object)pattern, (String)"compile(...)");
        this.clickIdPattern = pattern;
        Pattern pattern2 = Pattern.compile("(fb|cb)\\.\\d+\\.\\d+\\.\\S+");
        Intrinsics.checkNotNullExpressionValue((Object)pattern2, (String)"compile(...)");
        this.fbpPattern = pattern2;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object process(@NotNull PipelineDataRequestVO var1_1, @NotNull Continuation<? super PipelineDataRequestVO> $completion) {
        if (!($completion instanceof process.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ RemoveInvalidFieldsPipelineProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.process(null, (Continuation<? super PipelineDataRequestVO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                fbLoginIDFlag = new Ref.BooleanRef();
                fbLoginIDFlag.element = true;
                if (Intrinsics.areEqual((Object)data.getTenantId(), (Object)"DefaultSystemTenant")) ** GOTO lbl31
                $continuation.L$0 = this;
                $continuation.L$1 = data;
                $continuation.L$2 = fbLoginIDFlag;
                $continuation.label = 1;
                v0 = this.configAccessor.forTenant(data.getTenantId()).readConfigFast(Reflection.getOrCreateKotlinClass(EventBridgeConfig.class), (Continuation)$continuation);
                if (v0 == var17_5) {
                    return var17_5;
                }
                ** GOTO lbl29
            }
            case 1: {
                fbLoginIDFlag = (Ref.BooleanRef)$continuation.L$2;
                data = (PipelineDataRequestVO)$continuation.L$1;
                this = (RemoveInvalidFieldsPipelineProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl29:
                // 2 sources

                eventBridgeConfig = (EventBridgeConfig)v0;
                fbLoginIDFlag.element = Intrinsics.areEqual((Object)eventBridgeConfig.getFbLoginIDFlag(), (Object)Boxing.boxBoolean((boolean)true));
lbl31:
                // 2 sources

                $this$map$iv = data.getEventList();
                $i$f$map = false;
                var7_10 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var12_15 = (ServerSideEvent)item$iv$iv;
                    var14_17 = destination$iv$iv;
                    $i$a$-map-RemoveInvalidFieldsPipelineProcessor$process$cleanedEvents$1 = false;
                    var14_17.add(this.cleanInvalidFields((ServerSideEvent)event, Boxing.boxBoolean((boolean)fbLoginIDFlag.element)));
                }
                cleanedEvents = (List)destination$iv$iv;
                return PipelineDataRequestVO.copy$default((PipelineDataRequestVO)data, null, null, null, null, null, (List)cleanedEvents, null, (long)0L, null, null, null, null, (int)4063, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final ServerSideEvent cleanInvalidFields(ServerSideEvent event, Boolean fbLoginIDFlag) {
        String it;
        String string;
        ServerSideEvent.UserData userData = event.getUserData();
        if (userData == null) {
            return event;
        }
        ServerSideEvent.UserData userData2 = userData;
        String string2 = string = userData2.getClickId();
        String string3 = null;
        String string4 = null;
        List list = null;
        String string5 = null;
        String string6 = null;
        String string7 = null;
        String string8 = null;
        String string9 = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        List list5 = null;
        List list6 = null;
        List list7 = null;
        List list8 = null;
        List list9 = null;
        List list10 = null;
        List list11 = null;
        List list12 = null;
        List list13 = null;
        ServerSideEvent.UserData userData3 = userData2;
        boolean bl = false;
        boolean bl2 = this.validateField(it, (Function1<? super String, Boolean>)((Function1)new Function1<String, Boolean>((Object)this){

            public final Boolean invoke(String p0) {
                return RemoveInvalidFieldsPipelineProcessor.access$isValidClickId((RemoveInvalidFieldsPipelineProcessor)this.receiver, p0);
            }
        }));
        String string10 = bl2 ? string : null;
        it = string = userData2.getBrowserId();
        String string11 = string10;
        boolean bl3 = false;
        boolean bl4 = this.validateField(it, (Function1<? super String, Boolean>)((Function1)new Function1<String, Boolean>((Object)this){

            public final Boolean invoke(String p0) {
                return RemoveInvalidFieldsPipelineProcessor.access$isValidFbpData((RemoveInvalidFieldsPipelineProcessor)this.receiver, p0);
            }
        }));
        ServerSideEvent.UserData updatedUserData2 = ServerSideEvent.UserData.copy$default((ServerSideEvent.UserData)userData3, list13, list12, list11, list10, list9, list8, list7, list6, list5, list4, list3, list2, string9, string8, string7, string6, string5, list, string4, string3, (String)string11, (String)(bl4 ? string : null), null, null, (String)(Intrinsics.areEqual((Object)fbLoginIDFlag, (Object)true) ? userData2.getFbLoginId() : null), null, null, null, (int)0xECFFFFF, null);
        return ServerSideEvent.copy$default((ServerSideEvent)event, null, (ServerSideEvent.UserData)updatedUserData2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, (boolean)false, null, (int)0xFFFFFD, null);
    }

    private final boolean isValidClickId(String clickId) {
        boolean bl;
        String string = clickId;
        if (string != null) {
            String it = string;
            boolean bl2 = false;
            bl = this.clickIdPattern.matcher(it).matches();
        } else {
            bl = false;
        }
        return bl;
    }

    private final boolean isValidFbpData(String fbpData) {
        boolean bl;
        String string = fbpData;
        if (string != null) {
            String it = string;
            boolean bl2 = false;
            bl = this.fbpPattern.matcher(it).matches();
        } else {
            bl = false;
        }
        return bl;
    }

    private final boolean validateField(String field, Function1<? super String, Boolean> validationFn) {
        boolean bl;
        if (((Boolean)validationFn.invoke((Object)field)).booleanValue()) {
            bl = true;
        } else {
            this.logInvalidField(field);
            bl = false;
        }
        return bl;
    }

    private final void logInvalidField(String field) {
        this.logger.trace((Function0)new Function0<Object>(field){
            final /* synthetic */ String $field;
            {
                this.$field = $field;
                super(0);
            }

            public final Object invoke() {
                return "Field value " + this.$field + " is invalid and will be removed.";
            }
        });
    }

    @NotNull
    public String getName() {
        return PipelineProcessor.DefaultImpls.getName((PipelineProcessor)this);
    }

    @Nullable
    public Object processWithConfig(@NotNull PipelineDataRequestVO data, @NotNull String config, @NotNull Continuation<? super PipelineDataRequestVO> $completion) {
        return PipelineProcessor.DefaultImpls.processWithConfig((PipelineProcessor)this, (PipelineDataRequestVO)data, (String)config, $completion);
    }

    @Nullable
    public Object stop(@NotNull Continuation<? super Unit> $completion) {
        return PipelineProcessor.DefaultImpls.stop((PipelineProcessor)this, $completion);
    }

    public static final /* synthetic */ boolean access$isValidClickId(RemoveInvalidFieldsPipelineProcessor $this, String clickId) {
        return $this.isValidClickId(clickId);
    }

    public static final /* synthetic */ boolean access$isValidFbpData(RemoveInvalidFieldsPipelineProcessor $this, String fbpData) {
        return $this.isValidFbpData(fbpData);
    }
}

