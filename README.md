# SmartSpendReader

The Android half of [SmartSpend](https://github.com/Fresco-Haze/smartspend). It forwards incoming M-Pesa SMS to your SmartSpend server, which parses and saves them.

## Setup

1. Start the [SmartSpend server](https://github.com/Fresco-Haze/smartspend) and copy your token from `/device`.
2. Create `app/src/main/java/com/example/smartspendreader/Secrets.kt` (Git ignores it):

```kotlin
package com.example.smartspendreader

object Secrets {
    const val SERVER_URL = "http://YOUR_PC_IP:5000/api/sms"
    const val API_TOKEN = "YOUR_TOKEN"
}
```

3. In `app/src/main/res/xml/network_security_config.xml`, replace the IP address with your PC's.
4. Open the project in Android Studio, run it on your phone (Android 7.0 or later) and allow SMS access.

Repeat steps 2 to 4 if your PC's IP changes.

## Limits

- The screen is still a placeholder.
- A failed send is not retried.
- Traffic is plain HTTP, so use only a trusted network.
