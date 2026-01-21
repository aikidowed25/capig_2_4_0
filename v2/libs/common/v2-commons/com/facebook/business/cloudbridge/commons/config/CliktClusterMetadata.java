/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.ajalt.clikt.core.ParameterHolder
 *  com.github.ajalt.clikt.core.UsageError
 *  com.github.ajalt.clikt.parameters.groups.OptionGroup
 *  com.github.ajalt.clikt.parameters.options.FlagOption
 *  com.github.ajalt.clikt.parameters.options.FlagOptionKt
 *  com.github.ajalt.clikt.parameters.options.OptionTransformContext
 *  com.github.ajalt.clikt.parameters.options.OptionWithValues
 *  com.github.ajalt.clikt.parameters.options.OptionWithValuesKt
 *  kotlin.KotlinNothingValueException
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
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

import com.facebook.business.cloudbridge.commons.config.CliktClusterMetadata$special$;
import com.facebook.business.cloudbridge.commons.config.CliktClusterMetadataKt;
import com.github.ajalt.clikt.core.ParameterHolder;
import com.github.ajalt.clikt.core.UsageError;
import com.github.ajalt.clikt.parameters.groups.OptionGroup;
import com.github.ajalt.clikt.parameters.options.FlagOption;
import com.github.ajalt.clikt.parameters.options.FlagOptionKt;
import com.github.ajalt.clikt.parameters.options.OptionTransformContext;
import com.github.ajalt.clikt.parameters.options.OptionWithValues;
import com.github.ajalt.clikt.parameters.options.OptionWithValuesKt;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010$\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040&R\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\t\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006R\u001d\u0010\f\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\b\u001a\u0004\b\r\u0010\u0006R\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\b\u001a\u0004\b\u000f\u0010\u0006R\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0011\u0010\u0006R\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0014\u0010\u0006R\u001d\u0010\u0016\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\b\u001a\u0004\b\u0017\u0010\u0006R\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\b\u001a\u0004\b\u001a\u0010\u0006R\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\b\u001a\u0004\b\u001d\u0010\u0006R\u001d\u0010\u001f\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\b\u001a\u0004\b \u0010\u0006R\u001d\u0010\"\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\b\u001a\u0004\b#\u0010\u0006\u00a8\u0006'"}, d2={"Lcom/facebook/business/cloudbridge/commons/config/CliktClusterMetadata;", "Lcom/github/ajalt/clikt/parameters/groups/OptionGroup;", "()V", "buildType", "", "getBuildType", "()Ljava/lang/String;", "buildType$delegate", "Lkotlin/properties/ReadOnlyProperty;", "clusterKeyId", "getClusterKeyId", "clusterKeyId$delegate", "instanceType", "getInstanceType", "instanceType$delegate", "isQueueConsumer", "isQueueConsumer$delegate", "isQueueEnabled", "isQueueEnabled$delegate", "liteMetricsCollection", "getLiteMetricsCollection", "liteMetricsCollection$delegate", "mainStackName", "getMainStackName", "mainStackName$delegate", "multitenantFlag", "getMultitenantFlag", "multitenantFlag$delegate", "noOLM", "getNoOLM", "noOLM$delegate", "pixelAgnosticEnabled", "getPixelAgnosticEnabled", "pixelAgnosticEnabled$delegate", "projectId", "getProjectId", "projectId$delegate", "toEnvMap", "", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCliktClusterMetadata.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CliktClusterMetadata.kt\ncom/facebook/business/cloudbridge/commons/config/CliktClusterMetadata\n+ 2 FlagOption.kt\ncom/github/ajalt/clikt/parameters/options/FlagOptionKt\n*L\n1#1,120:1\n204#2,23:121\n204#2,23:144\n204#2,23:167\n204#2,23:190\n204#2,23:213\n204#2,23:236\n*S KotlinDebug\n*F\n+ 1 CliktClusterMetadata.kt\ncom/facebook/business/cloudbridge/commons/config/CliktClusterMetadata\n*L\n32#1:121,23\n43#1:144,23\n51#1:167,23\n56#1:190,23\n61#1:213,23\n69#1:236,23\n*E\n"})
public final class CliktClusterMetadata
extends OptionGroup {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final ReadOnlyProperty multitenantFlag$delegate;
    @NotNull
    private final ReadOnlyProperty projectId$delegate;
    @NotNull
    private final ReadOnlyProperty instanceType$delegate;
    @NotNull
    private final ReadOnlyProperty buildType$delegate;
    @NotNull
    private final ReadOnlyProperty clusterKeyId$delegate;
    @NotNull
    private final ReadOnlyProperty noOLM$delegate;
    @NotNull
    private final ReadOnlyProperty mainStackName$delegate;
    @NotNull
    private final ReadOnlyProperty liteMetricsCollection$delegate;
    @NotNull
    private final ReadOnlyProperty isQueueConsumer$delegate;
    @NotNull
    private final ReadOnlyProperty isQueueEnabled$delegate;
    @NotNull
    private final ReadOnlyProperty pixelAgnosticEnabled$delegate;

    public CliktClusterMetadata() {
        super(null, null, 3, null);
        String[] stringArray = new String[]{"--no-multi-tenant"};
        FlagOption $this$convert$iv = FlagOptionKt.flag$default((OptionWithValues)OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"multi-tenant option", null, (boolean)false, (String)"CAPIG_MULTITENANT", null, null, null, (int)236, null), (String[])stringArray, (boolean)false, (String)"enable", (int)2, null);
        boolean $i$f$convert = false;
        Function2 envTransform$iv = (Function2)new Function2<OptionTransformContext, String, String>($this$convert$iv){
            final /* synthetic */ FlagOption $this_convert;
            {
                this.$this_convert = $receiver;
                super(2);
            }

            /*
             * WARNING - void declaration
             */
            public final String invoke(@NotNull OptionTransformContext $this$null, @NotNull String it) {
                String string;
                Intrinsics.checkNotNullParameter((Object)$this$null, (String)"$this$null");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Object orig = this.$this_convert.getTransformEnvvar().invoke((Object)$this$null, (Object)it);
                try {
                    void it2;
                    boolean bl = (Boolean)orig;
                    OptionTransformContext $this$multitenantFlag_delegate_u24lambda_u240 = $this$null;
                    boolean bl2 = false;
                    string = String.valueOf((boolean)it2);
                }
                catch (UsageError err) {
                    throw err;
                }
                catch (Exception err) {
                    String string2 = err.getMessage();
                    if (string2 == null) {
                        string2 = "";
                    }
                    $this$null.fail(string2);
                    throw new KotlinNothingValueException();
                }
                return string;
            }
        };
        Function2 allTransform$iv = (Function2)new Function2<OptionTransformContext, List<? extends String>, String>($this$convert$iv){
            final /* synthetic */ FlagOption $this_convert;
            {
                this.$this_convert = $receiver;
                super(2);
            }

            /*
             * WARNING - void declaration
             */
            public final String invoke(@NotNull OptionTransformContext $this$null, @NotNull List<String> it) {
                String string;
                Intrinsics.checkNotNullParameter((Object)$this$null, (String)"$this$null");
                Intrinsics.checkNotNullParameter(it, (String)"it");
                Object orig = this.$this_convert.getTransformAll().invoke((Object)$this$null, it);
                try {
                    void it2;
                    boolean bl = (Boolean)orig;
                    OptionTransformContext $this$multitenantFlag_delegate_u24lambda_u240 = $this$null;
                    boolean bl2 = false;
                    string = String.valueOf((boolean)it2);
                }
                catch (UsageError err) {
                    throw err;
                }
                catch (Exception err) {
                    String string2 = err.getMessage();
                    if (string2 == null) {
                        string2 = "";
                    }
                    $this$null.fail(string2);
                    throw new KotlinNothingValueException();
                }
                return string;
            }
        };
        this.multitenantFlag$delegate = FlagOption.copy$default((FlagOption)$this$convert$iv, (Function2)envTransform$iv, (Function2)allTransform$iv, (Function2)special$$inlined$convert$3.INSTANCE, null, null, null, (boolean)false, null, null, null, (int)1016, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[0]);
        this.projectId$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"project ID", null, (boolean)false, (String)"PROJECT_ID", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[1]);
        this.instanceType$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"instance type", null, (boolean)false, (String)"INSTANCE_TYPE", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[2]);
        this.buildType$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"build type", null, (boolean)false, (String)"BUILD_TYPE", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[3]);
        this.clusterKeyId$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"cluster key id", null, (boolean)false, (String)"CLUSTER_KEY_ID", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[4]);
        $this$convert$iv = FlagOptionKt.flag$default((OptionWithValues)OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"no OLM", null, (boolean)false, (String)"NO_OLM", null, null, null, (int)236, null), (String[])new String[0], (boolean)false, null, (int)6, null);
        $i$f$convert = false;
        envTransform$iv = (Function2)new Function2<OptionTransformContext, String, String>($this$convert$iv){
            final /* synthetic */ FlagOption $this_convert;
            {
                this.$this_convert = $receiver;
                super(2);
            }

            /*
             * WARNING - void declaration
             */
            public final String invoke(@NotNull OptionTransformContext $this$null, @NotNull String it) {
                String string;
                Intrinsics.checkNotNullParameter((Object)$this$null, (String)"$this$null");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Object orig = this.$this_convert.getTransformEnvvar().invoke((Object)$this$null, (Object)it);
                try {
                    void it2;
                    boolean bl = (Boolean)orig;
                    OptionTransformContext $this$noOLM_delegate_u24lambda_u241 = $this$null;
                    boolean bl2 = false;
                    string = String.valueOf((boolean)it2);
                }
                catch (UsageError err) {
                    throw err;
                }
                catch (Exception err) {
                    String string2 = err.getMessage();
                    if (string2 == null) {
                        string2 = "";
                    }
                    $this$null.fail(string2);
                    throw new KotlinNothingValueException();
                }
                return string;
            }
        };
        allTransform$iv = (Function2)new Function2<OptionTransformContext, List<? extends String>, String>($this$convert$iv){
            final /* synthetic */ FlagOption $this_convert;
            {
                this.$this_convert = $receiver;
                super(2);
            }

            /*
             * WARNING - void declaration
             */
            public final String invoke(@NotNull OptionTransformContext $this$null, @NotNull List<String> it) {
                String string;
                Intrinsics.checkNotNullParameter((Object)$this$null, (String)"$this$null");
                Intrinsics.checkNotNullParameter(it, (String)"it");
                Object orig = this.$this_convert.getTransformAll().invoke((Object)$this$null, it);
                try {
                    void it2;
                    boolean bl = (Boolean)orig;
                    OptionTransformContext $this$noOLM_delegate_u24lambda_u241 = $this$null;
                    boolean bl2 = false;
                    string = String.valueOf((boolean)it2);
                }
                catch (UsageError err) {
                    throw err;
                }
                catch (Exception err) {
                    String string2 = err.getMessage();
                    if (string2 == null) {
                        string2 = "";
                    }
                    $this$null.fail(string2);
                    throw new KotlinNothingValueException();
                }
                return string;
            }
        };
        this.noOLM$delegate = FlagOption.copy$default((FlagOption)$this$convert$iv, (Function2)envTransform$iv, (Function2)allTransform$iv, (Function2)special$$inlined$convert$6.INSTANCE, null, null, null, (boolean)false, null, null, null, (int)1016, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[5]);
        this.mainStackName$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"cloudformation stack name", null, (boolean)false, (String)"MAIN_STACK_NAME", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[6]);
        $this$convert$iv = FlagOptionKt.flag$default((OptionWithValues)OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"enable lite metrics collection", null, (boolean)false, (String)"LITE_METRICS_COLLECTION", null, null, null, (int)236, null), (String[])new String[0], (boolean)false, null, (int)6, null);
        $i$f$convert = false;
        envTransform$iv = (Function2)new Function2<OptionTransformContext, String, String>($this$convert$iv){
            final /* synthetic */ FlagOption $this_convert;
            {
                this.$this_convert = $receiver;
                super(2);
            }

            /*
             * WARNING - void declaration
             */
            public final String invoke(@NotNull OptionTransformContext $this$null, @NotNull String it) {
                String string;
                Intrinsics.checkNotNullParameter((Object)$this$null, (String)"$this$null");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Object orig = this.$this_convert.getTransformEnvvar().invoke((Object)$this$null, (Object)it);
                try {
                    void it2;
                    boolean bl = (Boolean)orig;
                    OptionTransformContext $this$liteMetricsCollection_delegate_u24lambda_u242 = $this$null;
                    boolean bl2 = false;
                    string = String.valueOf((boolean)it2);
                }
                catch (UsageError err) {
                    throw err;
                }
                catch (Exception err) {
                    String string2 = err.getMessage();
                    if (string2 == null) {
                        string2 = "";
                    }
                    $this$null.fail(string2);
                    throw new KotlinNothingValueException();
                }
                return string;
            }
        };
        allTransform$iv = (Function2)new Function2<OptionTransformContext, List<? extends String>, String>($this$convert$iv){
            final /* synthetic */ FlagOption $this_convert;
            {
                this.$this_convert = $receiver;
                super(2);
            }

            /*
             * WARNING - void declaration
             */
            public final String invoke(@NotNull OptionTransformContext $this$null, @NotNull List<String> it) {
                String string;
                Intrinsics.checkNotNullParameter((Object)$this$null, (String)"$this$null");
                Intrinsics.checkNotNullParameter(it, (String)"it");
                Object orig = this.$this_convert.getTransformAll().invoke((Object)$this$null, it);
                try {
                    void it2;
                    boolean bl = (Boolean)orig;
                    OptionTransformContext $this$liteMetricsCollection_delegate_u24lambda_u242 = $this$null;
                    boolean bl2 = false;
                    string = String.valueOf((boolean)it2);
                }
                catch (UsageError err) {
                    throw err;
                }
                catch (Exception err) {
                    String string2 = err.getMessage();
                    if (string2 == null) {
                        string2 = "";
                    }
                    $this$null.fail(string2);
                    throw new KotlinNothingValueException();
                }
                return string;
            }
        };
        this.liteMetricsCollection$delegate = FlagOption.copy$default((FlagOption)$this$convert$iv, (Function2)envTransform$iv, (Function2)allTransform$iv, (Function2)special$$inlined$convert$9.INSTANCE, null, null, null, (boolean)false, null, null, null, (int)1016, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[7]);
        $this$convert$iv = FlagOptionKt.flag$default((OptionWithValues)OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"whether the current pod is a queue consumer", null, (boolean)false, (String)"IS_QUEUE_CONSUMER", null, null, null, (int)236, null), (String[])new String[0], (boolean)false, null, (int)6, null);
        $i$f$convert = false;
        envTransform$iv = (Function2)new Function2<OptionTransformContext, String, String>($this$convert$iv){
            final /* synthetic */ FlagOption $this_convert;
            {
                this.$this_convert = $receiver;
                super(2);
            }

            /*
             * WARNING - void declaration
             */
            public final String invoke(@NotNull OptionTransformContext $this$null, @NotNull String it) {
                String string;
                Intrinsics.checkNotNullParameter((Object)$this$null, (String)"$this$null");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Object orig = this.$this_convert.getTransformEnvvar().invoke((Object)$this$null, (Object)it);
                try {
                    void it2;
                    boolean bl = (Boolean)orig;
                    OptionTransformContext $this$isQueueConsumer_delegate_u24lambda_u243 = $this$null;
                    boolean bl2 = false;
                    string = String.valueOf((boolean)it2);
                }
                catch (UsageError err) {
                    throw err;
                }
                catch (Exception err) {
                    String string2 = err.getMessage();
                    if (string2 == null) {
                        string2 = "";
                    }
                    $this$null.fail(string2);
                    throw new KotlinNothingValueException();
                }
                return string;
            }
        };
        allTransform$iv = (Function2)new Function2<OptionTransformContext, List<? extends String>, String>($this$convert$iv){
            final /* synthetic */ FlagOption $this_convert;
            {
                this.$this_convert = $receiver;
                super(2);
            }

            /*
             * WARNING - void declaration
             */
            public final String invoke(@NotNull OptionTransformContext $this$null, @NotNull List<String> it) {
                String string;
                Intrinsics.checkNotNullParameter((Object)$this$null, (String)"$this$null");
                Intrinsics.checkNotNullParameter(it, (String)"it");
                Object orig = this.$this_convert.getTransformAll().invoke((Object)$this$null, it);
                try {
                    void it2;
                    boolean bl = (Boolean)orig;
                    OptionTransformContext $this$isQueueConsumer_delegate_u24lambda_u243 = $this$null;
                    boolean bl2 = false;
                    string = String.valueOf((boolean)it2);
                }
                catch (UsageError err) {
                    throw err;
                }
                catch (Exception err) {
                    String string2 = err.getMessage();
                    if (string2 == null) {
                        string2 = "";
                    }
                    $this$null.fail(string2);
                    throw new KotlinNothingValueException();
                }
                return string;
            }
        };
        this.isQueueConsumer$delegate = FlagOption.copy$default((FlagOption)$this$convert$iv, (Function2)envTransform$iv, (Function2)allTransform$iv, (Function2)special$$inlined$convert$12.INSTANCE, null, null, null, (boolean)false, null, null, null, (int)1016, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[8]);
        $this$convert$iv = FlagOptionKt.flag$default((OptionWithValues)OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"whether the current cluster has queue enabled", null, (boolean)false, (String)"IS_QUEUE_ENABLED", null, null, null, (int)236, null), (String[])new String[0], (boolean)false, null, (int)6, null);
        $i$f$convert = false;
        envTransform$iv = (Function2)new Function2<OptionTransformContext, String, String>($this$convert$iv){
            final /* synthetic */ FlagOption $this_convert;
            {
                this.$this_convert = $receiver;
                super(2);
            }

            /*
             * WARNING - void declaration
             */
            public final String invoke(@NotNull OptionTransformContext $this$null, @NotNull String it) {
                String string;
                Intrinsics.checkNotNullParameter((Object)$this$null, (String)"$this$null");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Object orig = this.$this_convert.getTransformEnvvar().invoke((Object)$this$null, (Object)it);
                try {
                    void it2;
                    boolean bl = (Boolean)orig;
                    OptionTransformContext $this$isQueueEnabled_delegate_u24lambda_u244 = $this$null;
                    boolean bl2 = false;
                    string = String.valueOf((boolean)it2);
                }
                catch (UsageError err) {
                    throw err;
                }
                catch (Exception err) {
                    String string2 = err.getMessage();
                    if (string2 == null) {
                        string2 = "";
                    }
                    $this$null.fail(string2);
                    throw new KotlinNothingValueException();
                }
                return string;
            }
        };
        allTransform$iv = (Function2)new Function2<OptionTransformContext, List<? extends String>, String>($this$convert$iv){
            final /* synthetic */ FlagOption $this_convert;
            {
                this.$this_convert = $receiver;
                super(2);
            }

            /*
             * WARNING - void declaration
             */
            public final String invoke(@NotNull OptionTransformContext $this$null, @NotNull List<String> it) {
                String string;
                Intrinsics.checkNotNullParameter((Object)$this$null, (String)"$this$null");
                Intrinsics.checkNotNullParameter(it, (String)"it");
                Object orig = this.$this_convert.getTransformAll().invoke((Object)$this$null, it);
                try {
                    void it2;
                    boolean bl = (Boolean)orig;
                    OptionTransformContext $this$isQueueEnabled_delegate_u24lambda_u244 = $this$null;
                    boolean bl2 = false;
                    string = String.valueOf((boolean)it2);
                }
                catch (UsageError err) {
                    throw err;
                }
                catch (Exception err) {
                    String string2 = err.getMessage();
                    if (string2 == null) {
                        string2 = "";
                    }
                    $this$null.fail(string2);
                    throw new KotlinNothingValueException();
                }
                return string;
            }
        };
        this.isQueueEnabled$delegate = FlagOption.copy$default((FlagOption)$this$convert$iv, (Function2)envTransform$iv, (Function2)allTransform$iv, (Function2)special$$inlined$convert$15.INSTANCE, null, null, null, (boolean)false, null, null, null, (int)1016, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[9]);
        $this$convert$iv = FlagOptionKt.flag$default((OptionWithValues)OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"whether the Pixels Agnostic Pipeline is enabled", null, (boolean)false, (String)"PIXEL_AGNOSTIC_ENABLED", null, null, null, (int)236, null), (String[])new String[0], (boolean)false, null, (int)6, null);
        $i$f$convert = false;
        envTransform$iv = (Function2)new Function2<OptionTransformContext, String, String>($this$convert$iv){
            final /* synthetic */ FlagOption $this_convert;
            {
                this.$this_convert = $receiver;
                super(2);
            }

            /*
             * WARNING - void declaration
             */
            public final String invoke(@NotNull OptionTransformContext $this$null, @NotNull String it) {
                String string;
                Intrinsics.checkNotNullParameter((Object)$this$null, (String)"$this$null");
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                Object orig = this.$this_convert.getTransformEnvvar().invoke((Object)$this$null, (Object)it);
                try {
                    void it2;
                    boolean bl = (Boolean)orig;
                    OptionTransformContext $this$pixelAgnosticEnabled_delegate_u24lambda_u245 = $this$null;
                    boolean bl2 = false;
                    string = String.valueOf((boolean)it2);
                }
                catch (UsageError err) {
                    throw err;
                }
                catch (Exception err) {
                    String string2 = err.getMessage();
                    if (string2 == null) {
                        string2 = "";
                    }
                    $this$null.fail(string2);
                    throw new KotlinNothingValueException();
                }
                return string;
            }
        };
        allTransform$iv = (Function2)new Function2<OptionTransformContext, List<? extends String>, String>($this$convert$iv){
            final /* synthetic */ FlagOption $this_convert;
            {
                this.$this_convert = $receiver;
                super(2);
            }

            /*
             * WARNING - void declaration
             */
            public final String invoke(@NotNull OptionTransformContext $this$null, @NotNull List<String> it) {
                String string;
                Intrinsics.checkNotNullParameter((Object)$this$null, (String)"$this$null");
                Intrinsics.checkNotNullParameter(it, (String)"it");
                Object orig = this.$this_convert.getTransformAll().invoke((Object)$this$null, it);
                try {
                    void it2;
                    boolean bl = (Boolean)orig;
                    OptionTransformContext $this$pixelAgnosticEnabled_delegate_u24lambda_u245 = $this$null;
                    boolean bl2 = false;
                    string = String.valueOf((boolean)it2);
                }
                catch (UsageError err) {
                    throw err;
                }
                catch (Exception err) {
                    String string2 = err.getMessage();
                    if (string2 == null) {
                        string2 = "";
                    }
                    $this$null.fail(string2);
                    throw new KotlinNothingValueException();
                }
                return string;
            }
        };
        this.pixelAgnosticEnabled$delegate = FlagOption.copy$default((FlagOption)$this$convert$iv, (Function2)envTransform$iv, (Function2)allTransform$iv, (Function2)special$$inlined$convert$18.INSTANCE, null, null, null, (boolean)false, null, null, null, (int)1016, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[10]);
    }

    private final String getMultitenantFlag() {
        return (String)this.multitenantFlag$delegate.getValue((Object)this, $$delegatedProperties[0]);
    }

    private final String getProjectId() {
        return (String)this.projectId$delegate.getValue((Object)this, $$delegatedProperties[1]);
    }

    private final String getInstanceType() {
        return (String)this.instanceType$delegate.getValue((Object)this, $$delegatedProperties[2]);
    }

    private final String getBuildType() {
        return (String)this.buildType$delegate.getValue((Object)this, $$delegatedProperties[3]);
    }

    private final String getClusterKeyId() {
        return (String)this.clusterKeyId$delegate.getValue((Object)this, $$delegatedProperties[4]);
    }

    private final String getNoOLM() {
        return (String)this.noOLM$delegate.getValue((Object)this, $$delegatedProperties[5]);
    }

    private final String getMainStackName() {
        return (String)this.mainStackName$delegate.getValue((Object)this, $$delegatedProperties[6]);
    }

    private final String getLiteMetricsCollection() {
        return (String)this.liteMetricsCollection$delegate.getValue((Object)this, $$delegatedProperties[7]);
    }

    private final String isQueueConsumer() {
        return (String)this.isQueueConsumer$delegate.getValue((Object)this, $$delegatedProperties[8]);
    }

    private final String isQueueEnabled() {
        return (String)this.isQueueEnabled$delegate.getValue((Object)this, $$delegatedProperties[9]);
    }

    private final String getPixelAgnosticEnabled() {
        return (String)this.pixelAgnosticEnabled$delegate.getValue((Object)this, $$delegatedProperties[10]);
    }

    @NotNull
    public final Map<String, String> toEnvMap() {
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"CAPIG_MULTITENANT", (Object)this.getMultitenantFlag()), TuplesKt.to((Object)"PROJECT_ID", (Object)this.getProjectId()), TuplesKt.to((Object)"INSTANCE_TYPE", (Object)this.getInstanceType()), TuplesKt.to((Object)"BUILD_TYPE", (Object)this.getBuildType()), TuplesKt.to((Object)"NO_OLM", (Object)this.getNoOLM()), TuplesKt.to((Object)"MAIN_STACK_NAME", (Object)this.getMainStackName()), TuplesKt.to((Object)"CLUSTER_KEY_ID", (Object)this.getClusterKeyId()), TuplesKt.to((Object)"LITE_METRICS_COLLECTION", (Object)this.getLiteMetricsCollection()), TuplesKt.to((Object)"IS_QUEUE_CONSUMER", (Object)this.isQueueConsumer()), TuplesKt.to((Object)"IS_QUEUE_ENABLED", (Object)this.isQueueEnabled()), TuplesKt.to((Object)"PIXEL_AGNOSTIC_ENABLED", (Object)this.getPixelAgnosticEnabled())};
        return CliktClusterMetadataKt.access$filterNotNullValues(MapsKt.mapOf((Pair[])pairArray));
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktClusterMetadata.class, "multitenantFlag", "getMultitenantFlag()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktClusterMetadata.class, "projectId", "getProjectId()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktClusterMetadata.class, "instanceType", "getInstanceType()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktClusterMetadata.class, "buildType", "getBuildType()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktClusterMetadata.class, "clusterKeyId", "getClusterKeyId()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktClusterMetadata.class, "noOLM", "getNoOLM()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktClusterMetadata.class, "mainStackName", "getMainStackName()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktClusterMetadata.class, "liteMetricsCollection", "getLiteMetricsCollection()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktClusterMetadata.class, "isQueueConsumer", "isQueueConsumer()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktClusterMetadata.class, "isQueueEnabled", "isQueueEnabled()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktClusterMetadata.class, "pixelAgnosticEnabled", "getPixelAgnosticEnabled()Ljava/lang/String;", 0)))};
        $$delegatedProperties = kPropertyArray;
    }
}

