import 'package:flutter/services.dart';

/// 把音量键接到录制开关：音量上键开始录制，音量下键停止录制。
abstract final class VolumeKeyService {
  static const MethodChannel _channel = MethodChannel(
    'app.packingproof.mobile/volume_keys',
  );

  static Future<void> attach({
    required Future<void> Function() onStart,
    required Future<void> Function() onStop,
  }) async {
    _channel.setMethodCallHandler((MethodCall call) async {
      if (call.method != 'volumeKey') return null;
      if (call.arguments == 'start') {
        await onStart();
      } else if (call.arguments == 'stop') {
        await onStop();
      }
      return null;
    });
    try {
      await _channel.invokeMethod<void>('setEnabled', <String, Object>{
        'enabled': true,
      });
    } on MissingPluginException {
      // 非 Android 平台没有这个原生通道。
    } on PlatformException {
      // 原生侧不可用时，音量键保持原有行为。
    }
  }
}
