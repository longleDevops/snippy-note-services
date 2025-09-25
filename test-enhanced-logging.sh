#!/bin/bash

# Enhanced Logging Test Script
# This script demonstrates the enhanced logging capabilities

echo "🚀 Testing Enhanced Logging Configuration..."

# Check if application is running
if ! curl -s http://localhost:8081/api/v1/notes > /dev/null 2>&1; then
    echo "❌ Application is not running on port 8081"
    echo "Please start the application first with: mvn spring-boot:run"
    exit 1
fi

echo "✅ Application is running"

# Test API calls to generate logs
echo "📝 Testing API calls to generate logs..."

# Test 1: Get all notes
echo "Test 1: Getting all notes..."
curl -s -H "X-Transaction-ID: test-tx-001" http://localhost:8081/api/v1/notes > /dev/null

# Test 2: Get specific note (will likely fail, generating error logs)
echo "Test 2: Getting non-existent note (generating error logs)..."
curl -s -H "X-Transaction-ID: test-tx-002" http://localhost:8081/api/v1/notes/999999 > /dev/null

# Test 3: Create a note
echo "Test 3: Creating a new note..."
curl -s -X POST \
  -H "Content-Type: application/json" \
  -H "X-Transaction-ID: test-tx-003" \
  -d '{"title":"Test Note","content":"This is a test note for logging"}' \
  http://localhost:8081/api/v1/notes > /dev/null

# Wait a moment for logs to be written
sleep 2

echo "📊 Checking generated log files..."

# Check log files
if [ -f "logs/note-service.log" ]; then
    echo "✅ Main log file exists: $(wc -l < logs/note-service.log) lines"
    echo "   Latest entries:"
    tail -3 logs/note-service.log | sed 's/^/   /'
else
    echo "❌ Main log file not found"
fi

if [ -f "logs/note-service-error.log" ]; then
    echo "✅ Error log file exists: $(wc -l < logs/note-service-error.log) lines"
    if [ -s "logs/note-service-error.log" ]; then
        echo "   Latest error entries:"
        tail -2 logs/note-service-error.log | sed 's/^/   /'
    fi
else
    echo "❌ Error log file not found"
fi

if [ -f "logs/note-service-performance.log" ]; then
    echo "✅ Performance log file exists: $(wc -l < logs/note-service-performance.log) lines"
else
    echo "ℹ️  Performance log file not found (no performance logs generated yet)"
fi

if [ -f "logs/note-service-security.log" ]; then
    echo "✅ Security log file exists: $(wc -l < logs/note-service-security.log) lines"
else
    echo "ℹ️  Security log file not found (no security logs generated yet)"
fi

echo ""
echo "🎯 Log Format Analysis:"
echo "Checking if logs have the enhanced format (Level → Timestamp → Message → Context)..."

if [ -f "logs/note-service.log" ]; then
    echo "Sample log entry:"
    tail -1 logs/note-service.log | jq -r '"Level: " + .level + " | Timestamp: " + ."@timestamp" + " | Message: " + .message' 2>/dev/null || echo "   (Raw log entry - JSON parsing not available)"
fi

echo ""
echo "🔍 Log File Sizes:"
ls -lh logs/*.log 2>/dev/null | awk '{print "   " $9 ": " $5}'

echo ""
echo "✅ Enhanced logging test completed!"
echo "📋 Next steps:"
echo "   1. Review the log files in the logs/ directory"
echo "   2. Configure Splunk Universal Forwarder to monitor these files"
echo "   3. Use the StructuredLogger utility in your application code"
echo "   4. Check the LOGGING_SETUP.md for detailed configuration"
