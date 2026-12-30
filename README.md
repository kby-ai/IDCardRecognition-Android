<p align="center">
  <a href="https://play.google.com/store/apps/dev?id=7086930298279250852" target="_blank">
    <img alt="KBY-AI: face recognition, liveness detection, and ID verification SDKs" src="https://github-production-user-asset-6210df.s3.amazonaws.com/125717930/246971879-8ce757c3-90dc-438d-807f-3f3d29ddc064.png" width=500/>
  </a>  
</p>

# ID Card Recognition SDK for Android (ID Document OCR)

This repository demonstrates ID document recognition on Android using the KBY-AI ID Card Recognition SDK. It scans and reads ID cards, passports, and driver's licenses with OCR, and supports MRZ and barcode data for eKYC and digital onboarding.

## Resources

- 🆔 **ID Document Liveness Detection (Linux):** [Try Here](https://web.kby-ai.com)   <span><img src="https://github.com/kby-ai/.github/assets/125717930/bcf351c5-8b7a-496e-a8f9-c236eb8ad59e" alt="badge" width="36" height="20"></span>
- 🤗 **Hugging Face:** [Visit Here](https://huggingface.co/spaces/kby-ai/IDCardRecognition)  
- 📚 **Products & Resources:** [Browse Here](https://github.com/kby-ai/Product)  
- 🛟 **Help Center:** [Read Here](https://docs.kby-ai.com/help/product/id-card-sdk)  
- 💼 **KYC Verification Demo (Android):** [Check It Out](https://github.com/kby-ai/KYC-Verification-Demo-Android)  
- 🙋‍♀️ **Docker Hub:** [Explore Here](https://hub.docker.com/r/kbyai/idcard-recognition)  

## NIST FRTE Evaluation

KBY-AI's face recognition algorithm is ranked among the top performers in the NIST Face Recognition Technology Evaluation (FRTE) 1:1, formerly known as FRVT. See the [NIST FRTE 1:1 report](https://pages.nist.gov/frvt/html/frvt11.html).

![KBY-AI results in the NIST FRTE 1:1 evaluation, 2024-12-20](https://github.com/user-attachments/assets/16b4cee2-3a91-453f-94e0-9e81262393d7)

## Try the APK

### Google Play

<a href="https://play.google.com/store/apps/details?id=com.kbyai.idcardrecognition" target="_blank">
  <img alt="Get it on Google Play" src="https://user-images.githubusercontent.com/125717930/230804673-17c99e7d-6a21-4a64-8b9e-a465142da148.png" height=80/>
</a>

## Performance Video

Watch the [demo video on YouTube](https://www.youtube.com/watch?v=s3G3MzrdDXI) to see it in action.

[![Android ID card recognition demo video](https://img.youtube.com/vi/s3G3MzrdDXI/0.jpg)](https://www.youtube.com/watch?v=s3G3MzrdDXI)

## Screenshots

<p float="left">
  <img alt="Android ID card recognition screenshot 1" src="https://github.com/kby-ai/IDCardRecognition-Android/assets/125717930/a3bcd830-7db3-4904-ad7c-0070b0a76faf" width=240/>
  <img alt="Android ID card recognition screenshot 2" src="https://github.com/kby-ai/IDCardRecognition-Android/assets/125717930/9a753652-25b4-41ae-a1d5-b2e96c59aea8" width=240/>
  <img alt="Android ID card recognition screenshot 3" src="https://github.com/kby-ai/IDCardRecognition-Android/assets/125717930/8ed4c26b-8306-43ca-9f32-094108bdca9e" width=240/>
</p>

### ID Card Recognition SDK Features

  | Supported ID Type      | Functionalities | Release Type |
  |------------------|------------------|------------------|
  | ID Card        | Data Extraction (OCR)    | Android (Kotlin & Java) |
  | Passport        | Barcode Scanning    | iOS (Swift & Objective-C) |
  | Driver License        | MRZ Parsing    | Flutter (Dart) |
  |         | Auto-Capture    | Web Front-end (JavaScript) |
  |         | QR Code Scanning        | Server-Windows (Python) |
  |         | ID Documents from 200+ Countries        | Server-Linux (Python) |
  |         | 130+ Languages        |  |
  |         | ID Document Detection        |  |

### ID Card Recognition Repositories

  | No.      | Repository | Release Type |
  |------------------|------------------|------------------|
  | ➡️        | <b>[ID Card Recognition - Android](https://github.com/kby-ai/IDCardRecognition-Android)</b>    | <b>Android</b> |
  | 2        | [ID Card Recognition - iOS](https://github.com/kby-ai/IDCardRecognition-iOS)    | iOS |
  | 3        | [ID Card Recognition - Flutter](https://github.com/kby-ai/IDCardRecognition-Flutter)    | Flutter |
  | 4        | [ID Auto Capture - React](https://github.com/kby-ai/ID-document-capture-React)    | Web Front-end |
  | 5        | [ID Card Recognition - Windows](https://github.com/kby-ai/IDCardRecognition-Windows)        | Server-Windows |
  | 6        | [ID Card Recognition - Linux](https://github.com/kby-ai/IDCardRecognition-Docker)        | Server-Linux |
  | 7        | [ID Card Recognition - C#](https://github.com/kby-ai/IDCardRecognition-CSharp-.NET)        | Server-Windows |
  | 8        | [ID Card Liveness Detection - Linux](https://github.com/kby-ai/ID-Document-Liveness-Detection-Docker)        | Server-Linux |

## SDK License

This code shows how to activate the SDK with your license key:

https://github.com/kby-ai/IDCardRecognition-Android/blob/1db9754a66b0211715ab458a23d3a2dd93f9303d/app/src/main/java/com/kbyai/idcardrecognition/MainActivity.kt#L22-L31

To request a license, contact the KBY-AI team:

🧙 **Email:** [contact@kby-ai.com](mailto:contact@kby-ai.com)</br>
🧙 **Telegram:** [@kbyaisupport](https://t.me/kbyaisupport)</br>
🧙 **WhatsApp:** [+1 (334) 840-2323](https://wa.me/+13348402323)</br>
🧙 **Discord:** [KBY-AI Community](https://discord.gg/dRQgmnEDR)</br>

## How to Run

### 1. Add the SDK Library

   Download the [Android SDK library (`idsdk.aar`)](https://drive.google.com/file/d/1N7kmly52KGQnry5Um3xR8a5JCJlGcGD-/view?usp=sharing) and place it in the `libidsdk` folder. 

### 2. Run the App

  Build and run this project in Android Studio on a physical Android device, not an emulator. Once it works, you are ready to integrate the SDK into your own project.

## About SDK

### 1. Setup

1. Download the [Android SDK library (`idsdk.aar`)](https://drive.google.com/file/d/1N7kmly52KGQnry5Um3xR8a5JCJlGcGD-/view?usp=sharing) and place it in the `libidsdk` folder. Build and run this project in Android Studio on a physical Android device, not an emulator. Once it works, you are ready to integrate the SDK into your own project.
Then copy the `libidsdk` folder to the root of your project.

2. Add the SDK to your project in `settings.gradle`.
```bash
include ':libidsdk'
```

3. Add the dependency to your `build.gradle` file.
```bash
implementation project(path: ':libidsdk')
```

### 2. Initializing the SDK

**Step 1**

Activate the SDK with the license key you received.
```kotlin
IDSDK.setActivation("...")
```

Returns `SDK_SUCCESS` if activation succeeds, or an error code otherwise.

**Step 2**

After activation, initialize the SDK.
```kotlin
IDSDK.init(getAssets());
```
Returns `SDK_SUCCESS` if initialization succeeds, or an error code otherwise.
