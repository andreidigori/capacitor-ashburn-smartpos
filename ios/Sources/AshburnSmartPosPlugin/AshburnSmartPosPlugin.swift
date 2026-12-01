import Foundation
import Capacitor

/**
 * Please read the Capacitor iOS Plugin Development Guide
 * here: https://capacitorjs.com/docs/plugins/ios
 */
@objc(AshburnSmartPosPlugin)
public class AshburnSmartPosPlugin: CAPPlugin, CAPBridgedPlugin {
    public let identifier = "AshburnSmartPosPlugin"
    public let jsName = "AshburnSmartPos"
    public let pluginMethods: [CAPPluginMethod] = [
        CAPPluginMethod(name: "echo", returnType: CAPPluginReturnPromise)
    ]
    private let implementation = AshburnSmartPos()

    @objc func echo(_ call: CAPPluginCall) {
        let value = call.getString("value") ?? ""
        call.resolve([
            "value": implementation.echo(value)
        ])
    }
}
