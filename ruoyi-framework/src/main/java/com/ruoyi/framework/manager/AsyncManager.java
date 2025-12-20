package com.ruoyi.framework.manager;

import java.util.TimerTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import com.ruoyi.common.utils.Threads;
import com.ruoyi.common.utils.spring.SpringUtils;

/**
 * 异步任务管理器
 * 
 * @author ruoyi
 */
public class AsyncManager
{
    /**
     * 操作延迟10毫秒
     */
    private final int OPERATE_DELAY_TIME = 10;

    /**
     * 异步操作任务调度线程池
     */
    private ScheduledExecutorService executor = SpringUtils.getBean("scheduledExecutorService");

    /**
     * 线程池是否已关闭的标志
     */
    private volatile boolean isShutdown = false;

    /**
     * 单例模式
     */
    private AsyncManager(){}

    private static AsyncManager me = new AsyncManager();

    public static AsyncManager me()
    {
        return me;
    }

    /**
     * 执行任务
     *
     * @param task 任务
     */
    public void execute(TimerTask task)
    {
        // 首先检查自定义的关闭标志，这是最快的检查
        if (isShutdown) {
            return;
        }

        try {
            // 再次检查线程池状态
            if (executor.isShutdown() || executor.isTerminated()) {
                return;
            }
            executor.schedule(task, OPERATE_DELAY_TIME, TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            // 线程池已关闭，忽略任务
        }
    }

    /**
     * 停止任务线程池
     */
    public void shutdown()
    {
        // 首先设置关闭标志，防止新任务提交
        isShutdown = true;
        Threads.shutdownAndAwaitTermination(executor);
    }
}
