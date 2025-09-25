# Enhanced Centralized Logging Setup for Splunk

This document explains the complete enhanced logging setup for the Snippy Note Service with Splunk integration.

## 🎯 Overview

**Enhanced Approach: Multi-tier Logging with Splunk Universal Forwarder**

- ✅ **Multiple log types**: Application, Error, Performance, Security
- ✅ **Async logging** for better performance
- ✅ **Structured JSON format** optimized for Splunk
- ✅ **Enhanced field ordering**: Level → Timestamp → Message → Context
- ✅ **Comprehensive MDC tracking** with transaction IDs
- ✅ **Automatic log rotation** with size and time-based policies

## 🏗️ Enhanced Architecture

```
[Note Service] → [Multiple Log Files] → [Splunk Forwarder] → [Splunk Indexers]
     ↓                    ↓                    ↓              ↓
  Generates           Stores logs          Monitors &      Centralized
  structured         in ./logs/           forwards        log storage
  logs with MDC         ↓                    logs
                    ├── note-service.log
                    ├── note-service-error.log
                    ├── note-service-performance.log
                    └── note-service-security.log
```

## 📁 Enhanced File Structure

```
snippy-note-services-service/
├── src/main/resources/
│   ├── logback-spring.xml          # Enhanced logging configuration
│   └── application.yml             # Spring Boot config
├── src/main/java/com/snippy/note/util/
│   └── StructuredLogger.java       # Enhanced logging utility class
└── logs/                           # Local log directory
    ├── note-service.log            # Main application logs
    ├── note-service-error.log      # Error logs only
    ├── note-service-performance.log # Performance metrics
    └── note-service-security.log   # Security audit logs
```

## 🔧 Enhanced Configuration Features

### 1. **Improved Log Format**
- **Field Order**: Level → Timestamp → Message → Context
- **Timestamp Format**: `08/16/2025 3:18 PM EST` (as requested)
- **Structured Fields**: service, environment, hostname, version, txid, userId, operation

### 2. **Multiple Log Types**
- **Application Logs**: General application events
- **Error Logs**: Critical errors with full stack traces
- **Performance Logs**: Performance metrics and timing
- **Security Logs**: Security events and audit trails

### 3. **Enhanced Log Rotation**
- **Size + Time based**: Both file size and time triggers
- **Automatic cleanup**: Old files removed automatically
- **Configurable retention**: Different retention for different log types

### 4. **Async Logging**
- **Better Performance**: Non-blocking log writes
- **Configurable queues**: Different queue sizes for different log types
- **Error handling**: Proper error handling for async operations

## 🚀 Enhanced Setup Instructions

### Step 1: Environment Variables

Set these environment variables for enhanced configuration:

```bash
export LOG_DIR="/path/to/logs"
export SERVICE_NAME="note-service"
export HOSTNAME="$(hostname)"
export APP_VERSION="1.0.0"
export SPRING_PROFILES_ACTIVE="dev"
```

### Step 2: Enhanced Splunk Forwarder Configuration

**Inputs Configuration** (`/opt/splunkforwarder/etc/system/local/inputs.conf`):

```ini
[default]
host = note-service-hostname
sourcetype = java:logback

# Main application logs
[monitor:///path/to/logs/note-service.log]
sourcetype = java:logback:note-service:application
index = application_logs
disabled = false

# Error logs
[monitor:///path/to/logs/note-service-error.log]
sourcetype = java:logback:note-service:error
index = application_logs
disabled = false

# Performance logs
[monitor:///path/to/logs/note-service-performance.log]
sourcetype = java:logback:note-service:performance
index = performance_logs
disabled = false

# Security logs
[monitor:///path/to/logs/note-service-security.log]
sourcetype = java:logback:note-service:security
index = security_logs
disabled = false

# Rotated log files
[monitor:///path/to/logs/note-service-*.log]
sourcetype = java:logback:note-service:rotated
index = application_logs
disabled = false
```

## 📝 Enhanced Usage Examples

### Basic Logging

```java
import com.snippy.note.util.StructuredLogger;

// Set transaction ID for request tracing
StructuredLogger.setTransactionId(request.getHeader("X-Transaction-ID"));

// Set user context
StructuredLogger.setUserId("user123");
StructuredLogger.setOperation("CREATE_NOTE");

// Log business operations
StructuredLogger.logBusinessOperation(
    "CREATE_NOTE", 
    "Note", 
    noteId, 
    Map.of("userId", userId, "title", title)
);
```

### Performance Logging

```java
// Using performance timer
StructuredLogger.PerformanceTimer timer = StructuredLogger.startPerformanceTimer("SAVE_NOTE");
try {
    // ... perform operation ...
} finally {
    timer.stop(); // Automatically logs performance metrics
}

// Manual performance logging
long startTime = System.currentTimeMillis();
// ... perform operation ...
long duration = System.currentTimeMillis() - startTime;
StructuredLogger.logPerformance("SAVE_NOTE", duration, Map.of("noteSize", noteSize));
```

### Security Logging

```java
StructuredLogger.logSecurityEvent(
    "LOGIN_ATTEMPT",
    userId,
    "AUTH_SERVICE",
    "LOGIN",
    "SUCCESS",
    Map.of("ipAddress", clientIp, "userAgent", userAgent)
);
```

### API Logging

```java
// Log API request
StructuredLogger.logApiRequest(
    "POST",
    "/api/v1/notes",
    userId,
    Map.of("requestSize", requestSize)
);

// Log API response
StructuredLogger.logApiResponse(
    "POST",
    "/api/v1/notes",
    201,
    duration,
    Map.of("noteId", noteId)
);
```

### Error Logging

```java
try {
    // ... business logic ...
} catch (Exception e) {
    StructuredLogger.logError(
        "SAVE_NOTE",
        "Failed to save note",
        e,
        Map.of("noteId", noteId, "userId", userId)
    );
    throw e;
}
```

## 🔍 Enhanced Splunk Queries

### Find all logs for a specific transaction ID:
```
sourcetype="java:logback:note-service*" txid="abc-123"
```

### Find performance issues:
```
sourcetype="java:logback:note-service:performance" duration>1000
```

### Find security events:
```
sourcetype="java:logback:note-service:security" eventType="LOGIN_ATTEMPT"
```

### Monitor service performance:
```
sourcetype="java:logback:note-service:performance" 
| stats avg(duration) by operation
| sort - avg(duration)
```

### Find errors by user:
```
sourcetype="java:logback:note-service:error" userId="user123"
```

### API performance analysis:
```
sourcetype="java:logback:note-service:application" 
| where message like "API Response%"
| stats avg(duration) by endpoint
```

## 🧹 Enhanced Log Management

### Log Rotation Policies
- **Application logs**: 100MB per file, 30 days retention, 2GB total
- **Error logs**: 50MB per file, 90 days retention, 1GB total
- **Performance logs**: 50MB per file, 7 days retention, 500MB total
- **Security logs**: 50MB per file, 365 days retention, 5GB total

### Log Levels
- **DEBUG**: Method entry/exit, detailed tracing
- **INFO**: Business operations, API calls, performance metrics
- **WARN**: Security events, business warnings
- **ERROR**: Exceptions, system errors

## 🔧 Enhanced Troubleshooting

### Check Log Files
```bash
# Check all log files
ls -la logs/

# Monitor real-time logs
tail -f logs/note-service.log
tail -f logs/note-service-error.log
tail -f logs/note-service-performance.log
tail -f logs/note-service-security.log
```

### Verify Log Format
```bash
# Check log format
head -1 logs/note-service.log | jq .
```

### Performance Monitoring
```bash
# Check log file sizes
du -h logs/*.log

# Check log rotation
ls -la logs/note-service-*.log
```

## 📊 Enhanced Benefits

1. **Centralized Visibility**: All logs in one place with proper categorization
2. **Enhanced Performance**: Async logging with optimized queues
3. **Better Monitoring**: Dedicated performance and security logs
4. **Improved Debugging**: Structured data with proper field ordering
5. **Compliance Ready**: Long-term security log retention
6. **Splunk Optimized**: Perfect structure for Splunk parsing and analysis

## 🔒 Enhanced Security Considerations

- **Log file permissions**: Only service user and splunk user should have access
- **Sensitive data**: Enhanced StructuredLogger helps avoid logging PII
- **Network security**: Use encrypted connections to Splunk indexers
- **Access control**: Limit who can view logs in Splunk
- **Audit trails**: Comprehensive security logging for compliance

## 📚 Additional Resources

- [Splunk Universal Forwarder Documentation](https://docs.splunk.com/Documentation/Forwarder)
- [Logback Documentation](https://logback.qos.ch/)
- [Logstash Logback Encoder](https://github.com/logstash/logstash-logback-encoder)
- [SLF4J MDC Documentation](http://www.slf4j.org/manual.html#mdc)
