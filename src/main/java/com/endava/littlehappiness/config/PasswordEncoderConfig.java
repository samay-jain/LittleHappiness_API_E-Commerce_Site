package com.endava.littlehappiness.config;

import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class PasswordEncoderConfig {

    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final Argon2PasswordEncoder argon2PasswordEncoder;
    private final PasswordEncoder defaultPasswordEncoder;

    public PasswordEncoderConfig(ConfigurationProperties configProps) {
        this.bCryptPasswordEncoder = new BCryptPasswordEncoder(configProps.getBcryptPasswordEncoderStrength());
        this.argon2PasswordEncoder = new Argon2PasswordEncoder(
                configProps.getSaltLength(),
                configProps.getHashLength(),
                configProps.getParallelism(),
                configProps.getMemoryCostMin() << configProps.getMemoryCostMax(),
                configProps.getIterations()
        );
        this.defaultPasswordEncoder = this.argon2PasswordEncoder;
    }

    public Argon2PasswordEncoder getArgon2PasswordEncoder() {
        return this.argon2PasswordEncoder;
    }

    public BCryptPasswordEncoder getBCryptPasswordEncoder() {
        return this.bCryptPasswordEncoder;
    }

    public PasswordEncoder getDefaultPasswordEncoder() {
        return this.defaultPasswordEncoder;
    }
}
