#!/bin/bash

# Invoice Organizer Build Script

set -e  # Exit on error

echo "====================================="
echo "Invoice Organizer Build Script"
echo "====================================="

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Function to print colored messages
print_success() {
    echo -e "${GREEN}✓ $1${NC}"
}

print_error() {
    echo -e "${RED}✗ $1${NC}"
}

print_info() {
    echo -e "${YELLOW}ℹ $1${NC}"
}

# Parse arguments
BUILD_TYPE="debug"
CLEAN=false
TEST=false

while [[ $# -gt 0 ]]; do
    case $1 in
        --release)
            BUILD_TYPE="release"
            shift
            ;;
        --clean)
            CLEAN=true
            shift
            ;;
        --test)
            TEST=true
            shift
            ;;
        *)
            print_error "Unknown option: $1"
            exit 1
            ;;
    esac
done

# Clean if requested
if [ "$CLEAN" = true ]; then
    print_info "Cleaning project..."
    ./gradlew clean
fi

# Run tests if requested
if [ "$TEST" = true ]; then
    print_info "Running tests..."
    ./gradlew test
fi

# Build
echo "Building $BUILD_TYPE variant..."
if [ "$BUILD_TYPE" = "debug" ]; then
    ./gradlew assembleDebug
else
    ./gradlew assembleRelease
fi

print_success "Build completed successfully!"

# Show output location
OUTPUT_DIR="app/build/outputs/apk/$BUILD_TYPE"
if [ -d "$OUTPUT_DIR" ]; then
    print_info "APK location: $OUTPUT_DIR"
    ls -lh "$OUTPUT_DIR"/*.apk 2>/dev/null || true
fi
