package com.yj.yurpc.fault.tolerant;

/**
 * 容错策略键名常量
 */
public interface TolerantStrategyKeys {
    /**
     * 容错策略：快速失败
     */
    String FAST_FAIL = "fastFail";

    /**
     * 故障恢复
     */
    String FAIL_BACK= "failBack";

    /**
     * 故障转移
     */
    String FAIL_OVER = "failOver";

    /**
     * 静默处理
     */
    String FAIL_SAFE = "failSafe";
}
