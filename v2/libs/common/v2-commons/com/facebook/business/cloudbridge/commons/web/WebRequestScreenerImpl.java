/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.commons.web;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.CIDR;
import com.facebook.business.cloudbridge.commons.web.WebRequestScreener;
import com.facebook.business.cloudbridge.commons.web.WebRequestScreenerImpl$listenToFlags$1$invokeSuspend$;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\r\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001f B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\b\u001a\u0010\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00040\u00040\tH\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\rH\u0016J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u000e\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\rJ\u000e\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\rJ\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u0012\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u001d*\u00020\u001eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0010\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00040\u00040\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006!"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreenerImpl;", "Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreener;", "()V", "defaultConfig", "Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreenerImpl$Config;", "extraFlagsConfig", "Ljava/util/concurrent/atomic/AtomicReference;", "kotlin.jvm.PlatformType", "configs", "", "isAddressRangeBlocklisted", "", "host", "", "isHeaderRestricted", "header", "isHostNameBlocklisted", "isHostRestricted", "isValidHeaderName", "name", "isValidHeaderValue", "value", "listenToFlags", "", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "parseToSet", "", "", "Companion", "Config", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
@SourceDebugExtension(value={"SMAP\nWebRequestScreenerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebRequestScreenerImpl.kt\ncom/facebook/business/cloudbridge/commons/web/WebRequestScreenerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,184:1\n1755#2,3:185\n1755#2,2:188\n1755#2,3:190\n1757#2:193\n1755#2,3:195\n1557#2:199\n1628#2,3:200\n1557#2:203\n1628#2,3:204\n12511#3:194\n12512#3:198\n*S KotlinDebug\n*F\n+ 1 WebRequestScreenerImpl.kt\ncom/facebook/business/cloudbridge/commons/web/WebRequestScreenerImpl\n*L\n156#1:185,3\n167#1:188,2\n168#1:190,3\n167#1:193\n175#1:195,3\n182#1:199\n182#1:200,3\n72#1:203\n72#1:204,3\n174#1:194\n174#1:198\n*E\n"})
public final class WebRequestScreenerImpl
implements WebRequestScreener {
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final AtomicReference<Config> extraFlagsConfig = new AtomicReference<Config>(new Config(null, SetsKt.emptySet(), CollectionsKt.emptyList(), SetsKt.emptySet()));
    @NotNull
    private final Config defaultConfig = new Config(HEADER_BLOCK_REGEX, HEADER_BLOCK_LIST, HOST_BLOCK_CIDR_LIST, HOST_ADDRESS_BLOCK_LIST);
    @NotNull
    private static final Regex HEADER_BLOCK_REGEX;
    @NotNull
    private static final Regex HEADER_NAME_REGEX;
    @NotNull
    private static final Regex HEADER_VALUE_REGEX;
    @NotNull
    private static final Set<String> HEADER_BLOCK_LIST;
    @NotNull
    private static final Set<String> HOST_ADDRESS_BLOCK_LIST;
    @NotNull
    private static final List<CIDR> HOST_BLOCK_CIDR_LIST;
    @NotNull
    private static final String FLAG_SET_NAME = "web_request_screener";
    @NotNull
    private static final String FLAG_HEADER_BLOCK_REGEX = "header_block_regex";
    @NotNull
    private static final String FLAG_HEADER_BLOCK_LIST = "header_block_list";
    @NotNull
    private static final String FLAG_HOST_BLOCK_CIDR_LIST = "host_block_cidr_list";
    @NotNull
    private static final String FLAG_HOST_BLOCK_LIST = "host_block_list";

    @Inject
    public WebRequestScreenerImpl() {
    }

    public final boolean isValidHeaderName(@NotNull String name) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        return HEADER_NAME_REGEX.matches((CharSequence)name);
    }

    public final boolean isValidHeaderValue(@NotNull String value) {
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        return HEADER_VALUE_REGEX.matches((CharSequence)value);
    }

    public final void listenToFlags(@NotNull CloudbridgeFlags flags, @NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        BuildersKt.launch$default((CoroutineScope)scopes.newScope("WebRequestScreener_flags_listener"), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(flags, this, null){
            int label;
            final /* synthetic */ CloudbridgeFlags $flags;
            final /* synthetic */ WebRequestScreenerImpl this$0;
            {
                this.$flags = $flags;
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var8_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.label = 1;
                        v0 = this.$flags.watch("web_request_screener", (Continuation)this);
                        if (v0 == var8_2) {
                            return var8_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl13:
                        // 2 sources

                        $this$map$iv = (Flow)v0;
                        var3_4 = this.this$0;
                        $i$f$map = false;
                        $this$unsafeTransform$iv$iv = $this$map$iv;
                        $i$f$unsafeTransform = false;
                        $i$f$unsafeFlow = false;
                        this.label = 2;
                        v1 = FlowKt.collect((Flow)FlowKt.onEach((Flow)((Flow)new Flow<Config>($this$unsafeTransform$iv$iv, var3_4){
                            final /* synthetic */ Flow $this_unsafeTransform$inlined;
                            final /* synthetic */ WebRequestScreenerImpl this$0;
                            {
                                this.$this_unsafeTransform$inlined = flow;
                                this.this$0 = webRequestScreenerImpl;
                            }

                            @Nullable
                            public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
                                Continuation continuation = $completion;
                                FlowCollector $this$unsafeTransform_u24lambda_u240 = collector;
                                boolean bl = false;
                                Object object = this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240, this.this$0){
                                    final /* synthetic */ FlowCollector $this_unsafeFlow;
                                    final /* synthetic */ WebRequestScreenerImpl this$0;
                                    {
                                        this.$this_unsafeFlow = $receiver;
                                        this.this$0 = webRequestScreenerImpl;
                                    }

                                    /*
                                     * Unable to fully structure code
                                     */
                                    @Nullable
                                    public final Object emit(Object var1_1, @NotNull Continuation $completion) {
                                        if (!($completion instanceof listenToFlags$1$invokeSuspend$$inlined$map$1$2$1)) ** GOTO lbl-1000
                                        var3_3 = $completion;
                                        if ((var3_3.label & -2147483648) != 0) {
                                            var3_3.label -= -2147483648;
                                        } else lbl-1000:
                                        // 2 sources

                                        {
                                            $continuation = new ContinuationImpl(this, $completion){
                                                /* synthetic */ Object result;
                                                int label;
                                                Object L$0;
                                                final /* synthetic */ listenToFlags$1$invokeSuspend$$inlined$map$1$2 this$0;
                                                {
                                                    this.this$0 = this$0;
                                                    super($completion);
                                                }

                                                @Nullable
                                                public final Object invokeSuspend(@NotNull Object $result) {
                                                    this.result = $result;
                                                    this.label |= Integer.MIN_VALUE;
                                                    return this.this$0.emit(null, (Continuation)this);
                                                }
                                            };
                                        }
                                        $result = $continuation.result;
                                        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        switch ($continuation.label) {
                                            case 0: {
                                                ResultKt.throwOnFailure((Object)$result);
                                                var6_6 = value;
                                                $this$map_u24lambda_u245 = this.$this_unsafeFlow;
                                                $i$a$-unsafeTransform-FlowKt__TransformKt$map$1 = false;
                                                var9_10 = $this$map_u24lambda_u245;
                                                (Continuation)$continuation;
                                                component = (CloudbridgeFlagSet)value;
                                                $i$a$-map-WebRequestScreenerImpl$listenToFlags$1$1 = false;
                                                v0 = component.getString("header_block_regex");
                                                if (v0 != null) {
                                                    it = v0;
                                                    $i$a$-let-WebRequestScreenerImpl$listenToFlags$1$1$headerBlockRegex$1 = false;
                                                    v1 = new Regex(it);
                                                } else {
                                                    v1 = null;
                                                }
                                                headerBlockRegex = v1;
                                                v2 = component.getString("header_block_list");
                                                headerBlockList = v2 != null ? WebRequestScreenerImpl.access$parseToSet(this.this$0, v2) : null;
                                                v3 = component.getString("host_block_cidr_list");
                                                if (v3 != null && (v3 = WebRequestScreenerImpl.access$parseToSet(this.this$0, (CharSequence)v3)) != null) {
                                                    $this$map$iv = (Iterable)v3;
                                                    $i$f$map = false;
                                                    var18_19 = $this$map$iv;
                                                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                                    $i$f$mapTo = false;
                                                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                                                        var23_24 = (String)item$iv$iv;
                                                        var24_25 = destination$iv$iv;
                                                        $i$a$-map-WebRequestScreenerImpl$listenToFlags$1$1$hostBlockCidr$1 = false;
                                                        var24_25.add(CIDR.Companion.create((String)it));
                                                    }
                                                    v4 = (List)destination$iv$iv;
                                                } else {
                                                    v4 = null;
                                                }
                                                hostBlockCidr = v4;
                                                v5 = component.getString("host_block_list");
                                                hostBlockList = v5 != null ? WebRequestScreenerImpl.access$parseToSet(this.this$0, v5) : null;
                                                v6 = headerBlockList;
                                                if (v6 == null) {
                                                    v6 = SetsKt.emptySet();
                                                }
                                                if ((v7 = hostBlockCidr) == null) {
                                                    v7 = CollectionsKt.emptyList();
                                                }
                                                if ((v8 = hostBlockList) == null) {
                                                    v8 = SetsKt.emptySet();
                                                }
                                                $continuation.label = 1;
                                                v9 = var9_10.emit((Object)new Config(headerBlockRegex, v6, v7, v8), (Continuation)$continuation);
                                                if (v9 == var5_5) {
                                                    return var5_5;
                                                }
                                                ** GOTO lbl68
                                            }
                                            case 1: {
                                                $i$a$-unsafeTransform-FlowKt__TransformKt$map$1 = false;
                                                ResultKt.throwOnFailure((Object)$result);
                                                v9 = $result;
lbl68:
                                                // 2 sources

                                                return Unit.INSTANCE;
                                            }
                                        }
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                }, $completion);
                                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                    return object;
                                }
                                return Unit.INSTANCE;
                            }
                        }), (Function2)((Function2)new Function2<Config, Continuation<? super Unit>, Object>(this.this$0, null){
                            int label;
                            /* synthetic */ Object L$0;
                            final /* synthetic */ WebRequestScreenerImpl this$0;
                            {
                                this.this$0 = $receiver;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        Config it = (Config)this.L$0;
                                        WebRequestScreenerImpl.access$getExtraFlagsConfig$p(this.this$0).set(it);
                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                                var3_3.L$0 = value;
                                return (Continuation)var3_3;
                            }

                            public final Object invoke(Config p1, Continuation<? super Unit> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        })), (Continuation)((Continuation)this));
                        if (v1 == var8_2) {
                            return var8_2;
                        }
                        ** GOTO lbl29
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl29:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    @Override
    public boolean isHeaderRestricted(@NotNull String header) {
        boolean bl;
        block3: {
            Intrinsics.checkNotNullParameter((Object)header, (String)"header");
            String string = header.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toLowerCase(...)");
            String lowercaseHeader = string;
            Iterable $this$any$iv = this.configs();
            boolean $i$f$any = false;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                bl = false;
            } else {
                for (Object element$iv : $this$any$iv) {
                    Config config = (Config)element$iv;
                    boolean bl2 = false;
                    Regex regex = config.getHeaderBlockRegex();
                    if (!((regex != null ? regex.containsMatchIn((CharSequence)lowercaseHeader) : false) || config.getHeaderBlockList().contains(lowercaseHeader))) continue;
                    bl = true;
                    break block3;
                }
                bl = false;
            }
        }
        return bl;
    }

    @Override
    public boolean isHostRestricted(@NotNull String host) {
        Intrinsics.checkNotNullParameter((Object)host, (String)"host");
        return this.isHostNameBlocklisted(host) || this.isAddressRangeBlocklisted(host);
    }

    private final boolean isHostNameBlocklisted(String host) {
        boolean bl;
        block7: {
            Iterable $this$any$iv = this.configs();
            boolean $i$f$any = false;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                bl = false;
            } else {
                for (Object element$iv : $this$any$iv) {
                    boolean bl2;
                    block6: {
                        Config config = (Config)element$iv;
                        boolean bl3 = false;
                        Iterable $this$any$iv2 = config.getHostBlockList();
                        boolean $i$f$any2 = false;
                        if ($this$any$iv2 instanceof Collection && ((Collection)$this$any$iv2).isEmpty()) {
                            bl2 = false;
                        } else {
                            for (Object element$iv2 : $this$any$iv2) {
                                String it = (String)element$iv2;
                                boolean bl4 = false;
                                if (!StringsKt.equals((String)it, (String)host, (boolean)true)) continue;
                                bl2 = true;
                                break block6;
                            }
                            bl2 = false;
                        }
                    }
                    if (!bl2) continue;
                    bl = true;
                    break block7;
                }
                bl = false;
            }
        }
        return bl;
    }

    private final boolean isAddressRangeBlocklisted(String host) {
        boolean bl;
        block9: {
            InetAddress[] addresses = InetAddress.getAllByName(host);
            Intrinsics.checkNotNull((Object)addresses);
            InetAddress[] $this$any$iv = addresses;
            boolean $i$f$any = false;
            int n = $this$any$iv.length;
            for (int i = 0; i < n; ++i) {
                boolean bl2;
                block8: {
                    InetAddress element$iv;
                    InetAddress address = element$iv = $this$any$iv[i];
                    boolean bl3 = false;
                    Iterable $this$any$iv2 = this.configs();
                    boolean $i$f$any2 = false;
                    if ($this$any$iv2 instanceof Collection && ((Collection)$this$any$iv2).isEmpty()) {
                        bl2 = false;
                    } else {
                        for (Object element$iv2 : $this$any$iv2) {
                            boolean bl4;
                            block7: {
                                Config config = (Config)element$iv2;
                                boolean bl5 = false;
                                Iterable $this$any$iv3 = config.getHostBlockCidrList();
                                boolean $i$f$any3 = false;
                                if ($this$any$iv3 instanceof Collection && ((Collection)$this$any$iv3).isEmpty()) {
                                    bl4 = false;
                                } else {
                                    for (Object element$iv3 : $this$any$iv3) {
                                        CIDR cidr = (CIDR)element$iv3;
                                        boolean bl6 = false;
                                        Intrinsics.checkNotNull((Object)address);
                                        if (!cidr.matches(address)) continue;
                                        bl4 = true;
                                        break block7;
                                    }
                                    bl4 = false;
                                }
                            }
                            if (!bl4) continue;
                            bl2 = true;
                            break block8;
                        }
                        bl2 = false;
                    }
                }
                if (!bl2) continue;
                bl = true;
                break block9;
            }
            bl = false;
        }
        return bl;
    }

    private final List<Config> configs() {
        Object[] objectArray = new Config[]{this.defaultConfig, this.extraFlagsConfig.get()};
        return CollectionsKt.listOf((Object[])objectArray);
    }

    private final Set<String> parseToSet(CharSequence $this$parseToSet) {
        String it;
        Collection collection;
        Iterable $this$mapTo$iv$iv;
        String[] stringArray = new String[]{","};
        Iterable $this$map$iv = StringsKt.split$default((CharSequence)$this$parseToSet, (String[])stringArray, (boolean)false, (int)0, (int)6, null);
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            String string = (String)item$iv$iv;
            collection = destination$iv$iv;
            boolean bl = false;
            collection.add(((Object)StringsKt.trim((CharSequence)it)).toString());
        }
        $this$map$iv = (List)destination$iv$iv;
        $i$f$map = false;
        $this$mapTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            it = (String)item$iv$iv;
            collection = destination$iv$iv;
            boolean bl = false;
            String string = it.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toLowerCase(...)");
            collection.add(string);
        }
        return CollectionsKt.toSet((Iterable)((List)destination$iv$iv));
    }

    public static final /* synthetic */ AtomicReference access$getExtraFlagsConfig$p(WebRequestScreenerImpl $this) {
        return $this.extraFlagsConfig;
    }

    public static final /* synthetic */ Set access$parseToSet(WebRequestScreenerImpl $this, CharSequence $receiver) {
        return $this.parseToSet($receiver);
    }

    /*
     * WARNING - void declaration
     */
    static {
        void var3_3;
        void $this$mapTo$iv$iv;
        Companion = new Companion(null);
        HEADER_BLOCK_REGEX = new Regex("(?i)x-aws|x-google|^x-fb-|metadata|^proxy-|^sec-");
        HEADER_NAME_REGEX = new Regex("^[!#$%&'*+\\-.^_`|~0-9A-Za-z]+$");
        HEADER_VALUE_REGEX = new Regex("^[\\t\\x20-\\x7E]+$");
        Object[] objectArray = new String[]{"Accept-Charset", "Accept-Encoding", "Access-Control-Request-Headers", "Access-Control-Request-Method", "Connection", "Content-Length", "Cookie", "Date", "DNT", "Expect", "Host", "Keep-Alive", "Origin", "Permissions-Policy", "Referer", "TE", "Trailer", "Transfer-Encoding", "Upgrade", "Via", "X-HTTP-CONNECT", "X-HTTP-TRACE", "X-HTTP-TRACK", "X-HTTP-CONNECT-Override", "X-HTTP-TRACE-Override", "X-HTTP-TRACK-Override", "X-CONNECT-Override", "X-TRACE-Override", "X-TRACK-Override"};
        Iterable $this$map$iv = CollectionsKt.listOf((Object[])objectArray);
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            String string = (String)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            String string2 = it.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
            collection.add(string2);
        }
        HEADER_BLOCK_LIST = CollectionsKt.toSet((Iterable)((List)var3_3));
        HOST_ADDRESS_BLOCK_LIST = SetsKt.setOf((Object)"metadata.google.internal");
        objectArray = new CIDR[]{CIDR.Companion.create("[fd00:ec2::254]/128"), CIDR.Companion.create("169.254.169.254/32"), CIDR.Companion.create("2001:db8:1234:1a00::/56"), CIDR.Companion.create("127.0.0.1/32"), CIDR.Companion.create("10.0.0.0/8"), CIDR.Companion.create("172.16.0.0/12"), CIDR.Companion.create("192.168.0.0/16")};
        HOST_BLOCK_CIDR_LIST = CollectionsKt.listOf((Object[])objectArray);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreenerImpl$Companion;", "", "()V", "FLAG_HEADER_BLOCK_LIST", "", "FLAG_HEADER_BLOCK_REGEX", "FLAG_HOST_BLOCK_CIDR_LIST", "FLAG_HOST_BLOCK_LIST", "FLAG_SET_NAME", "HEADER_BLOCK_LIST", "", "HEADER_BLOCK_REGEX", "Lkotlin/text/Regex;", "HEADER_NAME_REGEX", "HEADER_VALUE_REGEX", "HOST_ADDRESS_BLOCK_LIST", "HOST_BLOCK_CIDR_LIST", "", "Lcom/facebook/business/cloudbridge/commons/web/CIDR;", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003JE\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0006H\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r\u00a8\u0006\u001e"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreenerImpl$Config;", "", "headerBlockRegex", "Lkotlin/text/Regex;", "headerBlockList", "", "", "hostBlockCidrList", "", "Lcom/facebook/business/cloudbridge/commons/web/CIDR;", "hostBlockList", "(Lkotlin/text/Regex;Ljava/util/Set;Ljava/util/List;Ljava/util/Set;)V", "getHeaderBlockList", "()Ljava/util/Set;", "getHeaderBlockRegex", "()Lkotlin/text/Regex;", "getHostBlockCidrList", "()Ljava/util/List;", "getHostBlockList", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
    private static final class Config {
        @Nullable
        private final Regex headerBlockRegex;
        @NotNull
        private final Set<String> headerBlockList;
        @NotNull
        private final List<CIDR> hostBlockCidrList;
        @NotNull
        private final Set<String> hostBlockList;

        public Config(@Nullable Regex headerBlockRegex, @NotNull Set<String> headerBlockList, @NotNull List<CIDR> hostBlockCidrList, @NotNull Set<String> hostBlockList) {
            Intrinsics.checkNotNullParameter(headerBlockList, (String)"headerBlockList");
            Intrinsics.checkNotNullParameter(hostBlockCidrList, (String)"hostBlockCidrList");
            Intrinsics.checkNotNullParameter(hostBlockList, (String)"hostBlockList");
            this.headerBlockRegex = headerBlockRegex;
            this.headerBlockList = headerBlockList;
            this.hostBlockCidrList = hostBlockCidrList;
            this.hostBlockList = hostBlockList;
        }

        @Nullable
        public final Regex getHeaderBlockRegex() {
            return this.headerBlockRegex;
        }

        @NotNull
        public final Set<String> getHeaderBlockList() {
            return this.headerBlockList;
        }

        @NotNull
        public final List<CIDR> getHostBlockCidrList() {
            return this.hostBlockCidrList;
        }

        @NotNull
        public final Set<String> getHostBlockList() {
            return this.hostBlockList;
        }

        @Nullable
        public final Regex component1() {
            return this.headerBlockRegex;
        }

        @NotNull
        public final Set<String> component2() {
            return this.headerBlockList;
        }

        @NotNull
        public final List<CIDR> component3() {
            return this.hostBlockCidrList;
        }

        @NotNull
        public final Set<String> component4() {
            return this.hostBlockList;
        }

        @NotNull
        public final Config copy(@Nullable Regex headerBlockRegex, @NotNull Set<String> headerBlockList, @NotNull List<CIDR> hostBlockCidrList, @NotNull Set<String> hostBlockList) {
            Intrinsics.checkNotNullParameter(headerBlockList, (String)"headerBlockList");
            Intrinsics.checkNotNullParameter(hostBlockCidrList, (String)"hostBlockCidrList");
            Intrinsics.checkNotNullParameter(hostBlockList, (String)"hostBlockList");
            return new Config(headerBlockRegex, headerBlockList, hostBlockCidrList, hostBlockList);
        }

        public static /* synthetic */ Config copy$default(Config config, Regex regex, Set set, List list, Set set2, int n, Object object) {
            if ((n & 1) != 0) {
                regex = config.headerBlockRegex;
            }
            if ((n & 2) != 0) {
                set = config.headerBlockList;
            }
            if ((n & 4) != 0) {
                list = config.hostBlockCidrList;
            }
            if ((n & 8) != 0) {
                set2 = config.hostBlockList;
            }
            return config.copy(regex, set, list, set2);
        }

        @NotNull
        public String toString() {
            return "Config(headerBlockRegex=" + this.headerBlockRegex + ", headerBlockList=" + this.headerBlockList + ", hostBlockCidrList=" + this.hostBlockCidrList + ", hostBlockList=" + this.hostBlockList + ")";
        }

        public int hashCode() {
            int result = this.headerBlockRegex == null ? 0 : this.headerBlockRegex.hashCode();
            result = result * 31 + ((Object)this.headerBlockList).hashCode();
            result = result * 31 + ((Object)this.hostBlockCidrList).hashCode();
            result = result * 31 + ((Object)this.hostBlockList).hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config)other;
            if (!Intrinsics.areEqual((Object)this.headerBlockRegex, (Object)config.headerBlockRegex)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.headerBlockList, config.headerBlockList)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.hostBlockCidrList, config.hostBlockCidrList)) {
                return false;
            }
            return Intrinsics.areEqual(this.hostBlockList, config.hostBlockList);
        }
    }
}

