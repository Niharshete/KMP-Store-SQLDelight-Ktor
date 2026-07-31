import SwiftUI
import Shared

@main
struct iosApp: App {

    init() {
        KoinInitializer.shared.start()
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
