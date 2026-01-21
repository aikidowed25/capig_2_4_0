/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.autoscale;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/LoadBalancerResponse;", "", "response", "Lcom/facebook/business/cloudbridge/autoscale/LoadBalancerResponse$Data;", "status", "", "(Lcom/facebook/business/cloudbridge/autoscale/LoadBalancerResponse$Data;Ljava/lang/String;)V", "getResponse", "()Lcom/facebook/business/cloudbridge/autoscale/LoadBalancerResponse$Data;", "getStatus", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Data", "signals.cloudbridge.v2.services.cb-autoscale-api.jar-java17"})
public final class LoadBalancerResponse {
    @NotNull
    private final Data response;
    @NotNull
    private final String status;

    public LoadBalancerResponse(@JsonProperty(value="data") @NotNull Data response, @JsonProperty(value="status") @NotNull String status) {
        Intrinsics.checkNotNullParameter((Object)response, (String)"response");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        this.response = response;
        this.status = status;
    }

    @NotNull
    public final Data getResponse() {
        return this.response;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final Data component1() {
        return this.response;
    }

    @NotNull
    public final String component2() {
        return this.status;
    }

    @NotNull
    public final LoadBalancerResponse copy(@JsonProperty(value="data") @NotNull Data response, @JsonProperty(value="status") @NotNull String status) {
        Intrinsics.checkNotNullParameter((Object)response, (String)"response");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        return new LoadBalancerResponse(response, status);
    }

    public static /* synthetic */ LoadBalancerResponse copy$default(LoadBalancerResponse loadBalancerResponse, Data data, String string, int n, Object object) {
        if ((n & 1) != 0) {
            data = loadBalancerResponse.response;
        }
        if ((n & 2) != 0) {
            string = loadBalancerResponse.status;
        }
        return loadBalancerResponse.copy(data, string);
    }

    @NotNull
    public String toString() {
        return "LoadBalancerResponse(response=" + this.response + ", status=" + this.status + ")";
    }

    public int hashCode() {
        int result = this.response.hashCode();
        result = result * 31 + this.status.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadBalancerResponse)) {
            return false;
        }
        LoadBalancerResponse loadBalancerResponse = (LoadBalancerResponse)other;
        if (!Intrinsics.areEqual((Object)this.response, (Object)loadBalancerResponse.response)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.status, (Object)loadBalancerResponse.status);
    }

    @JsonIgnoreProperties(ignoreUnknown=true)
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u001f\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0006H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0006H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/LoadBalancerResponse$Data;", "", "result", "", "Lcom/facebook/business/cloudbridge/autoscale/LoadBalancerResponse$Data$Result;", "resultType", "", "(Ljava/util/List;Ljava/lang/String;)V", "getResult", "()Ljava/util/List;", "getResultType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Result", "signals.cloudbridge.v2.services.cb-autoscale-api.jar-java17"})
    public static final class Data {
        @NotNull
        private final List<Result> result;
        @NotNull
        private final String resultType;

        public Data(@JsonProperty(value="result") @NotNull List<Result> result, @JsonProperty(value="resultType") @NotNull String resultType) {
            Intrinsics.checkNotNullParameter(result, (String)"result");
            Intrinsics.checkNotNullParameter((Object)resultType, (String)"resultType");
            this.result = result;
            this.resultType = resultType;
        }

        @NotNull
        public final List<Result> getResult() {
            return this.result;
        }

        @NotNull
        public final String getResultType() {
            return this.resultType;
        }

        @NotNull
        public final List<Result> component1() {
            return this.result;
        }

        @NotNull
        public final String component2() {
            return this.resultType;
        }

        @NotNull
        public final Data copy(@JsonProperty(value="result") @NotNull List<Result> result, @JsonProperty(value="resultType") @NotNull String resultType) {
            Intrinsics.checkNotNullParameter(result, (String)"result");
            Intrinsics.checkNotNullParameter((Object)resultType, (String)"resultType");
            return new Data(result, resultType);
        }

        public static /* synthetic */ Data copy$default(Data data, List list, String string, int n, Object object) {
            if ((n & 1) != 0) {
                list = data.result;
            }
            if ((n & 2) != 0) {
                string = data.resultType;
            }
            return data.copy(list, string);
        }

        @NotNull
        public String toString() {
            return "Data(result=" + this.result + ", resultType=" + this.resultType + ")";
        }

        public int hashCode() {
            int result = ((Object)this.result).hashCode();
            result = result * 31 + this.resultType.hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data)other;
            if (!Intrinsics.areEqual(this.result, data.result)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.resultType, (Object)data.resultType);
        }

        @JsonIgnoreProperties(ignoreUnknown=true)
        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B!\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J%\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0006H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/LoadBalancerResponse$Data$Result;", "", "metric", "Lcom/facebook/business/cloudbridge/autoscale/LoadBalancerResponse$Data$Result$Metric;", "value", "", "", "(Lcom/facebook/business/cloudbridge/autoscale/LoadBalancerResponse$Data$Result$Metric;Ljava/util/List;)V", "getMetric", "()Lcom/facebook/business/cloudbridge/autoscale/LoadBalancerResponse$Data$Result$Metric;", "getValue", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Metric", "signals.cloudbridge.v2.services.cb-autoscale-api.jar-java17"})
        public static final class Result {
            @Nullable
            private final Metric metric;
            @NotNull
            private final List<String> value;

            public Result(@JsonProperty(value="metric") @Nullable Metric metric, @JsonProperty(value="value") @NotNull List<String> value) {
                Intrinsics.checkNotNullParameter(value, (String)"value");
                this.metric = metric;
                this.value = value;
            }

            @Nullable
            public final Metric getMetric() {
                return this.metric;
            }

            @NotNull
            public final List<String> getValue() {
                return this.value;
            }

            @Nullable
            public final Metric component1() {
                return this.metric;
            }

            @NotNull
            public final List<String> component2() {
                return this.value;
            }

            @NotNull
            public final Result copy(@JsonProperty(value="metric") @Nullable Metric metric, @JsonProperty(value="value") @NotNull List<String> value) {
                Intrinsics.checkNotNullParameter(value, (String)"value");
                return new Result(metric, value);
            }

            public static /* synthetic */ Result copy$default(Result result, Metric metric, List list, int n, Object object) {
                if ((n & 1) != 0) {
                    metric = result.metric;
                }
                if ((n & 2) != 0) {
                    list = result.value;
                }
                return result.copy(metric, list);
            }

            @NotNull
            public String toString() {
                return "Result(metric=" + this.metric + ", value=" + this.value + ")";
            }

            public int hashCode() {
                int result = this.metric == null ? 0 : this.metric.hashCode();
                result = result * 31 + ((Object)this.value).hashCode();
                return result;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Result)) {
                    return false;
                }
                Result result = (Result)other;
                if (!Intrinsics.areEqual((Object)this.metric, (Object)result.metric)) {
                    return false;
                }
                return Intrinsics.areEqual(this.value, result.value);
            }

            @JsonIgnoreProperties(ignoreUnknown=true)
            @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/LoadBalancerResponse$Data$Result$Metric;", "", "url_map_name", "", "matched_url_path_rule", "response_code", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMatched_url_path_rule", "()Ljava/lang/String;", "getResponse_code", "getUrl_map_name", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.cb-autoscale-api.jar-java17"})
            public static final class Metric {
                @Nullable
                private final String url_map_name;
                @Nullable
                private final String matched_url_path_rule;
                @Nullable
                private final String response_code;

                public Metric(@JsonProperty(value="url_map_name") @Nullable String url_map_name, @JsonProperty(value="matched_url_path_rule") @Nullable String matched_url_path_rule, @JsonProperty(value="response_code") @Nullable String response_code) {
                    this.url_map_name = url_map_name;
                    this.matched_url_path_rule = matched_url_path_rule;
                    this.response_code = response_code;
                }

                @Nullable
                public final String getUrl_map_name() {
                    return this.url_map_name;
                }

                @Nullable
                public final String getMatched_url_path_rule() {
                    return this.matched_url_path_rule;
                }

                @Nullable
                public final String getResponse_code() {
                    return this.response_code;
                }

                @Nullable
                public final String component1() {
                    return this.url_map_name;
                }

                @Nullable
                public final String component2() {
                    return this.matched_url_path_rule;
                }

                @Nullable
                public final String component3() {
                    return this.response_code;
                }

                @NotNull
                public final Metric copy(@JsonProperty(value="url_map_name") @Nullable String url_map_name, @JsonProperty(value="matched_url_path_rule") @Nullable String matched_url_path_rule, @JsonProperty(value="response_code") @Nullable String response_code) {
                    return new Metric(url_map_name, matched_url_path_rule, response_code);
                }

                public static /* synthetic */ Metric copy$default(Metric metric, String string, String string2, String string3, int n, Object object) {
                    if ((n & 1) != 0) {
                        string = metric.url_map_name;
                    }
                    if ((n & 2) != 0) {
                        string2 = metric.matched_url_path_rule;
                    }
                    if ((n & 4) != 0) {
                        string3 = metric.response_code;
                    }
                    return metric.copy(string, string2, string3);
                }

                @NotNull
                public String toString() {
                    return "Metric(url_map_name=" + this.url_map_name + ", matched_url_path_rule=" + this.matched_url_path_rule + ", response_code=" + this.response_code + ")";
                }

                public int hashCode() {
                    int result = this.url_map_name == null ? 0 : this.url_map_name.hashCode();
                    result = result * 31 + (this.matched_url_path_rule == null ? 0 : this.matched_url_path_rule.hashCode());
                    result = result * 31 + (this.response_code == null ? 0 : this.response_code.hashCode());
                    return result;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Metric)) {
                        return false;
                    }
                    Metric metric = (Metric)other;
                    if (!Intrinsics.areEqual((Object)this.url_map_name, (Object)metric.url_map_name)) {
                        return false;
                    }
                    if (!Intrinsics.areEqual((Object)this.matched_url_path_rule, (Object)metric.matched_url_path_rule)) {
                        return false;
                    }
                    return Intrinsics.areEqual((Object)this.response_code, (Object)metric.response_code);
                }
            }
        }
    }
}

