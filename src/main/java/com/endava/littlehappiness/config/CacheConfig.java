package com.endava.littlehappiness.config;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableCaching
@EnableScheduling
@RequiredArgsConstructor
public class CacheConfig {
	private final CacheManager cacheManager;

	@Scheduled(fixedRate = 600000, initialDelay = 600000)
	public void scheduledClearCache() {
		cacheManager.getCacheNames().parallelStream().forEach(
				cache -> cacheManager.getCache(cache).clear());
	}
}
