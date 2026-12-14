#!/usr/bin/env bash
set -euo pipefail

udid="emulator-${EMULATOR_PORT:-5554}"
adb -s "$udid" install target/wikipedia.apk
./node_modules/.bin/appium --address 127.0.0.1 --port 4723 >target/appium.log 2>&1 &
server_pid=$!
trap 'kill "$server_pid" 2>/dev/null || true' EXIT

curl --fail --silent --show-error --max-time 5 --retry 30 --retry-delay 1 \
  --retry-connrefused http://127.0.0.1:4723/status
./mvnw -B -ntp test -Pmobile "-Dandroid.udid=$udid"
