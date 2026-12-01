// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapacitorAshburnSmartpos",
    platforms: [.iOS(.v15)],
    products: [
        .library(
            name: "CapacitorAshburnSmartpos",
            targets: ["AshburnSmartPosPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor-swift-pm.git", from: "8.0.0")
    ],
    targets: [
        .target(
            name: "AshburnSmartPosPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor-swift-pm"),
                .product(name: "Cordova", package: "capacitor-swift-pm")
            ],
            path: "ios/Sources/AshburnSmartPosPlugin"),
        .testTarget(
            name: "AshburnSmartPosPluginTests",
            dependencies: ["AshburnSmartPosPlugin"],
            path: "ios/Tests/AshburnSmartPosPluginTests")
    ]
)