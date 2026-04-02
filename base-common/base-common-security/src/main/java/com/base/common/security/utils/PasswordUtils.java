package com.base.common.security.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.DelegatingPasswordEncoder;
import org.springframework.security.crypto.password.MessageDigestPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.password.Pbkdf2PasswordEncoder;
import org.springframework.util.StringUtils;

import java.util.HashMap;
import java.util.Map;

/**
 * 密码工具类，提供多种密码加密算法的支持
 */
@Slf4j
@SuppressWarnings("ALL")
public final class PasswordUtils {

    /**
     * 私有构造函数，防止实例化。
     */
    private PasswordUtils() {
        throw new UnsupportedOperationException("工具类不允许实例化");
    }

    /** BCrypt 算法标识 */
    public static final String ENCODING_ID_BCRYPT = "bcrypt";
    
    /** Argon2 算法标识 */
    public static final String ENCODING_ID_ARGON2 = "argon2";
    
    /** PBKDF2 算法标识 */
    public static final String ENCODING_ID_PBKDF2 = "pbkdf2";
    
    /** SHA-256 算法标识 */
    public static final String ENCODING_ID_SHA256 = "sha256";
    
    /** MD5 算法标识 */
    public static final String ENCODING_ID_MD5 = "MD5";
    
    /** NoOp（无加密）算法标识 */
    public static final String ENCODING_ID_NOOP = "noop";

    /** 默认使用的加密算法 ID */
    private static final String DEFAULT_ENCODING_ID = ENCODING_ID_BCRYPT;

    /** 委托密码编码器，支持多种算法 */
    private static final DelegatingPasswordEncoder DELEGATING_ENCODER;

    static {
        log.info("初始化 PasswordUtils，当前默认加密算法为：[{}]", DEFAULT_ENCODING_ID);

        Map<String, PasswordEncoder> encoders = new HashMap<>();
        encoders.put(ENCODING_ID_BCRYPT, new BCryptPasswordEncoder());
        encoders.put(ENCODING_ID_ARGON2, Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8());
        encoders.put(ENCODING_ID_PBKDF2, Pbkdf2PasswordEncoder.defaultsForSpringSecurity_v5_8());
        encoders.put(ENCODING_ID_SHA256, new MessageDigestPasswordEncoder("SHA-256"));
        encoders.put(ENCODING_ID_MD5, new MessageDigestPasswordEncoder("MD5"));
        encoders.put(ENCODING_ID_NOOP, org.springframework.security.crypto.password.NoOpPasswordEncoder.getInstance());

        DELEGATING_ENCODER = new DelegatingPasswordEncoder(DEFAULT_ENCODING_ID, encoders);

        // 设置默认匹配编码器以兼容旧版 MD5 密码
        DELEGATING_ENCODER.setDefaultPasswordEncoderForMatches(new MessageDigestPasswordEncoder("MD5"));
    }

    /**
     * 对原始密码进行加密。
     *
     * @param rawPassword 原始密码
     * @return 加密后的密码字符串
     * @throws IllegalArgumentException 如果原始密码为空
     */
    public static String encode(String rawPassword) {
        if (!StringUtils.hasText(rawPassword)) {
            throw new IllegalArgumentException("原始密码不能为空");
        }
        return DELEGATING_ENCODER.encode(rawPassword);
    }

    /**
     * 验证原始密码是否与加密后的密码匹配。
     *
     * @param rawPassword    原始密码
     * @param encodedPassword 加密后的密码
     * @return 如果匹配返回 true，否则返回 false
     */
    public static boolean matches(String rawPassword, String encodedPassword) {
        if (!StringUtils.hasText(rawPassword) || !StringUtils.hasText(encodedPassword)) {
            log.warn("尝试匹配的密码为空 rawPassword 长度：{}, encodedPassword 长度：{}",
                    rawPassword != null ? rawPassword.length() : 0,
                    encodedPassword != null ? encodedPassword.length() : 0);
            return false;
        }
        try {
            return DELEGATING_ENCODER.matches(rawPassword, encodedPassword);
        } catch (IllegalArgumentException e) {
            log.error("密码解析错误，密文可能被篡改或使用了未注册的算法 ID", e);
            return false;
        }
    }

    /**
     * 判断是否需要升级密码编码格式。
     * 如果加密密码不以默认算法前缀开头，则需要升级。
     *
     * @param encodedPassword 加密后的密码
     * @return 如果需要升级返回 true，否则返回 false
     */
    public static boolean upgradeEncoding(String encodedPassword) {
        if (!StringUtils.hasText(encodedPassword)) {
            return false;
        }
        
        String prefix = "{" + DEFAULT_ENCODING_ID + "}";
        return !encodedPassword.startsWith(prefix);
    }

    /**
     * 获取当前使用的密码编码器实例。（暴露给Spring Security）
     *
     * @return PasswordEncoder 实例
     */
    public static PasswordEncoder getEncoder() {
        return DELEGATING_ENCODER;
    }
}