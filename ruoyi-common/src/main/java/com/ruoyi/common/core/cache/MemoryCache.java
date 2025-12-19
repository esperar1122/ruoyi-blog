package com.ruoyi.common.core.cache;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

import org.springframework.stereotype.Component;

/**
 * 内存缓存工具类
 *
 * @author ruoyi
 **/
@Component
public class MemoryCache
{
    private final Map<String, CacheEntry> cacheMap = new ConcurrentHashMap<>();

    /**
     * 缓存条目，包含值和过期时间
     */
    private static class CacheEntry {
        private final Object value;
        private final long expireTime;

        public CacheEntry(Object value, long timeout, TimeUnit timeUnit) {
            this.value = value;
            this.expireTime = timeout > 0 ? System.currentTimeMillis() + timeUnit.toMillis(timeout) : -1;
        }

        public Object getValue() {
            return isExpired() ? null : value;
        }

        public boolean isExpired() {
            return expireTime > 0 && System.currentTimeMillis() > expireTime;
        }
    }

    /**
     * 缓存基本的对象，Integer、String、实体类等
     *
     * @param key 缓存的键值
     * @param value 缓存的值
     */
    public <T> void setCacheObject(final String key, final T value)
    {
        setCacheObject(key, value, null, null);
    }

    /**
     * 缓存基本的对象，Integer、String、实体类等
     *
     * @param key 缓存的键值
     * @param value 缓存的值
     * @param timeout 时间
     * @param timeUnit 时间颗粒度
     */
    public <T> void setCacheObject(final String key, final T value, final Integer timeout, final TimeUnit timeUnit)
    {
        if (value != null) {
            CacheEntry entry = new CacheEntry(value, timeout != null ? timeout : 0, timeUnit != null ? timeUnit : TimeUnit.MILLISECONDS);
            cacheMap.put(key, entry);
        }
    }

    /**
     * 设置有效时间
     *
     * @param key 缓存键
     * @param timeout 超时时间
     * @return true=设置成功；false=设置失败
     */
    public boolean expire(final String key, final long timeout)
    {
        return expire(key, timeout, TimeUnit.SECONDS);
    }

    /**
     * 设置有效时间
     *
     * @param key 缓存键
     * @param timeout 超时时间
     * @param unit 时间单位
     * @return true=设置成功；false=设置失败
     */
    public boolean expire(final String key, final long timeout, final TimeUnit unit)
    {
        CacheEntry entry = cacheMap.get(key);
        if (entry != null && entry.getValue() != null) {
            cacheMap.put(key, new CacheEntry(entry.getValue(), timeout, unit));
            return true;
        }
        return false;
    }

    /**
     * 获得缓存的基本对象。
     *
     * @param key 缓存键值
     * @return 缓存键值对应的数据
     */
    @SuppressWarnings("unchecked")
    public <T> T getCacheObject(final String key)
    {
        CacheEntry entry = cacheMap.get(key);
        if (entry != null) {
            Object value = entry.getValue();
            return value != null ? (T) value : null;
        }
        return null;
    }

    /**
     * 删除单个对象
     *
     * @param key
     */
    public boolean deleteObject(final String key)
    {
        return cacheMap.remove(key) != null;
    }

    /**
     * 删除集合对象
     *
     * @param collection 多个对象
     * @return
     */
    public long deleteObject(final Collection<String> collection)
    {
        if (collection == null || collection.isEmpty()) {
            return 0;
        }

        long count = 0;
        for (String key : collection) {
            if (cacheMap.remove(key) != null) {
                count++;
            }
        }
        return count;
    }

    /**
     * 缓存List数据
     *
     * @param key 缓存的键值
     * @param dataList 待缓存的List数据
     * @return 缓存的对象
     */
    public <T> long setCacheList(final String key, final List<T> dataList)
    {
        if (dataList != null) {
            setCacheObject(key, dataList);
            return dataList.size();
        }
        return 0;
    }

    /**
     * 获得缓存的list对象
     *
     * @param key 缓存的键值
     * @return 缓存键值对应的数据
     */
    @SuppressWarnings("unchecked")
    public <T> List<T> getCacheList(final String key)
    {
        CacheEntry entry = cacheMap.get(key);
        if (entry != null) {
            Object value = entry.getValue();
            return value instanceof List ? (List<T>) value : null;
        }
        return null;
    }

    /**
     * 缓存Set
     *
     * @param key 缓存键值
     * @param dataSet 缓存的数据
     * @return 缓存数据的对象
     */
    public <T> Set<T> setCacheSet(final String key, final Set<T> dataSet)
    {
        if (dataSet != null) {
            setCacheObject(key, dataSet);
        }
        return dataSet;
    }

    /**
     * 获得缓存的set
     *
     * @param key
     * @return
     */
    @SuppressWarnings("unchecked")
    public <T> Set<T> getCacheSet(final String key)
    {
        CacheEntry entry = cacheMap.get(key);
        if (entry != null) {
            Object value = entry.getValue();
            return value instanceof Set ? (Set<T>) value : null;
        }
        return null;
    }

    /**
     * 缓存Map
     *
     * @param key
     * @param dataMap
     */
    public <T> void setCacheMap(final String key, final Map<String, T> dataMap)
    {
        if (dataMap != null) {
            setCacheObject(key, dataMap);
        }
    }

    /**
     * 获得缓存的Map
     *
     * @param key
     * @return
     */
    @SuppressWarnings("unchecked")
    public <T> Map<String, T> getCacheMap(final String key)
    {
        CacheEntry entry = cacheMap.get(key);
        if (entry != null) {
            Object value = entry.getValue();
            return value instanceof Map ? (Map<String, T>) value : null;
        }
        return null;
    }

    /**
     * 往Hash中存入数据
     *
     * @param key 缓存键
     * @param hKey Hash键
     * @param value 值
     */
    @SuppressWarnings("unchecked")
    public <T> void setCacheMapValue(final String key, final String hKey, final T value)
    {
        Map<String, T> map = getCacheMap(key);
        if (map == null) {
            map = new ConcurrentHashMap<>();
        }
        map.put(hKey, value);
        setCacheMap(key, map);
    }

    /**
     * 获取Hash中的数据
     *
     * @param key 缓存键
     * @param hKey Hash键
     * @return Hash中的对象
     */
    @SuppressWarnings("unchecked")
    public <T> T getCacheMapValue(final String key, final String hKey)
    {
        Map<String, T> map = getCacheMap(key);
        return map != null ? map.get(hKey) : null;
    }

    /**
     * 删除Hash中的数据
     *
     * @param key
     * @param hkey
     */
    @SuppressWarnings("unchecked")
    public void delCacheMapValue(final String key, final String hkey)
    {
        Map<String, Object> map = getCacheMap(key);
        if (map != null) {
            map.remove(hkey);
            setCacheMap(key, (Map<String, Object>) map);
        }
    }

    /**
     * 获取多个Hash中的数据
     *
     * @param key 缓存键
     * @param hKeys Hash键集合
     * @return Hash对象集合
     */
    @SuppressWarnings("unchecked")
    public <T> List<T> getMultiCacheMapValue(final String key, final Collection<Object> hKeys)
    {
        Map<String, T> map = getCacheMap(key);
        if (map != null && hKeys != null) {
            return hKeys.stream()
                    .map(hKey -> map.get(String.valueOf(hKey)))
                    .collect(java.util.stream.Collectors.toList());
        }
        return java.util.Collections.emptyList();
    }

    /**
     * 获得缓存的基本对象列表
     *
     * @param pattern 字符串前缀
     * @return 对象列表
     */
    public Collection<String> keys(final String pattern)
    {
        return cacheMap.keySet().stream()
                .filter(key -> pattern == null || key.startsWith(pattern.replace("*", "")))
                .collect(java.util.stream.Collectors.toList());
    }

    /**
     * 清理过期的缓存条目
     */
    public void cleanExpiredEntries() {
        Iterator<Map.Entry<String, CacheEntry>> iterator = cacheMap.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, CacheEntry> entry = iterator.next();
            if (entry.getValue().isExpired()) {
                iterator.remove();
            }
        }
    }
}