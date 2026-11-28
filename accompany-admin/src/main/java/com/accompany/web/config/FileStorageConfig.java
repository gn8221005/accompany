package com.accompany.web.config;

import org.dromara.x.file.storage.spring.EnableFileStorage;
import org.springframework.context.annotation.Configuration;

/**
 * 启用 X File Storage，上传统一走七牛 Kodo。
 *
 * @author accompany
 */
@Configuration
@EnableFileStorage
public class FileStorageConfig {
}
