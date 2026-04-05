# Invoice Organizer Makefile

.PHONY: help clean build debug release test lint

help:
	@echo "Invoice Organizer Build Commands"
	@echo ""
	@echo "  make clean      - Clean all build files"
	@echo "  make build      - Build debug variant"
	@echo "  make debug      - Build debug APK"
	@echo "  make release    - Build release APK"
	@echo "  make test       - Run all tests"
	@echo "  make lint       - Run lint checks"

# Clean all build files
clean:
	./gradlew clean

# Build debug variant
build:
	./gradlew assembleDebug

# Build debug APK
debug:
	./gradlew assembleDebug

# Build release APK
release:
	./gradlew assembleRelease

# Run all tests
test:
	./gradlew test

# Run lint checks
lint:
	./gradlew lint

# Install debug on connected device
install:
	./gradlew installDebug

# Uninstall from device
uninstall:
	./gradlew uninstallAll

# Generate API documentation
docs:
	./gradlew dokkaHtml
