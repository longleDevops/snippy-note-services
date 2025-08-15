package com.snippy.note.services;

/**
 * Configuration class for note service operations.
 * Follows Single Responsibility Principle by handling only service configuration.
 */
public class ServiceConfig {
    
    private final boolean enableCaching;
    private final boolean enableValidation;
    private final int maxRetries;
    
    private ServiceConfig(Builder builder) {
        this.enableCaching = builder.enableCaching;
        this.enableValidation = builder.enableValidation;
        this.maxRetries = builder.maxRetries;
    }
    
    public boolean isEnableCaching() {
        return enableCaching;
    }
    
    public boolean isEnableValidation() {
        return enableValidation;
    }
    
    public int getMaxRetries() {
        return maxRetries;
    }
    
    /**
     * Builder pattern for ServiceConfig
     */
    public static class Builder {
        private boolean enableCaching = false;
        private boolean enableValidation = true;
        private int maxRetries = 3;
        
        public Builder enableCaching(boolean enableCaching) {
            this.enableCaching = enableCaching;
            return this;
        }
        
        public Builder enableValidation(boolean enableValidation) {
            this.enableValidation = enableValidation;
            return this;
        }
        
        public Builder maxRetries(int maxRetries) {
            this.maxRetries = maxRetries;
            return this;
        }
        
        public ServiceConfig build() {
            return new ServiceConfig(this);
        }
    }
    
    public static Builder builder() {
        return new Builder();
    }
}
