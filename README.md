# TapToShareNFC

TapToShareNFC is a lightweight Android application built using **Kotlin** and **Jetpack Compose** that allows users to write website URLs to NFC tags.

The application writes the URL as an **NDEF URI Record**, making the tag compatible with both Android and iPhone devices. Once programmed, tapping the NFC tag automatically opens the stored website in the device's browser.

---

## Features

- Write website URLs to NFC tags
- Uses the NDEF (NFC Data Exchange Format) URI record
- Jetpack Compose UI
- Material 3 design
- NFC Foreground Dispatch
- Detects NFC support on the device
- User-friendly status messages during the writing process
- Cross-platform compatible NFC tags

---

## Tech Stack

- Kotlin
- Jetpack Compose
- Android NFC APIs
- NDEF
- Android SDK
- Material 3
- Android ViewModel

---

## How It Works

1. Launch the application.
2. Enter a valid website URL (LinkedIn, Instagram, Portfolio, GitHub, etc.).
3. Tap **Write to NFC Tag**.
4. Bring an NFC tag close to the phone.
5. The application writes the URL as an NDEF URI record.
6. Once written, simply tap the NFC tag with a compatible device to open the stored website.

---

## Cross-Platform Compatibility

The project stores links using the standard **NDEF URI Record**, allowing the same NFC tag to be used across multiple platforms.

### Tested On

| Platform | Result |
|----------|--------|
| Android | ✅ Opens stored URL automatically |
| iPhone (Safari) | ✅ Opens stored URL automatically |

---

## Project Structure

```
app
├── ui
│   ├── MainScreen
│   └── MainViewModel
│
├── nfc
│   └── NfcWriter
│
├── util
│   └── UrlValidator
│
└── MainActivity
```

---

## NFC Workflow

```
User enters URL
        │
        ▼
Tap "Write to NFC Tag"
        │
        ▼
Foreground Dispatch detects NFC Tag
        │
        ▼
Create NDEF URI Record
        │
        ▼
Write NDEF Message to Tag
        │
        ▼
Tag can now be scanned by
Android or iPhone
```

---

## What I Learned

Through this project I explored:

- Android NFC Framework
- NFC Tag Detection
- Foreground Dispatch System
- NDEF Messages
- NDEF URI Records
- Android Activity Lifecycle
- Jetpack Compose
- Android ViewModel
- Material 3
- Writing data to physical NFC tags

---

## Future Enhancements

- Read NDEF records from NFC tags
- Display tag information (UID, technology, capacity)
- Support text records
- Support contact (vCard) records
- Support Wi-Fi credentials
- Allow rewriting existing tags
- Read-only tag support
- Write multiple NDEF records

---

## Requirements

- Android device with NFC support
- Writable NFC tag (NTAG213/215/216 or compatible)

---

## Clone the Repository

```bash
git clone https://github.com/shamana-s/TapToShareNFC.git
```

---

## License

This project is licensed under the MIT License.
