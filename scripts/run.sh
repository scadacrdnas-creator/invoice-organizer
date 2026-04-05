#!/bin/bash

# Invoice Organizer Run Script

set -e  # Exit on error

echo "====================================="
echo "Invoice Organizer Run Script"
echo "====================================="

# Colors for output
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

print_info() {
    echo -e "${YELLOW}ℹ $1${NC}"
}

# Check if Android SDK is configured
if [ -z "$ANDROID_HOME" ]; then
    print_info "ANDROID_HOME not set, using default paths..."
    
    # Try common Android SDK locations
    if [ -d "$HOME/Library/Android/sdk" ]; then
        export ANDROID_HOME="$HOME/Library/Android/sdk"
    elif [ -d "$HOME/Android/Sdk" ]; then
        export ANDROID_HOME="$HOME/Android/Sdk"
    else
        echo "Error: Android SDK not found. Please set ANDROID_HOME."
        exit 1
    fi
fi

# Check for connected devices
echo "Checking for connected devices..."
DEVICES=$(adb devices | tail -n +2 | grep -v "device" | awk '{print $1}')

if [ -z "$DEVICES" ]; then
    echo "No devices connected. Starting emulator..."
    
    # List available emulators
    EMULATORS=$(emulator -list-avds)
    
    if [ -z "$EMULATORS" ]; then
        echo "No emulators found. Please create an emulator or connect a device."
        exit 1
    fi
    
    # Use first emulator
    FIRST_EMULATOR=$(echo "$EMULATORS" | head -n 1)
    print_info "Starting emulator: $FIRST_EMULATOR"
    emulator -avd "$FIRST_EMULATOR" -no-audio &
    sleep 5
else
    print_info "Connected devices:"
    echo "$DEVICES" | sed 's/^/  - /'
fi

# Install and run app
print_info "Installing and running app..."
./gradlew installDebug
adb shell am start -n com.invoiceorganizer/.MainActivity

echo "App should now be running!"
