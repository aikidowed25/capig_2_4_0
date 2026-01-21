/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.infra.core.StartupMetadata
 *  com.github.ajalt.clikt.completion.CompletionCandidates
 *  com.github.ajalt.clikt.core.ParameterHolder
 *  com.github.ajalt.clikt.core.UsageError
 *  com.github.ajalt.clikt.parameters.groups.OptionGroup
 *  com.github.ajalt.clikt.parameters.options.OptionCallTransformContext
 *  com.github.ajalt.clikt.parameters.options.OptionWithValues
 *  com.github.ajalt.clikt.parameters.options.OptionWithValuesKt
 *  com.github.ajalt.clikt.parameters.options.ValueWithDefault
 *  kotlin.KotlinNothingValueException
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.PropertyReference1
 *  kotlin.jvm.internal.PropertyReference1Impl
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.properties.ReadOnlyProperty
 *  kotlin.reflect.KProperty
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.config;

import com.facebook.business.cloudbridge.commons.config.CliktStartupOptions$special$;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.infra.core.StartupMetadata;
import com.github.ajalt.clikt.completion.CompletionCandidates;
import com.github.ajalt.clikt.core.ParameterHolder;
import com.github.ajalt.clikt.core.UsageError;
import com.github.ajalt.clikt.parameters.groups.OptionGroup;
import com.github.ajalt.clikt.parameters.options.OptionCallTransformContext;
import com.github.ajalt.clikt.parameters.options.OptionWithValues;
import com.github.ajalt.clikt.parameters.options.OptionWithValuesKt;
import com.github.ajalt.clikt.parameters.options.ValueWithDefault;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0019\u001a\u00020\u001aR\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\b\u001a\u0004\b\u0017\u0010\u0006\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/commons/config/CliktStartupOptions;", "Lcom/github/ajalt/clikt/parameters/groups/OptionGroup;", "()V", "clusterName", "", "getClusterName", "()Ljava/lang/String;", "clusterName$delegate", "Lkotlin/properties/ReadOnlyProperty;", "clusterRegion", "getClusterRegion", "clusterRegion$delegate", "clusterType", "Lcom/facebook/business/cloudbridge/infra/core/ClusterType;", "getClusterType", "()Lcom/facebook/business/cloudbridge/infra/core/ClusterType;", "clusterType$delegate", "ddbEnabled", "", "getDdbEnabled", "()Z", "ddbEnabled$delegate", "instanceId", "getInstanceId", "instanceId$delegate", "toStartupMetadata", "Lcom/facebook/business/cloudbridge/infra/core/StartupMetadata;", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCliktStartupOptions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CliktStartupOptions.kt\ncom/facebook/business/cloudbridge/commons/config/CliktStartupOptions\n+ 2 Convert.kt\ncom/github/ajalt/clikt/parameters/options/OptionWithValuesKt__ConvertKt\n*L\n1#1,59:1\n65#2,18:60\n65#2,18:78\n*S KotlinDebug\n*F\n+ 1 CliktStartupOptions.kt\ncom/facebook/business/cloudbridge/commons/config/CliktStartupOptions\n*L\n25#1:60,18\n40#1:78,18\n*E\n"})
public final class CliktStartupOptions
extends OptionGroup {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final ReadOnlyProperty instanceId$delegate = OptionWithValuesKt.required((OptionWithValues)OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"instance id", null, (boolean)false, (String)"INSTANCE_ID", null, null, null, (int)236, null)).provideDelegate((ParameterHolder)this, $$delegatedProperties[0]);
    @NotNull
    private final ReadOnlyProperty clusterType$delegate;
    @NotNull
    private final ReadOnlyProperty clusterRegion$delegate;
    @NotNull
    private final ReadOnlyProperty ddbEnabled$delegate;
    @NotNull
    private final ReadOnlyProperty clusterName$delegate;

    public CliktStartupOptions() {
        super(null, null, 3, null);
        Function1 metavar$iv$iv;
        OptionWithValues $this$convert$iv$iv;
        OptionWithValues $this$convert_u24default$iv = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"cluster type", null, (boolean)false, (String)"CLUSTER_TYPE", null, null, null, (int)236, null);
        Function1 metavar$iv = special$$inlined$convert$default$1.INSTANCE;
        CompletionCandidates completionCandidates$iv = (CompletionCandidates)$this$convert_u24default$iv.getCompletionCandidatesWithDefault().getDefault();
        OptionWithValues optionWithValues = $this$convert_u24default$iv;
        Function1 function1 = metavar$iv;
        CompletionCandidates completionCandidates$iv$iv = completionCandidates$iv;
        boolean $i$f$convert = false;
        Function2 proc$iv$iv = (Function2)new Function2<OptionCallTransformContext, String, ClusterType>($this$convert$iv$iv){
            final /* synthetic */ OptionWithValues $this_convert;
            {
                this.$this_convert = $receiver;
                super(2);
            }

            /*
             * WARNING - void declaration
             */
            @NotNull
            public final ClusterType invoke(@NotNull OptionCallTransformContext $this$null, @NotNull String it) {
                ClusterType clusterType;
                Intrinsics.checkNotNullParameter((Object)$this$null, (String)"$this$null");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                try {
                    void it2;
                    String string = (String)this.$this_convert.getTransformValue().invoke((Object)$this$null, (Object)it);
                    OptionCallTransformContext $this$clusterType_delegate_u24lambda_u240 = $this$null;
                    boolean bl = false;
                    clusterType = ClusterType.Companion.fromString((String)it2);
                }
                catch (UsageError err) {
                    err.setParamName($this$null.getName());
                    throw err;
                }
                catch (Exception err) {
                    String string = err.getMessage();
                    if (string == null) {
                        string = "";
                    }
                    $this$null.fail(string);
                    throw new KotlinNothingValueException();
                }
                return clusterType;
            }
        };
        this.clusterType$delegate = OptionWithValuesKt.required((OptionWithValues)OptionWithValues.copy$default((OptionWithValues)$this$convert$iv$iv, (Function2)proc$iv$iv, (Function2)OptionWithValuesKt.defaultEachProcessor(), (Function2)OptionWithValuesKt.defaultAllProcessor(), (Function2)OptionWithValuesKt.defaultValidator(), null, (ValueWithDefault)ValueWithDefault.copy$default((ValueWithDefault)$this$convert$iv$iv.getMetavarWithDefault(), null, (Object)metavar$iv$iv, (int)1, null), (int)0, null, (boolean)false, null, null, null, null, null, (ValueWithDefault)ValueWithDefault.copy$default((ValueWithDefault)$this$convert$iv$iv.getCompletionCandidatesWithDefault(), null, (Object)completionCandidates$iv$iv, (int)1, null), (int)16336, null)).provideDelegate((ParameterHolder)this, $$delegatedProperties[1]);
        this.clusterRegion$delegate = OptionWithValuesKt.required((OptionWithValues)OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"cluster region", null, (boolean)false, (String)"CLUSTER_REGION", null, null, null, (int)236, null)).provideDelegate((ParameterHolder)this, $$delegatedProperties[2]);
        $this$convert_u24default$iv = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"is ddb connection enabled", null, (boolean)false, (String)"DYNAMODB_ENABLED", null, null, null, (int)236, null);
        metavar$iv = special$$inlined$convert$default$3.INSTANCE;
        completionCandidates$iv = (CompletionCandidates)$this$convert_u24default$iv.getCompletionCandidatesWithDefault().getDefault();
        $this$convert$iv$iv = $this$convert_u24default$iv;
        metavar$iv$iv = metavar$iv;
        completionCandidates$iv$iv = completionCandidates$iv;
        $i$f$convert = false;
        proc$iv$iv = (Function2)new Function2<OptionCallTransformContext, String, Boolean>($this$convert$iv$iv){
            final /* synthetic */ OptionWithValues $this_convert;
            {
                this.$this_convert = $receiver;
                super(2);
            }

            /*
             * WARNING - void declaration
             */
            @NotNull
            public final Boolean invoke(@NotNull OptionCallTransformContext $this$null, @NotNull String it) {
                Boolean bl;
                Intrinsics.checkNotNullParameter((Object)$this$null, (String)"$this$null");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                try {
                    void it2;
                    String string = (String)this.$this_convert.getTransformValue().invoke((Object)$this$null, (Object)it);
                    OptionCallTransformContext $this$ddbEnabled_delegate_u24lambda_u241 = $this$null;
                    boolean bl2 = false;
                    bl = Boolean.parseBoolean((String)it2);
                }
                catch (UsageError err) {
                    err.setParamName($this$null.getName());
                    throw err;
                }
                catch (Exception err) {
                    String string = err.getMessage();
                    if (string == null) {
                        string = "";
                    }
                    $this$null.fail(string);
                    throw new KotlinNothingValueException();
                }
                return bl;
            }
        };
        this.ddbEnabled$delegate = OptionWithValuesKt.default$default((OptionWithValues)OptionWithValues.copy$default((OptionWithValues)$this$convert$iv$iv, (Function2)proc$iv$iv, (Function2)OptionWithValuesKt.defaultEachProcessor(), (Function2)OptionWithValuesKt.defaultAllProcessor(), (Function2)OptionWithValuesKt.defaultValidator(), null, (ValueWithDefault)ValueWithDefault.copy$default((ValueWithDefault)$this$convert$iv$iv.getMetavarWithDefault(), null, (Object)metavar$iv$iv, (int)1, null), (int)0, null, (boolean)false, null, null, null, null, null, (ValueWithDefault)ValueWithDefault.copy$default((ValueWithDefault)$this$convert$iv$iv.getCompletionCandidatesWithDefault(), null, (Object)completionCandidates$iv$iv, (int)1, null), (int)16336, null), (Object)false, null, (int)2, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[3]);
        this.clusterName$delegate = OptionWithValuesKt.default$default((OptionWithValues)OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"instance id", null, (boolean)false, (String)"CLUSTER_NAME", null, null, null, (int)236, null), (Object)"", null, (int)2, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[4]);
    }

    private final String getInstanceId() {
        return (String)this.instanceId$delegate.getValue((Object)this, $$delegatedProperties[0]);
    }

    private final ClusterType getClusterType() {
        return (ClusterType)this.clusterType$delegate.getValue((Object)this, $$delegatedProperties[1]);
    }

    private final String getClusterRegion() {
        return (String)this.clusterRegion$delegate.getValue((Object)this, $$delegatedProperties[2]);
    }

    private final boolean getDdbEnabled() {
        return (Boolean)this.ddbEnabled$delegate.getValue((Object)this, $$delegatedProperties[3]);
    }

    private final String getClusterName() {
        return (String)this.clusterName$delegate.getValue((Object)this, $$delegatedProperties[4]);
    }

    @NotNull
    public final StartupMetadata toStartupMetadata() {
        return new StartupMetadata(this.getInstanceId(), this.getClusterType(), this.getClusterRegion(), this.getDdbEnabled(), this.getClusterName());
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktStartupOptions.class, "instanceId", "getInstanceId()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktStartupOptions.class, "clusterType", "getClusterType()Lcom/facebook/business/cloudbridge/infra/core/ClusterType;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktStartupOptions.class, "clusterRegion", "getClusterRegion()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktStartupOptions.class, "ddbEnabled", "getDdbEnabled()Z", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktStartupOptions.class, "clusterName", "getClusterName()Ljava/lang/String;", 0)))};
        $$delegatedProperties = kPropertyArray;
    }
}

