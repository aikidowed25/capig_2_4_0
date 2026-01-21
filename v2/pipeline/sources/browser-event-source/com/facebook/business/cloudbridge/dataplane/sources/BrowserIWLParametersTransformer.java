/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.IWLExtractorConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameter
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameterExtractor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameterSelector
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameterType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.IWLRuleEventType
 *  com.fasterxml.jackson.annotation.JsonInclude
 *  com.fasterxml.jackson.annotation.JsonInclude$Include
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.sources;

import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.ESTUtils;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLExtractorConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameter;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameterExtractor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameterSelector;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameterType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLRuleEventType;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0005\u0010\u0011\u0012\u0013\u0014B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserIWLParametersTransformer;", "", "estUtils", "Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/ESTUtils;", "(Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/ESTUtils;)V", "convertToClientSideIWLParameter", "Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserIWLParametersTransformer$ClientSideIWLParameter;", "iwlParameter", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameter;", "convertToClientSideIWLParameters", "", "iwlParameters", "convertToCloudbridgeExtractorConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLExtractorConfig;", "extractorConfig", "Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserIWLParametersTransformer$ClientSidePostPayloadExtractorConfig;", "ClientSideExtractorConfig", "ClientSideIWLParameter", "ClientSideParameterSelector", "ClientSidePostPayloadExtractorConfig", "ClientSidePostPayloadParameterSelector", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
@SourceDebugExtension(value={"SMAP\nBrowserIWLParametersTransformer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BrowserIWLParametersTransformer.kt\ncom/facebook/business/cloudbridge/dataplane/sources/BrowserIWLParametersTransformer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,113:1\n1557#2:114\n1628#2,3:115\n1557#2:118\n1628#2,3:119\n1557#2:122\n1628#2,3:123\n*S KotlinDebug\n*F\n+ 1 BrowserIWLParametersTransformer.kt\ncom/facebook/business/cloudbridge/dataplane/sources/BrowserIWLParametersTransformer\n*L\n63#1:114\n63#1:115,3\n86#1:118\n86#1:119,3\n110#1:122\n110#1:123,3\n*E\n"})
public final class BrowserIWLParametersTransformer {
    @NotNull
    private final ESTUtils estUtils;

    @Inject
    public BrowserIWLParametersTransformer(@NotNull ESTUtils estUtils) {
        Intrinsics.checkNotNullParameter((Object)estUtils, (String)"estUtils");
        this.estUtils = estUtils;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final ClientSideIWLParameter convertToClientSideIWLParameter(@NotNull IWLParameter iwlParameter) {
        Collection<ClientSideParameterSelector> collection;
        Intrinsics.checkNotNullParameter((Object)iwlParameter, (String)"iwlParameter");
        IWLExtractorConfig iWLExtractorConfig = iwlParameter.getExtractorConfig();
        Intrinsics.checkNotNull((Object)iWLExtractorConfig);
        IWLExtractorConfig extractorConfig = iWLExtractorConfig;
        String string = iwlParameter.getIwlParameterId();
        String string2 = iwlParameter.getRuleGroupId();
        String string3 = iwlParameter.getDomainURI();
        String string4 = string3;
        Intrinsics.checkNotNull((Object)string3);
        IWLRuleEventType iWLRuleEventType = iwlParameter.getEventType();
        Intrinsics.checkNotNull((Object)iWLRuleEventType);
        String string5 = iWLRuleEventType.getType();
        IWLParameterExtractor iWLParameterExtractor = iwlParameter.getExtractorType();
        IWLParameterExtractor iWLParameterExtractor2 = iWLParameterExtractor;
        Intrinsics.checkNotNull((Object)iWLParameterExtractor);
        String string6 = extractorConfig.getContext();
        List list = extractorConfig.getParameterSelectors();
        if (list != null) {
            Collection<ClientSideParameterSelector> collection2;
            void $this$mapTo$iv$iv;
            void $this$map$iv;
            Iterable iterable = list;
            String string7 = string6;
            IWLParameterExtractor iWLParameterExtractor3 = iWLParameterExtractor2;
            String string8 = string5;
            String string9 = string4;
            String string10 = string2;
            String string11 = string;
            boolean $i$f$map = false;
            void var5_11 = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                void parameterSelector;
                IWLParameterSelector iWLParameterSelector = (IWLParameterSelector)item$iv$iv;
                collection2 = destination$iv$iv;
                boolean bl = false;
                IWLParameterType iWLParameterType = parameterSelector.getParameterType();
                Intrinsics.checkNotNull((Object)iWLParameterType);
                String string12 = iWLParameterType.getType();
                String string13 = parameterSelector.getSelector();
                Intrinsics.checkNotNull((Object)string13);
                collection2.add(new ClientSideParameterSelector(string12, string13));
            }
            collection2 = (List)destination$iv$iv;
            string = string11;
            string2 = string10;
            string4 = string9;
            string5 = string8;
            iWLParameterExtractor2 = iWLParameterExtractor3;
            string6 = string7;
            collection = collection2;
        } else {
            collection = null;
        }
        IWLParameterType iWLParameterType = extractorConfig.getParameterType();
        String string14 = extractorConfig.getValue();
        String string15 = iWLParameterType != null ? iWLParameterType.getType() : null;
        Collection<ClientSideParameterSelector> collection3 = collection;
        String string16 = string6;
        ClientSideExtractorConfig clientSideExtractorConfig = new ClientSideExtractorConfig(string16, (List<ClientSideParameterSelector>)collection3, string15, string14);
        IWLParameterExtractor iWLParameterExtractor4 = iWLParameterExtractor2;
        String string17 = string5;
        String string18 = string4;
        String string19 = string2;
        String string20 = string;
        return new ClientSideIWLParameter(string20, string19, string18, string17, iWLParameterExtractor4, clientSideExtractorConfig);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final IWLExtractorConfig convertToCloudbridgeExtractorConfig(@NotNull ClientSidePostPayloadExtractorConfig extractorConfig) {
        List list;
        Intrinsics.checkNotNullParameter((Object)extractorConfig, (String)"extractorConfig");
        if (!this.estUtils.isValidInputString(extractorConfig.getContext()) || !this.estUtils.isValidInputString(extractorConfig.getValue())) {
            throw new Exception("Invalid input for extractor context or value");
        }
        List<ClientSidePostPayloadParameterSelector> list2 = extractorConfig.getParameter_selectors();
        if (list2 != null) {
            void $this$mapTo$iv$iv;
            Iterable $this$map$iv = list2;
            boolean $i$f$map = false;
            Iterable iterable = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                void parameterSelector;
                ClientSidePostPayloadParameterSelector clientSidePostPayloadParameterSelector = (ClientSidePostPayloadParameterSelector)item$iv$iv;
                Collection collection = destination$iv$iv;
                boolean bl = false;
                if (!this.estUtils.isValidInputString(parameterSelector.getSelector())) {
                    throw new Exception("Invalid input for parameter selector");
                }
                collection.add(new IWLParameterSelector(IWLParameterType.Companion.fromType(parameterSelector.getParameter_type()), parameterSelector.getSelector()));
            }
            list = (List)destination$iv$iv;
        } else {
            list = null;
        }
        List convertedParameterSelectors = list;
        IWLParameterType convertedParameterType = null;
        if (extractorConfig.getParameter_type() != null) {
            convertedParameterType = IWLParameterType.Companion.fromType(extractorConfig.getParameter_type());
        }
        return new IWLExtractorConfig(extractorConfig.getContext(), convertedParameterSelectors, convertedParameterType, extractorConfig.getValue());
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final List<ClientSideIWLParameter> convertToClientSideIWLParameters(@NotNull List<IWLParameter> iwlParameters) {
        void $this$mapTo$iv$iv;
        Intrinsics.checkNotNullParameter(iwlParameters, (String)"iwlParameters");
        Iterable $this$map$iv = iwlParameters;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void iwlParameter;
            IWLParameter iWLParameter = (IWLParameter)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.convertToClientSideIWLParameter((IWLParameter)iwlParameter));
        }
        return (List)destination$iv$iv;
    }

    @JsonInclude(value=JsonInclude.Include.NON_EMPTY)
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J?\u0010\u0014\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserIWLParametersTransformer$ClientSideExtractorConfig;", "", "context", "", "parameterSelectors", "", "Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserIWLParametersTransformer$ClientSideParameterSelector;", "parameterType", "value", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getContext", "()Ljava/lang/String;", "getParameterSelectors", "()Ljava/util/List;", "getParameterType", "getValue", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
    public static final class ClientSideExtractorConfig {
        @Nullable
        private final String context;
        @Nullable
        private final List<ClientSideParameterSelector> parameterSelectors;
        @Nullable
        private final String parameterType;
        @Nullable
        private final String value;

        public ClientSideExtractorConfig(@JsonProperty(value="context") @Nullable String context, @JsonProperty(value="parameterSelectors") @Nullable List<ClientSideParameterSelector> parameterSelectors, @JsonProperty(value="parameterType") @Nullable String parameterType, @JsonProperty(value="value") @Nullable String value) {
            this.context = context;
            this.parameterSelectors = parameterSelectors;
            this.parameterType = parameterType;
            this.value = value;
        }

        public /* synthetic */ ClientSideExtractorConfig(String string, List list, String string2, String string3, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 1) != 0) {
                string = null;
            }
            if ((n & 2) != 0) {
                list = null;
            }
            if ((n & 4) != 0) {
                string2 = null;
            }
            if ((n & 8) != 0) {
                string3 = null;
            }
            this(string, list, string2, string3);
        }

        @Nullable
        public final String getContext() {
            return this.context;
        }

        @Nullable
        public final List<ClientSideParameterSelector> getParameterSelectors() {
            return this.parameterSelectors;
        }

        @Nullable
        public final String getParameterType() {
            return this.parameterType;
        }

        @Nullable
        public final String getValue() {
            return this.value;
        }

        @Nullable
        public final String component1() {
            return this.context;
        }

        @Nullable
        public final List<ClientSideParameterSelector> component2() {
            return this.parameterSelectors;
        }

        @Nullable
        public final String component3() {
            return this.parameterType;
        }

        @Nullable
        public final String component4() {
            return this.value;
        }

        @NotNull
        public final ClientSideExtractorConfig copy(@JsonProperty(value="context") @Nullable String context, @JsonProperty(value="parameterSelectors") @Nullable List<ClientSideParameterSelector> parameterSelectors, @JsonProperty(value="parameterType") @Nullable String parameterType, @JsonProperty(value="value") @Nullable String value) {
            return new ClientSideExtractorConfig(context, parameterSelectors, parameterType, value);
        }

        public static /* synthetic */ ClientSideExtractorConfig copy$default(ClientSideExtractorConfig clientSideExtractorConfig, String string, List list, String string2, String string3, int n, Object object) {
            if ((n & 1) != 0) {
                string = clientSideExtractorConfig.context;
            }
            if ((n & 2) != 0) {
                list = clientSideExtractorConfig.parameterSelectors;
            }
            if ((n & 4) != 0) {
                string2 = clientSideExtractorConfig.parameterType;
            }
            if ((n & 8) != 0) {
                string3 = clientSideExtractorConfig.value;
            }
            return clientSideExtractorConfig.copy(string, list, string2, string3);
        }

        @NotNull
        public String toString() {
            return "ClientSideExtractorConfig(context=" + this.context + ", parameterSelectors=" + this.parameterSelectors + ", parameterType=" + this.parameterType + ", value=" + this.value + ")";
        }

        public int hashCode() {
            int result = this.context == null ? 0 : this.context.hashCode();
            result = result * 31 + (this.parameterSelectors == null ? 0 : ((Object)this.parameterSelectors).hashCode());
            result = result * 31 + (this.parameterType == null ? 0 : this.parameterType.hashCode());
            result = result * 31 + (this.value == null ? 0 : this.value.hashCode());
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClientSideExtractorConfig)) {
                return false;
            }
            ClientSideExtractorConfig clientSideExtractorConfig = (ClientSideExtractorConfig)other;
            if (!Intrinsics.areEqual((Object)this.context, (Object)clientSideExtractorConfig.context)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.parameterSelectors, clientSideExtractorConfig.parameterSelectors)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.parameterType, (Object)clientSideExtractorConfig.parameterType)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.value, (Object)clientSideExtractorConfig.value);
        }

        public ClientSideExtractorConfig() {
            this(null, null, null, null, 15, null);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\bH\u00c6\u0003J\t\u0010\u001a\u001a\u00020\nH\u00c6\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001J\t\u0010!\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r\u00a8\u0006\""}, d2={"Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserIWLParametersTransformer$ClientSideIWLParameter;", "", "id", "", "ruleId", "domainURI", "eventType", "extractorType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameterExtractor;", "extractorConfig", "Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserIWLParametersTransformer$ClientSideExtractorConfig;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameterExtractor;Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserIWLParametersTransformer$ClientSideExtractorConfig;)V", "getDomainURI", "()Ljava/lang/String;", "getEventType", "getExtractorConfig", "()Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserIWLParametersTransformer$ClientSideExtractorConfig;", "getExtractorType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameterExtractor;", "getId", "getRuleId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
    public static final class ClientSideIWLParameter {
        @NotNull
        private final String id;
        @NotNull
        private final String ruleId;
        @NotNull
        private final String domainURI;
        @NotNull
        private final String eventType;
        @NotNull
        private final IWLParameterExtractor extractorType;
        @NotNull
        private final ClientSideExtractorConfig extractorConfig;

        public ClientSideIWLParameter(@NotNull String id, @NotNull String ruleId, @NotNull String domainURI, @NotNull String eventType, @NotNull IWLParameterExtractor extractorType, @NotNull ClientSideExtractorConfig extractorConfig) {
            Intrinsics.checkNotNullParameter((Object)id, (String)"id");
            Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
            Intrinsics.checkNotNullParameter((Object)domainURI, (String)"domainURI");
            Intrinsics.checkNotNullParameter((Object)eventType, (String)"eventType");
            Intrinsics.checkNotNullParameter((Object)extractorType, (String)"extractorType");
            Intrinsics.checkNotNullParameter((Object)extractorConfig, (String)"extractorConfig");
            this.id = id;
            this.ruleId = ruleId;
            this.domainURI = domainURI;
            this.eventType = eventType;
            this.extractorType = extractorType;
            this.extractorConfig = extractorConfig;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getRuleId() {
            return this.ruleId;
        }

        @NotNull
        public final String getDomainURI() {
            return this.domainURI;
        }

        @NotNull
        public final String getEventType() {
            return this.eventType;
        }

        @NotNull
        public final IWLParameterExtractor getExtractorType() {
            return this.extractorType;
        }

        @NotNull
        public final ClientSideExtractorConfig getExtractorConfig() {
            return this.extractorConfig;
        }

        @NotNull
        public final String component1() {
            return this.id;
        }

        @NotNull
        public final String component2() {
            return this.ruleId;
        }

        @NotNull
        public final String component3() {
            return this.domainURI;
        }

        @NotNull
        public final String component4() {
            return this.eventType;
        }

        @NotNull
        public final IWLParameterExtractor component5() {
            return this.extractorType;
        }

        @NotNull
        public final ClientSideExtractorConfig component6() {
            return this.extractorConfig;
        }

        @NotNull
        public final ClientSideIWLParameter copy(@NotNull String id, @NotNull String ruleId, @NotNull String domainURI, @NotNull String eventType, @NotNull IWLParameterExtractor extractorType, @NotNull ClientSideExtractorConfig extractorConfig) {
            Intrinsics.checkNotNullParameter((Object)id, (String)"id");
            Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
            Intrinsics.checkNotNullParameter((Object)domainURI, (String)"domainURI");
            Intrinsics.checkNotNullParameter((Object)eventType, (String)"eventType");
            Intrinsics.checkNotNullParameter((Object)extractorType, (String)"extractorType");
            Intrinsics.checkNotNullParameter((Object)extractorConfig, (String)"extractorConfig");
            return new ClientSideIWLParameter(id, ruleId, domainURI, eventType, extractorType, extractorConfig);
        }

        public static /* synthetic */ ClientSideIWLParameter copy$default(ClientSideIWLParameter clientSideIWLParameter, String string, String string2, String string3, String string4, IWLParameterExtractor iWLParameterExtractor, ClientSideExtractorConfig clientSideExtractorConfig, int n, Object object) {
            if ((n & 1) != 0) {
                string = clientSideIWLParameter.id;
            }
            if ((n & 2) != 0) {
                string2 = clientSideIWLParameter.ruleId;
            }
            if ((n & 4) != 0) {
                string3 = clientSideIWLParameter.domainURI;
            }
            if ((n & 8) != 0) {
                string4 = clientSideIWLParameter.eventType;
            }
            if ((n & 0x10) != 0) {
                iWLParameterExtractor = clientSideIWLParameter.extractorType;
            }
            if ((n & 0x20) != 0) {
                clientSideExtractorConfig = clientSideIWLParameter.extractorConfig;
            }
            return clientSideIWLParameter.copy(string, string2, string3, string4, iWLParameterExtractor, clientSideExtractorConfig);
        }

        @NotNull
        public String toString() {
            return "ClientSideIWLParameter(id=" + this.id + ", ruleId=" + this.ruleId + ", domainURI=" + this.domainURI + ", eventType=" + this.eventType + ", extractorType=" + this.extractorType + ", extractorConfig=" + this.extractorConfig + ")";
        }

        public int hashCode() {
            int result = this.id.hashCode();
            result = result * 31 + this.ruleId.hashCode();
            result = result * 31 + this.domainURI.hashCode();
            result = result * 31 + this.eventType.hashCode();
            result = result * 31 + this.extractorType.hashCode();
            result = result * 31 + this.extractorConfig.hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClientSideIWLParameter)) {
                return false;
            }
            ClientSideIWLParameter clientSideIWLParameter = (ClientSideIWLParameter)other;
            if (!Intrinsics.areEqual((Object)this.id, (Object)clientSideIWLParameter.id)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.ruleId, (Object)clientSideIWLParameter.ruleId)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.domainURI, (Object)clientSideIWLParameter.domainURI)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.eventType, (Object)clientSideIWLParameter.eventType)) {
                return false;
            }
            if (this.extractorType != clientSideIWLParameter.extractorType) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.extractorConfig, (Object)clientSideIWLParameter.extractorConfig);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserIWLParametersTransformer$ClientSideParameterSelector;", "", "parameterType", "", "selector", "(Ljava/lang/String;Ljava/lang/String;)V", "getParameterType", "()Ljava/lang/String;", "getSelector", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
    public static final class ClientSideParameterSelector {
        @NotNull
        private final String parameterType;
        @NotNull
        private final String selector;

        public ClientSideParameterSelector(@NotNull String parameterType, @NotNull String selector) {
            Intrinsics.checkNotNullParameter((Object)parameterType, (String)"parameterType");
            Intrinsics.checkNotNullParameter((Object)selector, (String)"selector");
            this.parameterType = parameterType;
            this.selector = selector;
        }

        @NotNull
        public final String getParameterType() {
            return this.parameterType;
        }

        @NotNull
        public final String getSelector() {
            return this.selector;
        }

        @NotNull
        public final String component1() {
            return this.parameterType;
        }

        @NotNull
        public final String component2() {
            return this.selector;
        }

        @NotNull
        public final ClientSideParameterSelector copy(@NotNull String parameterType, @NotNull String selector) {
            Intrinsics.checkNotNullParameter((Object)parameterType, (String)"parameterType");
            Intrinsics.checkNotNullParameter((Object)selector, (String)"selector");
            return new ClientSideParameterSelector(parameterType, selector);
        }

        public static /* synthetic */ ClientSideParameterSelector copy$default(ClientSideParameterSelector clientSideParameterSelector, String string, String string2, int n, Object object) {
            if ((n & 1) != 0) {
                string = clientSideParameterSelector.parameterType;
            }
            if ((n & 2) != 0) {
                string2 = clientSideParameterSelector.selector;
            }
            return clientSideParameterSelector.copy(string, string2);
        }

        @NotNull
        public String toString() {
            return "ClientSideParameterSelector(parameterType=" + this.parameterType + ", selector=" + this.selector + ")";
        }

        public int hashCode() {
            int result = this.parameterType.hashCode();
            result = result * 31 + this.selector.hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClientSideParameterSelector)) {
                return false;
            }
            ClientSideParameterSelector clientSideParameterSelector = (ClientSideParameterSelector)other;
            if (!Intrinsics.areEqual((Object)this.parameterType, (Object)clientSideParameterSelector.parameterType)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.selector, (Object)clientSideParameterSelector.selector);
        }
    }

    @JsonInclude(value=JsonInclude.Include.NON_EMPTY)
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J?\u0010\u0014\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserIWLParametersTransformer$ClientSidePostPayloadExtractorConfig;", "", "context", "", "parameter_selectors", "", "Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserIWLParametersTransformer$ClientSidePostPayloadParameterSelector;", "parameter_type", "value", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getContext", "()Ljava/lang/String;", "getParameter_selectors", "()Ljava/util/List;", "getParameter_type", "getValue", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
    public static final class ClientSidePostPayloadExtractorConfig {
        @Nullable
        private final String context;
        @Nullable
        private final List<ClientSidePostPayloadParameterSelector> parameter_selectors;
        @Nullable
        private final String parameter_type;
        @Nullable
        private final String value;

        public ClientSidePostPayloadExtractorConfig(@JsonProperty(value="context") @Nullable String context, @JsonProperty(value="parameter_selectors") @Nullable List<ClientSidePostPayloadParameterSelector> parameter_selectors, @JsonProperty(value="parameter_type") @Nullable String parameter_type, @JsonProperty(value="value") @Nullable String value) {
            this.context = context;
            this.parameter_selectors = parameter_selectors;
            this.parameter_type = parameter_type;
            this.value = value;
        }

        public /* synthetic */ ClientSidePostPayloadExtractorConfig(String string, List list, String string2, String string3, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 1) != 0) {
                string = null;
            }
            if ((n & 2) != 0) {
                list = null;
            }
            if ((n & 4) != 0) {
                string2 = null;
            }
            if ((n & 8) != 0) {
                string3 = null;
            }
            this(string, list, string2, string3);
        }

        @Nullable
        public final String getContext() {
            return this.context;
        }

        @Nullable
        public final List<ClientSidePostPayloadParameterSelector> getParameter_selectors() {
            return this.parameter_selectors;
        }

        @Nullable
        public final String getParameter_type() {
            return this.parameter_type;
        }

        @Nullable
        public final String getValue() {
            return this.value;
        }

        @Nullable
        public final String component1() {
            return this.context;
        }

        @Nullable
        public final List<ClientSidePostPayloadParameterSelector> component2() {
            return this.parameter_selectors;
        }

        @Nullable
        public final String component3() {
            return this.parameter_type;
        }

        @Nullable
        public final String component4() {
            return this.value;
        }

        @NotNull
        public final ClientSidePostPayloadExtractorConfig copy(@JsonProperty(value="context") @Nullable String context, @JsonProperty(value="parameter_selectors") @Nullable List<ClientSidePostPayloadParameterSelector> parameter_selectors, @JsonProperty(value="parameter_type") @Nullable String parameter_type, @JsonProperty(value="value") @Nullable String value) {
            return new ClientSidePostPayloadExtractorConfig(context, parameter_selectors, parameter_type, value);
        }

        public static /* synthetic */ ClientSidePostPayloadExtractorConfig copy$default(ClientSidePostPayloadExtractorConfig clientSidePostPayloadExtractorConfig, String string, List list, String string2, String string3, int n, Object object) {
            if ((n & 1) != 0) {
                string = clientSidePostPayloadExtractorConfig.context;
            }
            if ((n & 2) != 0) {
                list = clientSidePostPayloadExtractorConfig.parameter_selectors;
            }
            if ((n & 4) != 0) {
                string2 = clientSidePostPayloadExtractorConfig.parameter_type;
            }
            if ((n & 8) != 0) {
                string3 = clientSidePostPayloadExtractorConfig.value;
            }
            return clientSidePostPayloadExtractorConfig.copy(string, list, string2, string3);
        }

        @NotNull
        public String toString() {
            return "ClientSidePostPayloadExtractorConfig(context=" + this.context + ", parameter_selectors=" + this.parameter_selectors + ", parameter_type=" + this.parameter_type + ", value=" + this.value + ")";
        }

        public int hashCode() {
            int result = this.context == null ? 0 : this.context.hashCode();
            result = result * 31 + (this.parameter_selectors == null ? 0 : ((Object)this.parameter_selectors).hashCode());
            result = result * 31 + (this.parameter_type == null ? 0 : this.parameter_type.hashCode());
            result = result * 31 + (this.value == null ? 0 : this.value.hashCode());
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClientSidePostPayloadExtractorConfig)) {
                return false;
            }
            ClientSidePostPayloadExtractorConfig clientSidePostPayloadExtractorConfig = (ClientSidePostPayloadExtractorConfig)other;
            if (!Intrinsics.areEqual((Object)this.context, (Object)clientSidePostPayloadExtractorConfig.context)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.parameter_selectors, clientSidePostPayloadExtractorConfig.parameter_selectors)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.parameter_type, (Object)clientSidePostPayloadExtractorConfig.parameter_type)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.value, (Object)clientSidePostPayloadExtractorConfig.value);
        }

        public ClientSidePostPayloadExtractorConfig() {
            this(null, null, null, null, 15, null);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserIWLParametersTransformer$ClientSidePostPayloadParameterSelector;", "", "parameter_type", "", "selector", "(Ljava/lang/String;Ljava/lang/String;)V", "getParameter_type", "()Ljava/lang/String;", "getSelector", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
    public static final class ClientSidePostPayloadParameterSelector {
        @NotNull
        private final String parameter_type;
        @NotNull
        private final String selector;

        public ClientSidePostPayloadParameterSelector(@NotNull String parameter_type, @NotNull String selector) {
            Intrinsics.checkNotNullParameter((Object)parameter_type, (String)"parameter_type");
            Intrinsics.checkNotNullParameter((Object)selector, (String)"selector");
            this.parameter_type = parameter_type;
            this.selector = selector;
        }

        @NotNull
        public final String getParameter_type() {
            return this.parameter_type;
        }

        @NotNull
        public final String getSelector() {
            return this.selector;
        }

        @NotNull
        public final String component1() {
            return this.parameter_type;
        }

        @NotNull
        public final String component2() {
            return this.selector;
        }

        @NotNull
        public final ClientSidePostPayloadParameterSelector copy(@NotNull String parameter_type, @NotNull String selector) {
            Intrinsics.checkNotNullParameter((Object)parameter_type, (String)"parameter_type");
            Intrinsics.checkNotNullParameter((Object)selector, (String)"selector");
            return new ClientSidePostPayloadParameterSelector(parameter_type, selector);
        }

        public static /* synthetic */ ClientSidePostPayloadParameterSelector copy$default(ClientSidePostPayloadParameterSelector clientSidePostPayloadParameterSelector, String string, String string2, int n, Object object) {
            if ((n & 1) != 0) {
                string = clientSidePostPayloadParameterSelector.parameter_type;
            }
            if ((n & 2) != 0) {
                string2 = clientSidePostPayloadParameterSelector.selector;
            }
            return clientSidePostPayloadParameterSelector.copy(string, string2);
        }

        @NotNull
        public String toString() {
            return "ClientSidePostPayloadParameterSelector(parameter_type=" + this.parameter_type + ", selector=" + this.selector + ")";
        }

        public int hashCode() {
            int result = this.parameter_type.hashCode();
            result = result * 31 + this.selector.hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClientSidePostPayloadParameterSelector)) {
                return false;
            }
            ClientSidePostPayloadParameterSelector clientSidePostPayloadParameterSelector = (ClientSidePostPayloadParameterSelector)other;
            if (!Intrinsics.areEqual((Object)this.parameter_type, (Object)clientSidePostPayloadParameterSelector.parameter_type)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.selector, (Object)clientSidePostPayloadParameterSelector.selector);
        }
    }
}

