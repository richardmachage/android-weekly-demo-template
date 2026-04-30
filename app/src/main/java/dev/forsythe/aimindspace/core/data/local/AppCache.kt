package dev.forsythe.aimindspace.core.data.local

import android.util.LruCache
import java.util.concurrent.locks.ReentrantLock
import kotlin.concurrent.withLock

object AppCache {
    private const val MAX_CACHE_SIZE = 50
    private val cache: LruCache<String, Any> = LruCache<String, Any>(MAX_CACHE_SIZE)
    private val mutex = ReentrantLock()


    //add item to cache
    fun <T> put(key: String, value: T) {
        mutex.withLock {
            cache.put(key, value)
        }
    }

    //remove item from cache
    fun remove(key: String) {
        mutex.withLock {
            cache.remove(key)
        }
    }

    //get item from cache
    fun <T> get(key: String): T? {
        mutex.withLock {
            return cache.get(key) as? T
        }
    }

    //check if key exists in cache
    fun containsKey(key: String): Boolean {
        mutex.withLock {
            return cache.get(key) != null
        }
    }

    // Get current cache size
    fun size(): Int {
        mutex.withLock {
            return cache.size()
        }
    }


    //Clear all cached items
    fun clear() {
        mutex.withLock {
            cache.evictAll()
        }
    }

}