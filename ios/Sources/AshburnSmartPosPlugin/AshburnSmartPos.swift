import Foundation

@objc public class AshburnSmartPos: NSObject {
    @objc public func echo(_ value: String) -> String {
        print(value)
        return value
    }
}
