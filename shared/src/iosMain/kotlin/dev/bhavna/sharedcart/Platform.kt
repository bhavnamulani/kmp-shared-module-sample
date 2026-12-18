package dev.bhavna.sharedcart
import platform.UIKit.UIDevice
actual fun platformName(): String = UIDevice.currentDevice.systemName
