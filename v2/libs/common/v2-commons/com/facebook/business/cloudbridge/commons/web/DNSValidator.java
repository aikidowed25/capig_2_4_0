/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.Future
 *  io.vertx.core.Vertx
 *  io.vertx.core.dns.DnsClient
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Dispatchers
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.xbill.DNS.CAARecord
 *  org.xbill.DNS.Lookup
 *  org.xbill.DNS.Message
 *  org.xbill.DNS.Name
 *  org.xbill.DNS.Record
 *  org.xbill.DNS.Resolver
 *  org.xbill.DNS.SimpleResolver
 */
package com.facebook.business.cloudbridge.commons.web;

import com.facebook.business.cloudbridge.commons.web.DNSRecordType;
import com.facebook.business.cloudbridge.commons.web.DNSValidator;
import io.vertx.core.Future;
import io.vertx.core.Vertx;
import io.vertx.core.dns.DnsClient;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xbill.DNS.CAARecord;
import org.xbill.DNS.Lookup;
import org.xbill.DNS.Message;
import org.xbill.DNS.Name;
import org.xbill.DNS.Record;
import org.xbill.DNS.Resolver;
import org.xbill.DNS.SimpleResolver;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 &2\u00020\u0001:\u0002%&B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0012J\u001e\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0012J\u001e\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0012J&\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0082@\u00a2\u0006\u0002\u0010\u001aJ\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u001c2\u0006\u0010\u0014\u001a\u00020\u0010H\u0002J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u001c2\u0006\u0010\u0014\u001a\u00020\u0010J\u0010\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0010H\u0002J\u001e\u0010 \u001a\u00020!2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\"\u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010#J\u0016\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001c2\u0006\u0010\u0014\u001a\u00020\u0010R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006'"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/DNSValidator;", "", "vertx", "Lio/vertx/core/Vertx;", "simpleResolver", "Lorg/xbill/DNS/SimpleResolver;", "(Lio/vertx/core/Vertx;Lorg/xbill/DNS/SimpleResolver;)V", "dnsClient", "Lio/vertx/core/dns/DnsClient;", "getDnsClient", "()Lio/vertx/core/dns/DnsClient;", "dnsClient$delegate", "Lkotlin/Lazy;", "aValidation", "Lcom/facebook/business/cloudbridge/commons/web/DNSValidator$CnameStatus;", "ingressDomain", "", "targetDomain", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "aaaaValidation", "domain", "expectedIpv6", "cNameValidation", "dnsValidation", "dnsRecordType", "Lcom/facebook/business/cloudbridge/commons/web/DNSRecordType;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/commons/web/DNSRecordType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCAARecordForDomain", "", "getCAARecords", "getParentDomain", "subdomain", "isCnameValid", "", "isValidDNS", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveAAAARecords", "CnameStatus", "Companion", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDNSValidator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DNSValidator.kt\ncom/facebook/business/cloudbridge/commons/web/DNSValidator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,215:1\n1755#2,3:216\n11102#3:219\n11437#3,3:220\n*S KotlinDebug\n*F\n+ 1 DNSValidator.kt\ncom/facebook/business/cloudbridge/commons/web/DNSValidator\n*L\n56#1:216,3\n75#1:219\n75#1:220,3\n*E\n"})
public final class DNSValidator {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Vertx vertx;
    @NotNull
    private final SimpleResolver simpleResolver;
    @NotNull
    private final Lazy dnsClient$delegate;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public DNSValidator(@NotNull Vertx vertx, @NotNull SimpleResolver simpleResolver) {
        Intrinsics.checkNotNullParameter((Object)vertx, (String)"vertx");
        Intrinsics.checkNotNullParameter((Object)simpleResolver, (String)"simpleResolver");
        this.vertx = vertx;
        this.simpleResolver = simpleResolver;
        this.dnsClient$delegate = LazyKt.lazy((Function0)((Function0)new Function0<DnsClient>(this){
            final /* synthetic */ DNSValidator this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            public final DnsClient invoke() {
                return DNSValidator.access$getVertx$p(this.this$0).createDnsClient();
            }
        }));
    }

    private final DnsClient getDnsClient() {
        Lazy lazy = this.dnsClient$delegate;
        Object object = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"getValue(...)");
        return (DnsClient)object;
    }

    @Nullable
    public final Object aValidation(@NotNull String ingressDomain, @NotNull String targetDomain, @NotNull Continuation<? super CnameStatus> $completion) {
        return this.dnsValidation(ingressDomain, targetDomain, DNSRecordType.A, $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object aaaaValidation(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super CnameStatus> $completion) {
        if (!($completion instanceof aaaaValidation.1)) ** GOTO lbl-1000
        var15_4 = $completion;
        if ((var15_4.label & -2147483648) != 0) {
            var15_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ DNSValidator this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.aaaaValidation(null, null, (Continuation<? super CnameStatus>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = domain;
                $continuation.label = 1;
                v0 = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super InetAddress>, Object>((String)expectedIpv6, null){
                    int label;
                    final /* synthetic */ String $expectedIpv6;
                    {
                        this.$expectedIpv6 = $expectedIpv6;
                        super(2, $completion);
                    }

                    public final Object invokeSuspend(Object object) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)object);
                                return InetAddress.getByName(this.$expectedIpv6);
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super InetAddress> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation);
                if (v0 == var16_6) {
                    return var16_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                domain = (String)$continuation.L$1;
                this = (DNSValidator)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                expectedAddress = (InetAddress)v0;
                v1 = this.resolveAAAARecords(domain);
                if (v1 == null) {
                    return CnameStatus.PENDING_CONFIGURATION;
                }
                records = v1;
                $this$any$iv = records;
                $i$f$any = false;
                if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) ** GOTO lbl34
                v2 = false;
                ** GOTO lbl42
lbl34:
                // 2 sources

                for (T element$iv : $this$any$iv) {
                    resolvedIpv6 = (String)element$iv;
                    $i$a$-any-DNSValidator$aaaaValidation$mappingPresent$1 = false;
                    resolvedAddress = InetAddress.getByName(resolvedIpv6);
                    if (!Intrinsics.areEqual((Object)resolvedAddress, (Object)expectedAddress)) continue;
                    v2 = true;
                    ** GOTO lbl42
                }
                v2 = mappingPresent = false;
lbl42:
                // 3 sources

                return mappingPresent != false ? CnameStatus.VALIDATED : (records.isEmpty() != false ? CnameStatus.PENDING_CONFIGURATION : CnameStatus.FAILED);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public final List<String> resolveAAAARecords(@NotNull String domain) {
        List list;
        Record[] recordsList;
        Intrinsics.checkNotNullParameter((Object)domain, (String)"domain");
        Resolver resolver = (Resolver)new SimpleResolver("8.8.8.8");
        Lookup lookup = new Lookup(domain, 28);
        lookup.setResolver(resolver);
        if (recordsList != null) {
            void $this$mapTo$iv$iv;
            Record[] $this$map$iv = recordsList = lookup.run();
            boolean $i$f$map = false;
            Record[] recordArray = $this$map$iv;
            Collection destination$iv$iv = new ArrayList($this$map$iv.length);
            boolean $i$f$mapTo = false;
            int n = ((void)$this$mapTo$iv$iv).length;
            for (int i = 0; i < n; ++i) {
                void it;
                void item$iv$iv;
                void var13_13 = item$iv$iv = $this$mapTo$iv$iv[i];
                Collection collection = destination$iv$iv;
                boolean bl = false;
                collection.add(it.rdataToString());
            }
            list = (List)destination$iv$iv;
        } else {
            list = null;
        }
        return list;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object isCnameValid(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isCnameValid.1)) ** GOTO lbl-1000
        var5_4 = $completion;
        if ((var5_4.label & -2147483648) != 0) {
            var5_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ DNSValidator this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.isCnameValid(null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.cNameValidation((String)ingressDomain, (String)targetDomain, (Continuation<? super CnameStatus>)$continuation);
                if (v0 == var6_6) {
                    return var6_6;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                return Boxing.boxBoolean((boolean)(v0 == CnameStatus.VALIDATED));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object cNameValidation(@NotNull String ingressDomain, @NotNull String targetDomain, @NotNull Continuation<? super CnameStatus> $completion) {
        return this.dnsValidation(ingressDomain, targetDomain, DNSRecordType.CNAME, $completion);
    }

    /*
     * Exception decompiling
     */
    private final Object dnsValidation(String var1_1, String var2_2, DNSRecordType var3_3, Continuation<? super CnameStatus> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [8[SWITCH], 10[CASE]], but top level block is 1[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object isValidDNS(@NotNull String var1_1, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isValidDNS.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ DNSValidator this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.isValidDNS(null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this.getDnsClient().resolveA(domain);
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"resolveA(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = domain;
                $continuation.label = 1;
                v1 = VertxCoroutineKt.coAwait((Future)v0, (Continuation)$continuation);
                ** if (v1 != var9_5) goto lbl22
lbl21:
                // 1 sources

                return var9_5;
lbl22:
                // 1 sources

                ** GOTO lbl30
            }
            case 1: {
                domain = (String)$continuation.L$1;
                this = (DNSValidator)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl30:
                // 2 sources

                hostIPv4 = (List)v1;
                v2 = this.getDnsClient().resolveAAAA(domain);
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"resolveAAAA(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = domain;
                $continuation.L$2 = hostIPv4;
                $continuation.label = 2;
                v3 = VertxCoroutineKt.coAwait((Future)v2, (Continuation)$continuation);
                ** if (v3 != var9_5) goto lbl40
lbl39:
                // 1 sources

                return var9_5;
lbl40:
                // 1 sources

                ** GOTO lbl49
            }
            case 2: {
                hostIPv4 = (List)$continuation.L$2;
                domain = (String)$continuation.L$1;
                this = (DNSValidator)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl49:
                // 2 sources

                hostIPv6 = (List)v3;
                var6_10 = this.getDnsClient().resolveCNAME(domain);
                Intrinsics.checkNotNullExpressionValue((Object)var6_10, (String)"resolveCNAME(...)");
                $continuation.L$0 = domain;
                $continuation.L$1 = hostIPv4;
                $continuation.L$2 = hostIPv6;
                $continuation.label = 3;
                v4 = VertxCoroutineKt.coAwait((Future)var6_10, (Continuation)$continuation);
                ** if (v4 != var9_5) goto lbl59
lbl58:
                // 1 sources

                return var9_5;
lbl59:
                // 1 sources

                ** GOTO lbl68
            }
            case 3: {
                hostIPv6 = (List)$continuation.L$2;
                hostIPv4 = (List)$continuation.L$1;
                domain = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl68:
                    // 2 sources

                    cname = (List)v4;
                    Intrinsics.checkNotNull((Object)hostIPv4);
                    if (((Collection)hostIPv4).isEmpty() == false) ** GOTO lbl-1000
                    Intrinsics.checkNotNull((Object)hostIPv6);
                    if (((Collection)hostIPv6).isEmpty() == false) ** GOTO lbl-1000
                    Intrinsics.checkNotNull((Object)cname);
                    if (((Collection)cname).isEmpty() == false) lbl-1000:
                    // 3 sources

                    {
                        v5 = true;
                    } else {
                        v5 = false;
                    }
                    isValid = v5;
                    DNSValidator.logger.info((Function0)new Function0<Object>(domain, isValid != false){
                        final /* synthetic */ String $domain;
                        final /* synthetic */ boolean $isValid;
                        {
                            this.$domain = $domain;
                            this.$isValid = $isValid;
                            super(0);
                        }

                        public final Object invoke() {
                            return this.$domain + " has valid DNS record: " + this.$isValid;
                        }
                    });
                    var3_7 = isValid;
                }
                catch (Throwable e) {
                    v6 = e.getMessage();
                    if (!(v6 != null ? StringsKt.indexOf$default((CharSequence)v6, (String)"NXDOMAIN", (int)0, (boolean)false, (int)6, null) == -1 : false)) {
                        DNSValidator.logger.info((Function0)new Function0<Object>(domain){
                            final /* synthetic */ String $domain;
                            {
                                this.$domain = $domain;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Fail to find DNS for " + this.$domain;
                            }
                        });
                    } else {
                        DNSValidator.logger.error(e, (Function0)new Function0<Object>(domain){
                            final /* synthetic */ String $domain;
                            {
                                this.$domain = $domain;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Fail to resolve DNS for " + this.$domain;
                            }
                        });
                    }
                    var3_7 = false;
                }
                return Boxing.boxBoolean((boolean)(var3_7 != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final List<String> getCAARecords(@NotNull String domain) {
        Intrinsics.checkNotNullParameter((Object)domain, (String)"domain");
        try {
            String string;
            if (StringsKt.startsWith$default((String)domain, (String)"www.", (boolean)false, (int)2, null)) {
                String string2 = domain.substring(4);
                string = string2;
                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"substring(...)");
            } else {
                string = domain;
            }
            String domainName = string;
            List caaCAs = new ArrayList();
            caaCAs.addAll((Collection)this.getCAARecordForDomain(domainName));
            caaCAs.addAll((Collection)this.getCAARecordForDomain(this.getParentDomain(domainName)));
            return caaCAs;
        }
        catch (Exception e) {
            logger.error((Throwable)e, (Function0)new Function0<Object>(domain){
                final /* synthetic */ String $domain;
                {
                    this.$domain = $domain;
                    super(0);
                }

                public final Object invoke() {
                    return "Could not fetch the information of the CAA records for the domain " + this.$domain;
                }
            });
            return CollectionsKt.emptyList();
        }
    }

    private final List<String> getCAARecordForDomain(String domain) {
        Record query = Record.newRecord((Name)Name.fromString((String)domain, (Name)Name.root), (int)257, (int)1);
        Message response = this.simpleResolver.send(Message.newQuery((Record)query));
        List records = response.getSection(1);
        List caaCAs = new ArrayList();
        Collection collection = records;
        if (!(collection == null || collection.isEmpty())) {
            for (Record record : records) {
                if (record.getType() != 257) continue;
                Intrinsics.checkNotNull((Object)record, (String)"null cannot be cast to non-null type org.xbill.DNS.CAARecord");
                CAARecord caaRecord = (CAARecord)record;
                String string = caaRecord.getValue();
                Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getValue(...)");
                caaCAs.add(string);
            }
        }
        return caaCAs;
    }

    private final String getParentDomain(String subdomain) {
        String[] stringArray = new String[]{"."};
        List parts = StringsKt.split$default((CharSequence)subdomain, (String[])stringArray, (boolean)false, (int)0, (int)6, null);
        if (parts.size() > 1) {
            return CollectionsKt.joinToString$default((Iterable)CollectionsKt.drop((Iterable)parts, (int)1), (CharSequence)".", null, null, (int)0, null, null, (int)62, null);
        }
        return subdomain;
    }

    public static final /* synthetic */ Object access$dnsValidation(DNSValidator $this, String ingressDomain, String targetDomain, DNSRecordType dnsRecordType, Continuation $completion) {
        return $this.dnsValidation(ingressDomain, targetDomain, dnsRecordType, (Continuation<? super CnameStatus>)$completion);
    }

    public static final /* synthetic */ Vertx access$getVertx$p(DNSValidator $this) {
        return $this.vertx;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/DNSValidator$CnameStatus;", "", "(Ljava/lang/String;I)V", "PENDING_CONFIGURATION", "VALIDATED", "FAILED", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
    public static final class CnameStatus
    extends Enum<CnameStatus> {
        public static final /* enum */ CnameStatus PENDING_CONFIGURATION = new CnameStatus();
        public static final /* enum */ CnameStatus VALIDATED = new CnameStatus();
        public static final /* enum */ CnameStatus FAILED = new CnameStatus();
        private static final /* synthetic */ CnameStatus[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        public static CnameStatus[] values() {
            return (CnameStatus[])$VALUES.clone();
        }

        public static CnameStatus valueOf(String value) {
            return Enum.valueOf(CnameStatus.class, value);
        }

        @NotNull
        public static EnumEntries<CnameStatus> getEntries() {
            return $ENTRIES;
        }

        static {
            $VALUES = cnameStatusArray = new CnameStatus[]{CnameStatus.PENDING_CONFIGURATION, CnameStatus.VALIDATED, CnameStatus.FAILED};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/DNSValidator$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[DNSRecordType.values().length];
            try {
                nArray[DNSRecordType.CNAME.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

