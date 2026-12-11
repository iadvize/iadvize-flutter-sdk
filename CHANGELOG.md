# 3.2.1 (Jonchée)

### Release date 2026/12/11

**Features**

- **AI disclosure**. While the respondent is a bot, the conversation footer shows "You're chatting with an AI" (EU AI Act compliance).
- **Unread messages**.
  - The chat button badge shows how many respondent messages arrived while the chatbox was closed.
  - When the chatbox opens, a divider sits above the first unread message, and the conversation scrolls to it.

**Bug fixes**

- (Android) Fix a crash at the first use of the SDK when the device language has a three-letter code, such as Filipino (`fil`), Hawaiian (`haw`) or Cantonese (`yue`).
- (Android) Fix two conversations being created, and `onOngoingConversationUpdated` emitting twice, when the visitor sent two messages in a row before the first conversation was created.
- (Android) Fix the error screen shown after a logout or a chatbox close while the connection was still opening.
- (Android) Fix `onReceiveNewMessage` emitting old messages again each time the SDK joined a conversation.
- (Android) Fix multiple visitor messages sent in a quick row, sometimes being received in a different order.
- (iOS) Fix various potential data races and thread safety issues.

**Dependencies**

- (iOS) The plugin is now distributed through Swift Package Manager only. CocoaPods is no longer supported. See `UPGRADING.md`.

This version requires Flutter 3.44.0 or higher, with Swift Package Manager on iOS, and Android Gradle Plugin 9.1 and Kotlin 2.3 or higher on Android. Apps that build iOS with CocoaPods must stay on 3.2.0.

- iAdvize iOS SDK `3.2.0` > `3.2.1`
- iAdvize Android SDK `3.2.1` > `3.2.2`
- Gradle `9.7.1` > `9.9.3`
- Kotlin `2.3.21` > `2.4.21`

# 3.2.0 (Jonchée)

### Release date 2026/09/14

**Features**

- **Add-To-Cart**. The Add-To-Cart feature allows visitors to add a product directly to their cart from a conversation with the Assistant. Its goal: to simplify the shopping experience without leaving the chat, by reducing frictions linked to traditional navigation.
- The Assistant recommends products to the visitor.
  
- The visitor clicks on "Add to cart" without leaving the conversation.
  
- The product is immediately added to the cart on your e-commerce website.
  
- A confirmation message is displayed in the conversation.
- **Scroll-to-bottom button**. When the conversation is not scrolled to bottom, a button appears to quickly reach the bottom of the conversation.
- **Swift Package Manager**. The iAdvize Flutter SDK now supports Swift Package Manager, in anticipation of [incoming CocoaPods maintenance mode](https://blog.cocoapods.org/CocoaPods-Specs-Repo/).

**Bug fixes**

- (Android) Fixed conversation history loss after consecutive logouts.
- (iOS) Fixed a display issue that sometimes affected streamed messages.

**Dependencies**

- Gradle `9.3.1` > `9.7.1`
- Kotlin `2.2.21` > `2.3.21`
- Android Compile SDK `36` > `37`, Build Tools `36.0.0` > `37.0.0`

# 3.1.0 (Immanente)

### Release date 2026/06/08

**Features**

- Added response streaming. Messages from the Shopping Assistant are now streamed progressively, allowing visitors to start reading the response before it is fully generated.
- Added thinking indicators. A thinking indicator is now displayed immediately after a visitor sends a message, providing instant visual feedback that the Shopping Assistant has received the request and is processing it. The indicator shows contextual labels depending on the action being performed (e.g. *"Searching for products…*", *"Checking your order details…"*).
- Improved the experience for sending images and files. Visitors can now send images or files along with text. When chatting with an operator, a visitor can send up to 5 images or PDFs in a single message; when chatting with a bot, a visitor can send a single image or PDF.
- (iOS) Added the iAdvize logo at the bottom of the conversation.

**Bug fixes**

- Fixed Quick Replies UI when they spread multiple on lines
- (iOS) Fixed an error that occurred when sending certain transactions. Previously failed transactions are retried automatically once you migrate to this version.
- (iOS) Fixed a disabled input field during the satisfaction survey comment step.
- (iOS) Fixed a small visual glitch that could occur with proactive bot messages when starting a new conversation.

**Dependencies**

- Flutter `3.38.4` > `3.44.1`
- Gradle `8.13` > `9.3.1`

# 3.0.1 (Herbillette)

### Release date 2026/03/26

**Features**

- Update README.

# 3.0.0 (Herbillette)

### Release date 2026/03/24

**Features**

- This major new version includes a completely new chat interface, offering a cleaner, more intuitive interface for your visitors. Consequently, the API of `ChatboxConfiguration` has evolved. Check [UPGRADING.md](./UPGRADING.md) for more information.

**Dependencies**

- This version removes support for video conversations, thereby eliminating the dependency on the Twilio Video library, which reduces the size of the SDK included in your app. This also removes the need to specify the `ConversationChannel`. Check [UPGRADING.md](./UPGRADING.md) for more information.
- The iAdvize iOS SDK now requires iOS 15 minimum.

# 3.0.0-beta1 (Herbillette)

### Release date 2026/03/20

**Features**

- This major new version includes a completely new chat interface, offering a cleaner, more intuitive interface for your visitors. Consequently, the API of `ChatboxConfiguration` has evolved. Check [UPGRADING.md](./UPGRADING.md) for more information.

**Dependencies**

- This version removes support for video conversations, thereby eliminating the dependency on the Twilio Video library, which reduces the size of the SDK included in your app. This also removes the need to specify the `ConversationChannel`. Check [UPGRADING.md](./UPGRADING.md) for more information.
- The iAdvize iOS SDK now requires iOS 15 minimum.

# 2.17.5 (Gaperon)

### Release date 2026/02/05

**Bug fixes**

- Fix missing action or wrong text when taping on a card message
- (iOS) Fix rare crash in InternalOngoingConversation

# 2.17.4 (Gaperon)

### Release date 2026/01/28

**Bug fixes**

- Improve Romanian localizations in satisfaction survey. 

# 2.17.3 (Gaperon)

### Release date 2025/12/05

**Features**

- Add Romanian localization.
- (iOS) The chatbox is now automatically dismissed at the end of the satisfaction survey.

**Bug fixes**

- (iOS) Fix missing "0" choice for NPS in satisfaction survey.

**Dependencies**

- Android Gradle Plugin `8.12.2` > `8.13.0`
- Kotlin `2.2.10` > `2.20.0`

# 2.17.2 (Gaperon)

### Release date 2025/09/12

**Features**

- Accessibility
  - Improved message grouping and accessibility labels.
  - Added missing accessibility labels and adjust contrast on buttons.
  - Fixed Dynamic Type text-scaling issues.
  - VoiceOver/TalkBack now announces incoming messages.

**Bug fixes**

- (iOS) Fix crash caused by concurrent access on visitor custom data.
- (Android) Fix chatbox edge-to-edge display on pre-Android 15 devices

**Dependencies**

- Gradle `8.14` > `8.14.3`
- Android SDK `35.0.0` > `36.0.0`
- Android Gradle Plugin `8.10.1` > `8.12.2`
- Kotlin `2.1.20` > `2.2.10`

# 2.17.1 (Gaperon)

### Release date 2025/07/18

**Features**

- Add support for AI Quick Replies

**Bug fixes**

- (iOS) Fix targeting polling not being disabled during conversation.

**Dependencies**

- Android Gradle Plugin `8.10.0` > `8.10.1`

# 2.17.0 (Gaperon)

### Release date 2025/05/30

**Features**

The visitor targeting workflow has been simplified.

You do not need to register the visitor navigation anymore.
Thus, the method `registerUserNavigation(navigationOption)` is now deprecated.

You now manage targeting using only these 2 methods:

- To engage the visitor, call `activateTargetingRule(targetingRule, channel)` (as you already do).
- To stop engaging the visitor, calls `deactivateTargetingRule()` (this is new).

Between these 2 calls, the iAdvize SDK automatically updates the targeting rule availability (every 30 seconds) and updates the chat button accordingly. 

If the update fails (e.g.: if there is no connection), you do not need to perform any special actions. The iAdvize SDK will try to update it again 30 seconds later.

*Activating a new rule*

```
// BEFORE
IAdvizeSdk.registerUserNavigation(
  navigationOption: NavigationOption.optionNew,
  newTargetingRule: TargetingRule(uuid: targetingRuleUUIDString, channel: channel)
)

// AFTER: simply activate the new rule
IAdvizeSdk.activateTargetingRule(TargetingRule(uuid: targetingRuleUUIDString, channel: channel));
```

*Deactivating the rule*

```
// BEFORE
IAdvizeSdk.registerUserNavigation(navigationOption: NavigationOption.optionClear);

// AFTER: deactivate the active rule
IAdvizeSDK.deactivateTargetingRule()
```

*Register user navigation (new screen)*

```
// BEFORE
IAdvizeSdk.registerUserNavigation(navigationOption: NavigationOption.optionKeep);

// AFTER: Nothing to do the SDK handles it
```

**Bug fixes**
- (iOS) Fix rare crash in conversation (ConversationViewController.previewController(_:previewItemAt:)).

**Dependencies**

- Gradle `8.13` > `8.14`
- Android Gradle Plugin `8.9.2` > `8.10.0`
- Kotlin `2.1.10` > `2.1.20`
- Twilio `7.6.4` > `7.8.0`

This Twilio update ensures that the SDK is now compatible with the new Android `16 KB page sizes` feature.
https://developer.android.com/guide/practices/page-sizes

# 2.16.3 (Fourme)

### Release date 2025/05/02

**Bug fixes**

- (Android) Fix smaller chatbox animation possibly running on background thread
- (Android) Fix insets trying to apply on a detached view

**Dependencies**

The update of `google-play-services-basement` library to version `18.7` adds the obligation to activate `coreLibraryDesugaring` inside the Android apps integrating the iAdvize Mobile SDK (see https://developers.google.com/android/guides/releases#april_14_2025)

For more information on how to proceed, see https://developer.android.com/studio/write/java8-support#library-desugaring

# 2.16.2 (Fourme)

### Release date 2025/04/01

**Updated**

- (iOS) Add `Sendable` conformance to several public types.
- (iOS) Improve layout update of messages including a link preview.

**Bug fixes**

- (Android) Fix the toolbar color not updating correctly
- (iOS) Fix rare crash in `isRunningUnitTests()`.
- (iOS) Fix error log: *"Unable to create a conversation manager: no visitor JWT..."*.

# 2.16.1 (Fourme)

### Release date 2025/03/25

**Bug fixes**

- Fix auth token request management to avoid successive call on token expiration.
- (Android) Fix gesture navigation insets in chatbox.
- (Android) Fix some accessibility issues (TalkBack).
- (iOS) Fix wrong input area size when typing text.
- (iOS) Fix issue allowing to start a conversation without accepting GDPR.
- (iOS) Fix rare crash when loading messages (Index out of range).
- (iOS) Fix Voice Over losing focus when reloading messages.

**Dependencies**

- Gradle 8.10.2 > 8.13
- Android Gradle Plugin 8.6.1 > 8.9.0
- Kotlin 2.0.21 > 2.1.10
- Firebase 33.6.0 > 33.10.0

# 2.16.0 (Fourme)

### Release date 2025/02/19

**Features**

- The Chatbox can now be presented in a compact mode.

The visitor can then expand the chatbox manually. The chatbox is automatically expanded when the keyboard opens.
This compact mode can be enabled by using a flag in the `ChatboxConfiguration`:

```dart
IAdvizeSdk.setChatboxConfiguration(ChatboxConfiguration(
  // ...
  isSmallerChatboxEnabled: true,
  // ...
);
```

**Bug fixes**

- (iOS) Fix Auto Layout warnings displayed in the console.
- (Android) Fix default floating button insets for Android 15.
- (Android) Fix some intempestive logs related to tracking & coroutines.

# 2.15.5 (Epoisses)

### Release date 2025/02/03

**Updated**

- (iOS) The iAdvize SDK now uses `OSLog` (instead of `print`) to send logs to the operating system.

**Bug fixes**

- (iOS) Fix rare crash on logout caused by XMPP modules deinitialization.
- (iOS) Fix rare crash on logout caused by Keychain issue.
- (Android) Fix crash in image viewer by downsampling bitmaps.

# 2.15.4 (Epoisses)

### Release date 2025/01/14

**Updated**

- (iOS) Update TwilioVideo to remove bitcode.

The iAdvize SDK had an obsolete dependency on the TwilioVideo framework, which still included bitcode. This could cause problems when submitting your application to AppStore Connect. The dependency has now been updated to the latest version (5.8.3), which no longer contains bitcode. 

**Bug fixes**

- Fix crash when initializing video call on iOS 18.

# 2.15.3 (Epoisses)

### Release date 2024/12/10
**Features**

- (Android) Updated UI to new product carrousel design

**Bug fixes**

- Fix TalkBack focus issue in message list
- Fix push notifications not being enabled on follow-up activations (see explanation below)
- (iOS) Fix useless calls performed after logout (access token refresh attempts).
- (iOS) Fix wrong font used in navigation bar title when using a custom font.
- (iOS) Fix inconsistent font size in messages when using a custom font.
- (iOS) Fix watchdog terminations caused by main thread being blocked by XMPP.
- (iOS) Fix wrong availability displayed in product card when a new message is received.

____

**Automatic Push Notifications Handling**

Push notifications are now **automatically enabled** every time a visitor is activated using IAdvizeSDK.activate(projectId:authenticationOption:gdprOption:completion:).

  - Previously, push notifications were only enabled during the first activation. After logout, they were disabled, requiring manual re-enablement on subsequent activations.

  - Now, push notifications will automatically re-enable during every activation, regardless of whether it’s the visitor’s first or a subsequent activation.

You only need to call IAdvizeSdk.enablePushNotifications if you previously disabled them using IAdvizeSdk.disablePushNotifications.

# 2.15.2 (Epoisses)

### Release date 2024/11/18

**Features**

- (Android) Migrate to Android permission-less Photo Picker
- (iOS) Add Privacy Manifest

**Bug fixes**

- (Android) Fix crash when opening downloaded files
- (iOS) Fix hangs or crashs that could occur when initializing the SDK
- (iOS) Fix rare crash caused by bad date formatting

**Dependencies**

- (Android) Update to Android 35 / Kotlin 2 / Gradle 8.10 / AGP 8.6
- (iOS) Update to iOS 18 / Xcode 16

# 2.15.1 (Epoisses)

### Release date 2024/09/23

**Bug fixes**

- (Android) Fix obfuscation folder conflict with external libraries

# 2.15.0 (Epoisses)

### Release date 2024/09/17

**Features**

- Add debug info API to get SDK status
- Add targeting rule trigger failure callback
- Decrease severity of log when registering custom data outside of an ongoing conversation
- (Android) Encapsulate iAdvize SDK errors into their own types

# 2.14.3 (Dauphin)

### Release date 2024/07/03

**Features**

- Add a full debug log level (to use with caution, only with iAdvize approval to live debug)

# 2.14.2 (Dauphin)

### Release date 2024/06/25

**Bug fixes**

- (iOS) Fix the refreshed auth token not being added to the retry request

# 2.14.0 (Dauphin)

### Release date 2024/06/13

**Features**

- Migrate the XMPP messaging architecture from MUC/SUB to classic MUC

# 2.13.10 (Cantal)

### Release date 2024/06/07

**Bug fixes**

- (iOS) Fix XMPP handling for GenAI product info messages

# 2.13.9 (Cantal)

### Release date 2024/05/30

**Bug fixes**

- Add missing callback on `logout` API
- (Android) Fix isolated markdown deeplink handling

# 2.13.8 (Cantal)

### Release date 2024/05/14

**Bug fixes**

- Fix line feed escaping breaking markdown syntax in bot messages
- (Android) Fix text selection breaking markdown link handling

# 2.13.7 (Cantal)

### Release date 2024/04/11

**Bug fixes**

- (Android) Fix secured preferences initialization issue in case of modified decryption key

# 2.13.6 (Cantal)

### Release date 2024/04/09

**Features**

- (Android) Add copy-paste selection in messages

**Bug fixes**

- (Android) Fix secured preferences initialization issue with Android auto-backup strategy

# 2.13.5 (Cantal)

### Release date 2024/03/21

**Features**

- (Android) Rework the initiate API, adding a callback + implementing retry behavior

**Bug fixes**

- Fix markdown links not triggering the SDK click handler
- (Android) Fix a crash occuring when visitor spam messages
- (Android) Add some missing obfuscation instructions
- (iOS) Fix deadlock state in case of first XMPP connection error

# 2.13.4 (Cantal)

### Release date 2024/01/18

**Features**

- Clear iAdvize Push Notifications on chatbox opening
- Add an API for clearing iAdvize Push Notifications on demand

**Bug fixes**

- (iOS) Fix a UI thread crash when displaying error view

# 2.13.2 (Cantal)

### Release date 2023/12/21

**Features**

- Support simple Markdown syntax inside QuickReply messages
- Add some translations for GDPR messages (cs, da, pl, sk, sv)

**Bug fixes**

- (Android) Fix a display issue on ProductOffer messages when no offer pric is set
- (iOS) Fix GDPR mode not updating after multiple activations

**Dependencies**

- (Android) Removed deprecated `play-services-safetynet` dependency in favor of `play-services-basement`

# 2.13.1 (Cantal)

### Release date 2023/11/29

**Features**

- (iOS) Support multiline in QuickReply choices

**Bug fixes**

- (Android) Fix potential stuck state during GDPR process
- (Android) Fix conversation not being started properly if network disconnects during MUC/SUB subscription
- (Android) Remove OnBackPressedHandler which was causing issues in back button handling
- (iOS) Add missing completion call on secured auth activation failure callback
- (iOS) Fix conversation closing regression caused by the token refresh strategy

**Dependencies**

- Kotlin `1.9.20`
- Gradle `8.3`
- Android Gradle Plugin `8.1.2`
- Android SDK Target `34`
- Android SDK Build Tools `34.0.0`

# 2.13.0 (Cantal)

### Release date 2023/10/25

**Features**

- Add automatic auth token refresh management
- Remove preview image when it is empty (previously used a placeholder)
- Add `onChatboxOpened` & `onChatboxClosed` API

**Bug fixes**

- Fix web & markdown links display
- (iOS) Fix QuickReplies hit detection when no avatar is set
- (iOS) Review of Chatbox APIs computation on main UI thread

**Dependencies**

- (iOS) Xcode target `14.2` -> `15.0`
- (Android) Gradle Plugin `8.1.0` -> `8.1.1`

# 2.12.0 (Beaufort)

### Release date 2023/08/16

**Features**

- Allow a more sophisticated message color customization
- Add a LogLevel mode to remove all logs

**Bug fixes**

- Fix conversation management after various network connection issues (phone sleep / app in background)
- (iOS) Fix secured auth token concurrency spam

**Dependencies**

- (iOS) Updated min supported iOS platform from `12.0` to `13.0`
- (Android) Gradle Plugin `7.4.1` -> `8.1.0`
- (Android) Build Tools `33.0.1` -> `33.0.2`
- (Android) Kotlin `1.8.10` -> `1.8.21`

# 2.11.2 (Angelot)

### Release date 2023/05/31

**Bug fixes**

- (iOS) Fix video conversation flow wrongly changing the conversation channel
- Fix font update on several message types

# 2.11.1 (Angelot)

### Release date 2023/05/29

**Bug fixes**

- (Android) Fix compilation issue on build

# 2.11.0 (Angelot)

### Release date 2023/05/25

**Features**

- Disable file attachment buttons when it is disabled in Admin chatbox template

**Bug fixes**

- (iOS) Fix camera still opening after manual permission removal
- (iOS) Fix targeting listener not being triggered when there is an ongoing conversation
- (iOS) Fix ongoing conversation being returned as true after closing a video conversation
- (Android) Fix message alignment

# 2.10.4

### Release date 2023/04/17

**Bug fixes**

- (Android) Fix default floating button showing when disabled

# 2.10.3

### Release date 2023/04/06

**Dependencies**

- Set minimum required Dart SDK version to `2.19.0`

# 2.10.2

### Release date 2023/04/05

**Bug fixes**

- Fix chatbox configuration API

# 2.10.1

### Release date 2023/03/30

**Bug fixes**

- (Android) Fix message alignment

# 2.10.0

### Release date 2023/03/29

**Features**

- Disable satisfaction survey after failed bot transfer if parametrized in the admin
- Handle the Estimated Waiting Time messages

**Bug fixes**

- (Android) Fix pre-conversation custom data not being sent on conversation start
- (Android) Fix targeting process not being fully restarted after conversation end

# 2.9.4

### Release date 2023/03/07

**Bug fixes**

- (Android) Fix Android build issues

# 2.9.3

### Release date 2023/03/01

**Bug fixes**

- (Android) Fix Android build issues

# 2.9.2

### Release date 2023/02/15

**Features**

- (iOS) Embed XMPPFramwork inside XCFramework artifact (Twilio is now the only external SDK dependency)

**Bug fixes**

- (iOS) Fix bug in framework generation causing upload issues for integrating app

# 2.9.1

### Release date 2023/02/09

**Bug fixes**

- (iOS) Fix bot conversation starting without user GDPR consent
- (Android) Fix file picker permissions on Android 13

# 2.9.0

### Release date 2022/12/30

**Features**

- Add the Listener GDPROption to implement a custom behavior on user "More info" click
- Add notification API (isIAdvizePushNotification)
- Add Custom Data API (registerCustomData) to save visitor custom data

See UPGRADING.md or the [official documentation](https://developers.iadvize.com/documentation/mobile-sdk) for deeper explanations on those features.

**Bug fixes**

- Fix NPS values to 0-10 (was 1-10)

# 2.8.0

### Release date 2022/12/09

Initial release
